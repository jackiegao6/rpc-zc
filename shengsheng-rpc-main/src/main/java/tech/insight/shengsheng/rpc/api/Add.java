package tech.insight.shengsheng.rpc.api;

import tech.insight.shengsheng.rpc.fallback.RpcFallback;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
@RpcFallback(ConsumerAddImpl.class)
public interface Add {

    Integer add(int a, int b);

    Integer minus(int a, int b);
    
    User mergeAge(User user1,User user2);
}
