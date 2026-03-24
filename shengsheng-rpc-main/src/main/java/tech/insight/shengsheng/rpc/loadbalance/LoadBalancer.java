package tech.insight.shengsheng.rpc.loadbalance;

import tech.insight.shengsheng.rpc.register.ServiceMetadata;

import java.util.List;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public interface LoadBalancer {
    
    ServiceMetadata select(List<ServiceMetadata> metadataList);
}
