package tech.insight.shengsheng.rpc.compress;

import tech.insight.shengsheng.rpc.spi.Extension;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public interface Compression extends Extension {

    byte[] compress(byte[] bytes);

    byte[] decompress(byte[] bytes);


}
