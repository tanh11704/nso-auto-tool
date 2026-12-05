package nso.farm;

import java.io.*;
import java.nio.*;
import java.nio.channels.*;

/** Full-duplex UDS streams; avoid Channels adapters sharing a blocking lock across reads/writes. */
final class ChannelStreams {
    private ChannelStreams() {}
    static InputStream input(SocketChannel channel) {
        return new InputStream(){
            public int read()throws IOException{byte[] b=new byte[1];int n=read(b,0,1);return n<0?-1:b[0]&255;}
            public int read(byte[] b,int offset,int length)throws IOException {
                java.util.Objects.checkFromIndexSize(offset,length,b.length);if(length==0)return 0;
                return channel.read(ByteBuffer.wrap(b,offset,length));
            }
            public void close()throws IOException{channel.close();}
        };
    }
    static OutputStream output(SocketChannel channel) {
        return new OutputStream(){
            public void write(int value)throws IOException{write(new byte[]{(byte)value});}
            public void write(byte[] b,int offset,int length)throws IOException {
                ByteBuffer buffer=ByteBuffer.wrap(b,offset,length);while(buffer.hasRemaining())channel.write(buffer);
            }
            public void close()throws IOException{channel.close();}
        };
    }
}
