package nso.farm;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
/** SOCKS5 remote-name transport spike. Target is NEVER resolved locally, and never connected directly. */
public final class Socks5 {
    private Socks5() {
    }
    public static Socket connect(String proxyHost,int proxyPort,String username,char[] password,String target,int port,int timeoutMs)throws IOException {
        byte[] host=target.getBytes(StandardCharsets.US_ASCII),user=username.getBytes(StandardCharsets.UTF_8),pass=new String(password).getBytes(StandardCharsets.UTF_8);
        if(!target.matches("[a-zA-Z0-9.-]{1,253}")||port<1||port>65535||user.length>255||pass.length>255){
            Arrays.fill(pass,(byte)0);
            Arrays.fill(password,'\0');
            throw new IllegalArgumentException("INVALID_SOCKS_PARAMETERS");
        }
        Socket socket=new Socket(Proxy.NO_PROXY);
        boolean success=false;
        try {
            socket.connect(new InetSocketAddress(proxyHost,proxyPort),timeoutMs);
            socket.setSoTimeout(timeoutMs);
            OutputStream out=socket.getOutputStream();
            DataInputStream in=new DataInputStream(socket.getInputStream());
            boolean auth=!username.isEmpty();
            out.write(new byte[]{
                5,1,(byte)(auth?2:0)
            });
            out.flush();
            if(in.readUnsignedByte()!=5||in.readUnsignedByte()!=(auth?2:0))throw new IOException("PROXY_AUTH_METHOD_REJECTED");
            if(auth){
                out.write(1);
                out.write(user.length);
                out.write(user);
                out.write(pass.length);
                out.write(pass);
                out.flush();
                if(in.readUnsignedByte()!=1||in.readUnsignedByte()!=0)throw new IOException("PROXY_AUTH_FAILED");
            }
            out.write(new byte[]{
                5,1,0,3,(byte)host.length
            });
            out.write(host);
            out.write(port>>>8);
            out.write(port&255);
            out.flush();
            if(in.readUnsignedByte()!=5||in.readUnsignedByte()!=0||in.readUnsignedByte()!=0)throw new IOException("PROXY_DOWN");
            int type=in.readUnsignedByte();
            int count=switch(type){
                case 1->4;
                case 4->16;
                case 3->in.readUnsignedByte();
                default->throw new IOException("PROXY_INVALID_REPLY");
            };
            if(in.readNBytes(count).length!=count)throw new EOFException("PROXY_TRUNCATED_REPLY");
            in.readUnsignedShort();
            success=true;
            return socket;
        }finally{
            Arrays.fill(pass,(byte)0);
            Arrays.fill(password,'\0');
            if(!success)socket.close();
        }
    }
}
