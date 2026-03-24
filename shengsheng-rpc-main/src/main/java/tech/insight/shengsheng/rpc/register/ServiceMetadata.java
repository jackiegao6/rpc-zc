package tech.insight.shengsheng.rpc.register;

import lombok.Data;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
@Data
public class ServiceMetadata {
    
    private String host;
    private int port;
    private String serviceName;
}
