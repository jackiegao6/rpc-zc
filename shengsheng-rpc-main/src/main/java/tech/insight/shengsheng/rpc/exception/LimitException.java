package tech.insight.shengsheng.rpc.exception;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public class LimitException extends RpcException {

    public LimitException(String message) {
        super(message);
    }

    @Override
    public boolean retry() {
        return false;
    }
}
