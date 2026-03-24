package tech.insight.shengsheng.rpc.compress;


/**
 * @author gongxuanzhangmelt@gmail.com
 **/
public class NoneCompression implements Compression {
    
    @Override
    public byte[] compress(byte[] bytes) {
        return bytes;
    }

    @Override
    public byte[] decompress(byte[] bytes) {
        return bytes;
    }

    @Override
    public String getName() {
        return "none";
    }

    @Override
    public int code() {
        return 0;
    }
}
