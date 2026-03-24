package tech.insight.shengsheng.rpc.serialize;

import tech.insight.shengsheng.rpc.spi.Extension;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public interface Serializer extends Extension {

    byte[] serialize(Object object);

    <T> T deserialize(byte[] bytes, Class<T> objectClass);

}

