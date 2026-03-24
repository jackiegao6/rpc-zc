package tech.insight.shengsheng.rpc.message;

import lombok.Data;

import java.io.Serializable;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
@Data
public class HeartbeatResponse implements Serializable {
    private final long requestTime;
}
