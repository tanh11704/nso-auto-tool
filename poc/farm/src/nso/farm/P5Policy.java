package nso.farm;

import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.*;
import java.util.*;
import nso.poc.common.Json;
import nso.poc.launcher.NsoPoc;

/** One reviewed direct endpoint, explicit slot scope and a bounded P5 window. Preparing never approves it. */
public final class P5Policy {
    private final Map<String,Object> data;
    private P5Policy(Map<String,Object> data) { this.data=Data.copy(data); validate(); }
    public static String hash(Map<String,Object> profile)throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Json.write(profile).getBytes(StandardCharsets.UTF_8)));
    }
    public static P5Policy read(Path file)throws Exception { return new P5Policy(Data.object(Files.readString(file))); }
    public static P5Policy prepare(String slot,Map<String,Object> profile,Map<String,Object> server)throws Exception {
        Profiles.id(slot);
        if(!"shared".equals(Data.section(profile,"network").get("group")))throw new IllegalArgumentException("P5_DIRECT_ONLY");
        String host=Data.str(server,"host");ipv4(host); // first P5 supports a verified literal IP, with no DNS
        Map<String,Object> p=new LinkedHashMap<>();p.put("schemaVersion",1);p.put("slot",slot);p.put("server",server.get("name"));
        p.put("host",host);p.put("ip",host);p.put("port",server.get("port"));p.put("serverIndex",server.get("index"));
        p.put("profileSha256",hash(profile));p.put("gameSha256",NsoPoc.PINNED.get("game.jar"));
        p.put("profileApprovalRequired",false); // profile hash remains audit evidence, not a repeated approval gate
        p.put("transport","DIRECT");p.put("approved",false);p.put("maxSeconds",3600);p.put("expiresAt","");
        return new P5Policy(p);
    }
    /**
     * Live mode: no approval file, window or slot scope. The endpoint is still pinned: a catalog server, resolved by the
     * daemon to one literal IPv4 that the relay alone may reach; the worker keeps its OS INET deny and never does DNS.
     */
    public static P5Policy live(String slot,Map<String,Object> profile,Map<String,Object> server,String ip)throws Exception {
        return live(slot,profile,server,ip,NsoPoc.PINNED.get("game.jar"));
    }
    public static P5Policy live(String slot,Map<String,Object> profile,Map<String,Object> server,String ip,String gameSha256)throws Exception {
        Profiles.id(slot);
        if(!"shared".equals(Data.section(profile,"network").get("group")))throw new IllegalStateException("LIVE_DIRECT_REQUIRES_SHARED_NETWORK");
        Map<String,Object> p=new LinkedHashMap<>();p.put("schemaVersion",1);p.put("kind","live");p.put("slot",slot);p.put("server",server.get("name"));
        p.put("host",server.get("host"));p.put("ip",ip);p.put("port",server.get("port"));p.put("serverIndex",server.get("index"));
        p.put("profileSha256",hash(profile));p.put("gameSha256",gameSha256==null?NsoPoc.PINNED.get("game.jar"):gameSha256);p.put("profileApprovalRequired",false);
        p.put("transport","DIRECT");p.put("approved",true);p.put("approvedAt",Instant.now().toString());
        return new P5Policy(p);
    }
    /**
     * Live mode through a slot's dedicated SOCKS5 proxy. The daemon resolves only the proxy host; the game host stays a
     * name that the proxy resolves (ATYP DOMAIN). The policy holds no game IP, so the relay has no direct route to fall
     * back to, and no password: the relay reads it from Keychain when it connects.
     */
    public static P5Policy liveProxy(String slot,Map<String,Object> profile,Map<String,Object> server,String proxyId,Map<String,Object> proxy,String proxyIp)throws Exception {
        return liveProxy(slot,profile,server,proxyId,proxy,proxyIp,NsoPoc.PINNED.get("game.jar"));
    }
    public static P5Policy liveProxy(String slot,Map<String,Object> profile,Map<String,Object> server,String proxyId,Map<String,Object> proxy,String proxyIp,String gameSha256)throws Exception {
        Profiles.id(slot);
        if(!proxyId.equals(Data.section(profile,"network").get("group")))throw new IllegalStateException("PROXY_NOT_ASSIGNED");
        Map<String,Object> p=new LinkedHashMap<>();p.put("schemaVersion",1);p.put("kind","live");p.put("slot",slot);p.put("server",server.get("name"));
        p.put("host",server.get("host"));p.put("port",server.get("port"));p.put("serverIndex",server.get("index"));
        p.put("profileSha256",hash(profile));p.put("gameSha256",gameSha256==null?NsoPoc.PINNED.get("game.jar"):gameSha256);p.put("profileApprovalRequired",false);
        p.put("transport","SOCKS5");
        p.put("proxy",new LinkedHashMap<>(Map.of("id",proxyId,"ip",proxyIp,"port",proxy.get("port"),"username",proxy.get("username"))));
        p.put("approved",true);p.put("approvedAt",Instant.now().toString());
        return new P5Policy(p);
    }
    public boolean live(){return "live".equals(data.get("kind"));}
    public boolean socks5(){return "SOCKS5".equals(data.get("transport"));}
    public String transport(){return Data.str(data,"transport");}
    public Map<String,Object> proxy(){if(!socks5())throw new IllegalStateException("NOT_A_PROXY_POLICY");return Data.copy(Data.map(data.get("proxy")));}
    /** What the game sees as the remote address: the pinned IP for direct, the catalog host name through a proxy. */
    public String address(){return socks5()?host():ip();}
    /** The bundled, pinned server catalog entry for a profile's server name, or SERVER_NOT_IN_CATALOG. */
    public static Map<String,Object> catalogServer(String name)throws Exception {
        List<?> catalog=(List<?>)Data.parse(new String(P5Policy.class.getResourceAsStream("/farm/servers.json").readAllBytes(),StandardCharsets.UTF_8));
        for(Object item:catalog){var server=Data.map(item);if(Objects.equals(name,server.get("name")))return server;}
        throw new IllegalStateException("SERVER_NOT_IN_CATALOG");
    }
    private void validate() {
        Data.integer(data,"schemaVersion",1,1);Profiles.id(Data.str(data,"slot"));
        String transport=Data.str(data,"transport");
        if(!transport.equals("DIRECT")&&!(transport.equals("SOCKS5")&&live()))throw new IllegalArgumentException("P5_DIRECT_ONLY");
        if(!Data.str(data,"host").matches("[a-zA-Z0-9.-]{1,253}"))throw new IllegalArgumentException("INVALID_HOST");
        if(transport.equals("SOCKS5")) {
            if(data.containsKey("ip"))throw new IllegalArgumentException("PROXY_POLICY_HAS_DIRECT_IP");
            Map<String,Object> proxy=Data.map(data.get("proxy"));
            if(!Set.of("id","ip","port","username").equals(proxy.keySet()))throw new IllegalArgumentException("INVALID_PROXY_FIELDS");
            if(!Data.str(proxy,"id").matches("proxy-[a-zA-Z0-9_-]{1,40}"))throw new IllegalArgumentException("INVALID_PROXY_ID");
            ipv4(Data.str(proxy,"ip"));Data.integer(proxy,"port",1,65535);
            if(Data.str(proxy,"username").getBytes(StandardCharsets.UTF_8).length>255)throw new IllegalArgumentException("INVALID_PROXY_USERNAME");
        }else {
            if(data.containsKey("proxy"))throw new IllegalArgumentException("INVALID_POLICY_FIELDS");
            ipv4(Data.str(data,"ip"));
        }
        Data.integer(data,"port",1,65535);Data.integer(data,"serverIndex",0,127);
        if(data.containsKey("kind")&&!live())throw new IllegalArgumentException("INVALID_POLICY_KIND");
        if(live()) {
            for(String key:List.of("profileSha256","gameSha256"))if(!Data.str(data,key).matches("[a-f0-9]{64}"))throw new IllegalArgumentException("INVALID_HASH");
            if(!Data.bool(data,"approved"))throw new IllegalArgumentException("INVALID_LIVE_POLICY");
            return;
        }
        int maxSeconds=Data.integer(data,"maxSeconds",1,3900);Data.bool(data,"approved");Data.str(data,"expiresAt");
        if(maxSeconds>3600) {
            int run=Data.integer(data,"testDurationSeconds",1,3600),setup=Data.integer(data,"setupGraceSeconds",0,300);
            if(maxSeconds!=run+setup)throw new IllegalArgumentException("INVALID_P5_WINDOW");
        }
        if(data.containsKey("allowedSlots")) {
            List<?> allowed=(List<?>)data.get("allowedSlots");
            if(allowed.isEmpty()||allowed.size()>2||new HashSet<>(allowed).size()!=allowed.size()||!allowed.contains(slot()))throw new IllegalArgumentException("INVALID_P5_SLOTS");
            for(Object id:allowed)Profiles.id((String)id);
        }
        if(data.containsKey("targetMap"))Data.integer(data,"targetMap",0,255);
        if(data.containsKey("profileApprovalRequired"))Data.bool(data,"profileApprovalRequired");
        for(String key:List.of("profileSha256","gameSha256"))if(!Data.str(data,key).matches("[a-f0-9]{64}"))throw new IllegalArgumentException("INVALID_HASH");
        if(Data.bool(data,"approved")) {
            Instant expiry=Instant.parse(Data.str(data,"expiresAt")),approved=Instant.parse(Data.str(data,"approvedAt"));
            if(expiry.isAfter(approved.plusSeconds(maxSeconds))||!expiry.isAfter(approved))throw new IllegalArgumentException("INVALID_P5_WINDOW");
        }
    }
    public void requireApproved() {
        if(!live()&&!NsoPoc.PINNED.get("game.jar").equals(Data.str(data,"gameSha256")))throw new IllegalStateException("ARTIFACT_PIN_MISMATCH");
        if(live())return;
        if(!host().equals(ip()))throw new IllegalStateException("P5_LITERAL_ENDPOINT_REQUIRED");
        if(!Data.bool(data,"approved"))throw new IllegalStateException("P5_NETWORK_APPROVAL_REQUIRED");
        if(!Instant.now().isBefore(deadline()))throw new IllegalStateException("P5_WINDOW_EXPIRED");
        if(Instant.now().isBefore(Instant.parse(Data.str(data,"approvedAt")).minusSeconds(5)))throw new IllegalStateException("INVALID_P5_WINDOW");
    }
    public void checkProfile(Map<String,Object> profile)throws Exception {
        requireApproved();
        if(live()) {
            if(!slot().equals(profile.get("slot")))throw new IllegalStateException("LIVE_POLICY_SLOT_MISMATCH");
            String group=Objects.toString(Data.section(profile,"network").get("group"),"");
            if(socks5()?!group.equals(proxy().get("id")):!group.equals("shared"))throw new IllegalStateException("LIVE_POLICY_NETWORK_MISMATCH");
        } else {
            if(!allowedSlots().contains(profile.get("slot")))throw new IllegalStateException("P5_SINGLE_SLOT_ONLY");
            if(profileApprovalRequired()&&!Data.str(data,"profileSha256").equals(hash(profile)))throw new IllegalStateException("P5_PROFILE_CHANGED");
            if(!"shared".equals(Data.section(profile,"network").get("group")))throw new IllegalStateException("P5_DIRECT_ONLY");
            var linkedSlots=new ArrayList<>(Profiles.targetSlots(profile));linkedSlots.add(Objects.toString(Data.section(profile,"party").get("leaderSlot"),""));
            for(String linked:linkedSlots)
                if(!linked.isEmpty()&&!allowedSlots().contains(linked))throw new IllegalStateException("P5_SINGLE_SLOT_ONLY");
        }
        List<?> catalog=(List<?>)Data.parse(new String(P5Policy.class.getResourceAsStream("/farm/servers.json").readAllBytes(),StandardCharsets.UTF_8));
        boolean matches=false;
        for(Object item:catalog) {
            var server=Data.map(item);
            if(Data.section(profile,"account").get("server").equals(server.get("name"))&&data.get("server").equals(server.get("name"))
                &&host().equals(server.get("host"))&&port()==Data.integer(server,"port",1,65535)
                &&Data.integer(data,"serverIndex",0,127)==Data.integer(server,"index",0,127))matches=true;
        }
        if(!matches)throw new IllegalStateException("PINNED_SERVER_CHANGED");
        LegacyBridge.validateActivation(profile);
    }
    /** Select peers before approval; this never broadens an active or expired approved window. */
    public P5Policy withSlots(List<String> slots) {
        if(Data.bool(data,"approved"))throw new IllegalStateException("P5_SCOPE_ALREADY_APPROVED");
        var copy=Data.copy(data);copy.put("allowedSlots",List.copyOf(slots));return new P5Policy(copy);
    }
    public List<String> allowedSlots(){return data.containsKey("allowedSlots")?((List<?>)data.get("allowedSlots")).stream().map(String.class::cast).toList():List.of(slot());}
    public P5Policy approveNow() {
        var approved=Data.copy(data);Instant now=Instant.now();approved.put("approved",true);approved.put("approvedAt",now.toString());
        approved.put("expiresAt",now.plusSeconds(Data.integer(data,"maxSeconds",1,3900)).toString());return new P5Policy(approved);
    }
    public void save(Path file)throws Exception { Data.save(file,Json.write(data)); }
    public Map<String,Object> data(){return Data.copy(data);}
    public String slot(){return Data.str(data,"slot");}public String host(){return Data.str(data,"host");}public String ip(){return Data.str(data,"ip");}
    public int port(){return Data.integer(data,"port",1,65535);}public Instant deadline(){return live()?NO_DEADLINE:Instant.parse(Data.str(data,"expiresAt"));}
    /** Far enough to never fire, small enough that Duration.toMillis() and scheduler arithmetic cannot overflow. */
    private static final Instant NO_DEADLINE=Instant.parse("9999-12-31T00:00:00Z");
    public int targetMap(){return data.containsKey("targetMap")?Data.integer(data,"targetMap",0,255):-1;}
    public boolean profileApprovalRequired(){return !data.containsKey("profileApprovalRequired")||Data.bool(data,"profileApprovalRequired");}
    public String osSandbox() {
        return """
            (version 1)
            (allow default)
            (deny network-outbound)
            (deny network-inbound)
            (deny network-bind)
            (allow network-outbound (regex #"^/private/tmp/nso-poc/") (regex #"^/tmp/nso-poc/"))
            (allow network-bind (regex #"^/private/tmp/nso-poc/") (regex #"^/tmp/nso-poc/"))
            (allow network-inbound (regex #"^/private/tmp/nso-poc/") (regex #"^/tmp/nso-poc/"))
            """;
    }
    public static byte[] ipv4(String ip) {
        String[] parts=ip.split("\\.",-1);if(parts.length!=4)throw new IllegalArgumentException("LITERAL_IPV4_REQUIRED");
        byte[] result=new byte[4];for(int n=0;n<4;n++) {
            if(!parts[n].matches("0|[1-9][0-9]{0,2}"))throw new IllegalArgumentException("LITERAL_IPV4_REQUIRED");
            int value=Integer.parseInt(parts[n]);if(value>255)throw new IllegalArgumentException("LITERAL_IPV4_REQUIRED");result[n]=(byte)value;
        }
        return result;
    }
}
