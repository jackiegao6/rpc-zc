package tech.insight.shengsheng.rpc.retry;

import lombok.Data;
import tech.insight.shengsheng.rpc.loadbalance.LoadBalancer;
import tech.insight.shengsheng.rpc.message.Response;
import tech.insight.shengsheng.rpc.register.ServiceMetadata;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
@Data
public class RetryContext {
    private ServiceMetadata failService;
    private List<ServiceMetadata> serviceMetadataList;
    private long methodTimeoutMs;
    private long requestTimeoutMs;
    private LoadBalancer loadBalancer;
    private Function<ServiceMetadata, CompletableFuture<Response>> doRpcFunction;

    public CompletableFuture<Response> doRpc(ServiceMetadata serviceMetadata) {
        return doRpcFunction.apply(serviceMetadata);
    }

}
