package tech.insight.shengsheng.rpc.retry;

import tech.insight.shengsheng.rpc.exception.RpcException;
import tech.insight.shengsheng.rpc.message.Response;
import tech.insight.shengsheng.rpc.register.ServiceMetadata;
import tech.insight.shengsheng.rpc.spi.Spi;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
@Spi("failover")
public class FailoverRetryPolicy implements RetryPolicy {

    @Override
    public Response retry(RetryContext context) throws Exception {
        List<ServiceMetadata> serviceMetadataList = new ArrayList<>(context.getServiceMetadataList());
        serviceMetadataList.remove(context.getFailService());
        if (serviceMetadataList.isEmpty()) {
            throw new RpcException("没有可重试的provider");
        }
        ServiceMetadata failoverService = context.getLoadBalancer().select(serviceMetadataList);
        CompletableFuture<Response> future = context.doRpc(failoverService);
        return future.get(Math.min(context.getRequestTimeoutMs(), context.getMethodTimeoutMs()), TimeUnit.MILLISECONDS);
    }
}
