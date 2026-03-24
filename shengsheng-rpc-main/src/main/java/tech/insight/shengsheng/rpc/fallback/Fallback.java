package tech.insight.shengsheng.rpc.fallback;


import tech.insight.shengsheng.rpc.metrics.RpcCallMetrics;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public interface Fallback {

    Object fallback(RpcCallMetrics metrics) throws Exception;


    default void recordMetrics(RpcCallMetrics metrics) {

    }
}
