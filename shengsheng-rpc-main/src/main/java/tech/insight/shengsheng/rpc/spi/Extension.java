package tech.insight.shengsheng.rpc.spi;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public interface Extension {

    String getName();

    default int code() {
        return -1;
    }
}
