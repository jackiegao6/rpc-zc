package tech.insight.shengsheng.rpc.breaker;

import tech.insight.shengsheng.rpc.consumer.ConsumerProperties;
import tech.insight.shengsheng.rpc.register.ServiceMetadata;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public class CircuitBreakerManager {
    
    private final Map<ServiceMetadata, CircuitBreaker> circuitBreakerMap = new ConcurrentHashMap<>();
    private final ConsumerProperties consumerProperties;

    public CircuitBreakerManager(ConsumerProperties consumerProperties) {
        this.consumerProperties = consumerProperties;
    }


    public CircuitBreaker createOrGetBreaker(ServiceMetadata metadata) {
        return circuitBreakerMap.computeIfAbsent(metadata, this::createBreaker);
    }

    private CircuitBreaker createBreaker(ServiceMetadata metadata) {
        return new ResponseTimeCircuitBreaker(consumerProperties.getSlowRequestBreakRatio(),consumerProperties.getSlowRequestMs());
    }
}
