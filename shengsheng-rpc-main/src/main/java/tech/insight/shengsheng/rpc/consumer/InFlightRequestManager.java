package tech.insight.shengsheng.rpc.consumer;

import io.netty.util.HashedWheelTimer;
import io.netty.util.Timeout;
import lombok.extern.slf4j.Slf4j;
import tech.insight.shengsheng.rpc.exception.LimitException;
import tech.insight.shengsheng.rpc.limit.ConcurrencyLimiter;
import tech.insight.shengsheng.rpc.limit.Limiter;
import tech.insight.shengsheng.rpc.limit.RateLimiter;
import tech.insight.shengsheng.rpc.message.Request;
import tech.insight.shengsheng.rpc.message.Response;
import tech.insight.shengsheng.rpc.register.ServiceMetadata;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
@Slf4j
public class InFlightRequestManager {

    private final Map<Integer, CompletableFuture<Response>> inFlightRequestTable;

    private final Map<ServiceMetadata, Limiter> channelLimiterMap;

    private final HashedWheelTimer timeoutTimer;

    private final Limiter globalLimiter;

    private final ConsumerProperties consumerProperties;

    public InFlightRequestManager(ConsumerProperties consumerProperties) {
        this.consumerProperties = consumerProperties;
        this.globalLimiter = new ConcurrencyLimiter(consumerProperties.getRpcPreSecond());
        this.inFlightRequestTable = new ConcurrentHashMap<>();
        this.timeoutTimer = new HashedWheelTimer(100, TimeUnit.MILLISECONDS, 256);
        this.channelLimiterMap = new ConcurrentHashMap<>();
    }


    public CompletableFuture<Response> inFlightRequest(Request request, long timeoutMs, ServiceMetadata metadata) {
        CompletableFuture<Response> responseFuture = new CompletableFuture<>();
        if (!globalLimiter.tryAcquire()) {
            responseFuture.completeExceptionally(new LimitException("全局限流，当前在途请求超过阈值"));
            return responseFuture;
        }
        Limiter channelLimiter = channelLimiterMap.computeIfAbsent(metadata,
            k -> new RateLimiter(consumerProperties.getRpcPreChannel()));
        if (!channelLimiter.tryAcquire()) {
            globalLimiter.release();
            responseFuture.completeExceptionally(new LimitException("channel限流，当前在途请求超过阈值"));
            return responseFuture;
        }
        inFlightRequestTable.put(request.getRequestId(), responseFuture);
        Timeout timeout = timeoutTimer.newTimeout(
            (t) -> responseFuture.completeExceptionally(new TimeoutException()),
            timeoutMs,
            TimeUnit.MILLISECONDS);

        responseFuture.whenComplete((r, e) -> {
            inFlightRequestTable.remove(request.getRequestId());
            channelLimiter.release();
            globalLimiter.release();
            timeout.cancel();
        });
        return responseFuture;
    }

    public void clearChannel(ServiceMetadata metadata) {
        channelLimiterMap.remove(metadata);
    }

    public boolean completeRequest(int requestId, Response response) {
        CompletableFuture<Response> future = inFlightRequestTable.remove(requestId);
        if (future == null) {
            log.warn("request Id:{},空闲返回", requestId);
            return false;
        }
        return future.complete(response);
    }

    public boolean completeExceptionallyRequest(int requestId, Exception e) {
        CompletableFuture<Response> future = inFlightRequestTable.remove(requestId);
        if (future == null) {
            log.warn("request Id:{},空闲异常", requestId, e);
            return false;
        }
        return future.completeExceptionally(e);
    }
}
