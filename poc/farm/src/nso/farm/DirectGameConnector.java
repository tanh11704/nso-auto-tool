package nso.farm;

import java.io.*;
import java.net.*;
import java.nio.channels.*;
import java.nio.file.Path;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import javax.microedition.io.*;
import org.microemu.microedition.io.ConnectorDelegate;
import nso.poc.worker.NetAudit;

/** Exact game URI -> protected UDS relay. The worker never owns an Internet socket or does DNS. */
public final class DirectGameConnector implements ConnectorDelegate,AutoCloseable {
    private final P5Policy policy;private final Path relay;
    private final Set<SocketChannel> channels=ConcurrentHashMap.newKeySet();
    private final ScheduledExecutorService timer=Executors.newSingleThreadScheduledExecutor(r->{Thread t=new Thread(r,"p5-socket-deadline");t.setDaemon(true);return t;});
    private volatile boolean closed;
    public DirectGameConnector(P5Policy policy,Path relaySocket) {
        policy.requireApproved();
        String expectedSha=System.getProperty("nso.farm.gameSha256",nso.poc.launcher.NsoPoc.PINNED.get("game.jar"));
        if(!expectedSha.equals(policy.data().get("gameSha256")))throw new IllegalStateException("ARTIFACT_PIN_MISMATCH");
        this.policy=policy;relay=relaySocket.toAbsolutePath();
        if(!nso.poc.common.Platform.underRuntimeRoot(relay))throw new IllegalArgumentException("INVALID_RELAY_SOCKET");
        timer.schedule(this::close,Math.max(1,Duration.between(Instant.now(),policy.deadline()).toMillis()),TimeUnit.MILLISECONDS);
    }
    private void guard()throws IOException {if(closed||!Instant.now().isBefore(policy.deadline()))throw new IOException("P5_WINDOW_EXPIRED");}
    private Connection connect(String name) {
        SocketChannel channel=null;
        try {
            guard();URI uri=URI.create(name);
            if(!"socket".equals(uri.getScheme())||!Objects.equals(uri.getRawAuthority(),policy.host()+":"+policy.port())
                ||(uri.getRawPath()!=null&&!uri.getRawPath().isEmpty())||uri.getRawQuery()!=null||uri.getRawFragment()!=null)
                throw new IOException("ENDPOINT_NOT_ALLOWED");
            NetAudit.recordPolicy("gcf","socket",name,"allowed");
            channel=SocketChannel.open(StandardProtocolFamily.UNIX);channels.add(channel);channel.connect(UnixDomainSocketAddress.of(relay));guard();return new GameSocket(channel);
        }catch(Exception denied){
            if(channel!=null){channels.remove(channel);try{channel.close();}catch(IOException ignored){}}
            NetAudit.recordPolicy("gcf","socket",name,"denied-or-failed");
            throw DirectGameConnector.<RuntimeException>unchecked(new ConnectionNotFoundException("GAME_CONNECTION_DENIED_OR_FAILED"));
        }
    }
    public Connection open(String name){return connect(name);}public Connection open(String name,int mode){return connect(name);}public Connection open(String name,int mode,boolean timeouts){return connect(name);}
    public InputStream openInputStream(String name){return ((SocketConnection)connect(name)).openInputStream();}public OutputStream openOutputStream(String name){return ((SocketConnection)connect(name)).openOutputStream();}
    public DataInputStream openDataInputStream(String name){return new DataInputStream(openInputStream(name));}public DataOutputStream openDataOutputStream(String name){return new DataOutputStream(openOutputStream(name));}
    @SuppressWarnings("unchecked")private static <T extends Throwable>T unchecked(Throwable error)throws T{throw (T)error;}
    public void close(){closed=true;for(SocketChannel channel:channels)try{channel.close();}catch(IOException ignored){}channels.clear();timer.shutdownNow();}
    private final class GameSocket implements SocketConnection {
        private final SocketChannel channel;GameSocket(SocketChannel channel){this.channel=channel;}
        public void setSocketOption(byte key,int value){
            if(key==RCVBUF||key==SNDBUF) {
                try{channel.setOption(key==RCVBUF?java.net.StandardSocketOptions.SO_RCVBUF:java.net.StandardSocketOptions.SO_SNDBUF,value);return;}
                catch(IOException e){throw DirectGameConnector.<RuntimeException>unchecked(e);}
            }
            int fixed=getSocketOption(key);if(fixed!=value)throw new IllegalArgumentException("OPTION_FIXED_BY_EGRESS_RELAY");
        }
        public int getSocketOption(byte key){try{return switch(key){case DELAY,LINGER->0;case KEEPALIVE->1;
            case RCVBUF->channel.getOption(java.net.StandardSocketOptions.SO_RCVBUF);case SNDBUF->channel.getOption(java.net.StandardSocketOptions.SO_SNDBUF);
            default->throw new IllegalArgumentException("INVALID_SOCKET_OPTION");};}catch(IOException e){throw DirectGameConnector.<RuntimeException>unchecked(e);}}
        public InputStream openInputStream(){try{guard();return new FilterInputStream(ChannelStreams.input(channel)){
            public int read()throws IOException{guard();return in.read();}public int read(byte[] b,int off,int len)throws IOException{guard();return in.read(b,off,len);}
        };}catch(IOException e){throw DirectGameConnector.<RuntimeException>unchecked(e);}}
        public OutputStream openOutputStream(){try{guard();return new FilterOutputStream(ChannelStreams.output(channel)){
            public void write(int b)throws IOException{guard();out.write(b);}public void write(byte[] b,int off,int len)throws IOException{guard();out.write(b,off,len);}
            public void flush()throws IOException{guard();out.flush();}
        };}catch(IOException e){throw DirectGameConnector.<RuntimeException>unchecked(e);}}
        public DataInputStream openDataInputStream(){return new DataInputStream(openInputStream());}public DataOutputStream openDataOutputStream(){return new DataOutputStream(openOutputStream());}
        public String getLocalAddress(){return "127.0.0.1";}public int getLocalPort(){return 0;}public String getAddress(){return policy.address();}public int getPort(){return policy.port();}
        public void close(){channels.remove(channel);try{channel.close();}catch(IOException ignored){}}
    }
}
