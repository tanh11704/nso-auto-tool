package nso.farm;
import java.nio.file.*;
import java.util.*;
import java.util.function.LongSupplier;
import nso.poc.common.Json;
/** Owns profiles, desired state and one isolated worker per running slot. Tick is serialized. */
public final class SlotManager implements AutoCloseable {
    public enum State {
        EMPTY, CONFIGURED, STARTING, LOGGING_IN, IN_GAME, RUNNING, RECONNECTING, STOPPING, ERROR
    }
    public interface Factory {
        Worker create(String id)throws Exception;
    }
    public interface StartPolicy { void check(Map<String,Object> profile)throws Exception; }
    private final StartPolicy startPolicy;
    static final long LOGIN_REJECTED_RETRY_MS=30_000;
    static final long STABLE_SESSION_MS=5*60_000L;
    static final long PROGRESSION_TRAVEL_MS=600_000L;
    static final long MAINTENANCE_RETRY_MS=5*60_000L,MAINTENANCE_MAX_MS=8*60*60_000L;
    /** Connection failures the client did not explain. During maintenance a server may refuse TCP or stay silent
     *  instead of showing "bảo trì", so once the fast retry budget is spent these fall back to the slow maintenance wait. */
    static final Set<String> CONNECTIVITY=Set.of("CONNECT_FAILED","LOGIN_TIMEOUT","DISCONNECTED","LOGIN_REJECTED","SERVER_BUSY");
    /** Upper bound for a wait the game itself asks for ("vui lòng chờ N giây/phút"). */
    static final long LOGIN_WAIT_MAX_MS=30*60_000L;
    private static final java.util.regex.Pattern LOGIN_WAIT=java.util.regex.Pattern.compile("(?:cho|doi|sau)\\D{0,30}?(\\d{1,5})\\s*(giay|phut|s|p)\\b");
    private static final Set<String> TERMINAL=Set.of("FORGE_DISCONNECTED","BAD_PASSWORD","ACCOUNT_LOCKED","SELF_HOME_UNKNOWN","PROXY_DOWN","PROXY_AUTH_FAILED","PROXY_CREDENTIALS_REQUIRED","PROXY_DNS_FAILED","PROXY_NOT_FOUND","ARTIFACT_PIN_MISMATCH","NETWORK_GATE_P5","CHARACTER_SELECTION_REQUIRED","CHARACTER_NOT_FOUND","NO_CHARACTER","MANUAL_VERIFICATION_REQUIRED","FAN_CLASS_REQUIRED","SKILL_NOT_LEARNED","RECONFIGURE_REQUIRED","CREDENTIALS_REQUIRED","PINNED_SERVER_CHANGED","LEGACY_FETCH_GUARD_REQUIRED","UNSUPPORTED_SETTING","UNSUPPORTED_COMBAT_SETTING","UNSUPPORTED_FOOD_SETTING","UNSUPPORTED_FOOD_LEVEL","FOOD_LEVEL_NOT_BUYABLE","SUPPORT_SKILL_GRINDER_ONLY","HUD_PATCH_FAILED","INVALID_SCREEN_SIZE","UNSUPPORTED_LOOT_FILTER","UNSUPPORTED_FAR_BUFF","UNSUPPORTED_MOB_FILTER","UNSUPPORTED_POINTS_SETTING","UNSUPPORTED_POTION_SETTING","UNSUPPORTED_AUTO_EQUIP","UNSUPPORTED_SKILL_LEARN","PURCHASE_CONFIG_REQUIRED","OBSERVED_DATA_INVALID","OBSERVATION_HOOK_REQUIRED","CLIENT_VERSION_REJECTED","PROXY_FAILURE","LIMIT_STATE_ERROR","P5_WINDOW_EXPIRED","P5_PROFILE_CHANGED","P5_SINGLE_SLOT_ONLY","P5_DIRECT_ONLY","SECONDARY_ACCOUNT_CONFIRMATION_REQUIRED","SERVER_OWNERSHIP_UNVERIFIED","MOD_NOT_FOUND","MOD_HASH_MISMATCH","MOD_REQUIRES_LIVE_MODE","ACCOUNT_NOT_FOUND","INVALID_MOD_ID");
    public static final class InputRateLimitException extends IllegalStateException {
        public InputRateLimitException() { super("INPUT_RATE_LIMIT"); }
    }
    private static final class RateBucket {
        double tokens=40.0;long lastNs=System.nanoTime();
        synchronized boolean tryAcquire(){
            long now=System.nanoTime();
            tokens=Math.min(40.0,tokens+(now-lastNs)*40.0/1_000_000_000.0);
            lastNs=now;
            if(tokens<1.0)return false;
            tokens-=1.0;
            return true;
        }
    }
    public static final class Slot {
        final String id;
        Map<String,Object> profile,snapshot=Map.of();
        String effectiveGroup="",usageKey="";
        long restUntil,accounted=-1,deathCount,eventVersion;
        final ArrayDeque<Long> switches=new ArrayDeque<>();
        Worker worker;
        State state=State.CONFIGURED;
        boolean desired,applied,watchdog,loginFinished,appControl;
        long loginDeadline,observedAt;
        Integer lastHp,lastLevel;long lastPointsSpent;
        long deadSince=-1,reviveRequestedAt=-1,selfVillageRequests;boolean reviveFailed,selfReviveFailed;
        long farmSequence,followGaveUp;
        boolean forging,bagFull,safetyPaused,deathStopped,deathLimitNotified,potionLow,resupplying,villageVisit;long observedCursor,actionCursor,forgeCursor;
        final DeathTracker deaths=new DeathTracker();
        Map<String,Object> homeAnchor=Map.of();
        int retries;
        long maintenanceSince=-1;boolean outage;
        long nextRetry,started,catalogRetryAt,connectedSince;
        boolean catalogDone,wasRunning;
        Integer catalogVersion;
        int reconnects;
        final FarmRates rates=new FarmRates();
        Progression progression=new Progression();
        int progressionMap=-1,progressionZone=-1,progressionFrom=-1,progressionFromZone=-1;Progression.Band progressionBand;
        final Set<String> pointsPaused=new HashSet<>();
        String progressionEvent="MAP_PROGRESSED",progressionCommand="";long progressionStarted,progressionCommandAt=-1;
        final DailyQuestController mainQuest=new DailyQuestController(DailyQuestController.Spec.MAIN_QUEST);
        boolean mainQuestDone,schoolWaiting;
        final DailyQuestController cave=new DailyQuestController(DailyQuestController.Spec.CAVE);
        final DailyQuestController reputation=new DailyQuestController(DailyQuestController.Spec.REPUTATION);
        final DailyQuestController rest=new DailyQuestController(DailyQuestController.Spec.REST);
        final Map<String,Object> history=new TreeMap<>();
        String itemKey="",pendingItem="";
        List<DailyQuestController> quests(){return List.of(mainQuest,daily,taThu,cave,reputation,rest);}
        final DailyQuestController daily=new DailyQuestController();
        final DailyQuestController taThu=new DailyQuestController(DailyQuestController.Spec.TA_THU);
        String dailyDate="",dailyResult="",taThuDate="",taThuResult="",loginMessage="";
        // Where an unfinished daily/Tà Thú run must return (kept across slot stops and daemon restarts, for that day only).
        // Only one of the two runs at a time, so they share it.
        int pendingMap=-1,pendingZone=-1;String pendingDate="";
        String reason="",error="";
        Boolean lastBuff;
        Slot(String id,Map<String,Object> p){
            this.id=id;
            profile=p;
        }
    }
    private final Path root;
    private final SlotEvents events;
    private final ConnectDiagnostics diagnostics;
    private final MapStats mapStats;
    private final WorldAtlas atlas;
    private final ObservedCatalog observed;
    interface EventSink {void accept(String slot,Map<String,Object> event,String character);}
    private EventSink eventSink=(id,event,character)->{};
    synchronized void eventSink(EventSink sink){eventSink=sink;}
    private final Factory factory;
    private final Secrets secrets;
    private final boolean fake;
    private final LongSupplier clock;
    private final Map<String,Slot> slots=new TreeMap<>();
    private final Map<String,Map<String,Object>> proxies=new TreeMap<>();
    private final List<?> servers;
    private final Set<String> serverNames=new HashSet<>();
    private boolean closed;
    private final Map<String,String> targetOwners=new TreeMap<>(),routeKeys=new HashMap<>();
    private final Map<String,Long> routeSince=new HashMap<>();
    private java.util.function.Consumer<Runnable> stableTimer;
    void stableTimer(java.util.function.Consumer<Runnable> timer){stableTimer=timer;}
    private void observeRoute(Slot peer){
        if(!Boolean.TRUE.equals(peer.snapshot.get("inGame"))||Boolean.TRUE.equals(peer.snapshot.get("travelActive"))){
            routeKeys.remove(peer.id);routeSince.remove(peer.id);return;
        }
        String route=peer.snapshot.get("map")+":"+peer.snapshot.get("zone");
        if(route.equals(routeKeys.put(peer.id,route)))return;
        long since=peer.observedAt;
        routeSince.put(peer.id,since);
        if(stableTimer!=null&&targetOwners.containsKey(peer.id))
            stableTimer.accept(()->pushStable(peer.id,since));
    }
    private synchronized void pushStable(String source,long since){
        if(closed||!Objects.equals(routeSince.get(source),since)||clock.getAsLong()-since<1500)return;
        String owner=targetOwners.get(source);
        if(owner==null)return;
        Slot fan=slots.get(owner);
        if(fan==null||!fan.desired||fan.worker==null||!fan.applied||fan.appControl||!fan.worker.alive())return;
        try{coordinate(fan);}catch(Exception ignored){/* regular supervisor tick retries and handles failures */}
    }
    private final java.util.concurrent.ConcurrentHashMap<String,RateBucket> inputBuckets=new java.util.concurrent.ConcurrentHashMap<>();
    private ModStore mods;
    private Accounts accounts;
    private boolean liveMode;
    private final Map<String,Long> suspect=new TreeMap<>(),usage=new TreeMap<>();
    private long lastLimitSave=-1;
    private String group(Slot s){return s.effectiveGroup.isEmpty()?Data.str(Data.section(s.profile,"network"),"group"):s.effectiveGroup;}
    private boolean reserved(Slot s,String id){return id.equals(Data.section(s.profile,"network").get("group"))||s.desired&&id.equals(group(s));}
    private void saveLimits(long now)throws java.io.IOException{
        var history=new TreeMap<String,Object>();
        for(var s:slots.values())if(!s.switches.isEmpty())history.put(s.id,List.copyOf(s.switches));
        suspect.values().removeIf(t->t<=now);
        String prior=java.time.Instant.ofEpochMilli(now).atZone(zone).toLocalDate().minusDays(1).toString();
        usage.keySet().removeIf(k->k.compareTo(prior)<0);
        Data.save(root.resolve("limits.json"),Json.write(Map.of("suspect",suspect,"switches",history,"usage",usage)));
        lastLimitSave=now;
    }
    private void loadLimits()throws Exception{
        Path path=root.resolve("limits.json");if(!Files.exists(path))return;
        var state=Data.object(Files.readString(path));
        Data.section(state,"usage").forEach((k,v)->usage.put(k,((Number)v).longValue()));
        Data.section(state,"suspect").forEach((k,v)->suspect.put(k,((Number)v).longValue()));
        Data.section(state,"switches").forEach((id,values)->{
            if(slots.containsKey(id))for(Object at:(List<?>)values)slots.get(id).switches.add(((Number)at).longValue());
        });
    }
    private long account(Slot s,long now){
        var day=java.time.Instant.ofEpochMilli(now).atZone(zone).toLocalDate();
        String key=day+"/"+s.usageKey;
        if(s.accounted>=0&&now>s.accounted){
            long from=Math.max(s.accounted,day.atStartOfDay(zone).toInstant().toEpochMilli());
            usage.merge(key,now-from,Long::sum);
        }
        s.accounted=s.worker==null?-1:now;
        return usage.getOrDefault(key,0L);
    }
    private boolean resting(Slot s)throws Exception{
        long now=clock.getAsLong();
        var limits=Data.section(s.profile,"limits");
        long used=account(s,now);
        long until=RunLimits.until(limits,zone,now,used,s.usageKey);
        if((lastLimitSave<0||now-lastLimitSave>=30000)&&!usage.isEmpty()){
            try{saveLimits(now);}catch(java.io.IOException failed){throw new IllegalStateException("LIMIT_STATE_ERROR");}
        }
        if(until<=now){
            if(s.restUntil!=0){s.reason="";s.restUntil=0;s.nextRetry=0;event(s,"REST_ENDED",Map.of());}
            return false;
        }
        if(s.worker!=null){
            s.worker.close();if(s.worker.alive())throw new IllegalStateException("STOP_FAILED");
            s.worker=null;s.snapshot=Map.of();s.applied=false;s.lastBuff=null;s.appControl=false;
            s.accounted=-1;s.connectedSince=0;s.lastHp=null;mapStats.end(s.id);s.rates.reset();
            s.loginFinished=false;s.deadSince=-1;s.reviveRequestedAt=-1;s.safetyPaused=false;
            s.forging=false;s.progression.resetObservation();
            try{saveLimits(now);}catch(java.io.IOException failed){throw new IllegalStateException("LIMIT_STATE_ERROR");}
        }
        if(s.restUntil==0)event(s,"REST_STARTED",Map.of());
        s.state=State.RECONNECTING;s.reason="RESTING";s.error="";s.restUntil=until;s.nextRetry=until;return true;
    }
    private boolean failover(Slot s){
        String from=group(s);if(!proxies.containsKey(from))return false;
        long now=clock.getAsLong();suspect.put(from,now+1800000L);
        s.switches.removeIf(t->now-t>=86400000L);
        if("NEXT_PROXY".equals(Data.section(s.profile,"network").get("failover"))&&s.switches.size()<3){
            for(var entry:proxies.entrySet()){
                String to=entry.getKey();
                if(to.equals(from)||suspect.getOrDefault(to,0L)>now)continue;
                if(slots.values().stream().filter(slot->slot!=s&&reserved(slot,to)).count()>=Data.integer(entry.getValue(),"maxSlots",1,64))continue;
                s.switches.addLast(now);
                try{saveLimits(now);}catch(java.io.IOException unavailable){return false;}
                s.effectiveGroup=to;s.error="";s.reason="PROXY_FAILOVER";s.state=State.RECONNECTING;
                s.nextRetry=now;s.reconnects++;event(s,"PROXY_FAILOVER",Map.of("from",from,"to",to));return true;
            }
        }
        try{saveLimits(now);}catch(java.io.IOException ignored){/* remains terminal */}
        return false;
    }
    synchronized Map<String,Object> poolStatus(){
        var rows=proxies();
        for(var e:rows.entrySet()){
            var row=Data.map(e.getValue());String id=e.getKey();
            row.put("used",slots.values().stream().filter(s->s.desired&&id.equals(group(s))).count());
            row.put("suspectUntil",suspect.getOrDefault(id,0L));
        }
        return rows;
    }
    private java.time.ZoneId zone=java.time.ZoneId.systemDefault();
    void mods(ModStore mods){this.mods=mods;}
    void accounts(Accounts accounts){this.accounts=accounts;}
    void live(boolean live){this.liveMode=live;}
    /** Time zone used by daily schedules; the host default is retained unless configured. */
    void zone(java.time.ZoneId zone){this.zone=zone;}
    synchronized Map<String,Object> timeInfo(){
        var now=java.time.Instant.ofEpochMilli(clock.getAsLong()).atZone(zone);
        return Map.of("timeZone",zone.getId(),"utcOffset",now.getOffset().getId(),"serverTime",now.toInstant().toEpochMilli());
    }
    /** Sticky ownership avoids two active Fans visiting the same selected slot. */
    private void assignTargets() {
        Map<String,List<String>> candidates=new TreeMap<>();
        for(Slot s:slots.values())if(s.desired&&!s.appControl&&"BUFFER".equals(s.profile.get("role")))
            for(String target:Profiles.targetSlots(s.profile))candidates.computeIfAbsent(target,k->new ArrayList<>()).add(s.id);
        Map<String,String> next=new TreeMap<>();Map<String,Integer> load=new HashMap<>();
        for(var row:candidates.entrySet()) {
            String previous=targetOwners.get(row.getKey());
            String owner=row.getValue().stream().min(Comparator.<String>comparingInt(id->load.getOrDefault(id,0))
                .thenComparingInt(id->id.equals(previous)?0:1).thenComparing(id->id)).orElseThrow();
            next.put(row.getKey(),owner);load.merge(owner,1,Integer::sum);
        }
        // Revoke old hints before advertising any changed assignment to another worker.
        Set<String> revoked=new HashSet<>();
        for(var row:targetOwners.entrySet())if(!Objects.equals(row.getValue(),next.get(row.getKey()))) {
            Slot old=slots.get(row.getValue());
            if(old!=null&&old.worker!=null&&old.worker.alive()&&revoked.add(old.id))try {
                old.worker.request(Map.of("cmd","coordination","target",Map.of("managed",true,"available",false),"targets",List.of(),"home",old.homeAnchor));
            }catch(Exception failure){
                targetOwners.forEach((target,owner)->{if(owner.equals(old.id))next.put(target,owner);});
            }
        }
        targetOwners.clear();targetOwners.putAll(next);
    }
    public SlotManager(Path root,Factory factory,Secrets secrets,boolean fake,LongSupplier clock)throws Exception {
        this(root,factory,secrets,fake,clock,profile->{if(!fake)throw new IllegalStateException("NETWORK_GATE_P5");});
    }
    SlotManager(Path root,Factory factory,Secrets secrets,boolean fake,LongSupplier clock,StartPolicy startPolicy)throws Exception {
        this.startPolicy=startPolicy;
        this.root=root;
        this.events=new SlotEvents(root);
        this.diagnostics=new ConnectDiagnostics(root);this.mapStats=new MapStats(root);this.atlas=new WorldAtlas(root);this.observed=new ObservedCatalog(root);
        this.factory=factory;
        this.secrets=secrets;
        this.fake=fake;
        this.clock=clock;
        Data.privateDir(root);
        byte[] bytes=SlotManager.class.getResourceAsStream("/farm/servers.json").readAllBytes();
        String pin=new String(SlotManager.class.getResourceAsStream("/farm/servers.sha256").readAllBytes()).trim();
        if(!HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest(bytes)).equals(pin))throw new IllegalStateException("SERVER_PIN_MISMATCH");
        servers=(List<?>)Data.parse(new String(bytes,java.nio.charset.StandardCharsets.UTF_8));
        for(Object s:servers)serverNames.add(Data.str(Data.map(s),"name"));
        Path pool=root.resolve("proxies.json");
        if(Files.exists(pool))for(var e:Data.object(Files.readString(pool)).entrySet())proxies.put(e.getKey(),validateProxy(e.getKey(),Data.map(e.getValue())));
        Path dir=root.resolve("profiles");
        Data.privateDir(dir);
        try(var files=Files.list(dir)){
            for(Path file:files.filter(f->f.toString().endsWith(".json")).toList()){
                String id=file.getFileName().toString().replaceFirst("\\.json$","");
                Profiles.id(id);
                slots.put(id,new Slot(id,Data.object(Files.readString(file))));
            }
        }
        for(Slot s:slots.values())s.profile=Profiles.validate(s.id,s.profile,profiles(),proxies,serverNames);
        loadLimits();
        Path dailyFile=root.resolve("daily.json");
        if(Files.exists(dailyFile))try {
            for(var e:Data.object(Files.readString(dailyFile)).entrySet())if(slots.containsKey(e.getKey())&&e.getValue() instanceof Map<?,?> row) {
                if(row.get("items") instanceof Map<?,?> items)slots.get(e.getKey()).history.putAll(Data.map(items));
                Object date=row.get("date"),result=row.get("result");
                if(date instanceof String d&&d.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}"))slots.get(e.getKey()).dailyDate=d;
                if(result instanceof String r&&r.matches("[A-Z_]{1,60}"))slots.get(e.getKey()).dailyResult=r;
                if(row.get("taThuDate") instanceof String d&&d.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}"))slots.get(e.getKey()).taThuDate=d;
                if(row.get("taThuResult") instanceof String r&&r.matches("[A-Z_]{1,60}"))slots.get(e.getKey()).taThuResult=r;
                if(row.get("pendingDate") instanceof String pd&&pd.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")
                    &&row.get("returnMap") instanceof Number rm&&rm.intValue()>=0&&rm.intValue()<=255&&row.get("returnZone") instanceof Number rz&&rz.intValue()>=-1&&rz.intValue()<=127){
                    Slot slot=slots.get(e.getKey());slot.pendingDate=pd;
                    slot.pendingItem=Objects.toString(row.get("pendingItem"),"");slot.pendingMap=rm.intValue();slot.pendingZone=rz.intValue();
                }
            }
        }catch(RuntimeException|java.io.IOException corrupt){/* a lost record at worst repeats today's quests */}
        Path progressionFile=root.resolve("progression-state.json");
        if(Files.exists(progressionFile))for(var e:Data.object(Files.readString(progressionFile)).entrySet()) {
            Slot slot=slots.get(e.getKey());var row=Data.map(e.getValue());
            if(slot!=null&&Objects.equals(row.get("server"),Data.section(slot.profile,"account").get("server"))&&Objects.equals(row.get("character"),characterKey(slot))){slot.progression.restore(row,clock.getAsLong());slot.mainQuestDone=Objects.equals(row.get("newCharacter"),slot.profile.get("newCharacter"))&&Boolean.TRUE.equals(row.get("mainQuestDone"));}
        }
        // Shown, never acted on: a daemon restart does not start any slot by itself.
        Path running=root.resolve("running.json");
        if(Files.exists(running))try {
            for(Object id:(List<?>)Data.parse(Files.readString(running)))if(id instanceof String sid&&slots.containsKey(sid))slots.get(sid).wasRunning=true;
        }catch(RuntimeException|java.io.IOException corrupt){/* advisory only */}
    }
    /** Slots that should run, persisted so the UI can offer to resume them after a daemon restart. */
    private void saveRunning() {
        try{Data.save(root.resolve("running.json"),Json.write(slots.values().stream().filter(s->s.desired||s.wasRunning).map(s->s.id).toList()));}
        catch(java.io.IOException ignored){/* advisory only */}
    }
    /** Slots that were running when the daemon last stopped and have not been started or stopped since. */
    public synchronized List<String> resumable(){return slots.values().stream().filter(s->s.wasRunning&&!s.desired).map(s->s.id).toList();}
    public synchronized List<?> servers(){
        return servers;
    }
    synchronized Set<String> serverNames(){
        return Set.copyOf(serverNames);
    }
    private Map<String,Map<String,Object>> profiles(){
        Map<String,Map<String,Object>> out=new TreeMap<>();
        slots.forEach((id,s)->out.put(id,s.profile));
        return out;
    }
    public synchronized Map<String,Object> profile(String id){
        Profiles.id(id);
        return Data.copy(slots.containsKey(id)?slots.get(id).profile:Profiles.defaults(id));
    }
    static final Set<String> HOT_SECTIONS=Set.of("support","combat","loot","buff","daily","taThu","schedule","limits","progression","newCharacter","reputation","cave");
    static void checkHot(Map<String,Object> before,Map<String,Object> after){
        var keys=new LinkedHashSet<>(before.keySet());keys.addAll(after.keySet());
        for(String k:keys)if(!HOT_SECTIONS.contains(k)&&!Objects.equals(before.get(k),after.get(k)))
            throw new IllegalArgumentException("STOP_BEFORE_CHANGING_"+k.toUpperCase(Locale.ROOT));
    }
    synchronized Map<String,Object> preview(String id,Map<String,Object> input)throws Exception {
        ensureOpen();
        Map<String,Object> prepared=Data.copy(input);
        Map<String,Object> acc=Data.section(prepared,"account");
        String accRef=Objects.toString(acc.get("accountRef"),"");
        if(!accRef.isEmpty()){
            if(accounts==null||!accounts.exists(accRef))throw new IllegalArgumentException("ACCOUNT_NOT_FOUND");
            accounts.applyToProfile(accRef,prepared);
        }
        if(prepared.get("game") instanceof Map<?,?> gm){
            String modId=Objects.toString(gm.get("mod"),"");
            if(!modId.isEmpty()&&(mods==null||!mods.exists(modId)))throw new IllegalArgumentException("MOD_NOT_FOUND");
        }
        Map<String,Map<String,Object>> available=proxies;
        if("auto".equals(Data.section(prepared,"network").get("group"))){
            available=new TreeMap<>(proxies);
            available.entrySet().removeIf(e->suspect.getOrDefault(e.getKey(),0L)>clock.getAsLong()
                ||reservedByOthers(id,e.getKey())>=Data.integer(e.getValue(),"maxSlots",1,64));
        }
        return Profiles.validate(id,prepared,profiles(),available,serverNames);
    }
    private long reservedByOthers(String id,String route){
        return slots.values().stream().filter(other->!other.id.equals(id)&&reserved(other,route)).count();
    }
    public synchronized Map<String,Object> save(String id,Map<String,Object> input)throws Exception {
        var p=preview(id,input);
        Slot s=slots.get(id);
        if(s==null&&slots.size()>=16)throw new IllegalArgumentException("SLOT_LIMIT_16");
        if(s!=null&&s.desired){
            checkHot(s.profile,p);
            if(!liveMode)startPolicy.check(p);
        }
        String route=Data.str(Data.section(p,"network"),"group");
        if(proxies.containsKey(route)){
            long taken=reservedByOthers(id,route);
            if(taken>=Data.integer(proxies.get(route),"maxSlots",1,64))throw new IllegalArgumentException("PROXY_CAPACITY");
        }
        if(s!=null&&s.progressionMap>=0&&!Objects.equals(s.profile.get("progression"),p.get("progression")))throw new IllegalStateException("TRAVEL_IN_PROGRESS");
        Data.save(root.resolve("profiles/"+id+".json"),Json.write(p));
        if(s==null){
            s=new Slot(id,p);
            slots.put(id,s);
        }else{
            boolean identityChanged=!Objects.equals(s.profile.get("account"),p.get("account"));
            if(identityChanged){
                s.progression=new Progression();s.mainQuestDone=false;
                s.dailyDate=s.dailyResult=s.taThuDate=s.taThuResult=s.pendingItem=s.pendingDate="";
                s.pendingMap=-1;s.history.clear();saveDaily();
            }
            if(!Objects.equals(s.profile.get("newCharacter"),p.get("newCharacter"))){s.mainQuestDone=false;s.schoolWaiting=false;}
            s.profile=p;
            if("NOTIFY".equals(Data.section(p,"support").get("onDeathLimit")))s.deathStopped=false;
            s.homeAnchor=Map.of();
            s.applied=false;
            s.watchdog=false;
            s.lastBuff=null;
        }
        return Data.copy(p);
    }
    public synchronized void credentials(String id,char[] value)throws Exception {
        Profiles.id(id);
        try{
            if(required(id).desired)throw new IllegalStateException("STOP_BEFORE_CHANGING_ACCOUNT");
            secrets.put("slot-"+id,value);
        }finally{
            Arrays.fill(value,'\0');
        }
    }
    public synchronized void start(String id)throws Exception {
        ensureOpen();
        start(id,new HashSet<>());
    }
    private void start(String id,Set<String> seen)throws Exception {
        Slot s=required(id);
        if(s.desired)return;
        if(!seen.add(id))throw new IllegalArgumentException("LEADER_CYCLE");
        String modId=Data.str(Data.section(s.profile,"game"),"mod");
        if(!modId.isEmpty()){
            if(!fake&&!liveMode)throw new IllegalStateException("MOD_REQUIRES_LIVE_MODE");
            if(mods==null||!mods.exists(modId))throw new IllegalStateException("MOD_NOT_FOUND");
        }
        s.effectiveGroup="";s.restUntil=0;s.usageKey=RunLimits.account(s.profile);s.accounted=-1;
        startPolicy.check(s.profile);
        String leader=Data.str(Data.section(s.profile,"party"),"leaderSlot");
        if(!leader.isEmpty())start(leader,seen);
        s.desired=true;
        s.appControl=false;
        s.retries=0;s.loginMessage="";s.maintenanceSince=-1;s.outage=false;
        s.nextRetry=0;
        s.error="";
        s.reason="";
        s.watchdog=false;
        s.lastBuff=null;
        s.homeAnchor=Map.of();
        s.started=clock.getAsLong();
        s.catalogDone=false;s.catalogVersion=null;
        s.catalogRetryAt=0;
        s.wasRunning=false;
        s.reconnects=0;
        routeKeys.remove(s.id);routeSince.remove(s.id);s.farmSequence=0;s.followGaveUp=0;s.schoolWaiting=false;s.potionLow=false;s.resupplying=false;s.villageVisit=false;s.connectedSince=0;s.lastHp=null;s.lastLevel=null;s.bagFull=false;s.safetyPaused=false;s.deathStopped=false;s.deathLimitNotified=false;s.deaths.reset();s.deadSince=-1;s.reviveRequestedAt=-1;s.reviveFailed=false;s.selfVillageRequests=0;s.selfReviveFailed=false;
        s.rates.reset();s.progression.resetObservation();s.progressionMap=-1;
        s.state=State.STARTING;
        saveRunning();
    }
    public synchronized void stop(String id)throws Exception {
        Slot s=required(id);
        // A repeated stop is a no-op and keeps an ERROR state visible instead of resetting it to CONFIGURED.
        boolean persist=s.accounted>=0;
        if(persist){account(s,clock.getAsLong());s.accounted=-1;}
        s.effectiveGroup="";s.restUntil=0;
        boolean offered=s.wasRunning;
        s.wasRunning=false;
        if(!s.desired&&s.worker==null){if(offered&&!closed)saveRunning();return;}
        s.desired=false;
        if(!closed)saveRunning();
        s.appControl=false;
        s.state=State.STOPPING;
        if(s.worker!=null){
            mapStats.end(s.id);s.worker.close();
            if(s.worker.alive())throw new IllegalStateException("STOP_FAILED");
            s.worker=null;
        }
        if(persist)try{saveLimits(clock.getAsLong());}catch(java.io.IOException failed){event(s,"LIMIT_STATE_ERROR",Map.of());}
        interruptQuests(s,"STOPPED");
        s.quests().forEach(DailyQuestController::reset);s.itemKey="";
        s.state=State.CONFIGURED;
        s.snapshot=Map.of();
        s.observedAt=0;
        s.homeAnchor=Map.of();
        s.reason="";
        s.lastBuff=null;
    }
    public synchronized void delete(String id)throws Exception {
        required(id);
        for(Slot s:slots.values())if(id.equals(Data.section(s.profile,"party").get("leaderSlot")))throw new IllegalArgumentException("LEADER_SLOT_IN_USE");
        for(Slot s:slots.values())if(Profiles.targetSlots(s.profile).contains(id))throw new IllegalArgumentException("BUFF_TARGET_SLOT_IN_USE");
        stop(id);
        factory.create(id).purge();
        secrets.delete("slot-"+id);
        Files.deleteIfExists(root.resolve("profiles/"+id+".json"));
        events.delete(id);diagnostics.delete(id);
        slots.remove(id);saveProgression();
    }
    private Slot required(String id){
        Profiles.id(id);
        Slot s=slots.get(id);
        if(s==null)throw new IllegalArgumentException("SLOT_NOT_FOUND");
        return s;
    }
    public synchronized void tick(){
        if(closed)return;
        assignTargets();
        for(Slot s:slots.values())if(s.desired)try{
            advance(s);
        }catch(Exception e){
            fail(s,safeError(e));
        }
    }
    private void advance(Slot s)throws Exception {
        if(s.state==State.ERROR)return;
        if(s.worker!=null&&s.worker.networkFailure()!=null){fail(s,"PROXY_FAILURE");return;}
        if(resting(s))return;
        String leaderId=Data.str(Data.section(s.profile,"party"),"leaderSlot");
        Slot leader=slots.get(leaderId);
        if(s.worker==null){
            if(clock.getAsLong()<s.nextRetry)return;
            if(leader!=null&&!Boolean.TRUE.equals(leader.snapshot.get("inGame"))){
                s.reason="WAITING_LEADER";
                return;
            }
            if(!fake&&s.state!=State.STARTING)startPolicy.check(s.effectiveGroup.isEmpty()?s.profile:effectiveProfile(s));
            s.state=State.STARTING;
            s.worker=factory.create(s.id);s.forgeCursor=0;s.forging=false;s.lastPointsSpent=0;s.observedCursor=0;s.actionCursor=0;s.resupplying=false;s.pointsPaused.clear();
            s.worker.display(Data.section(s.profile,"display"));
            String modId=Data.str(Data.section(s.profile,"game"),"mod");
            if(!modId.isEmpty()){
                if(!fake&&!liveMode)throw new IllegalStateException("MOD_REQUIRES_LIVE_MODE");
                if(mods==null)throw new IllegalStateException("MOD_NOT_FOUND");
                ModStore.Resolved resolved=mods.resolve(modId);
                s.worker.game(resolved.jar(),resolved.sha256(),resolved.suite());
            }else{
                s.worker.game(null,null,null);
            }
            for(var q:s.quests())q.workerReplaced(clock.getAsLong());
            s.worker.start();s.accounted=clock.getAsLong();
            s.state=State.LOGGING_IN;
            s.worker.request(Map.of("cmd","configure","profile",effectiveProfile(s),"observed",observedHints(s)));
            // Restore the Fan's home before the first worker tick can capture its reconnect location as a new home.
            if("BUFFER".equals(s.profile.get("role"))&&Data.bool(Data.section(s.profile,"buff"),"reviveSelf")&&!s.homeAnchor.isEmpty())coordinate(s);
            s.loginFinished=false;s.loginDeadline=clock.getAsLong()+60_000;
            if(!fake) {
                char[] password=secrets.read(Profiles.secretRef(s.profile));
                try { s.worker.request(Map.of("cmd","login","username",Data.str(Data.section(s.profile,"account"),"username"),"password",new String(password))); }
                finally { Arrays.fill(password,'\0'); }
            }
            s.applied=false;
            s.lastBuff=null;
        }
        // Only a latched transport failure may select a different SOCKS5 policy after closing this worker.
        String egress=s.worker.networkFailure();
        if(egress!=null){fail(s,TERMINAL.contains(egress)?egress:"PROXY_FAILURE");return;}
        if(!s.worker.alive())throw new IllegalStateException("WORKER_EXITED");
        boolean coordinated=!s.appControl&&"BUFFER".equals(s.profile.get("role"))&&s.applied;
        if(coordinated)coordinate(s);

        s.snapshot=Data.map(ProcessWorker.result(s.worker.snapshot()));
        s.observedAt=clock.getAsLong();
        observeRoute(s);
        if(s.snapshot.get("followGaveUpCount") instanceof Number count&&count.longValue()>s.followGaveUp){
            s.followGaveUp=count.longValue();event(s,"FOLLOW_GAVE_UP",Map.of("searches",number(s.snapshot,"followSearches",0)));
        }
        if(s.snapshot.get("forge") instanceof Map<?,?> state){
            if("FORGE_DISCONNECTED".equals(state.get("lastReason")))throw new IllegalStateException("FORGE_DISCONNECTED");
            s.forging=Boolean.TRUE.equals(state.get("running"));
        }
        if(s.snapshot.get("homeAnchor") instanceof Map<?,?> anchor&&!anchor.isEmpty())s.homeAnchor=Data.copy(Data.map(anchor));
        learnBuffEffects(s);
        if(s.snapshot.get("fatalError") instanceof String fatal&&(TERMINAL.contains(fatal)||"MAINTENANCE".equals(fatal)||("SERVER_BUSY".equals(fatal)&&!Boolean.TRUE.equals(s.snapshot.get("inGame"))))){
            fail(s,fatal);
            return;
        }
        if(s.snapshot.get("loginMessage") instanceof String m&&!m.isBlank())s.loginMessage=m;
        if(!Boolean.TRUE.equals(s.snapshot.get("inGame"))) {
            String phase=Objects.toString(s.snapshot.get("loginPhase"),"");
            if(!fake&&!s.loginFinished&&Set.of("CONNECTING","WAITING_CHARACTERS","WAITING_MAP").contains(phase)&&clock.getAsLong()<s.loginDeadline) {
                s.state=State.LOGGING_IN;s.reason=phase;return;
            }
            // The login controller already failed: report its own reason (DISCONNECTED, LOGIN_REJECTED...) instead of a timeout.
            if("ERROR".equals(phase)&&s.snapshot.get("fatalError") instanceof String fatal&&fatal.matches("[A-Z][A-Z0-9_]{0,60}"))
                throw new IllegalStateException(fatal);
            throw new IllegalStateException(!fake&&!s.loginFinished?"LOGIN_TIMEOUT":"DISCONNECTED");
        }
        // "Ẩn thông tin phụ" is an in-memory patch applied when the game class loads; a game screen without it means the
        // option was not honoured, so the slot stops instead of running with a setting silently ignored.
        if(!fake&&Data.bool(Data.section(s.profile,"display"),"hideHud")&&!Boolean.TRUE.equals(s.snapshot.get("hudHidden")))
            throw new IllegalStateException("HUD_PATCH_FAILED");
        if(!s.loginFinished){s.connectedSince=clock.getAsLong();event(s,"IN_GAME",Map.of());}
        if(s.maintenanceSince>=0)event(s,s.outage?"SERVER_REACHABLE":"MAINTENANCE_ENDED",Map.of());
        observeEvents(s);
        if("BUFFER".equals(s.profile.get("role"))) {
            long requests=number(s.snapshot,"selfVillageRequests",0);
            if(requests>s.selfVillageRequests)event(s,"REVIVE_TIMEOUT",position(s));s.selfVillageRequests=requests;
            boolean failed=Boolean.TRUE.equals(s.snapshot.get("selfReviveFailed"));
            if(failed&&!s.selfReviveFailed)event(s,"REVIVE_FAILED",position(s));s.selfReviveFailed=failed;
        }
        s.loginFinished=true;s.loginMessage="";
        s.maintenanceSince=-1;s.outage=false;
        s.state=State.IN_GAME;
        if(s.retries>0&&clock.getAsLong()-s.connectedSince>=STABLE_SESSION_MS)s.retries=0;
        s.error="";
        s.rates.add(clock.getAsLong(),s.snapshot);
        try{mapStats.observe(s.id,Data.str(Data.section(s.profile,"account"),"server"),s.snapshot,s.snapshot.get("equipmentSignature") instanceof String signature&&signature.matches("[a-f0-9]{64}")&&s.snapshot.get("skillBarModel") instanceof List<?> &&Data.bool(Data.section(s.profile,"progression"),"enabled")&&!s.appControl&&"GRINDER".equals(s.profile.get("role"))&&s.applied&&activeQuest(s)==null&&s.progressionMap<0,clock.getAsLong(),MapStats.fingerprint(s.profile,s.snapshot,hasFan(s)),MapStats.label(s.profile,s.snapshot,hasFan(s)));}
        catch(Exception invalidStats){mapStats.end(s.id);} // advisory data never breaks game control
        importCatalog(s);
        if(s.catalogVersion!=null&&s.snapshot.get("survey") instanceof Map<?,?> survey){
            try{atlas.observe(Data.str(Data.section(s.profile,"account"),"server"),s.catalogVersion,Data.map(survey),clock.getAsLong());}
            catch(Exception unavailable){/* A missing map observation must not interrupt farming. */}
        }
        collectObserved(s);
        if(s.appControl) {
            // A replacement worker remains in app control after login; never reactivate farm/buff behind the UI.
            if(!s.applied){s.worker.request(Map.of("cmd","appControl","enabled",true));s.applied=true;}
            s.state=State.RUNNING;s.reason="APP_CONTROL";return;
        }
        if(s.snapshot.get("markedSaleResult") instanceof String result)
            event(s,"MARKED_SALES",Map.of("result",result,"sold",number(s.snapshot,"markedSold",0)));
        if(Boolean.TRUE.equals(s.snapshot.get("sellingMarked"))){
            if("GRINDER".equals(s.profile.get("role")))s.applied=false;
            s.state=State.RUNNING;s.reason="SELLING_MARKED";return;
        }
        if(s.snapshot.get("farmReport") instanceof Map<?,?> report&&report.get("sequence") instanceof Number seq&&seq.longValue()>s.farmSequence){
            s.farmSequence=seq.longValue();
            event(s,String.valueOf(report.get("code")),Data.map(report.get("details")));
        }
        if(s.snapshot.get("farmTrip") instanceof String trip&&!trip.isBlank()){
            s.state=State.RUNNING;s.reason=trip;return;
        }
        s.progression.observe(number(s.snapshot,"level",-1),clock.getAsLong());
        observePotionLow(s);
        if(number(s.snapshot,"hp",0)>0&&Data.bool(Data.section(s.profile,"newCharacter"),"enabled")&&Data.integer(Data.section(s.profile,"newCharacter"),"school",0,6)==0&&s.snapshot.get("mainQuest") instanceof Map<?,?> main&&Boolean.TRUE.equals(main.get("requiresSchool"))) {
            if(!s.schoolWaiting){s.worker.request(Map.of("cmd","deactivate"));if(s.mainQuest.active())event(s,"MAIN_QUEST_FINISHED",Map.of("result","SCHOOL_REQUIRED"));s.mainQuest.reset();s.applied=false;s.lastBuff=null;event(s,"SCHOOL_SELECTION_REQUIRED",Map.of());}
            s.schoolWaiting=true;s.mainQuestDone=false;s.state=State.RUNNING;s.reason="WAITING_SCHOOL_SELECTION";return;
        }
        s.schoolWaiting=false;
        observeDeathLimit(s);
        reviveTimeout(s);
        observeBag(s);
        if(runResupply(s)){s.state=State.RUNNING;s.reason=s.forging?"FORGE_RUNNING":"BUYING_SUPPLIES";return;}
        if(s.snapshot.get("forge") instanceof Map<?,?> fg&&Boolean.TRUE.equals(fg.get("running"))){s.state=State.RUNNING;s.reason="FORGE_RUNNING";return;}
        if(s.snapshot.get("automation") instanceof Map<?,?> action&&Boolean.TRUE.equals(action.get("busy"))&&!s.resupplying){s.state=State.RUNNING;s.reason="ITEM_ACTION_PENDING";return;}
        if("GRINDER".equals(s.profile.get("role"))&&!s.bagFull&&!s.deathStopped&&activeQuest(s)==null&&s.progressionMap<0
            &&Data.bool(Data.section(s.profile,"newCharacter"),"enabled")&&!s.mainQuestDone) {
            if(number(s.snapshot,"level",150)<Data.integer(Data.section(s.profile,"newCharacter"),"untilLevel",2,20))beginQuest(s,s.mainQuest,"AUTO");
            else{s.mainQuestDone=true;saveProgression();}
        }
        if("GRINDER".equals(s.profile.get("role"))&&!s.bagFull&&!s.deathStopped&&s.applied&&activeQuest(s)==null&&s.progressionMap<0) {
            var local=java.time.LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(clock.getAsLong()),zone);
            scheduleNext(s,local);
        }
        var quest=activeQuest(s);
        if(quest!=null){runQuest(s,quest);s.state=State.RUNNING;return;}
        if(pauseForSafety(s)){s.state=State.RUNNING;return;}
        if(runProgression(s)){s.state=State.RUNNING;return;}
        if(Boolean.TRUE.equals(s.lastBuff)&&!Boolean.TRUE.equals(s.snapshot.get("buffActive")))s.watchdog=true;
        Map<String,Object> leaderSnap=leader==null?null:leader.snapshot;
        var decision=BuffPolicy.decide(s.profile,s.snapshot,leaderSnap,s.watchdog);
        s.reason=decision.reason();
        if(!s.applied||!Objects.equals(s.lastBuff,decision.buffActive())){
            Map<String,Object> ack=Data.map(ProcessWorker.result(s.worker.request(Map.of("cmd","applyConfig","profile",effectiveProfile(s),"observed",observedHints(s),"targetMap",grindMap(s),"buffActive",decision.buffActive(),"targetName",decision.targetName()))));
            s.applied=true;
            s.lastBuff=decision.buffActive();
            if(decision.buffActive()&&!Boolean.TRUE.equals(ack.get("buffActive"))){
                s.watchdog=true;
                s.lastBuff=false;
                s.reason="BUFF_WATCHDOG_DISABLED";
            }
        }
        if(!coordinated&&"BUFFER".equals(s.profile.get("role")))coordinate(s);
        if(s.bagFull)s.reason="BAG_FULL";
        s.state=State.RUNNING;
    }
    private int grindMap(Slot s){return s.progressionMap>=0?s.progressionMap:Data.bool(Data.section(s.profile,"progression"),"enabled")?number(s.snapshot,"map",-1):-1;}
    private Progression.Band progressionBand(Slot s) {
        var cfg=Data.section(s.profile,"progression");
        return Data.bool(cfg,"enabled")?s.progression.selected(cfg,number(s.snapshot,"level",-1),clock.getAsLong()):null;
    }
    private static String characterKey(Slot s) {
        try{return HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest((Data.str(Data.section(s.profile,"account"),"server")+"\n"+Data.str(Data.section(s.profile,"account"),"username")+"\n"+Data.str(Data.section(s.profile,"account"),"characterName")).getBytes(java.nio.charset.StandardCharsets.UTF_8)));}
        catch(java.security.NoSuchAlgorithmException e){throw new AssertionError(e);}
    }
    private void saveProgression()throws java.io.IOException {
        Map<String,Object> out=new TreeMap<>();
        for(Slot slot:slots.values()){var state=new LinkedHashMap<>(slot.progression.state());state.put("server",Data.section(slot.profile,"account").get("server"));state.put("character",characterKey(slot));state.put("mainQuestDone",slot.mainQuestDone);state.put("newCharacter",slot.profile.get("newCharacter"));out.put(slot.id,state);}
        Data.save(root.resolve("progression-state.json"),Json.write(out));
    }
    private void beginProgression(Slot s,Progression.Band band,String code)throws Exception {
        s.worker.request(Map.of("cmd","deactivate"));s.applied=false;s.lastBuff=null;
        s.progressionMap=band.map();s.progressionZone=band.zone();s.progressionFrom=number(s.snapshot,"map",-1);
        s.progressionFromZone=number(s.snapshot,"zone",-1);s.progressionBand=band;
        s.progressionEvent=code;s.progressionStarted=clock.getAsLong();s.progressionCommandAt=-1;s.progressionCommand="";
    }
    private boolean runProgression(Slot s)throws Exception {
        var cfg=Data.section(s.profile,"progression");long now=clock.getAsLong();
        if(!Data.bool(cfg,"enabled")||!"GRINDER".equals(s.profile.get("role"))){s.progressionMap=-1;return false;}
        if(s.progressionMap<0&&number(s.snapshot,"hp",0)>0) {
            var band=s.progression.due(cfg,number(s.snapshot,"level",-1),number(s.snapshot,"map",-1),now);
            if(band!=null){beginProgression(s,band,"MAP_PROGRESSED");s.reason="PROGRESSION_TRAVELLING";return true;}
        }
        if(s.progressionMap<0)return false;
        if(now-s.progressionStarted>PROGRESSION_TRAVEL_MS){progressionFailed(s,now);return true;}
        s.reason="PROGRESSION_TRAVELLING";
        if(number(s.snapshot,"hp",0)<=0||Boolean.TRUE.equals(s.snapshot.get("travelActive")))return true;
        int map=number(s.snapshot,"map",-1),zone=number(s.snapshot,"zone",-1);
        if(map!=s.progressionMap||s.progressionZone>=0&&zone!=s.progressionZone) {
            String action=map!=s.progressionMap?"travel":"zone";
            if(!action.equals(s.progressionCommand)||s.progressionCommandAt<0||now-s.progressionCommandAt>=30_000) {
                try {
                    s.worker.request(map!=s.progressionMap?Map.of("cmd","daily","action","travel","map",s.progressionMap):Map.of("cmd","daily","action","zone","zone",s.progressionZone));s.progressionCommandAt=now;s.progressionCommand=action;
                }catch(IllegalStateException e){if(!Set.of("TRAVEL_IN_PROGRESS","NOT_IN_GAME").contains(e.getMessage()))throw e;}
            }
            return true;
        }
        // Activate at the new destination before recording success. A refused client activation must not emit success.
        s.worker.request(Map.of("cmd","applyConfig","profile",effectiveProfile(s),"observed",observedHints(s),"targetMap",grindMap(s),"buffActive",false,"targetName",""));
        s.applied=true;s.lastBuff=false;
        event(s,s.progressionEvent,Map.of("from",s.progressionFrom,"to",s.progressionMap,"level",number(s.snapshot,"level",-1)));
        s.progressionMap=-1;s.progression.moved(now);saveProgression();return true;
    }
    /**
     * A route that does not arrive within {@link #PROGRESSION_TRAVEL_MS} never stops the slot:
     * a level-up move goes back to the map it left and locks that band for two hours; a failed way back grinds where
     * the character stands; a failed MAP_LOWERED has no safe destination, so grinding stops (as with no lower band).
     */
    private void progressionFailed(Slot s,long now)throws Exception {
        String failed=s.progressionEvent;int map=number(s.snapshot,"map",-1),zone=number(s.snapshot,"zone",-1);
        event(s,"PROGRESSION_FAILED",Map.of("from",s.progressionFrom,"to",s.progressionMap,"result",failed));
        if("MAP_LOWERED".equals(failed)){s.progressionMap=-1;s.deathStopped=true;s.progression.moved(now);saveProgression();return;}
        // Only a band of the table is locked and walked back from; a lock redirect that fails just grinds here.
        if("MAP_PROGRESSED".equals(failed)&&s.progressionFrom>=0&&s.progressionFrom!=map
            &&s.progression.travelFailed(Data.section(s.profile,"progression"),s.progressionBand,s.progressionFrom,s.progressionFromZone,now)) {
            int back=s.progressionFrom,backZone=s.progressionFromZone;
            s.progressionMap=back;s.progressionZone=backZone;s.progressionFrom=map;s.progressionFromZone=zone;s.progressionBand=null;
            s.progressionEvent="PROGRESSION_RETURNED";s.progressionStarted=now;s.progressionCommandAt=-1;s.progressionCommand="";
            saveProgression();return;
        }
        // Already standing where it started, or the way back is blocked too: grind here; the main path re-activates.
        if("MAP_PROGRESSED".equals(failed))s.progression.travelFailed(Data.section(s.profile,"progression"),s.progressionBand,map,zone,now);
        s.progressionMap=-1;s.progressionBand=null;s.applied=false;s.lastBuff=null;s.progression.moved(now);saveProgression();
    }
    private Map<String,Object> observedHints(Slot s)throws Exception{
        var hints=observed.hints(Data.str(Data.section(s.profile,"account"),"server"),s.profile,number(s.snapshot,"school",0));int budget=Math.max(256,60_000-nso.poc.common.Json.write(s.profile).length());
        for(String kind:List.of("equipment","books","shops","blocked")){var rows=new ArrayList<>((List<?>)hints.get(kind));hints.put(kind,rows);while(!rows.isEmpty()&&nso.poc.common.Json.write(hints).length()>budget)rows.remove(0);}
        return hints;
    }

    private void collectObserved(Slot s)throws Exception {
        String server=Data.str(Data.section(s.profile,"account"),"server");
        if(s.snapshot.get("automation") instanceof Map<?,?> action&&Boolean.TRUE.equals(action.get("resumeRequired"))){s.applied=false;s.lastBuff=null;}
        if(s.snapshot.get("forge") instanceof Map<?,?> fg&&Boolean.TRUE.equals(fg.get("resumeRequired"))){s.applied=false;s.lastBuff=null;}
        if(s.snapshot.get("observation") instanceof Map<?,?> raw&&raw.get("records") instanceof List<?> records)for(Object value:records){var record=Data.map(value);long seq=((Number)record.get("seq")).longValue();if(seq<=s.observedCursor)continue;observed.merge(server,Data.str(record,"kind"),Data.section(record,"data"));for(Slot peer:slots.values())if(server.equals(Data.section(peer.profile,"account").get("server")))peer.applied=false;s.observedCursor=seq;}
        if(s.snapshot.get("automation") instanceof Map<?,?> raw&&raw.get("events") instanceof List<?> records)for(Object value:records){var record=Data.map(value);long seq=((Number)record.get("seq")).longValue();if(seq<=s.actionCursor)continue;event(s,Data.str(record,"code"),Map.of("item",record.get("item"),"result",record.get("result"),"skill",record.get("skill")));s.actionCursor=seq;}
        if(s.snapshot.get("forge") instanceof Map<?,?> raw&&raw.get("events") instanceof List<?> records)for(Object value:records){var record=Data.map(value);long seq=((Number)record.get("seq")).longValue();if(seq<=s.forgeCursor)continue;event(s,Data.str(record,"code"),Map.of("item",record.get("item"),"result",record.get("result"),"level",record.get("level")));s.forgeCursor=seq;}
    }
    private void observePotionLow(Slot s)throws Exception {
        var support=Data.section(s.profile,"support");var cfg=Data.section(support,"potion");
        if(!Data.bool(cfg,"monitor")){s.potionLow=false;return;}
        int threshold=Data.integer(cfg,"lowBelow",0,100);boolean low=false;
        if(Data.bool(Data.section(support,"autoHp"),"enabled")&&s.snapshot.getOrDefault("hpPotionsUsable",s.snapshot.get("hpPotions")) instanceof Number n&&n.intValue()<=threshold)low=true;
        if(Data.bool(Data.section(support,"autoMp"),"enabled")&&s.snapshot.getOrDefault("mpPotionsUsable",s.snapshot.get("mpPotions")) instanceof Number n&&n.intValue()<=threshold)low=true;
        if(low&&!s.potionLow)event(s,"POTION_LOW",Map.of());s.potionLow=low;
        var quest=activeQuest(s);if(low&&"STOP_GRIND".equals(support.get("onPotionLow"))&&quest!=null&&(quest.phase()==DailyQuestController.Phase.STARTING||quest.phase()==DailyQuestController.Phase.QUESTING)){s.worker.request(Map.of("cmd",quest.spec().section(),"action","stop"));quest.abort("POTION_LOW",clock.getAsLong());}
    }
    private boolean runResupply(Slot s)throws Exception {
        if(!"GRINDER".equals(s.profile.get("role")))return false;
        var support=Data.section(s.profile,"support");var forgeCfg=Data.section(s.profile,"forge");
        boolean buyWanted=(Data.bool(support,"autoBuyFood")&&Data.bool(Data.section(support,"foodPurchase"),"enabled"));
        boolean forgeWanted=Data.bool(forgeCfg,"enabled")&&Data.bool(forgeCfg,"runAtVillage");
        if(!buyWanted&&!forgeWanted)return false;
        var quest=activeQuest(s);if(!s.resupplying&&s.applied&&!s.villageVisit&&(quest==null||quest.phase()!=DailyQuestController.Phase.RETURNING))return false;
        if(forgeWanted)s.forging=true; // A lost start reply must not cause a second submission.
        var result=Data.map(ProcessWorker.result(s.worker.request(Map.of("cmd","resupply","profile",effectiveProfile(s),"observed",observedHints(s)))));
        s.forging=Boolean.TRUE.equals(result.get("forging"));
        if(result.get("forgeSkipped") instanceof String reason)event(s,"FORGE_SKIPPED",Map.of("result",reason));
        s.villageVisit=false;s.resupplying=Boolean.TRUE.equals(result.get("busy"));if(Boolean.TRUE.equals(result.get("deactivated"))){s.applied=false;s.lastBuff=null;}return s.resupplying;
    }
    public synchronized Map<String,Object> observations(String server)throws Exception{requireServer(server);return observed.get(server);}
    public synchronized Map<String,Object> clearObservedBlocks(String server)throws Exception{requireServer(server);var result=observed.clearBlocks(server);for(Slot peer:slots.values())if(server.equals(Data.section(peer.profile,"account").get("server")))peer.applied=false;return result;}
    private void observeBag(Slot s)throws Exception {
        var support=Data.section(s.profile,"support");
        if(!(s.snapshot.get("bagFree") instanceof Number n))return;
        boolean full="CLEAN".equals(support.get("onBagFull"))?n.intValue()<Data.integer(Data.section(s.profile,"inventory"),"whenFreeBelow",1,99):n.intValue()<=Data.integer(support,"bagFullBelow",0,10);
        if(full&&!s.bagFull)event(s,"BAG_FULL",Map.of("bagFree",number(s.snapshot,"bagFree",0),"bagSize",number(s.snapshot,"bagSize",0)));
        s.bagFull=full;
        var quest=activeQuest(s);
        if(full&&quest!=null&&(quest.phase()==DailyQuestController.Phase.STARTING||quest.phase()==DailyQuestController.Phase.QUESTING)) {
            s.worker.request(Map.of("cmd",quest.spec().section(),"action","stop"));quest.abort("BAG_FULL",clock.getAsLong());
        }
    }
    private void reviveTimeout(Slot s)throws Exception {
        if(!"GRINDER".equals(s.profile.get("role"))||(!Data.bool(Data.section(s.profile,"support"),"remap")&&s.progressionMap<0)||activeQuest(s)!=null||s.deathStopped||s.deadSince<0)return;
        long now=clock.getAsLong();
        if(s.reviveRequestedAt<0&&now-s.deadSince>=1000L*Data.integer(Data.section(s.profile,"support"),"reviveWaitSeconds",10,600)) {
            try{s.worker.request(Map.of("cmd","returnToVillage"));s.reviveRequestedAt=now;event(s,"REVIVE_TIMEOUT",position(s));}
            catch(IllegalStateException transientState){if(!Set.of("NOT_DEAD","TRAVEL_IN_PROGRESS","NOT_IN_GAME").contains(transientState.getMessage()))throw transientState;}
        }
        if(s.reviveRequestedAt>=0&&!s.reviveFailed&&now-s.reviveRequestedAt>=60_000){s.reviveFailed=true;event(s,"REVIVE_FAILED",position(s));}
    }
    private void observeDeathLimit(Slot s)throws Exception {
        var cfg=Data.section(s.profile,"support");int limit=Data.integer(cfg,"deathLimitPerHour",0,60),count=s.deaths.count(clock.getAsLong());
        boolean reached=limit>0&&count>=limit;
        if(reached&&!s.deathLimitNotified) {
            event(s,"DEATH_LIMIT",Map.of("deaths",count));
        }
        if(reached&&"STOP_GRIND".equals(cfg.get("onDeathLimit"))&&"GRINDER".equals(s.profile.get("role")))s.deathStopped=true;
        if(reached&&!s.deathLimitNotified&&"LOWER_MAP".equals(cfg.get("onDeathLimit"))&&"GRINDER".equals(s.profile.get("role"))) {
            var quest=activeQuest(s);
            if(s.progressionMap<0) {
                var current=progressionBand(s);
                var band=s.progression.lower(Data.section(s.profile,"progression"),number(s.snapshot,"level",-1),quest!=null&&current!=null?current.map():number(s.snapshot,"map",-1),clock.getAsLong());
                if(band!=null){
                    if(quest!=null){s.worker.request(Map.of("cmd",quest.spec().section(),"action","stop"));event(s,quest.spec().prefix()+"_FINISHED",Map.of("result","DEATH_LIMIT"));quest.reset();if(quest==s.mainQuest)s.mainQuestDone=true;s.pendingMap=-1;s.pendingDate="";saveDaily();}
                    saveProgression();beginProgression(s,band,"MAP_LOWERED");
                }else s.deathStopped=true;
            }
        }
        s.deathLimitNotified=reached;
        if(s.deathStopped) {
            var quest=activeQuest(s);
            if(quest!=null&&(quest.phase()==DailyQuestController.Phase.QUESTING||quest.phase()==DailyQuestController.Phase.STARTING)) {
                s.worker.request(Map.of("cmd",quest.spec().section(),"action","stop"));quest.abort("DEATH_LIMIT",clock.getAsLong());
            }
        }
    }
    private boolean pauseForSafety(Slot s)throws Exception {
        boolean pause="GRINDER".equals(s.profile.get("role"))&&(s.deathStopped||s.potionLow&&"STOP_GRIND".equals(Data.section(s.profile,"support").get("onPotionLow"))||s.bagFull&&"STOP_GRIND".equals(Data.section(s.profile,"support").get("onBagFull")));
        if(pause){if(!s.safetyPaused){s.worker.request(Map.of("cmd","deactivate"));s.safetyPaused=true;s.applied=false;s.lastBuff=null;}s.reason=s.deathStopped?"DEATH_LIMIT":s.potionLow?"POTION_LOW":"BAG_FULL";return true;}
        if(s.safetyPaused){s.safetyPaused=false;s.applied=false;s.lastBuff=null;}
        return false;
    }
    private static DailyQuestController activeQuest(Slot s){for(var q:s.quests())if(q.active())return q;return null;}
    /** Remember where the slot grinds (profile daily/taThu.returnMap, else its current map/zone) and start the quest run. */
    private void scheduleNext(Slot s,java.time.LocalDateTime local){
        long now=clock.getAsLong();
        boolean legacy=Data.bool(Data.section(s.profile,"schedule"),"legacy");
        var today=local.toLocalDate();
        for(var item:DayPlan.items(s.profile)){
            boolean rest=item.kind().equals("REST");
            var date=rest&&item.start(today,zone)>now?today.minusDays(1):today;
            long at=item.start(date,zone),duration=item.minutes()*60000L;
            if(at>now||rest&&now>=at+duration)continue;
            String key=date+"/"+item.key();
            if(s.history.containsKey(key))continue;
            var q=s.quests().stream().filter(x->x.spec().prefix().equals(item.kind())).findFirst().orElseThrow();
            if(legacy&&(q==s.daily&&date.toString().equals(s.dailyDate)||q==s.taThu&&date.toString().equals(s.taThuDate)))continue;
            s.itemKey=key;
            beginQuest(s,q,"SCHEDULE");
            limits(s,q,rest?at+duration:now+duration);
            break;
        }
    }
    private void limits(Slot s,DailyQuestController q,long deadline){
        var hunt=Data.section(s.profile,"taThu");
        q.limits(Data.integer(hunt,"maxZoneTries",0,30),Data.integer(hunt,"waitMinutes",1,9),deadline);
    }
    private void beginQuest(Slot s,DailyQuestController quest,String trigger) {
        int fixed=quest==s.mainQuest||quest==s.rest?-1:Data.integer(Data.section(s.profile,quest.spec().section()),"returnMap",-1,255);
        int map=fixed>=0?fixed:((Number)s.snapshot.getOrDefault("map",-1)).intValue();
        int zone=fixed>=0?-1:((Number)s.snapshot.getOrDefault("zone",-1)).intValue();
        var band=progressionBand(s);
        if(fixed<0&&band!=null){map=band.map();zone=band.zone();}
        String today=java.time.LocalDate.ofInstant(java.time.Instant.ofEpochMilli(clock.getAsLong()),this.zone).toString();
        // A run cut short today (slot stopped, daemon restarted) left the character on a quest map: go back to the
        // original grind spot, not to wherever the quest stopped.
        boolean continuing="SCHEDULE".equals(trigger)&&!s.itemKey.isEmpty()&&s.itemKey.equals(s.pendingItem);
        if(fixed<0&&band==null&&s.pendingMap>=0&&(today.equals(s.pendingDate)||continuing)){map=s.pendingMap;zone=s.pendingZone;}
        quest.start(trigger,map,zone,clock.getAsLong());
        if(!"SCHEDULE".equals(trigger))s.itemKey="";
        limits(s,quest,Long.MAX_VALUE);
        event(s,quest.spec().prefix()+"_STARTED",Map.of("trigger",trigger));
        s.pendingMap=map;s.pendingZone=zone;s.pendingDate=today;s.pendingItem=s.itemKey;saveDaily();
    }
    /** Perform one controller action; the worker command is named like the snapshot section ("daily" / "taThu"). */
    private void runQuest(Slot s,DailyQuestController quest)throws Exception {
        long now=clock.getAsLong();
        String cmd=quest.spec().section();
        if(quest==s.mainQuest||quest==s.rest||Data.integer(Data.section(s.profile,quest.spec().section()),"returnMap",-1,255)<0) {
            var band=progressionBand(s);if(band!=null)quest.returnTo(band.map(),band.zone());
        }
        if(quest==s.mainQuest&&quest.phase()==DailyQuestController.Phase.QUESTING&&number(s.snapshot,"level",0)>=Data.integer(Data.section(s.profile,"newCharacter"),"untilLevel",2,20)) {
            s.worker.request(Map.of("cmd","mainQuest","action","stop"));quest.abort("LEVEL_REACHED",now);
        }
        var action=quest.tick(s.snapshot,now);
        s.reason=action.reason();
        switch(action.kind()) {
            case START->{
                try{s.worker.request(quest==s.mainQuest?Map.of("cmd",cmd,"action","start","school",Data.integer(Data.section(s.profile,"newCharacter"),"school",0,6)):Map.of("cmd",cmd,"action","start"));quest.started(now);}
                catch(IllegalStateException refused){quest.refused(safeError(refused),now);s.reason=quest.spec().prefix()+"_RETURNING";}
            }
            case STOP->{try{s.worker.request(Map.of("cmd",cmd,"action","stop"));}catch(IllegalStateException ignored){/* gone already */}}
            case TRAVEL->{try{s.worker.request(Map.of("cmd",cmd,"action","travel","map",action.value()));}catch(IllegalStateException retryLater){/* retried by the controller */}}
            case ZONE->{try{s.worker.request(Map.of("cmd",cmd,"action","zone","zone",action.value()));}catch(IllegalStateException retryLater){/* bounded tries */}}
            case RESUME->{
                // Today counts as run whatever the outcome, so a stalled run is not repeated all day by the schedule.
                String today=java.time.LocalDate.ofInstant(java.time.Instant.ofEpochMilli(now),zone).toString();
                if(!s.itemKey.isEmpty())today=s.itemKey.substring(0,10);
                if(quest==s.mainQuest){s.mainQuestDone=true;saveProgression();}else if(quest==s.daily){s.dailyDate=today;s.dailyResult=quest.result();}else if(quest==s.taThu){s.taThuDate=today;s.taThuResult=quest.result();}
                if(!s.itemKey.isEmpty()){
                    s.history.put(s.itemKey,quest.result());s.itemKey="";
                    while(s.history.size()>256)s.history.remove(s.history.keySet().iterator().next());
                }else if(quest==s.cave||quest==s.reputation)s.history.put(today+"/"+quest.spec().prefix()+"@manual",quest.result());
                event(s,quest.spec().prefix()+"_FINISHED",Map.of("result",quest.result()));
                s.pendingMap=-1;s.pendingZone=-1;s.pendingDate="";saveDaily();
                s.applied=false;s.lastBuff=null; // the normal path re-activates grinding on the next tick
            }
            case NONE->{}
        }
    }
    private void saveDaily() {
        Map<String,Object> out=new TreeMap<>();
        for(Slot s:slots.values()) {
            if(s.dailyDate.isEmpty()&&s.taThuDate.isEmpty()&&s.history.isEmpty()&&s.pendingMap<0)continue;
            Map<String,Object> row=new LinkedHashMap<>();row.put("items",s.history);row.put("date",s.dailyDate);row.put("result",s.dailyResult);
            if(!s.taThuDate.isEmpty()){row.put("taThuDate",s.taThuDate);row.put("taThuResult",s.taThuResult);}
            if(s.pendingMap>=0){row.put("pendingDate",s.pendingDate);row.put("pendingItem",s.pendingItem);row.put("returnMap",s.pendingMap);row.put("returnZone",s.pendingZone);}
            out.put(s.id,row);
        }
        try{Data.save(root.resolve("daily.json"),Json.write(out));}catch(java.io.IOException ignored){/* advisory */}
    }
    /** Dashboard action: start or stop today's quests on a running GRINDER slot. */
    public synchronized Map<String,Object> daily(String id,String action)throws Exception {return activity(id,"daily",action);}
    public synchronized Map<String,Object> activity(String id,String section,String action)throws Exception {
        Slot slot=required(id);
        var q=switch(section){case "daily"->slot.daily;case "cave"->slot.cave;case "reputation"->slot.reputation;default->throw new IllegalArgumentException("INVALID_ACTIVITY");};
        Slot s=required(id);
        switch(action) {
            case "start"->{
                if(!"GRINDER".equals(s.profile.get("role")))throw new IllegalStateException(q.spec().prefix()+"_GRINDER_ONLY");
                if(s.appControl)throw new IllegalStateException("APP_CONTROL_ACTIVE");
                if(s.deathStopped)throw new IllegalStateException("DEATH_LIMIT");
                if(s.progressionMap>=0)throw new IllegalStateException("TRAVEL_IN_PROGRESS");
                if(s.bagFull)throw new IllegalStateException("BAG_FULL");
                if(!s.desired||s.worker==null||s.state!=State.RUNNING||!Boolean.TRUE.equals(s.snapshot.get("inGame")))throw new IllegalStateException("DAILY_REQUIRES_RUNNING_SLOT");
                if(s.snapshot.get("automation") instanceof Map<?,?> a&&Boolean.TRUE.equals(a.get("busy")))throw new IllegalStateException("ITEM_ACTION_PENDING");
                if(activeQuest(s)!=null)throw new IllegalStateException("QUEST_ALREADY_RUNNING");
                beginQuest(s,q,"MANUAL");
            }
            case "stop"->stopQuest(s,q);
            default->throw new IllegalArgumentException("UNSUPPORTED_DAILY_ACTION");
        }
        return q==s.daily?dailyStatus(s):q.status();
    }
    /** Dashboard action: start or stop the Tà Thú hunt on a running GRINDER slot. */
    public synchronized Map<String,Object> taThu(String id,String action)throws Exception {
        Slot s=required(id);
        switch(action) {
            case "start"->{
                if(!"GRINDER".equals(s.profile.get("role")))throw new IllegalStateException("TA_THU_GRINDER_ONLY");
                if(s.appControl)throw new IllegalStateException("APP_CONTROL_ACTIVE");
                if(s.deathStopped)throw new IllegalStateException("DEATH_LIMIT");
                if(s.progressionMap>=0)throw new IllegalStateException("TRAVEL_IN_PROGRESS");
                if(s.bagFull)throw new IllegalStateException("BAG_FULL");
                if(!s.desired||s.worker==null||s.state!=State.RUNNING||!Boolean.TRUE.equals(s.snapshot.get("inGame")))throw new IllegalStateException("TA_THU_REQUIRES_RUNNING_SLOT");
                if(s.snapshot.get("automation") instanceof Map<?,?> a&&Boolean.TRUE.equals(a.get("busy")))throw new IllegalStateException("ITEM_ACTION_PENDING");
                if(activeQuest(s)!=null)throw new IllegalStateException("QUEST_ALREADY_RUNNING");
                beginQuest(s,s.taThu,"MANUAL");
            }
            case "stop"->stopQuest(s,s.taThu);
            default->throw new IllegalArgumentException("UNSUPPORTED_TA_THU_ACTION");
        }
        return questStatus(s,s.taThu,s.taThuDate,s.taThuResult);
    }
    /** Dashboard action: start or stop automatic upgrading on a running slot (in village). */
    public synchronized Map<String,Object> forge(String id,String action)throws Exception {
        Slot s=required(id);
        if(s.appControl)throw new IllegalStateException("APP_CONTROL_ACTIVE");
        if(!s.desired||s.worker==null||s.state!=State.RUNNING||!Boolean.TRUE.equals(s.snapshot.get("inGame")))throw new IllegalStateException("FORGE_REQUIRES_RUNNING_SLOT");
        if("start".equals(action)){
            if(activeQuest(s)!=null)throw new IllegalStateException("QUEST_ALREADY_RUNNING");
            if(s.snapshot.get("automation") instanceof Map<?,?> a&&Boolean.TRUE.equals(a.get("busy")))throw new IllegalStateException("ITEM_ACTION_PENDING");
            var result=Data.map(ProcessWorker.result(s.worker.request(Map.of("cmd","forge","action","start"))));
            s.forging=true;
            return result;
        }
        if("stop".equals(action))return Data.map(ProcessWorker.result(s.worker.request(Map.of("cmd","forge","action","stop"))));
        throw new IllegalArgumentException("UNSUPPORTED_FORGE_ACTION");
    }
    private void stopQuest(Slot s,DailyQuestController q)throws Exception{
        if(q.phase()==DailyQuestController.Phase.QUESTING&&s.worker!=null)
            s.worker.request(Map.of("cmd",q.spec().section(),"action","stop"));
        q.stop(clock.getAsLong());
    }
    private Map<String,Object> dailyStatus(Slot s){return questStatus(s,s.daily,s.dailyDate,s.dailyResult);}
    private Map<String,Object> questStatus(Slot s,DailyQuestController quest,String lastDate,String lastResult) {
        Map<String,Object> out=new LinkedHashMap<>(quest.status());
        var cfg=Data.section(s.profile,quest.spec().section());
        out.put("schedule",Data.bool(cfg,"schedule"));out.put("time",Data.str(cfg,"time"));
        out.put("lastDate",lastDate);out.put("lastResult",lastResult);
        return out;
    }
    /**
     * Once per run, after login, copy the server's map/item names from the client's own RMS caches into
     * catalog/SERVER.json. Best effort: a missing or half-written cache is retried later and never affects the slot.
     */
    private void importCatalog(Slot s) {
        if(s.catalogDone||s.worker==null||clock.getAsLong()<s.catalogRetryAt)return;
        java.nio.file.Path suite=s.worker.rmsSuite();
        if(suite==null){s.catalogDone=true;return;}
        try {
            var catalog=GameCatalog.fromRms(suite,Data.str(Data.section(s.profile,"account"),"server"));
            GameCatalog.save(root,catalog);
            s.catalogVersion=((Number)catalog.get("mapVersion")).intValue();
            s.catalogDone=true;
        }catch(Exception notYet){s.catalogRetryAt=clock.getAsLong()+30_000;}
    }
    /** Map/item names for a server, as JSON text; CATALOG_NOT_AVAILABLE until a slot of that server has logged in once. */
    String atlas(String server)throws Exception{requireServer(server);return atlas.json(server);}
    public String catalog(String server)throws Exception {
        if(!serverNames.contains(server))throw new IllegalArgumentException("SERVER_NOT_IN_CATALOG");
        return GameCatalog.load(root,server);
    }
    private void coordinate(Slot s)throws Exception {
        Map<String,SharedTargets.Peer> peers=new TreeMap<>();
        for(Slot peer:slots.values())peers.put(peer.id,new SharedTargets.Peer(peer.profile,peer.snapshot,peer.observedAt,peer.desired&&peer.worker!=null&&peer.worker.alive()));
        long now=clock.getAsLong();
        var hints=SharedTargets.resolveAll(s.id,s.profile,peers,now);
        for(var hint:hints)if(Boolean.TRUE.equals(hint.get("available"))) {
            String source=Data.str(hint,"sourceSlot"),route=hint.get("map")+":"+hint.get("zone");
            hint.put("stable",route.equals(routeKeys.get(source))&&now-routeSince.getOrDefault(source,now)>=1500&&!Boolean.TRUE.equals(slots.get(source).snapshot.get("travelActive")));
            hint.put("assigned",s.id.equals(targetOwners.get(source)));
        }
        // Keep the legacy single-target command shape for older worker fixtures.
        var hint=hints.isEmpty()?Map.<String,Object>of("managed",false,"available",false,"reason","EXTERNAL_TARGET"):hints.get(0);
        s.worker.request(Map.of("cmd","coordination","target",hint,"targets",hints,"home",s.homeAnchor,"buffEffects",buffEffects(Data.str(Data.section(s.profile,"account"),"server"))));
    }
    private final Map<String,Map<String,Object>> buffEffects=new HashMap<>();
    /** Learned skill → effect bindings per server, persisted next to the catalog so restarts need not re-learn them. */
    private Map<String,Object> buffEffects(String server) {
        return buffEffects.computeIfAbsent(server,k->{
            try {
                java.nio.file.Path f=root.resolve("catalog").resolve(k.replace(' ','_')+"-buff-effects.json");
                if(java.nio.file.Files.exists(f)){var m=Data.object(java.nio.file.Files.readString(f));if(k.equals(m.get("server")))return new TreeMap<>(Data.section(m,"bindings"));}
            }catch(Exception corrupt){/* re-learned */}
            return new TreeMap<>();
        });
    }
    private void learnBuffEffects(Slot s) {
        if(!(s.snapshot.get("buffEffectBindings") instanceof Map<?,?> learned)||learned.isEmpty())return;
        String server=Data.str(Data.section(s.profile,"account"),"server");
        var known=buffEffects(server);boolean changed=false;
        for(var e:learned.entrySet()) {
            String skill=String.valueOf(e.getKey());
            if(!skill.matches("[0-9]{1,5}")||!(e.getValue() instanceof Number template)||template.longValue()<0||template.longValue()>255)continue;
            if(!known.containsKey(skill)){known.put(skill,template.longValue());changed=true;}
        }
        if(changed)try{GameCatalog.file(root,server);Data.save(root.resolve("catalog").resolve(server.replace(' ','_')+"-buff-effects.json"),Json.write(Map.of("schemaVersion",1,"server",server,"bindings",known)));}
        catch(Exception ignored){/* kept in memory */}
    }
    private boolean hasFan(Slot s){return slots.values().stream().anyMatch(f->f.desired&&!f.appControl&&Boolean.TRUE.equals(f.snapshot.get("inGame"))&&Boolean.TRUE.equals(f.snapshot.get("buffEnabled"))&&"BUFFER".equals(f.profile.get("role"))&&(Profiles.targetSlots(f.profile).contains(s.id)||s.id.equals(Data.section(f.profile,"party").get("leaderSlot"))));}
    public synchronized Map<String,Object> mapProposal(String server,Map<String,Object> request)throws Exception{requireServer(server);return mapStats.propose(server,request);}
    public synchronized Map<String,Object> chooseSchool(String id,int school)throws Exception {
        var s=required(id);if(!s.schoolWaiting||!s.desired||s.worker==null||s.appControl)throw new IllegalStateException("SCHOOL_SELECTION_NOT_WAITING");
        if(school<1||school>6)throw new IllegalArgumentException("INVALID_SCHOOL");var p=Data.copy(s.profile);Data.section(p,"newCharacter").put("school",school);save(id,p);s.schoolWaiting=false;s.mainQuestDone=false;event(s,"SCHOOL_SELECTED",Map.of("school",school));return Map.of("selected",school);
    }
    private Path pointsFile(String server){requireServer(server);return root.resolve("catalog").resolve(server.replace(' ','_')+"-potential-templates.json");}
    public synchronized Map<String,Object> pointTemplate(String server,int school)throws Exception {
        if(school<0||school>6)throw new IllegalArgumentException("INVALID_SCHOOL");Path file=pointsFile(server);var all=Files.exists(file)?Data.object(Files.readString(file)):Map.<String,Object>of();
        return all.get(Integer.toString(school)) instanceof Map<?,?> row?Data.copy(Data.map(row)):Map.of("str",0,"agi",0,"vit",0,"chakra",0);
    }
    public synchronized Map<String,Object> savePointTemplate(String server,int school,Map<String,Object> plan)throws Exception {
        if(school<0||school>6||!plan.keySet().equals(Set.of("str","agi","vit","chakra")))throw new IllegalArgumentException("POTENTIAL_PLAN_REQUIRED");int sum=0;for(String key:plan.keySet())sum+=Data.integer(plan,key,0,100);if(sum==0)throw new IllegalArgumentException("POTENTIAL_PLAN_REQUIRED");
        Path file=pointsFile(server);var all=Files.exists(file)?Data.object(Files.readString(file)):new LinkedHashMap<String,Object>();all.put(Integer.toString(school),Data.copy(plan));Data.save(file,nso.poc.common.Json.write(all));return Data.copy(plan);
    }
    public synchronized Map<String,Object> mapStats(String server)throws Exception{requireServer(server);return mapStats.summary(server);}
    private void requireServer(String server){if(!serverNames.contains(server))throw new IllegalArgumentException("UNKNOWN_SERVER");}
    private Path progressionTemplateFile(String server)throws Exception{requireServer(server);GameCatalog.file(root,server);return root.resolve("catalog").resolve(server.replace(' ','_')+"-progression.json");}
    public synchronized Map<String,Object> progressionTemplate(String server)throws Exception {
        Path file=progressionTemplateFile(server);return Files.exists(file)?validateProgressionTemplate(Data.object(Files.readString(file))):Map.of("enabled",false,"bands",List.of(),"checkEverySeconds",60);
    }
    private static Map<String,Object> validateProgressionTemplate(Map<String,Object> cfg) {
        if(!cfg.keySet().equals(Set.of("enabled","bands","checkEverySeconds")))throw new IllegalArgumentException("PROGRESSION_BAND_INVALID");
        Data.bool(cfg,"enabled");Data.integer(cfg,"checkEverySeconds",1,3600);Progression.bands(cfg);return Data.copy(cfg);
    }
    public synchronized Map<String,Object> saveProgressionTemplate(String server,Map<String,Object> cfg)throws Exception {
        var checked=validateProgressionTemplate(cfg);Data.save(progressionTemplateFile(server),Json.write(checked));return checked;
    }
    private Map<String,Object> effectiveProfile(Slot s) {
        Map<String,Object> profile=Data.copy(s.profile),party=Data.section(profile,"party");
        if(!s.effectiveGroup.isEmpty())Data.section(profile,"network").put("group",s.effectiveGroup);
        String leaderId=Data.str(party,"leaderSlot");Slot leader=slots.get(leaderId);
        if(leader!=null&&Data.str(party,"leaderName").isBlank())party.put("leaderName",Objects.toString(leader.snapshot.get("characterName"),""));
        return profile;
    }
    private void interruptQuests(Slot s,String result) {
        for(var quest:s.quests())if(quest.active())event(s,quest.spec().prefix()+"_FINISHED",Map.of("result",quest.result().isEmpty()?result:quest.result()));
    }
    private void event(Slot s,String code,Map<String,Object> detail){
        var event=events.add(s.id,clock.getAsLong(),code,detail);s.eventVersion++;
        if("BAG_FULL".equals(code)&&"CONTINUE".equals(Data.section(s.profile,"support").get("onBagFull")))return;
        eventSink.accept(s.id,event,Objects.toString(s.snapshot.get("characterName"),Data.str(Data.section(s.profile,"account"),"characterName")));
    }
    private void observeEvents(Slot s) {
        long spent=s.snapshot.get("pointsSpent") instanceof Number n?n.longValue():0;
        if(spent>s.lastPointsSpent)event(s,"POINTS_SPENT",Map.of("points",spent-s.lastPointsSpent));s.lastPointsSpent=spent;
        // An unacknowledged allocation pauses only that kind of point for this worker; grinding goes on.
        if(s.snapshot.get("pointsPaused") instanceof List<?> paused)for(Object code:paused)
            if(code instanceof String c&&c.matches("[A-Z_]{1,40}")&&s.pointsPaused.add(c))event(s,"POINTS_PAUSED",Map.of("error",c));
        if(s.snapshot.get("hp") instanceof Number n) {
            int hp=n.intValue();
            if(s.lastHp!=null&&hp<s.lastHp&&"BUFFER".equals(s.profile.get("role"))){
                var detail=new LinkedHashMap<String,Object>(position(s));detail.put("from",s.lastHp);detail.put("to",hp);
                detail.put("trigger",s.snapshot.getOrDefault("hpPressure","UNKNOWN"));
                event(s,"FAN_HP_LOSS",detail);
            }
            if(s.lastHp!=null&&s.lastHp>0&&hp<=0){s.deathCount++;s.deaths.died(clock.getAsLong());event(s,"DIED",position(s));}
            if(s.lastHp!=null&&s.lastHp<=0&&hp>0){s.villageVisit=true;event(s,"REVIVED",position(s));}
            if(hp<=0){if(s.deadSince<0)s.deadSince=clock.getAsLong();}
            else{s.deadSince=-1;s.reviveRequestedAt=-1;s.reviveFailed=false;}
            s.lastHp=hp;
        }
        if(s.snapshot.get("level") instanceof Number n) {
            if(s.lastLevel!=null&&n.intValue()>s.lastLevel)event(s,"LEVEL_UP",Map.of("level",n.intValue()));
            s.lastLevel=n.intValue();
        }
    }
    private static Map<String,Object> position(Slot s){return Map.of("map",number(s.snapshot,"map",-1),"zone",number(s.snapshot,"zone",-1));}
    private static int number(Map<String,Object> m,String k,int fallback){return m.get(k) instanceof Number n?n.intValue():fallback;}
    public synchronized List<Map<String,Object>> events(String id,long since){required(id);return events.since(id,since);}
    private void fail(Slot s,String error){
        String transport=s.worker==null?null:s.worker.networkFailure();
        if(transport!=null)error=TERMINAL.contains(transport)?transport:"PROXY_FAILURE";
        // A dropped reply can mean the server already spent the materials. Never replay on reconnect.
        if(s.forging){error="FORGE_DISCONNECTED";s.forging=false;}
        s.reason="";
        event(s,"DISCONNECTED",Map.of("error",error));
        if(error.startsWith("PROXY_"))event(s,error,Map.of());
        try{
            if(s.worker!=null){
                s.worker.close();
                if(s.worker.alive()){
                    s.desired=false;
                    s.state=State.ERROR;
                    s.error="STOP_FAILED";interruptQuests(s,"ERROR_STOP_FAILED");s.quests().forEach(DailyQuestController::reset);s.itemKey="";event(s,"ERROR",Map.of("error",s.error));
                    return;
                }
            }
        }catch(Exception e){
            s.desired=false;
            s.state=State.ERROR;
            s.error="STOP_FAILED";interruptQuests(s,"ERROR_STOP_FAILED");s.quests().forEach(DailyQuestController::reset);s.itemKey="";event(s,"ERROR",Map.of("error",s.error));
            return;
        }
        s.worker=null;
        // Read the dying worker's own login text before the snapshot is dropped: it is fresh for this attempt only.
        String alert=Objects.toString(s.snapshot.get("loginMessage"),""),phase=Objects.toString(s.snapshot.get("loginPhase"),"");
        long loginWait=CONNECTIVITY.contains(error)?loginWaitMs(alert):0;
        if(CONNECTIVITY.contains(error))diagnose(s,error,phase,alert);
        s.lastHp=null;s.lastLevel=null;s.selfVillageRequests=0;s.selfReviveFailed=false;s.safetyPaused=false;s.deadSince=-1;s.reviveRequestedAt=-1;s.reviveFailed=false;
        s.snapshot=Map.of();
        s.applied=false;
        s.lastBuff=null;
        s.connectedSince=0;
        s.rates.add(clock.getAsLong(),Map.of());s.progression.resetObservation();mapStats.end(s.id);
        s.error=error;s.accounted=-1;
        if("PROXY_DOWN".equals(transport)&&error.equals(transport)&&failover(s))return;
        boolean autoReconnect=Data.bool(Data.section(s.profile,"support"),"autoReconnect");
        if("MAINTENANCE".equals(error)&&autoReconnect) {
            long now=clock.getAsLong();
            if(s.maintenanceSince<0)event(s,"MAINTENANCE_STARTED",Map.of());
            if(s.maintenanceSince<0||s.outage){if(s.maintenanceSince<0)s.maintenanceSince=now;s.outage=false;}
            if(now-s.maintenanceSince<=MAINTENANCE_MAX_MS) {
                s.reason="WAITING_MAINTENANCE";s.state=State.RECONNECTING;s.nextRetry=now+MAINTENANCE_RETRY_MS;s.reconnects++;return;
            }
            error="MAINTENANCE_TOO_LONG";s.error=error;
        }
        // Fast budget spent on unexplained connection failures, or already waiting out maintenance: keep trying slowly.
        if(CONNECTIVITY.contains(error)&&autoReconnect&&("SERVER_BUSY".equals(error)||s.retries>=5||s.maintenanceSince>=0)) {
            long now=clock.getAsLong();
            if(s.maintenanceSince<0){s.maintenanceSince=now;s.outage=true;event(s,"SERVER_UNREACHABLE_STARTED",Map.of("error",error));}
            if(now-s.maintenanceSince<=MAINTENANCE_MAX_MS) {
                s.reason=s.outage?"WAITING_SERVER":"WAITING_MAINTENANCE";s.state=State.RECONNECTING;
                s.nextRetry=now+Math.max(MAINTENANCE_RETRY_MS,loginWait);s.reconnects++;return;
            }
            error=s.outage?"SERVER_UNREACHABLE_TOO_LONG":"MAINTENANCE_TOO_LONG";s.error=error;
        }
        if(error.endsWith("_TOO_LONG")||TERMINAL.contains(error)||!Data.bool(Data.section(s.profile,"support"),"autoReconnect")||s.retries>=5){
            s.appControl=false;
            interruptQuests(s,"ERROR_"+error);s.quests().forEach(DailyQuestController::reset);s.itemKey="";
            s.desired=false;
            s.state=State.ERROR;
            event(s,"ERROR",Map.of("error",s.error));
            if(error.endsWith("_TOO_LONG"))event(s,error,Map.of());
            saveRunning();
            return;
        }
        long backoff=Math.min(60_000,1000L<<++s.retries);
        // A refused login (account still online elsewhere, server busy) is retried, but never sooner than 30 s,
        // so the daemon does not hammer the login server.
        if("LOGIN_REJECTED".equals(error))backoff=Math.max(LOGIN_REJECTED_RETRY_MS,backoff);
        // The game asked for a pause before logging in again: honour it instead of being refused once more.
        backoff=Math.max(backoff,loginWait);
        s.nextRetry=clock.getAsLong()+backoff;
        s.reconnects++;
        s.state=State.RECONNECTING;
    }
    /** "Vui lòng chờ 30 giây", "đợi 2 phút", "thử lại sau 15s" → that wait plus 2 s, capped; 0 when the text asks for none. */
    static long loginWaitMs(String text) {
        if(text==null||text.isBlank())return 0;
        String normalized=java.text.Normalizer.normalize(text,java.text.Normalizer.Form.NFD).replaceAll("\\p{M}+","").toLowerCase(Locale.ROOT).replace('đ','d');
        var m=LOGIN_WAIT.matcher(normalized);
        if(!m.find())return 0;
        long n=Long.parseLong(m.group(1));
        long ms=(m.group(2).startsWith("p")?n*60_000L:n*1000L)+2000;
        return n<=0?0:Math.min(LOGIN_WAIT_MAX_MS,ms);
    }
    private void diagnose(Slot s,String error,String phase,String alert) {
        var account=Data.section(s.profile,"account");
        String at=java.time.Instant.ofEpochMilli(clock.getAsLong()).atZone(zone).toOffsetDateTime().toString();
        diagnostics.record(s.id,at,error,phase,s.retries,alert,List.of(Data.str(account,"username"),Data.str(account,"characterName")));
    }
    private static String safeError(Exception e){
        String s=e.getMessage();
        return s!=null&&s.matches("[A-Z][A-Z0-9_]{0,60}")?s:"WORKER_IO_ERROR";
    }
    public synchronized List<Object> statuses(){
        List<Object> out=new ArrayList<>();
        for(Slot s:slots.values()){
            Map<String,Object> row=new LinkedHashMap<>();
            row.put("id",s.id);
            row.put("owner",Objects.toString(s.profile.get("owner"),""));
            row.put("mod",Data.str(Data.section(s.profile,"game"),"mod"));
            row.put("accountRef",Data.str(Data.section(s.profile,"account"),"accountRef"));
            row.put("state",s.state.name());
            row.put("desired",s.desired);
            row.put("appControl",s.appControl);
            row.put("role",s.profile.get("role"));
            row.put("server",Data.section(s.profile,"account").get("server"));
            row.put("network",Data.section(s.profile,"network").get("group"));row.put("effectiveGroup",group(s));row.put("restUntil",s.restUntil);row.put("eventVersion",s.eventVersion);row.put("deathLimitReached",s.deathLimitNotified);
            row.put("reason",s.reason);
            row.put("error",s.error);if(!s.loginMessage.isEmpty())row.put("loginMessage",s.loginMessage);
            row.put("retries",s.retries);
            row.put("bagFull",s.bagFull);row.put("deathsLastHour",s.deaths.count(clock.getAsLong()));row.put("grindStopped",s.deathStopped);
            row.put("nextRetry",s.state==State.RECONNECTING?s.nextRetry:0);
            row.put("retryInMs",s.state==State.RECONNECTING?Math.max(0,s.nextRetry-clock.getAsLong()):0);
            row.put("uptimeSeconds",s.desired?(clock.getAsLong()-s.started)/1000:0);
            row.put("connectedSeconds",s.desired&&s.connectedSince>0?(clock.getAsLong()-s.connectedSince)/1000:0);
            row.put("reconnects",s.reconnects);
            row.put("rates",s.rates.summary(clock.getAsLong()));
            row.put("resumable",s.wasRunning&&!s.desired);
            row.put("mainQuest",s.mainQuest.status());row.put("mainQuestDone",s.mainQuestDone);row.put("schoolWaiting",s.schoolWaiting);
            row.put("daily",dailyStatus(s));row.put("cave",s.cave.status());row.put("reputation",s.reputation.status());row.put("rest",s.rest.status());row.put("scheduleResults",new TreeMap<>(s.history));
            row.put("taThu",questStatus(s,s.taThu,s.taThuDate,s.taThuResult));
            row.put("snapshot",s.snapshot);
            out.add(row);
        }
        return out;
    }
    public synchronized Map<String,Object> prepareP5(String id)throws Exception {
        return prepareP5(id,null);
    }
    public synchronized Map<String,Object> prepareP5(String id,P5Policy activePolicy)throws Exception {
        Slot slot=required(id);if(slot.desired)throw new IllegalStateException("STOP_BEFORE_P5_REVIEW");Map<String,Object> selected=null;
        String name=Data.str(Data.section(slot.profile,"account"),"server");
        for(Object row:servers)if(name.equals(Data.str(Data.map(row),"name")))selected=Data.map(row);
        List<String> blocking=new ArrayList<>();
        try {LegacyBridge.validateActivation(slot.profile);}catch(IllegalArgumentException unsupported){blocking.add(unsupported.getMessage());}
        boolean credentials=secrets.has(Profiles.secretRef(slot.profile));if(!credentials)blocking.add("CREDENTIALS_REQUIRED");
        boolean operatorVerified=P5Evidence.endpointVerified(root,selected),secondary=P5Evidence.secondaryAccount(root,slot.profile);
        if(!Boolean.TRUE.equals(selected.get("verified"))&&!operatorVerified)blocking.add("SERVER_OWNERSHIP_UNVERIFIED");
        String group=Data.str(Data.section(slot.profile,"network"),"group");
        if(!group.equals("shared"))blocking.add("PROXY_GCF_NOT_READY");
        Path policyFile=root.resolve("p5-allowlist/slot-"+id+".json"),sandboxFile=root.resolve("p5-allowlist/slot-"+id+".sb");
        boolean prepared=false,approved=false;P5Policy policy=activePolicy;
        // A diagnostic/preflight request must never revoke or renew a previously approved window.
        if(policy==null&&Files.exists(policyFile)) {
            P5Policy stored=P5Policy.read(policyFile);
            if(Data.bool(stored.data(),"approved"))policy=stored;
        }
        try {
            if(policy==null){policy=P5Policy.prepare(id,slot.profile,selected);policy.save(policyFile);}
            Data.save(sandboxFile,policy.osSandbox());prepared=true;
            try{policy.requireApproved();approved=true;policy.checkProfile(slot.profile);}
            catch(IllegalArgumentException|IllegalStateException denied){if(!blocking.contains(denied.getMessage()))blocking.add(denied.getMessage());}
        }
        catch(IllegalArgumentException unsupported){blocking.add("P5_DIRECT_LITERAL_ENDPOINT_REQUIRED");}
        if(!prepared)blocking.add("P5_NETWORK_APPROVAL_REQUIRED");
        boolean secondaryRequired=!approved||policy.profileApprovalRequired();
        if(secondaryRequired&&!secondary)blocking.add("SECONDARY_ACCOUNT_CONFIRMATION_REQUIRED");
        Map<String,Object> result=new LinkedHashMap<>();result.put("schemaVersion",1);result.put("slot",id);
        result.put("status",approved?(activePolicy!=null&&blocking.isEmpty()?"P5_READY":"NETWORK_APPROVED"):"AWAITING_P5_DECISION");
        result.put("networkEnabled",activePolicy!=null&&approved&&blocking.isEmpty());result.put("networkApprovalActive",approved);
        result.put("profileApprovalRequired",policy==null||policy.profileApprovalRequired());result.put("requestedTransport",group);
        result.put("account",Map.of("username",Data.str(Data.section(slot.profile,"account"),"username"),
            "characterName",Data.str(Data.section(slot.profile,"account"),"characterName"),"credentialsStored",credentials));
        result.put("server",selected);result.put("endpointVerifiedByUser",operatorVerified);result.put("secondaryAccountConfirmed",secondary);
        result.put("secondaryAccountConfirmationRequired",secondaryRequired);
        result.put("role",slot.profile.get("role"));result.put("allowlistPrepared",prepared);
        if(prepared){result.put("policyFile",policyFile.toString());result.put("sandboxFile",sandboxFile.toString());}
        result.put("profileSha256",HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest(Json.write(slot.profile).getBytes(java.nio.charset.StandardCharsets.UTF_8))));
        result.put("networkPolicy",approved?"fixed-endpoint-relay; worker-INET-deny":"deny-all");
        if(approved)result.put("expiresAt",policy.deadline().toString());
        result.put("gameSha256",nso.poc.launcher.NsoPoc.PINNED.get("game.jar"));
        result.put("blocking",blocking);result.put("firstRun",Map.of("maxSlots",1,"operatorSupervised",true,"durationMinutes",60));
        result.put("review",List.of("Confirm exact server/host/port and a secondary test account","Install and locally validate OS + GCF allowlist before any live connection","Compare login, selected character, skill list and actual effects; keep audit and stop control"));
        Path file=root.resolve("p5-review/slot-"+id+".json");result.put("reviewFile",file.toString());Data.save(file,Json.write(result));return result;
    }
    /** One row per running worker for the soak recorder; process metrics are read outside this lock. */
    public synchronized List<Map<String,Object>> metricsTargets(){
        List<Map<String,Object>> out=new ArrayList<>();
        long now=clock.getAsLong();
        for(Slot s:slots.values())if(s.desired) {
            Map<String,Object> row=new LinkedHashMap<>();
            row.put("deathCount",s.deathCount);row.put("slot",s.id);row.put("state",s.state.name());row.put("role",s.profile.get("role"));
            row.put("server",Data.section(s.profile,"account").get("server"));row.put("pid",s.worker==null?-1L:s.worker.pid());
            row.put("uptimeSeconds",(now-s.started)/1000);row.put("connectedSeconds",s.connectedSince>0?(now-s.connectedSince)/1000:0);
            row.put("reconnects",s.reconnects);row.put("retries",s.retries);
            row.put("bagFull",s.bagFull);row.put("deathsLastHour",s.deaths.count(clock.getAsLong()));row.put("grindStopped",s.deathStopped);
            row.put("nextRetry",s.state==State.RECONNECTING?s.nextRetry:0);row.put("retryInMs",s.state==State.RECONNECTING?Math.max(0,s.nextRetry-clock.getAsLong()):0);row.put("error",s.error);
            for(String k:List.of("inGame","level","exp","yen","map","zone","hp","mp","effects","buffTiming","buffCastsSent"))if(s.snapshot.containsKey(k))row.put(k,s.snapshot.get(k));
            row.put("rates",s.rates.summary(now));
            out.add(row);
        }
        return out;
    }
    public synchronized Object skills(String id){
        return required(id).snapshot.getOrDefault("skills",List.of());
    }
    synchronized Object markSale(String id,Map<String,Object> input)throws Exception{
        Slot s=required(id);
        if(s.appControl||s.state!=State.RUNNING||activeQuest(s)!=null)throw new IllegalStateException("ACTIVITY_NOT_READY");
        String key=Data.str(input,"key");
        if(!key.matches("[a-f0-9-]{36}"))throw new IllegalArgumentException("INVALID_ITEM");
        return ProcessWorker.result(runningWorker(id).request(Map.of("cmd","markSale","slot",Data.integer(input,"slot",0,127),
            "key",key,"marked",Data.bool(input,"marked"))));
    }
    Object inventory(String id)throws Exception{
        Worker worker=runningWorker(id);
        Object result=ProcessWorker.result(worker.request(Map.of("cmd","inventory")));
        if(worker!=runningWorker(id))throw new IllegalStateException("SLOT_NOT_RUNNING");
        return result;
    }
    public byte[] frame(String id)throws Exception {
        return frameFast(id);
    }
    public byte[] frameFast(String id)throws Exception {
        Worker w=frameWorker(id);
        return Base64.getDecoder().decode((String)ProcessWorker.result(w.request(Map.of("cmd","frame"))));
    }
    public synchronized boolean hasWorker(String id){
        Slot s=slots.get(id);
        return s!=null&&s.worker!=null;
    }
    private synchronized Worker frameWorker(String id){
        Slot s=required(id);
        if(s.worker==null)throw new IllegalArgumentException("FRAME_UNAVAILABLE");
        return s.worker;
    }
    private synchronized Worker runningWorker(String id){
        Slot s=required(id);
        if(s.worker==null||!s.desired)throw new IllegalStateException("SLOT_NOT_RUNNING");
        return s.worker;
    }
    public void playKey(String id,Map<String,Object> request)throws Exception {
        String key=Data.str(request,"key");
        if(!key.matches("[0-9]|UP|DOWN|LEFT|RIGHT|FIRE|SOFT1|SOFT2|STAR|POUND"))throw new IllegalArgumentException("INVALID_PLAY_KEY");
        String action=Data.str(request,"action");
        if(!"down".equals(action)&&!"up".equals(action))throw new IllegalArgumentException("INVALID_PLAY_ACTION");
        Worker w=runningWorker(id);
        if(!inputBuckets.computeIfAbsent(id,k->new RateBucket()).tryAcquire())throw new InputRateLimitException();
        w.request(Map.of("cmd","down".equals(action)?"keyDown":"keyUp","key",key));
    }
    public void playPointer(String id,Map<String,Object> request)throws Exception {
        String action=Data.str(request,"action");
        if(!"down".equals(action)&&!"move".equals(action)&&!"up".equals(action))throw new IllegalArgumentException("INVALID_PLAY_ACTION");
        int x=Data.integer(request,"x",0,4095);
        int y=Data.integer(request,"y",0,4095);
        Worker w=runningWorker(id);
        if(!inputBuckets.computeIfAbsent(id,k->new RateBucket()).tryAcquire())throw new InputRateLimitException();
        String cmd=switch(action){case "down"->"pointerDown";case "move"->"pointerDrag";default->"pointerUp";};
        w.request(Map.of("cmd",cmd,"x",x,"y",y));
    }
    public void playRelease(String id)throws Exception {
        Worker w=runningWorker(id);
        w.request(Map.of("cmd","releaseAll"));
    }
    public synchronized String ownerOf(String id){
        Slot s=slots.get(id);
        return s==null?"":Objects.toString(s.profile.get("owner"),"");
    }
    public synchronized Collection<Map<String,Object>> allProfiles(){
        List<Map<String,Object>> out=new ArrayList<>(slots.size());
        for(Slot s:slots.values())out.add(Data.copy(s.profile));
        return out;
    }
    public synchronized void requireSlot(String id){
        required(id);
    }
    public synchronized void checkAccountEditable(String accountId){
        for(Slot s:slots.values())if(accountId.equals(Data.section(s.profile,"account").get("accountRef"))&&s.desired){
            throw new IllegalStateException("STOP_BEFORE_CHANGING_ACCOUNT");
        }
    }
    public synchronized void syncAccount(String accountId)throws Exception {
        if(accounts==null)return;
        checkAccountEditable(accountId);
        for(Slot s:slots.values())if(accountId.equals(Data.section(s.profile,"account").get("accountRef"))){
            Map<String,Object> copy=Data.copy(s.profile);
            accounts.applyToProfile(accountId,copy);
            var validated=Profiles.validate(s.id,copy,profiles(),proxies,serverNames);
            Data.save(root.resolve("profiles/"+s.id+".json"),Json.write(validated));
            s.profile=validated;
            s.progression=new Progression();s.mainQuestDone=false;
        }
    }
    public synchronized String playSlot(String modId,String accountRef,String owner)throws Exception {
        ensureOpen();
        String mod=modId==null?"":modId;
        String acc=accountRef==null?"":accountRef;
        if(!mod.isEmpty()){
            if(!fake&&!liveMode)throw new IllegalStateException("MOD_REQUIRES_LIVE_MODE");
            if(mods==null||!mods.exists(mod))throw new IllegalArgumentException("MOD_NOT_FOUND");
        }
        String id=null;
        for(int i=1;i<=16;i++){
            String cand=String.format("%02d",i);
            if(!slots.containsKey(cand)){id=cand;break;}
        }
        if(id==null)throw new IllegalStateException("NO_FREE_SLOT");
        Map<String,Object> p=Profiles.defaults(id);
        p.put("owner",owner==null?"":owner);
        Data.section(p,"game").put("mod",mod);
        if(!acc.isEmpty()){
            if(accounts==null||!accounts.exists(acc))throw new IllegalArgumentException("ACCOUNT_NOT_FOUND");
            accounts.applyToProfile(acc,p);
        }else if(fake){
            Data.section(p,"account").put("username","demo");
        }
        var validated=Profiles.validate(id,p,profiles(),proxies,serverNames);
        if(!fake)startPolicy.check(validated);
        save(id,validated);
        start(id);
        return id;
    }
    public synchronized Object app(String id,Map<String,Object> request)throws Exception {
        Slot s=required(id);
        if(s.worker==null||!s.desired||!Boolean.TRUE.equals(s.snapshot.get("inGame")))throw new IllegalStateException("APP_REQUIRES_IN_GAME");
        if(fake)throw new IllegalStateException("APP_UNAVAILABLE_IN_SIMULATION");
        if("control".equals(request.get("op"))) {
            boolean enabled=Data.bool(request,"enabled");
            Object result=ProcessWorker.result(s.worker.request(Map.of("cmd","appControl","enabled",enabled)));
            interruptQuests(s,"APP_CONTROL");
            s.progressionMap=-1;s.progression.resetObservation();s.appControl=enabled;s.applied=enabled;s.lastBuff=null;s.watchdog=false;s.quests().forEach(DailyQuestController::reset);s.itemKey="";
            s.reason=enabled?"APP_CONTROL":"WAITING_ACTIVATION";
            return result;
        }
        if(!request.isEmpty()&&!s.appControl)throw new IllegalStateException("APP_CONTROL_REQUIRED");
        return ProcessWorker.result(s.worker.request(Map.of("cmd","app","request",request)));
    }
    public synchronized void appKey(String id,Map<String,Object> request)throws Exception {
        Slot s=required(id);
        if(s.worker==null||!s.desired||!s.appControl)throw new IllegalStateException("APP_CONTROL_REQUIRED");
        String key=Data.str(request,"key");
        if(!key.matches("[0-9]|UP|DOWN|LEFT|RIGHT|FIRE|SOFT1|SOFT2|STAR|POUND"))throw new IllegalArgumentException("INVALID_APP_KEY");
        s.worker.request(Map.of("cmd","key","key",key,"holdMs",100));
    }
    public synchronized void appPointer(String id,Map<String,Object> request)throws Exception {
        Slot s=required(id);
        if(s.worker==null||!s.desired||!s.appControl)throw new IllegalStateException("APP_CONTROL_REQUIRED");
        s.worker.request(Map.of("cmd","pointer","x",Data.integer(request,"x",0,4095),"y",Data.integer(request,"y",0,4095)));
    }
    public synchronized Map<String,Object> proxies(){
        return Data.copy(new LinkedHashMap<>(proxies));
    }
    public synchronized void proxy(String id,Map<String,Object> input)throws Exception {
        Map<String,Object> p=validateProxy(id,input);
        long used=slots.values().stream().filter(s->reserved(s,id)).count();
        if(used>Data.integer(p,"maxSlots",1,64))throw new IllegalArgumentException("PROXY_CAPACITY");
        for(Slot s:slots.values())if(s.desired&&reserved(s,id))throw new IllegalArgumentException("PROXY_IN_USE");
        var updated=new TreeMap<>(proxies);
        updated.put(id,p);
        Data.save(root.resolve("proxies.json"),Json.write(updated));
        proxies.clear();
        proxies.putAll(updated);
    }
    private Map<String,Object> validateProxy(String id,Map<String,Object> input){
        if(!id.matches("proxy-[a-zA-Z0-9_-]{1,40}"))throw new IllegalArgumentException("INVALID_PROXY_ID");
        Map<String,Object> p=Data.copy(input);
        if(!Set.of("host","port","username","maxSlots").equals(p.keySet()))throw new IllegalArgumentException("INVALID_PROXY_FIELDS");
        if(!Data.str(p,"host").matches("[a-zA-Z0-9.-]{1,253}"))throw new IllegalArgumentException("INVALID_PROXY_HOST");
        Data.integer(p,"port",1,65535);
        Data.str(p,"username");
        Data.integer(p,"maxSlots",1,64);
        return p;
    }
    public synchronized void proxyCredentials(String id,char[] secret)throws Exception {
        if(!proxies.containsKey(id))throw new IllegalArgumentException("PROXY_NOT_FOUND");
        secrets.put(id,secret);
    }
    public synchronized void deleteProxy(String id)throws Exception {
        if(!proxies.containsKey(id))throw new IllegalArgumentException("PROXY_NOT_FOUND");
        for(Slot s:slots.values())if(reserved(s,id))throw new IllegalArgumentException("PROXY_IN_USE");
        var updated=new TreeMap<>(proxies);
        updated.remove(id);
        secrets.delete(id);
        Data.save(root.resolve("proxies.json"),Json.write(updated));
        proxies.remove(id);
    }
    public synchronized void expireP5(String id)throws Exception {
        Slot slot=required(id);stop(id);slot.state=State.ERROR;slot.error="P5_WINDOW_EXPIRED";event(slot,"ERROR",Map.of("error",slot.error));
    }
    private void ensureOpen(){
        if(closed)throw new IllegalStateException("DAEMON_CLOSED");
    }
    public synchronized void close()throws Exception {
        closed=true;
        Exception error=null;
        for(String id:slots.keySet())try{
            stop(id);
        }catch(Exception e){
            error=e;
        }
        if(error!=null)throw error;
    }
}
