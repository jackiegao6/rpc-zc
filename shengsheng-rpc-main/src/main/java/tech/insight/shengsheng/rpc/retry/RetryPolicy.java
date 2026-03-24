package tech.insight.shengsheng.rpc.retry;

import tech.insight.shengsheng.rpc.message.Response;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public interface RetryPolicy {

    Response retry(RetryContext context) throws Exception;
}
