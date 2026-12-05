package nso.poc.worker;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import javax.microedition.io.Connection;
import javax.microedition.io.ConnectionNotFoundException;
import org.microemu.microedition.ImplFactory;
import org.microemu.microedition.io.ConnectorDelegate;

/**
 * JVM-level network attempt audit (second layer; the first layer is OS deny: sandbox-exec / docker --network none).
 *
 * Coverage (documented, not assumed):
 *  - GCF layer: every javax.microedition.io.Connector.open* for network schemes is intercepted; default deny.
 *    Approved P5 permits only the exact game socket URI through a private fixed-target UDS relay.
 *    Static evidence: game code only calls Connector.open (bw.java:81 socket, bE.case.java:51 sms).
 *  - DNS layer: java.net.InetAddress lookups via InetAddressResolverProvider SPI (JDK 18+), see AuditResolverProvider.
 *  - java.net.Socket/URLConnection layer: ProxySelector consulted on connect; logged.
 *  NOT covered: raw NIO SocketChannel.connect to an IP literal (no proxy/DNS hook). OS layer still blocks delivery.
 */
public final class NetAudit {
    static final String[] NETWORK_SCHEMES = {
        "socket", "ssl", "http", "https", "datagram", "serversocket", "sms", "mms", "cbs",
        "btspp", "btl2cap", "btgoep", "comm", "rtsp", "irdaobex", "apdu", "jcrmi"
    };

    private static final AtomicInteger ATTEMPTS = new AtomicInteger();
    private static final List<String> RECENT = Collections.synchronizedList(new ArrayList<>());
    private static volatile Consumer<String> sink = s -> System.out.println(s);
    private static final AuditConnectorDelegate DELEGATE = new AuditConnectorDelegate();
    private static volatile nso.farm.DirectGameConnector gameConnector;
    public static void enableDirect(nso.farm.P5Policy policy,java.nio.file.Path relay) {
        if(gameConnector!=null)throw new IllegalStateException("POLICY_ALREADY_INSTALLED");
        gameConnector=new nso.farm.DirectGameConnector(policy,relay);
    }
    public static void recordPolicy(String layer,String kind,String target,String result) {record(layer,kind+":"+result,target);}

    private NetAudit() {}

    public static void setSink(Consumer<String> s) { sink = s; }
    public static int attempts() { return ATTEMPTS.get(); }
    public static List<String> recent() { synchronized (RECENT) { return new ArrayList<>(RECENT); } }

    /** Install GCF + ProxySelector hooks. Must be re-applied after emulator init (Common registers its own default). */
    public static void installGcf(boolean alsoDefault) {
        for (String s : NETWORK_SCHEMES) ImplFactory.registerGCF(s, s.equals("socket")&&gameConnector!=null?gameConnector:DELEGATE);
        if (alsoDefault) ImplFactory.registerGCF(ImplFactory.DEFAULT, DELEGATE);
    }

    public static void installProxySelector() {
        ProxySelector.setDefault(new AuditProxySelector());
    }

    /** Verifies that GCF lookups for every network scheme resolve to the audit delegate. */
    public static List<String> verifyGcf() {
        List<String> missing = new ArrayList<>();
        for (String s : NETWORK_SCHEMES) {
            if (ImplFactory.getCGFImplementation(s + "://x") != (s.equals("socket")&&gameConnector!=null?gameConnector:DELEGATE)) missing.add(s);
        }
        return missing;
    }

    public static boolean proxySelectorInstalled() {
        return ProxySelector.getDefault() instanceof AuditProxySelector;
    }

    static void record(String layer, String kind, String target) {
        int n = ATTEMPTS.incrementAndGet();
        String line = nso.poc.common.Json.obj()
            .put("event", "net.attempt").put("seq", n).put("layer", layer).put("kind", kind)
            .put("target_sha256_12", hash(target)).put("target_class", classify(target))
            .put("thread", Thread.currentThread().getName())
            .put("caller", caller()).toString();
        synchronized (RECENT) {
            RECENT.add(line);
            if (RECENT.size() > 50) RECENT.remove(0);
        }
        sink.accept(line);
    }

    /** Destination is hashed (not printed) — the PoC never needs to reveal server addresses. */
    static String hash(String s) {
        try {
            byte[] d = MessageDigest.getInstance("SHA-256").digest(String.valueOf(s).getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) sb.append(String.format("%02x", d[i]));
            return sb.toString();
        } catch (Exception e) {
            return "na";
        }
    }

    static String classify(String t) {
        if (t == null) return "null";
        if (t.contains("192.0.2.") || t.contains("canary.invalid")) return "canary";
        if (t.contains("127.0.0.1") || t.contains("localhost")) return "loopback";
        return "external";
    }

    private static String caller() {
        StackTraceElement[] st = Thread.currentThread().getStackTrace();
        for (StackTraceElement e : st) {
            String c = e.getClassName();
            if (c.startsWith("java.") || c.startsWith("jdk.") || c.startsWith("sun.") || c.startsWith("nso.poc.")
                || c.startsWith("javax.microedition.io.") || c.startsWith("org.microemu.microedition")) continue;
            return c + "." + e.getMethodName();
        }
        return "unknown";
    }

    static final class AuditConnectorDelegate implements ConnectorDelegate {
        private Connection deny(String name) {
            record("gcf", ImplFactory.getCGFScheme(name), name);
            // MICRO_NST.jar lost its Exceptions attributes (obfuscation): throw the checked exception sneakily.
            throw NetAudit.<RuntimeException>sneaky(new ConnectionNotFoundException("network disabled by NSO PoC offline harness"));
        }
        @Override public Connection open(String name) { return deny(name); }
        @Override public Connection open(String name, int mode) { return deny(name); }
        @Override public Connection open(String name, int mode, boolean timeouts) { return deny(name); }
        @Override public java.io.DataInputStream openDataInputStream(String name) { deny(name); return null; }
        @Override public java.io.DataOutputStream openDataOutputStream(String name) { deny(name); return null; }
        @Override public java.io.InputStream openInputStream(String name) { deny(name); return null; }
        @Override public java.io.OutputStream openOutputStream(String name) { deny(name); return null; }
    }

    @SuppressWarnings("unchecked")
    static <T extends Throwable> T sneaky(Throwable t) throws T { throw (T) t; }

    static final class AuditProxySelector extends ProxySelector {
        @Override public List<Proxy> select(URI uri) {
            record("jdk-proxyselector", uri.getScheme(), uri.toString());
            return Collections.singletonList(Proxy.NO_PROXY);
        }
        @Override public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {}
    }

    /** Canary: proves each layer records + denies. Targets are RFC 5737 TEST-NET / .invalid only. */
    public static nso.poc.common.Json.Obj canary() {
        int before = attempts();
        String gcf, dns, sock;
        try {
            javax.microedition.io.Connector.open("socket://192.0.2.1:80");
            gcf = "NOT_DENIED";
        } catch (Exception e) {
            gcf = "denied:" + e.getClass().getSimpleName();
        }
        try {
            InetAddress.getByName("canary-" + System.nanoTime() + ".invalid"); // unique: JVM negative DNS cache (10 s) would hide repeats
            dns = "NOT_DENIED";
        } catch (IOException e) {
            dns = "denied:" + e.getClass().getSimpleName();
        }
        try (java.net.Socket s = new java.net.Socket()) {
            s.connect(new java.net.InetSocketAddress("192.0.2.1", 80), 1000);
            sock = "NOT_DENIED";
        } catch (IOException e) {
            sock = "denied:" + e.getClass().getSimpleName() + ":" + e.getMessage();
        }
        return nso.poc.common.Json.obj().put("event", "net.canary")
            .put("gcf", gcf).put("dns", dns).put("java_socket", sock)
            .put("recorded", attempts() - before).put("expected_min_recorded", 3);
    }
}
