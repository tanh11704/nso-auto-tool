package nso.farm;

import java.io.*;
import java.net.*;
import java.nio.channels.*;
import java.nio.file.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import nso.poc.worker.NetAudit;

/**
 * Outside the game sandbox. Raw UDS bytes go to one immutable upstream; there is no CONNECT target parser on the UDS side.
 * DIRECT: the pinned IP:port. SOCKS5: the pinned proxy IP:port, asked to CONNECT to the catalog host name (resolved by the
 * proxy). A SOCKS5 policy carries no game IP, so there is no direct route to fall back to; the first proxy failure is
 * latched in {@link #failure()} and closes the relay for good, so the slot stops instead of reconnecting another way.
 */
public final class GameEgressRelay implements AutoCloseable {
    /** Opens one upstream socket for one game connection. */
    interface Upstream { Socket open(int timeoutMs)throws IOException; }
    private final P5Policy policy;private final Path path;private final Upstream upstream;private final String target;
    private final Set<Closeable> open=ConcurrentHashMap.newKeySet();
    private final ExecutorService pumps=Executors.newFixedThreadPool(4,r->{Thread t=new Thread(r,"p5-relay-pump");t.setDaemon(true);return t;});
    private final ScheduledExecutorService timer=Executors.newSingleThreadScheduledExecutor(r->{Thread t=new Thread(r,"p5-relay-expiry");t.setDaemon(true);return t;});
    private final Semaphore capacity=new Semaphore(2);
    private ServerSocketChannel server;private volatile boolean closed;private volatile String failure;
    public GameEgressRelay(P5Policy policy,Path socket){this(policy,socket,null);}
    /** secrets is only read for a SOCKS5 policy whose proxy has a username, and only when a connection is opened. */
    public GameEgressRelay(P5Policy policy,Path socket,Secrets secrets){
        policy.requireApproved();this.policy=policy;path=socket;
        if(policy.socks5()) {
            Map<String,Object> proxy=policy.proxy();
            InetSocketAddress address;
            try{address=new InetSocketAddress(InetAddress.getByAddress(P5Policy.ipv4(Data.str(proxy,"ip"))),Data.integer(proxy,"port",1,65535));}
            catch(UnknownHostException impossible){throw new IllegalStateException("INVALID_PROXY_ADDRESS");}
            String user=Data.str(proxy,"username"),ref=Data.str(proxy,"id");
            if(!user.isEmpty()&&secrets==null)throw new IllegalStateException("PROXY_CREDENTIALS_REQUIRED");
            target="socks5:"+Data.str(proxy,"ip")+":"+proxy.get("port");
            upstream=timeout->{
                char[] password;
                try{password=user.isEmpty()?new char[0]:secrets.read(ref);}catch(Exception missing){throw new IOException("PROXY_CREDENTIALS_REQUIRED");}
                return Socks5.connect(address,user,password,policy.host(),policy.port(),timeout);
            };
        }else {
            target=policy.ip()+":"+policy.port();
            upstream=timeout->{
                Socket direct=new Socket(Proxy.NO_PROXY);
                try{direct.connect(new InetSocketAddress(InetAddress.getByAddress(P5Policy.ipv4(policy.ip())),policy.port()),timeout);return direct;}
                catch(IOException failed){direct.close();throw failed;}
            };
        }
    }
    public void start()throws Exception {
        try {
        Data.privateDir(path.getParent());Files.deleteIfExists(path);server=ServerSocketChannel.open(StandardProtocolFamily.UNIX);server.bind(UnixDomainSocketAddress.of(path));
        Files.setPosixFilePermissions(path,java.nio.file.attribute.PosixFilePermissions.fromString("rw-------"));
        Thread accept=new Thread(this::accept,"p5-relay-accept");accept.setDaemon(true);accept.start();
        timer.schedule(this::close,Math.max(1,Duration.between(Instant.now(),policy.deadline()).toMillis()),TimeUnit.MILLISECONDS);
        }catch(Exception failed){close();throw failed;}
    }
    private void accept() {
        while(!closed)try {
            SocketChannel client=server.accept();
            if(closed||!Instant.now().isBefore(policy.deadline())||!capacity.tryAcquire()){client.close();continue;}
            open.add(client);pumps.execute(()->serve(client));
        }catch(IOException|RejectedExecutionException stopped){if(!closed)close();return;}
    }
    private void serve(SocketChannel client) {
        Socket remote=null;
        try {
            if(closed||!Instant.now().isBefore(policy.deadline()))return;
            NetAudit.recordPolicy("relay","tcp",target,"allowed");
            try {
                remote=upstream.open((int)Math.min(5000,Math.max(1,Duration.between(Instant.now(),policy.deadline()).toMillis())));
            }catch(IOException failed) {
                if(policy.socks5()) {
                    String code=Objects.toString(failed.getMessage(),"");
                    latch(code.equals(Socks5.AUTH)||code.equals("PROXY_CREDENTIALS_REQUIRED")?code:Socks5.DOWN);
                }
                throw failed;
            }
            Socket upstreamSocket=remote;open.add(upstreamSocket);
            if(closed){closeConnection(upstreamSocket);return;}
            upstreamSocket.setTcpNoDelay(true);upstreamSocket.setKeepAlive(true);
            pumps.execute(()->{try{upstreamSocket.getInputStream().transferTo(ChannelStreams.output(client));}catch(IOException ignored){}
                finally{closeConnection(client);closeConnection(upstreamSocket);}});
            ChannelStreams.input(client).transferTo(upstreamSocket.getOutputStream());
        }catch(IOException|RejectedExecutionException|IllegalArgumentException failed){NetAudit.recordPolicy("relay","tcp",target,"closed-or-failed");}
        finally{open.remove(client);closeConnection(client);if(remote!=null){open.remove(remote);closeConnection(remote);}capacity.release();}
    }
    /** First failure wins; the relay never accepts again, so the game cannot retry through any other route. */
    private void latch(String code){if(failure==null)failure=code;NetAudit.recordPolicy("relay","proxy",target,"latched-"+failure.toLowerCase(Locale.ROOT));close();}
    /** null while healthy; PROXY_DOWN, PROXY_AUTH_FAILED or PROXY_CREDENTIALS_REQUIRED once a proxy connection failed. */
    public String failure(){return failure;}
    private static void closeConnection(Closeable connection){try{connection.close();}catch(IOException ignored){}}
    public Path socket(){return path;}
    public void close() {
        closed=true;if(server!=null)try{server.close();}catch(IOException ignored){}
        try{Files.deleteIfExists(path);}catch(IOException ignored){}
        for(Closeable connection:open)try{connection.close();}catch(IOException ignored){}open.clear();
        pumps.shutdownNow();timer.shutdownNow();
    }
}
