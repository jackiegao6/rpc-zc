package tech.insight.shengsheng.rpc.loadbalance;

import tech.insight.shengsheng.rpc.register.ServiceMetadata;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public class RoundRobinLoadBalancer implements LoadBalancer {
    
    private final AtomicInteger index = new AtomicInteger();
    
    @Override
    public ServiceMetadata select(List<ServiceMetadata> metadataList) {
        int metadataIndex = index.getAndIncrement() % metadataList.size();
        return metadataList.get(Math.abs(metadataIndex));
    }
}
