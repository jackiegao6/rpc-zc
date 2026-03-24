package tech.insight.shengsheng.rpc.breaker;

import tech.insight.shengsheng.rpc.metrics.RpcCallMetrics;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public interface CircuitBreaker {

    boolean allowRequest();

    void recordRpc(RpcCallMetrics metrics);


    enum State {
        OPEN, CLOSE, HALF_OPEN
    }
}
