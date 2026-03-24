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
@Spi("forking")
public class ForkingRetryPolicy implements RetryPolicy {

    @Override
    public Response retry(RetryContext context) throws Exception {
        List<ServiceMetadata> serviceMetadataList = new ArrayList<>(context.getServiceMetadataList());
        serviceMetadataList.remove(context.getFailService());
        if (serviceMetadataList.isEmpty()) {
            throw new RpcException("没有可重试的provider");
        }
        CompletableFuture[] allFuture = new CompletableFuture[serviceMetadataList.size()];
        for (int i = 0; i < serviceMetadataList.size(); i++) {
            allFuture[i] = context.doRpc(serviceMetadataList.get(i));
        }
        CompletableFuture<Object> mainFuture = CompletableFuture.anyOf(allFuture);
        return (Response) mainFuture.get(Math.min(context.getRequestTimeoutMs(), context.getMethodTimeoutMs()),
            TimeUnit.MILLISECONDS);
    }
}
