package nso.farm;

import java.io.*;
import java.net.*;
import java.nio.channels.*;
import java.nio.file.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import nso.poc.worker.NetAudit;

/** Outside the game sandbox. Raw UDS bytes go to one immutable IP:port; there is no CONNECT target parser. */
public final class GameEgressRelay implements AutoCloseable {
    private final P5Policy policy;private final Path path;
    private final Set<Closeable> open=ConcurrentHashMap.newKeySet();
    private final ExecutorService pumps=Executors.newFixedThreadPool(4,r->{Thread t=new Thread(r,"p5-relay-pump");t.setDaemon(true);return t;});
    private final ScheduledExecutorService timer=Executors.newSingleThreadScheduledExecutor(r->{Thread t=new Thread(r,"p5-relay-expiry");t.setDaemon(true);return t;});
    private final Semaphore capacity=new Semaphore(2);
    private ServerSocketChannel server;private volatile boolean closed;
    public GameEgressRelay(P5Policy policy,Path socket){policy.requireApproved();this.policy=policy;path=socket;}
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
            if(!Instant.now().isBefore(policy.deadline())||!capacity.tryAcquire()){client.close();continue;}
            open.add(client);pumps.execute(()->serve(client));
        }catch(IOException|RejectedExecutionException stopped){if(!closed)close();return;}
    }
    private void serve(SocketChannel client) {
        Socket upstream=new Socket(Proxy.NO_PROXY);open.add(upstream);
        try {
            if(closed||!Instant.now().isBefore(policy.deadline()))return;
            NetAudit.recordPolicy("relay","tcp",policy.ip()+":"+policy.port(),"allowed");
            upstream.connect(new InetSocketAddress(InetAddress.getByAddress(P5Policy.ipv4(policy.ip())),policy.port()),
                (int)Math.min(5000,Math.max(1,Duration.between(Instant.now(),policy.deadline()).toMillis())));
            upstream.setTcpNoDelay(true);upstream.setKeepAlive(true);
            pumps.execute(()->{try{upstream.getInputStream().transferTo(ChannelStreams.output(client));}catch(IOException ignored){}
                finally{closeConnection(client);closeConnection(upstream);}});
            ChannelStreams.input(client).transferTo(upstream.getOutputStream());
        }catch(IOException|RejectedExecutionException failed){NetAudit.recordPolicy("relay","tcp",policy.ip()+":"+policy.port(),"closed-or-failed");}
        finally{open.remove(client);open.remove(upstream);closeConnection(client);closeConnection(upstream);capacity.release();}
    }
    private static void closeConnection(Closeable connection){try{connection.close();}catch(IOException ignored){}}
    public Path socket(){return path;}
    public void close() {
        closed=true;if(server!=null)try{server.close();}catch(IOException ignored){}
        try{Files.deleteIfExists(path);}catch(IOException ignored){}
        for(Closeable connection:open)try{connection.close();}catch(IOException ignored){}open.clear();
        pumps.shutdownNow();timer.shutdownNow();
    }
}
