package tech.insight.shengsheng.rpc.consumer;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public interface GenericConsumer {
    
    Object $invoke(String serviceName, String methodName, String[] paramsType, Object[] args);
}
