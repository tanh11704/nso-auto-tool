package nso.farm;
import java.io.IOException;
import java.net.URI;
import java.nio.file.*;
import java.nio.file.attribute.PosixFilePermission;
import java.security.SecureRandom;
import java.util.*;
/**
 * Remote dashboard access (P2). The daemon still binds loopback only; a TLS reverse proxy (Caddy), Tailscale Serve or an
 * SSH tunnel brings browsers to it. Each such entry point is declared as a public origin, which adds exactly its Host
 * and Origin to the allowlists (DNS-rebinding and CSRF checks stay on). Tokens can persist across restarts, and an
 * optional second token is read-only (status, game view, progress) for people who should watch but not control.
 */
record RemoteAccess(List<String> publicOrigins,boolean keepToken,boolean viewer) {
    static final RemoteAccess LOCAL=new RemoteAccess(List.of(),false,false);
    static final int MAX_ORIGINS=4;
    private static final String LABEL="[a-z0-9]([a-z0-9-]{0,61}[a-z0-9])?";
    RemoteAccess {
        if(publicOrigins.size()>MAX_ORIGINS)throw new IllegalArgumentException("TOO_MANY_PUBLIC_ORIGINS");
        LinkedHashSet<String> unique=new LinkedHashSet<>();
        for(String o:publicOrigins)unique.add(origin(o));
        publicOrigins=List.copyOf(unique);
    }
    /**
     * Normalized {@code scheme://host[:port]}. https only, except plain http to the loopback names (an SSH tunnel on
     * another local port). No user info, path, query, fragment or IPv6 literal; default ports are dropped, as browsers
     * drop them from Host and Origin.
     */
    static String origin(String raw){
        URI u;
        try{u=new URI(raw==null?"":raw.trim());}catch(Exception e){throw new IllegalArgumentException("INVALID_PUBLIC_ORIGIN");}
        String scheme=u.getScheme()==null?"":u.getScheme().toLowerCase(Locale.ROOT);
        String host=u.getHost()==null?"":u.getHost().toLowerCase(Locale.ROOT);
        String path=u.getRawPath()==null?"":u.getRawPath();
        if(!Set.of("http","https").contains(scheme)||u.getRawUserInfo()!=null||u.getRawQuery()!=null||u.getRawFragment()!=null
            ||!(path.isEmpty()||path.equals("/"))||host.length()>253||!host.matches(LABEL+"(\\."+LABEL+")*"))
            throw new IllegalArgumentException("INVALID_PUBLIC_ORIGIN");
        if(scheme.equals("http")&&!Set.of("127.0.0.1","localhost").contains(host))throw new IllegalArgumentException("PUBLIC_ORIGIN_REQUIRES_HTTPS");
        int port=u.getPort();
        if(port==0||port>65535)throw new IllegalArgumentException("INVALID_PUBLIC_ORIGIN");
        if(port==(scheme.equals("https")?443:80))port=-1;
        return scheme+"://"+host+(port<0?"":":"+port);
    }
    /** Host header value a browser sends for a normalized origin. */
    static String authority(String origin){
        return origin.substring(origin.indexOf("://")+3);
    }
    /**
     * This run's token. With keep, an existing owner-only 64-hex file is reused (sessions survive a service restart);
     * otherwise, or when the file is missing or malformed, a fresh token replaces it.
     */
    static String token(Path file,boolean keep)throws IOException{
        if(keep&&Files.isRegularFile(file,LinkOption.NOFOLLOW_LINKS)){
            Set<PosixFilePermission> perms=Files.getPosixFilePermissions(file,LinkOption.NOFOLLOW_LINKS);
            if(!Collections.disjoint(perms,EnumSet.of(PosixFilePermission.GROUP_READ,PosixFilePermission.GROUP_WRITE,PosixFilePermission.OTHERS_READ,PosixFilePermission.OTHERS_WRITE)))
                throw new IllegalStateException("TOKEN_FILE_PERMISSIONS");
            String existing=Files.readString(file).trim();
            if(existing.matches("[0-9a-f]{64}"))return existing;
        }
        byte[] random=new byte[32];
        new SecureRandom().nextBytes(random);
        String fresh=HexFormat.of().formatHex(random);
        Data.save(file,fresh+"\n");
        return fresh;
    }
    /** GET endpoints a viewer may call; everything else, and every non-GET, is refused with VIEWER_READ_ONLY. */
    static boolean viewerAllowed(String method,String path){
        if(!method.equals("GET"))return false;
        if(Set.of("/api/info","/api/servers","/api/slots","/api/events","/api/proxies").contains(path))return true;
        if(path.matches("/api/point-templates/[^/]+/[0-6]")||path.matches("/api/(catalog|atlas|progression|map-stats|observed)/[^/]+"))return true;
        return path.matches("/api/slots/[0-9]{2,3}/(frame|profile|skills|events|metrics)");
    }
    /** Endpoints a player may call; slot operations require {@code ownsSlot == true}. */
    static boolean playerAllowed(String method,String path,boolean ownsSlot){
        if("GET".equals(method)){
            if(Set.of("/api/info","/api/servers","/api/slots","/api/events","/api/mods","/api/accounts").contains(path))return true;
            if(path.matches("/api/point-templates/[^/]+/[0-6]")||path.matches("/api/(catalog|atlas|progression|map-stats)/[^/]+"))return true;
            if(path.matches("/api/slots/[0-9]{2,3}/(frame|stream|profile|skills|events|metrics|inventory|app)"))return ownsSlot;
            return false;
        }
        if("POST".equals(method)){
            if(Set.of("/api/play","/api/logout").contains(path))return true;
            if(path.matches("/api/slots/[0-9]{2,3}/(start|stop|mark-sale|daily|ta-thu|cave|reputation|forge|school|app|app-key|app-pointer|play-key|play-pointer|play-release)"))return ownsSlot;
            return false;
        }
        if("PUT".equals(method)){
            return ownsSlot&&path.matches("/api/slots/[0-9]{2,3}/profile");
        }
        if("DELETE".equals(method)){
            return ownsSlot&&path.matches("/api/slots/[0-9]{2,3}");
        }
        return false;
    }
    /** A viewer sees the slot's settings without the login name or the credential reference. */
    static Map<String,Object> viewerProfile(Map<String,Object> profile){
        Map<String,Object> copy=Data.object(nso.poc.common.Json.write(profile));
        Map<String,Object> account=Data.section(copy,"account");
        account.put("username","");
        account.remove("passwordRef");
        return copy;
    }
    /** A viewer sees proxy names and capacity only (no host, port or user name). */
    static Map<String,Object> viewerProxies(Map<String,Object> proxies){
        Map<String,Object> out=new LinkedHashMap<>();
        for(var e:proxies.entrySet())
            out.put(e.getKey(),Map.of("maxSlots",e.getValue() instanceof Map<?,?> m&&m.get("maxSlots")!=null?m.get("maxSlots"):0));
        return out;
    }
}
