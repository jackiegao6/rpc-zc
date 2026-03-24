package tech.insight.shengsheng.rpc.register;

import lombok.Data;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
@Data
public class RegistryConfig {
    private String registerType = "zookeeper";
    private String connectString;
}
