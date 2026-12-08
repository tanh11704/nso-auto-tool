package nso.farm;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
/**
 * SOCKS5 CONNECT client (RFC 1928/1929). The game target is NEVER resolved locally: a host name goes as ATYP DOMAIN and
 * is resolved by the proxy; a literal IPv4 goes as ATYP IPv4. There is no direct fallback: every failure throws.
 */
public final class Socks5 {
    private Socks5() {
    }
    /** Error codes, used as slot errors. AUTH is terminal for the proxy credentials, DOWN for the proxy or its route. */
    public static final String DOWN="PROXY_DOWN",AUTH="PROXY_AUTH_FAILED";
    public static Socket connect(String proxyHost,int proxyPort,String username,char[] password,String target,int port,int timeoutMs)throws IOException {
        return connect(new InetSocketAddress(proxyHost,proxyPort),username,password,target,port,timeoutMs);
    }
    /** Proxy given as a literal address: the relay passes one resolved by the daemon, so this does no DNS at all. */
    public static Socket connect(InetSocketAddress proxy,String username,char[] password,String target,int port,int timeoutMs)throws IOException {
        byte[] host=target.getBytes(StandardCharsets.US_ASCII),user=username.getBytes(StandardCharsets.UTF_8),pass=new String(password).getBytes(StandardCharsets.UTF_8);
        if(!target.matches("[a-zA-Z0-9.-]{1,253}")||port<1||port>65535||user.length>255||pass.length>255||(!username.isEmpty()&&pass.length==0)){
            Arrays.fill(pass,(byte)0);
            Arrays.fill(password,'\0');
            throw new IllegalArgumentException("INVALID_SOCKS_PARAMETERS");
        }
        byte[] literal=literalIpv4(target);
        Socket socket=new Socket(Proxy.NO_PROXY);
        boolean success=false;
        try {
            try{socket.connect(proxy,timeoutMs);}catch(IOException unreachable){throw new IOException(DOWN);}
            socket.setSoTimeout(timeoutMs);
            OutputStream out=socket.getOutputStream();
            DataInputStream in=new DataInputStream(socket.getInputStream());
            boolean auth=!username.isEmpty();
            out.write(new byte[]{
                5,1,(byte)(auth?2:0)
            });
            out.flush();
            int version=in.readUnsignedByte(),method=in.readUnsignedByte();
            if(version!=5)throw new IOException(DOWN);
            if(method!=(auth?2:0))throw new IOException(AUTH);
            if(auth){
                out.write(1);
                out.write(user.length);
                out.write(user);
                out.write(pass.length);
                out.write(pass);
                out.flush();
                in.readUnsignedByte();
                if(in.readUnsignedByte()!=0)throw new IOException(AUTH);
            }
            if(literal!=null){
                out.write(new byte[]{5,1,0,1});
                out.write(literal);
            }else{
                out.write(new byte[]{
                    5,1,0,3,(byte)host.length
                });
                out.write(host);
            }
            out.write(port>>>8);
            out.write(port&255);
            out.flush();
            if(in.readUnsignedByte()!=5||in.readUnsignedByte()!=0||in.readUnsignedByte()!=0)throw new IOException(DOWN);
            int type=in.readUnsignedByte();
            int count=switch(type){
                case 1->4;
                case 4->16;
                case 3->in.readUnsignedByte();
                default->throw new IOException(DOWN);
            };
            if(in.readNBytes(count).length!=count)throw new EOFException(DOWN);
            in.readUnsignedShort();
            socket.setSoTimeout(0); // the game connection idles between packets; the handshake timeout must not apply to it
            success=true;
            return socket;
        }catch(EOFException|SocketTimeoutException truncated){
            throw new IOException(DOWN);
        }finally{
            Arrays.fill(pass,(byte)0);
            Arrays.fill(password,'\0');
            if(!success)socket.close();
        }
    }
    private static byte[] literalIpv4(String target) {
        try{return P5Policy.ipv4(target);}catch(IllegalArgumentException name){return null;}
    }
}
