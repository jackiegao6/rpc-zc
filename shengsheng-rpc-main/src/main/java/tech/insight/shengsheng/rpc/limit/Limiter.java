package tech.insight.shengsheng.rpc.limit;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public interface Limiter {

    boolean tryAcquire();

    default void release() {
        release(1);
    }

    void release(int permits);

}
