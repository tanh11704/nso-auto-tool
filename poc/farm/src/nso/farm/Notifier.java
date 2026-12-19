package nso.farm;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongSupplier;
import nso.poc.common.Json;

/** Opt-in external notifications. No network on construction; bounded queue is independent of the supervisor. */
public final class Notifier implements AutoCloseable {
    public static final List<String> DEFAULT_EVENTS=List.of("POTION_LOW","AUTOMATION_BLOCKED","SCHOOL_SELECTION_REQUIRED","ERROR","MAINTENANCE_TOO_LONG","SERVER_UNREACHABLE_TOO_LONG","PROGRESSION_FAILED","POINTS_PAUSED","DEATH_LIMIT","BAG_FULL","PROXY_DOWN","REVIVE_FAILED","DAILY_FINISHED","TA_THU_FINISHED");
    private static final Set<String> ALLOWED_EVENTS=new HashSet<>(DEFAULT_EVENTS);
    private static final Map<String,String> LABELS=Map.ofEntries(Map.entry("POTION_LOW","Sắp hết bình HP/MP"),Map.entry("AUTOMATION_BLOCKED","Tạm khoá thao tác vật phẩm"),Map.entry("SCHOOL_SELECTION_REQUIRED","Cần chọn phái cho nhân vật"),Map.entry("ERROR","Ô đã dừng do lỗi"),Map.entry("MAINTENANCE_TOO_LONG","Bảo trì quá 8 giờ"),Map.entry("SERVER_UNREACHABLE_TOO_LONG","Mất kết nối server quá 8 giờ"),Map.entry("PROGRESSION_FAILED","Không tới được map lên cấp"),Map.entry("POINTS_PAUSED","Tạm dừng tự cộng điểm"),Map.entry("DEATH_LIMIT","Đạt giới hạn chết"),Map.entry("BAG_FULL","Hành trang đầy"),Map.entry("PROXY_DOWN","Proxy bị ngắt"),Map.entry("REVIVE_FAILED","Hồi sinh thất bại"),Map.entry("DAILY_FINISHED","Kết quả nhiệm vụ ngày"),Map.entry("TA_THU_FINISHED","Kết quả Tà Thú"),Map.entry("TEST","Gửi thử thông báo"));
    private final Path file;
    private final Secrets secrets;
    private final LongSupplier clock;
    private volatile ZoneId zone;
    void useZone(ZoneId value){zone=Objects.requireNonNull(value);}
    interface Transport {void post(URI uri,byte[] body)throws Exception;}
    private final Transport transport;
    private record Notice(String slot,String code,long at,String result,String character,long version){}
    private final ArrayBlockingQueue<Notice> queue=new ArrayBlockingQueue<>(128);
    private final Map<String,Long> recent=new HashMap<>();
    private final ArrayDeque<Long> sentTimes=new ArrayDeque<>();
    private final AtomicLong sent=new AtomicLong(),coalesced=new AtomicLong(),limited=new AtomicLong(),dropped=new AtomicLong();
    private volatile Map<String,Object> config;
    private volatile boolean closed;
    private volatile String lastError="";
    private volatile long lastSentAt,version;
    private final Thread thread;
    public Notifier(Path root,Secrets secrets,ZoneId zone)throws Exception {this(root,secrets,zone,System::currentTimeMillis,Notifier::httpsPost);}
    Notifier(Path root,Secrets secrets,ZoneId zone,LongSupplier clock,Transport transport)throws Exception {
        this.file=root.resolve("notify.json");this.secrets=secrets;this.zone=zone;this.clock=clock;this.transport=transport;
        config=Files.exists(file)?validate(Data.object(Files.readString(file))):defaults();
        if(Files.exists(file))Files.setPosixFilePermissions(file,java.nio.file.attribute.PosixFilePermissions.fromString("rw-------"));
        thread=new Thread(this::run,"farm-notifier");thread.setDaemon(true);thread.start();
    }
    public static Map<String,Object> defaults(){return new LinkedHashMap<>(Map.of("enabled",false,"kind","telegram","chatId","","events",DEFAULT_EVENTS,"includeCharacterName",false));}
    static Map<String,Object> validate(Map<String,Object> input) {
        var out=Data.copy(input);out.putIfAbsent("chatId","");
        if(!out.keySet().equals(defaults().keySet()))throw new IllegalArgumentException("INVALID_NOTIFY_CONFIG");
        Data.bool(out,"enabled");Data.bool(out,"includeCharacterName");
        if(!Set.of("telegram","discord").contains(Data.str(out,"kind")))throw new IllegalArgumentException("INVALID_NOTIFY_KIND");
        String chat=Data.str(out,"chatId");
        if(!chat.isEmpty()&&!chat.matches("-?[0-9]{1,20}|@[a-zA-Z0-9_]{1,64}"))throw new IllegalArgumentException("INVALID_NOTIFY_CHAT");
        if(Data.bool(out,"enabled")&&"telegram".equals(out.get("kind"))&&chat.isEmpty())throw new IllegalArgumentException("NOTIFY_CHAT_REQUIRED");
        if(!(out.get("events") instanceof List<?> events)||events.size()>ALLOWED_EVENTS.size()||new HashSet<>(events).size()!=events.size()||!ALLOWED_EVENTS.containsAll(events))throw new IllegalArgumentException("INVALID_NOTIFY_EVENTS");
        return out;
    }
    public synchronized Map<String,Object> status()throws Exception {
        var out=Data.copy(config);out.put("secretStored",secrets.has("notify"));out.put("sent",sent.get());out.put("coalesced",coalesced.get());out.put("limited",limited.get());out.put("dropped",dropped.get());out.put("queued",queue.size());out.put("lastError",lastError);out.put("lastSentAt",lastSentAt);return out;
    }
    public synchronized Map<String,Object> configure(Map<String,Object> input)throws Exception {
        var next=validate(input);
        if(Data.bool(next,"enabled")){char[] secret=secrets.read("notify");try{destination(Data.str(next,"kind"),secret);}finally{Arrays.fill(secret,'\0');}}
        Data.save(file,Json.write(next));config=next;version++;queue.clear();lastError="";return status();
    }
    public synchronized void credentials(char[] secret)throws Exception {
        try {destination(Data.str(config,"kind"),secret);secrets.put("notify",secret);version++;queue.clear();}
        finally{Arrays.fill(secret,'\0');}
    }
    /** Only called by the supervisor: no secret read, DNS, HTTP, disk I/O or waiting here. */
    public void offer(String slot,Map<String,Object> event,String character) {
        var cfg=config;
        if(closed||!Data.bool(cfg,"enabled"))return;
        String code=(String)event.get("code");
        if(!((List<?>)cfg.get("events")).contains(code))return;
        String result=Objects.toString(Data.section(event,"detail").get("result"),"");
        if(code.endsWith("_FINISHED")&&"DONE".equals(result))return;
        enqueue(new Notice(slot,code,((Number)event.get("at")).longValue(),result,Data.bool(cfg,"includeCharacterName")?character:"",version));
    }
    public synchronized void test(){if(!Data.bool(config,"enabled"))throw new IllegalStateException("NOTIFY_DISABLED");if(!enqueue(new Notice("00","TEST",clock.getAsLong(),"","",version)))throw new IllegalStateException("NOTIFY_QUEUE_FULL");}
    private boolean enqueue(Notice notice){boolean ok=queue.offer(notice);if(!ok)dropped.incrementAndGet();return ok;}
    private void run() {
        while(!closed)try{deliver(queue.take());}catch(InterruptedException stopped){if(closed)return;}catch(Exception failure){lastError="NOTIFY_SEND_FAILED";}
    }
    private void deliver(Notice notice)throws Exception {
        var cfg=config;
        if(closed||!Data.bool(cfg,"enabled")||notice.version()!=version)return;
        long now=clock.getAsLong();
        recent.entrySet().removeIf(e->now-e.getValue()>=300_000);
        String key=notice.slot()+":"+notice.code();
        if(recent.containsKey(key)){coalesced.incrementAndGet();return;}
        while(!sentTimes.isEmpty()&&sentTimes.peekFirst()<=now-3_600_000)sentTimes.removeFirst();
        if(sentTimes.size()>=20){limited.incrementAndGet();return;}
        sentTimes.addLast(now);recent.put(key,now);
        String text="Ô "+notice.slot()+" · "+LABELS.getOrDefault(notice.code(),notice.code())+" ["+notice.code()+"] · "+DateTimeFormatter.ofPattern("HH:mm:ss dd/MM").format(Instant.ofEpochMilli(notice.at()).atZone(zone));
        if(!notice.result().isEmpty())text+=" · "+resultLabel(notice.result());
        if(!notice.character().isEmpty())text+=" · "+notice.character().substring(0,Math.min(100,notice.character().length())).replaceAll("[\\p{Cntrl}]","");
        char[] secret=secrets.read("notify");
        try {
            URI target=destination(Data.str(cfg,"kind"),secret);
            var payload="telegram".equals(cfg.get("kind"))?Map.<String,Object>of("chat_id",cfg.get("chatId"),"text",text):Map.<String,Object>of("content",text,"allowed_mentions",Map.of("parse",List.of()));
            if(closed||notice.version()!=version)return;
            transport.post(target,Json.write(payload).getBytes(StandardCharsets.UTF_8));sent.incrementAndGet();lastSentAt=now;lastError="";
        }finally{Arrays.fill(secret,'\0');}
    }
    private static String resultLabel(String code){return switch(code){case "BAG_FULL"->"Hành trang đầy";case "DEATH_LIMIT"->"Đạt giới hạn chết";case "STOPPED"->"Đã dừng";case "STALLED"->"Không tiến triển";case "TIMEOUT"->"Quá thời gian";case "NO_QUEST"->"Không nhận được nhiệm vụ";default->code.matches("[A-Z0-9_]{1,80}")?code:"UNKNOWN";};}
    static URI destination(String kind,char[] secret) {
        String value=new String(secret);
        if("telegram".equals(kind)) {
            if(!value.matches("[0-9]{1,20}:[A-Za-z0-9_-]{10,200}"))throw new IllegalArgumentException("INVALID_NOTIFY_SECRET");
            return URI.create("https://api.telegram.org/bot"+value+"/sendMessage");
        }
        if(!"discord".equals(kind))throw new IllegalArgumentException("INVALID_NOTIFY_KIND");
        try {
            URI uri=URI.create(value);
            if(!"https".equals(uri.getScheme())||!Set.of("discord.com","discordapp.com").contains(uri.getHost())||uri.getRawUserInfo()!=null||(uri.getPort()!=-1&&uri.getPort()!=443)||uri.getRawQuery()!=null||uri.getRawFragment()!=null||!uri.getRawPath().matches("/api/webhooks/[0-9]{1,30}/[A-Za-z0-9_-]{10,250}"))throw new IllegalArgumentException();
            return uri;
        }catch(IllegalArgumentException bad){throw new IllegalArgumentException("INVALID_NOTIFY_SECRET");}
    }
    private static void httpsPost(URI target,byte[] body)throws Exception {
        // Destination is derived from a validated secret, never an arbitrary config URL. No proxy or redirect fallback.
        var connection=(javax.net.ssl.HttpsURLConnection)target.toURL().openConnection(Proxy.NO_PROXY);
        connection.setInstanceFollowRedirects(false);connection.setConnectTimeout(5000);connection.setReadTimeout(5000);
        connection.setRequestMethod("POST");connection.setDoOutput(true);connection.setRequestProperty("Content-Type","application/json; charset=utf-8");connection.setFixedLengthStreamingMode(body.length);
        try{try(var out=connection.getOutputStream()){out.write(body);}int status=connection.getResponseCode();if(status<200||status>=300)throw new IOException("NOTIFY_SEND_FAILED");}
        finally{connection.disconnect();}
    }
    public void close(){closed=true;queue.clear();thread.interrupt();}
}
