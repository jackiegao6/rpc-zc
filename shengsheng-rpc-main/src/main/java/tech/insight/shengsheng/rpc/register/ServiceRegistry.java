package tech.insight.shengsheng.rpc.register;

import java.util.List;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public interface ServiceRegistry {
    
    void init(RegistryConfig config) throws Exception;
    
    void registerService(ServiceMetadata metadata);
    
    List<ServiceMetadata> fetchServiceList(String serviceName) throws Exception;
}
