package nso.farm;

import java.util.*;
import java.text.Normalizer;

/** Pinned PC login/skill/activation boundary; no passwords are placed in bW/RMS. */
public final class LegacyGamePort implements LoginController.Port {
    private final LegacyAccess r;
    private final SkillScheduler scheduler = new SkillScheduler();
    private final FollowController follower=new FollowController();
    private final FollowController returnNavigator=new FollowController();
    private final BuffRecovery recovery=new BuffRecovery();
    private long selfVillageRequests;
    private final BuffVisitController visit=new BuffVisitController();
    private Map<String,Object> sharedTarget=Map.of();
    private List<Map<String,Object>> sharedTargets=List.of();
    private String visitReason="DISABLED",anchorSource="";
    private List<Object> stationSettings;
    private String followReason="DISABLED";
    private long followMoves,followZoneRequests,followSettlingUntil;
    private Map<String,Object> server;
    private String selectedCharacter="",buffReason="DISABLED";
    private boolean bufferActive,grinderActive;
    private long buffCasts,reviveCasts,partyCycles,lastCastAt;
    private int lastCastSkill=-1;
    private FollowController.Target searchHome,lastSeen;
    private long lastSeenAt,gaveUpCount;
    private boolean gaveUp;
    private final Map<Integer,Long> selfDue=new HashMap<>();
    private Thread travelThread;
    private volatile String travelError="";
    final Ameji ameji;
    public LegacyGamePort(LegacyAccess reflection) { r=reflection;ameji=new Ameji(r,this); }
    void huntMob(int mob,int map)throws Exception{
        LegacyGuardAgent.require();
        if(!inGame()||mob<0||mob>=255||number("cF","W",short.class,null)!=map)throw new IllegalStateException("INVALID_HUNT");
        r.put("B","aF",int.class,null,-1);
        if(!Boolean.TRUE.equals(r.invoke("B","e",boolean.class,null,new Class<?>[]{int.class,int.class},mob,map)))throw new IllegalStateException("GRIND_ACTIVATION_REJECTED");
        grinderActive=true;
        r.invoke("B","J",void.class,r.get("B","a",type("B"),null),new Class<?>[0]);
    }
    private long tokenAt;
    private boolean caveOwned;
    public Map<String,Object> caveStatus()throws Exception{
        boolean running=type("j").isInstance(r.get("B","c",type("c"),null));
        return Map.of("running",running||tokenAt!=0,"remaining",number("aM","cY",int.class,character()),
            "score",number("aM","dr",int.class,null),"hasQuest",running);
    }
    public void startCave(Map<String,Object> profile)throws Exception{
        LegacyGuardAgent.require();
        if(!"GRINDER".equals(profile.get("role")))throw new IllegalStateException("CAVE_GRINDER_ONLY");
        if(!inGame())throw new IllegalStateException("NOT_IN_GAME");
        if(travelThread!=null&&travelThread.isAlive())throw new IllegalStateException("TRAVEL_IN_PROGRESS");
        if(party().size()>1)throw new IllegalStateException("CAVE_SOLO_ONLY");
        if((int)r.invoke("j","h",int.class,null,new Class<?>[0])<0)throw new IllegalStateException("CAVE_LEVEL_REQUIRED");
        if(number("aM","cY",int.class,character())<=0){
            if(!Data.bool(Data.section(profile,"cave"),"useToken")||tokenAt!=0)throw new IllegalStateException("CAVE_NO_TURNS");
            Object token=r.invoke("B","a",type("aT"),null,new Class<?>[]{int.class},280);
            if(token==null)throw new IllegalStateException("CAVE_NO_TOKEN");
            deactivate();tokenAt=System.currentTimeMillis();
            service("F",new Class<?>[]{int.class},number("aT","eQ",int.class,token));return;
        }
        deactivate();
        r.put("B","aF",int.class,null,-1);
        synchronized(type("B")){
            Object task=r.get("B","a",type("j"),null);
            r.put("j","M",boolean.class,null,false);r.put("j","N",boolean.class,null,true);
            r.invoke("j","J",void.class,task,new Class<?>[0]);
            r.invoke("B","a",void.class,null,new Class<?>[]{type("c")},task);
            caveOwned=true;
        }
        r.invoke("B","J",void.class,r.get("B","a",type("B"),null),new Class<?>[0]);
    }
    boolean tickCave(Map<String,Object> profile,long now)throws Exception{
        if(tokenAt!=0){
            if(number("aM","cY",int.class,character())>0)startCave(profile);
            return true;
        }
        if(!caveOwned)return false;
        if(!type("j").isInstance(r.get("B","c",type("c"),null))){stopCave();return false;}
        return true;
    }
    void stopCave()throws Exception{
        tokenAt=0;
        if(!caveOwned)return;
        synchronized(type("B")){
            if(type("j").isInstance(r.get("B","c",type("c"),null)))r.put("B","c",type("c"),null,null);
            r.put("j","N",boolean.class,null,false);caveOwned=false;
        }
    }
    private Class<?> type(String s)throws Exception{return r.type(s);}
    private Object singleton(String owner)throws Exception{return r.invoke(owner,"a",type(owner),null,new Class<?>[0]);}
    private Object character()throws Exception{return r.invoke("aM","f",type("aM"),null,new Class<?>[0]);}
    private int number(String owner,String field,Class<?> type,Object o)throws Exception{return ((Number)r.get(owner,field,type,o)).intValue();}
    private void service(String method,Class<?>[] parameters,Object... args)throws Exception{
        r.invoke("bK",method,void.class,singleton("bK"),parameters,args);
    }
    public void preflight()throws Exception {
        r.method("bK","b",void.class,String.class,String.class,String.class);
        r.method("bK","J",void.class,String.class); // J(int) is unrelated: character selection uses J(String).
        r.method("bK","di",void.class);r.field("a","e",boolean.class);
        r.method("bK","G",void.class,int.class);r.method("bK","dp",void.class);r.method("bK","X",void.class,int.class);
        r.method("bB","t",int.class,int.class);r.method("B","e",boolean.class,int.class,int.class);
        r.field("aM","a",type("be"));r.field("aM","y",type("cu"));r.field("bt","n",String.class);
        r.field("bj","a",type("bt"));r.field("bj","a",java.lang.reflect.Array.newInstance(type("bk"),0).getClass());r.field("bk","a",type("bs"));r.field("bk","E",int.class);r.field("bs","n",String.class);r.field("bj","aH",long.class);r.field("bj","cm",boolean.class);
        r.field("bg","a",String.class);r.field("B","G",long.class);
        type("ab").getConstructor(int.class);type("aa").getDeclaredConstructor(int.class);r.method("cF","r",boolean.class,int.class);
        r.method("aM","h",boolean.class,int.class,int.class);
        r.method("bP","b",type("cD"),int.class);r.field("aM","co",int.class);
    }
    // Desktop reconnect must not rewrite the current server or delete the player's RMS.
    void pinCurrentServer(Map<String,Object> selected)throws Exception {
        server=Data.copy(selected);
        checkServerPin();
    }
    void resetDesktopAttempt()throws Exception{
        LegacyGuardAgent.require();checkServerPin();
        r.invoke("bD","cU",void.class,singleton("bD"),new Class<?>[0]);
    }
    void prepareDesktopLogin()throws Exception{
        LegacyGuardAgent.require();checkServerPin();
        r.invoke("bB","ay",void.class,null,new Class<?>[0]);
        r.put("bA","cu",boolean.class,null,true);
    }
    void restoreFanAnchor(Map<String,Object> profile,Map<String,Object> anchor){
        coordination(profile,Map.of(),anchor,List.of());
        recovery.returnHome();
    }
    long villageRequests(){return selfVillageRequests;}
    void releaseDesktopLogin(){selectedCharacter="";server=null;}
    public void configureServer(Map<String,Object> selected)throws Exception {
        server=Data.copy(selected);
        if(server.containsKey("position"))r.invoke("bG","c",void.class,null,new Class<?>[]{String.class,int.class},"indServer",Data.integer(server,"position",0,31));
        r.put("nso.GameMidlet","a",String.class,null,Data.str(server,"host"));
        r.put("nso.GameMidlet","a",int.class,null,Data.integer(server,"port",1,65535));
        r.put("nso.GameMidlet","b",byte.class,null,(byte)Data.integer(server,"index",0,127));
        r.put("B","aC",boolean.class,null,false); // daemon owns reconnect, never the legacy loop
        r.invoke("bB","ay",void.class,null,new Class<?>[0]);
        r.put("bA","cu",boolean.class,null,true);
        // Remove stale legacy passwords; the adapter only sends credentials directly to the packet API.
        try { javax.microedition.rms.RecordStore.deleteRecordStore("vjpass"); }
        catch(Exception absent) { if(!(absent instanceof javax.microedition.rms.RecordStoreNotFoundException))throw absent; }
        r.put("bW","o",String.class,null,"");r.put("bW","w",String.class,null,"");
    }
    public void connect()throws Exception {
        if(server==null)throw new IllegalStateException("CONFIGURE_REQUIRED");
        LegacyGuardAgent.require();checkServerPin();
        r.put("bA","ct",boolean.class,null,false);r.put("a","C",int.class,null,0);r.put("a","b",String.class,null,"");
        String endpoint="socket://"+Data.str(server,"host")+":"+Data.integer(server,"port",1,65535);
        r.invoke("bD","G",void.class,singleton("bD"),new Class<?>[]{String.class},endpoint);
    }
    public boolean connected()throws Exception {
        Object session=singleton("bD");
        return r.get("bD","a",type("javax.microedition.io.SocketConnection"),session)!=null
            && r.get("bD","c",java.io.DataInputStream.class,session)!=null
            && Boolean.TRUE.equals(r.get("bD","e",boolean.class,session));
    }
    public int characterListVersion()throws Exception{return (int)r.invoke("bB","t",int.class,null,new Class<?>[]{int.class},0);}
    public int mapVersion()throws Exception{return (int)r.invoke("bB","t",int.class,null,new Class<?>[]{int.class},1);}
    public List<String> characters()throws Exception {
        String[] names=(String[])r.get("bV","bh",String[].class,singleton("bV"));
        if(names==null)return List.of();return Arrays.stream(names).filter(Objects::nonNull).filter(s->!s.isBlank()).toList();
    }
    private void checkServerPin()throws Exception {
        if(server==null||!Data.str(server,"host").equals(r.get("nso.GameMidlet","a",String.class,null))
            ||Data.integer(server,"port",1,65535)!=number("nso.GameMidlet","a",int.class,null)
            ||Data.integer(server,"index",0,127)!=number("nso.GameMidlet","b",byte.class,null))
            throw new IllegalStateException("PINNED_SERVER_CHANGED");
    }
    public void login(String username,char[] password)throws Exception {
        LegacyGuardAgent.require();
        if(!connected())throw new IllegalStateException("NOT_CONNECTED");
        checkServerPin();
        String random=(String)r.invoke("bG","f",String.class,null,new Class<?>[]{String.class},"random");
        if(random==null)r.invoke("bG","e",void.class,null,new Class<?>[]{String.class,String.class},"random",UUID.randomUUID().toString().replace("-",""));
        try {service("b",new Class<?>[]{String.class,String.class,String.class},username,new String(password),"2.5.1");}
        finally {Arrays.fill(password,'\0');}
    }
    public void selectCharacter(int index)throws Exception {
        List<String> names=characters();if(index<0||index>=names.size())throw new IllegalArgumentException("CHARACTER_NOT_FOUND");
        selectedCharacter=names.get(index);r.put("bV","hz",String.class,null,selectedCharacter);
        service("J",new Class<?>[]{String.class},selectedCharacter);
    }
    public boolean inGame()throws Exception {
        Object self=character();if(!connected()||self==null)return false;
        Object screen=r.get("a","a",type("cq"),null);
        String name=(String)r.get("aM","s",String.class,self);
        return type("bP").isInstance(screen)&&name!=null&&!name.isBlank()
            &&(selectedCharacter.isEmpty()||selectedCharacter.equals(name))&&number("aM","cB",int.class,self)>0;
    }
    public String fatalError()throws Exception {
        if(Boolean.TRUE.equals(r.get("bA","ct",boolean.class,null)))return "BAD_PASSWORD";
        String text=(String)r.get("a","b",String.class,null);
        String code=classifyError(text);
        if(code.isEmpty()&&number("a","C",int.class,null)>0)return "LOGIN_REJECTED";
        return code;
    }
    /** The client's own login/alert dialog text (shown to the player; no credentials), for diagnosing a refused login. */
    public String alertText()throws Exception {
        String text=(String)r.get("a","b",String.class,null);
        return text==null?"":text.length()>200?text.substring(0,200):text;
    }
    public static String classifyError(String text) {
        if(text==null)return "";
        String normalized=Normalizer.normalize(text,Normalizer.Form.NFD).replaceAll("\\p{M}+","").toLowerCase(Locale.ROOT).replace('đ','d');
        if(normalized.matches("(?s).*(phien ban (hien tai )?(qua cu|cu|khong con|khong ho tro|khong phu hop|moi)|cap nhat (game|phien ban|ung dung)|update (the |your )?(client|game)|outdated client|client version (is )?(old|outdated)).*"))return "CLIENT_VERSION_REJECTED";
        if(normalized.contains("bao tri")||normalized.contains("maintenance"))return "MAINTENANCE";
        if(normalized.contains("bi khoa")||normalized.contains("account locked"))return "ACCOUNT_LOCKED";
        if(normalized.contains("sai mat khau")||normalized.contains("sai tai khoan")||normalized.contains("incorrect password"))return "BAD_PASSWORD";
        if(normalized.contains("captcha")||normalized.contains("xac minh"))return "MANUAL_VERIFICATION_REQUIRED";
        if(normalized.contains("qua tai")||normalized.contains("thu lai sau")||normalized.contains("server busy")||normalized.contains("try again later"))return "SERVER_BUSY";
        return "";
    }
    public List<SkillScheduler.Skill> learnedSkills()throws Exception {
        Object self=character();if(self==null)return List.of();Object job=r.get("aM","a",type("be"),self);
        if(job==null||number("be","E",int.class,job)!=6)return List.of();
        List<SkillScheduler.Skill> out=new ArrayList<>();
        for(Object skill:r.list(r.get("aM","y",type("cu"),self))) {
            if(skill==null)continue;Object t=r.get("bj","a",type("bt"),skill);if(t==null)continue;
            int kind=number("bt","ao",int.class,t);if(kind!=2&&kind!=4)continue;
            out.add(new SkillScheduler.Skill(number("bt","B",byte.class,t)&255,number("bj","O",short.class,skill),
                Objects.toString(r.get("bt","n",String.class,t),""),kind,number("bj","fk",int.class,skill),
                number("bj","fi",int.class,skill),number("bj","dr",int.class,skill),number("bj","ds",int.class,skill),
                (long)r.get("bj","aH",long.class,skill),effectDuration(skill)));
        }
        return out;
    }
    /** Server option text identifies the duration; cooldown is never relabelled as duration. */
    static int durationOption(String label,int value) {
        String text=Normalizer.normalize(label,Normalizer.Form.NFD).replaceAll("\\p{M}+","").toLowerCase(Locale.ROOT).replace('đ','d');
        if(value<=0||!(text.contains("thoi gian tac dung")||text.contains("thoi gian hieu luc")||text.contains("duy tri"))||!text.matches(".*#\\s*(giay|s)\\b.*"))return 0;
        return (int)Math.min(Integer.MAX_VALUE,value*1000L);
    }
    private int effectDuration(Object skill)throws Exception {
        int duration=0;
        Object options=r.get("bj","a",java.lang.reflect.Array.newInstance(type("bk"),0).getClass(),skill);
        if(options!=null)for(int i=0;i<java.lang.reflect.Array.getLength(options);i++) {
            Object option=java.lang.reflect.Array.get(options,i);if(option==null)continue;
            Object template=r.get("bk","a",type("bs"),option);if(template==null)continue;
            int candidate=durationOption(Objects.toString(r.get("bs","n",String.class,template),""),number("bk","E",int.class,option));
            if(candidate>0)duration=duration==0?candidate:Math.min(duration,candidate);
        }
        return duration;
    }
    public List<Map<String,Object>> skillSnapshot()throws Exception {
        List<Map<String,Object>> out=new ArrayList<>();
        for(var s:learnedSkills()) {
            var row=new LinkedHashMap<String,Object>(Map.of("id",s.id(),"learnedId",s.learnedId(),"name",s.name(),"type",s.type(),
                "mp",s.mp(),"cooldownMs",s.cooldownMs(),"rangeX",s.rangeX(),"rangeY",s.rangeY(),"eligible",true));
            row.put("effectDurationMs",s.effectDurationMs());out.add(row);
        }
        return out;
    }
    public List<Object> visibleCharacters()throws Exception {return r.list(r.get("bP","R",type("cu"),null));}
    public List<String> visibleNames()throws Exception {
        List<String> out=new ArrayList<>();for(Object ch:visibleCharacters())if(ch!=null)out.add((String)r.get("aM","s",String.class,ch));return out;
    }
    private List<Object> party()throws Exception{return r.list(r.get("bP","L",type("cu"),null));}
    private boolean sharedFresh(long now) {
        return Boolean.TRUE.equals(sharedTarget.get("available"))&&sharedTarget.get("observedAt") instanceof Number at&&now>=at.longValue()&&now-at.longValue()<=5000;
    }
    public void buffEffects(Map<?,?> known){visit.queue.effects.load(known);}
    /**
     * A character's server effects: aM.A (cu of an). an.a:Lbp; is the template (bp.a:B id, bp.n:B type), an.bR:I the
     * start in epoch seconds, an.a:I the length in seconds (the client's constructor divides the sent milliseconds),
     * an.b:S a parameter. Remaining time is computed the way the client renders it: length - (now/1000 - start).
     */
    public List<Object> effects(Object ch)throws Exception {
        List<Object> out=new ArrayList<>();
        if(ch==null)return out;
        int now=(int)(System.currentTimeMillis()/1000L);
        for(Object effect:r.list(r.get("aM","A",type("cu"),ch))) {
            if(effect==null)continue;
            Object template=r.get("an","a",type("bp"),effect);
            if(template==null)continue;
            int start=(int)r.get("an","bR",int.class,effect),length=(int)r.get("an","a",int.class,effect);
            Map<String,Object> e=new LinkedHashMap<>();
            e.put("template",((byte)r.get("bp","a",byte.class,template))&0xFF);e.put("type",(int)(byte)r.get("bp","n",byte.class,template));
            e.put("remaining",length-(now-start));e.put("length",length);e.put("param",(int)(short)r.get("an","b",short.class,effect));
            out.add(e);
            if(out.size()==64)break;
        }
        return out;
    }
    public void coordination(Map<String,Object> profile,Map<String,Object> hint,Map<String,Object> home) {
        coordination(profile,hint,home,List.of());
    }
    public void coordination(Map<String,Object> profile,Map<String,Object> hint,Map<String,Object> home,List<?> targets) {
        List<Map<String,Object>> checked=new ArrayList<>();
        Set<String> seen=new HashSet<>();
        for(Object raw:targets) {
            var row=Data.copy(Data.map(raw));String slot=Data.str(row,"sourceSlot");
            if(!Profiles.targetSlots(profile).contains(slot)||!seen.add(slot))throw new IllegalArgumentException("BUFF_TARGET_SLOT_NOT_SELECTED");
            validateHint(profile,row,true);checked.add(row);
        }
        sharedTargets=checked;visit.queue.hints(checked);
        if(Profiles.targetSlots(profile).size()==1&&!Profiles.buffTrips(profile))sharedTarget=checked.stream()
            .filter(row->Boolean.TRUE.equals(row.get("available"))&&!Boolean.FALSE.equals(row.get("assigned"))&&!Boolean.FALSE.equals(row.get("stable")))
            .findFirst().orElse(Map.of("managed",true,"available",false));
        else if(!Profiles.targetSlots(profile).isEmpty())sharedTarget=checked.stream()
            .filter(row->Objects.equals(row.get("sourceSlot"),sharedTarget.get("sourceSlot"))&&Objects.toString(row.get("characterId"),"").equals(Objects.toString(sharedTarget.get("characterId"),""))
                &&Boolean.TRUE.equals(row.get("available"))&&!Boolean.FALSE.equals(row.get("assigned"))&&!Boolean.FALSE.equals(row.get("stable")))
            .findFirst().orElse(Map.of("managed",true,"available",false));
        validateHint(profile,hint,!Profiles.targetSlots(profile).isEmpty());
        if(Profiles.targetSlots(profile).isEmpty())sharedTarget=Data.copy(hint);
        if(sharedFresh(System.currentTimeMillis())&&sharedTarget.get("observedAt") instanceof Number at&&at.longValue()>lastSeenAt){
            lastSeenAt=at.longValue();
            lastSeen=new FollowController.Target(Data.str(sharedTarget,"name"),Data.integer(sharedTarget,"map",0,255),
                Data.integer(sharedTarget,"zone",0,127),Data.integer(sharedTarget,"selfX",0,32767),Data.integer(sharedTarget,"selfY",0,32767));
        }
        int configuredMap=((Number)Data.section(profile,"buff").getOrDefault("followMap",-1)).intValue();
        if(visit.home()==null&&!home.isEmpty()&&(!Profiles.buffTrips(profile)||configuredMap<0||Data.integer(home,"map",0,255)==configuredMap)) {
            visit.home(new FollowController.Target("home",Data.integer(home,"map",0,255),Data.integer(home,"zone",0,127),Data.integer(home,"x",0,32767),Data.integer(home,"y",0,32767)));
            anchorSource=Objects.toString(home.get("source"),"RESTORED");
        }
    }
    private void validateHint(Map<String,Object> profile,Map<String,Object> hint,boolean selected) {
        if(Boolean.TRUE.equals(hint.get("available"))) {
            if(!Data.str(Data.section(profile,"account"),"server").equals(Data.str(hint,"server")))throw new IllegalArgumentException("BUFF_TARGET_SERVER_MISMATCH");
            var buff=Data.section(profile,"buff");
            String expected="BY_NAME".equals(buff.get("target"))?Data.str(buff,"targetName"):Data.str(Data.section(profile,"party"),"leaderName");
            if(!selected&&!expected.isBlank()&&!expected.equals(Data.str(hint,"name")))throw new IllegalArgumentException("BUFF_TARGET_NAME_MISMATCH");
            Data.integer(hint,"map",0,255);Data.integer(hint,"zone",0,127);Data.integer(hint,"selfX",0,32767);Data.integer(hint,"selfY",0,32767);
            Data.integer(hint,"characterId",0,Integer.MAX_VALUE);Data.integer(hint,"hp",0,Integer.MAX_VALUE);
            Data.str(hint,"name");
            if(selected&&!Profiles.targetSlots(profile).contains(Data.str(hint,"sourceSlot")))throw new IllegalArgumentException("BUFF_TARGET_SLOT_NOT_SELECTED");
        }
    }
    private Object target(Map<String,Object> profile)throws Exception {
        var buff=Data.section(profile,"buff");boolean selected=!Profiles.targetSlots(profile).isEmpty();
        if(selected&&(!sharedFresh(System.currentTimeMillis())||!Profiles.targetSlots(profile).contains(sharedTarget.get("sourceSlot"))))return null;
        String name=selected?Data.str(sharedTarget,"name"):Data.str(buff,"targetName");Integer leader=null;
        if(!selected&&"LEADER".equals(buff.get("target"))) {
            List<Object> party=party();if(party.isEmpty())return null;
            leader=number("bg","E",int.class,party.get(0));
        }
        if(Boolean.TRUE.equals(sharedTarget.get("managed"))&&!sharedFresh(System.currentTimeMillis()))return null;
        for(Object ch:visibleCharacters())if(ch!=null&&(leader==null?name.equals(r.get("aM","s",String.class,ch)):
            leader==number("aM","cq",int.class,ch))) {
            if(Boolean.TRUE.equals(sharedTarget.get("managed"))&&
                (number("aM","cq",int.class,ch)!=((Number)sharedTarget.get("characterId")).intValue()||
                 number("cF","W",short.class,null)!=((Number)sharedTarget.get("map")).intValue()||
                 number("cF","Y",byte.class,null)!=((Number)sharedTarget.get("zone")).intValue()))continue;
            return ch;
        }
        return null;
    }
    private static void validateSelection(Object selection,List<SkillScheduler.Skill> learned,boolean self){
        if("ALL_BUFF".equals(selection))return;
        for(Object id:(List<?>)selection)if(learned.stream().noneMatch(s->(!self||s.type()==2)&&s.id()==((Number)id).intValue()))
            throw new IllegalStateException("SKILL_NOT_LEARNED");
    }
    public Map<String,Object> activate(Map<String,Object> profile,boolean enableBuff)throws Exception {return activate(profile,enableBuff,-1);}
    public Map<String,Object> activate(Map<String,Object> profile,boolean enableBuff,int requestedMap)throws Exception {
        LegacyGuardAgent.require();
        if(!inGame())throw new IllegalStateException("NOT_IN_GAME");preflight();configureParty(profile);
        if("BUFFER".equals(profile.get("role"))) {
            var cfg=Data.section(profile,"buff");
            var settings=List.of(cfg.getOrDefault("returnAfterBuff",false),cfg.getOrDefault("anchorMode","ZONE_POLE"),cfg.getOrDefault("followMap",-1),Profiles.targetSlots(profile),cfg.get("skills"));
            if(stationSettings!=null&&!stationSettings.equals(settings)){var home=visit.home();visit.reset();if(recovery.recovering()&&home!=null)visit.home(home);follower.reset();returnNavigator.reset();}
            stationSettings=settings;
            Object job=r.get("aM","a",type("be"),character());
            if(job==null||number("be","E",int.class,job)!=6)throw new IllegalStateException("FAN_CLASS_REQUIRED");
            if(Boolean.TRUE.equals(cfg.get("grindWhenIdle")))throw new IllegalArgumentException("UNSUPPORTED_IDLE_GRIND");
            var learned=learnedSkills();
            validateSelection(cfg.get("skills"),learned,false);
            if(cfg.get("perTarget") instanceof Map<?,?> overrides)
                for(Object selection:overrides.values())validateSelection(selection,learned,false);
            if(Boolean.TRUE.equals(cfg.get("selfBuff")))validateSelection(cfg.get("selfSkills"),learned,true);
            // The scheduler owns buff execution; clear every legacy task, including Tàn sát.
            r.put("B","c",type("c"),null,null);r.put("B","as",boolean.class,null,false);
            grinderActive=false;bufferActive=enableBuff;
            if(!enableBuff){scheduler.reset();buffReason="WAITING_TARGET_OR_MP";}
        }else {
            bufferActive=false;scheduler.reset();
            if(!grindActive()) {
                int targetMap=requestedMap>=0?requestedMap:Integer.getInteger("nso.farm.targetMap",-1);
                if(targetMap < -1||targetMap>255)throw new IllegalStateException("INVALID_TARGET_MAP");
                if(targetMap<0)targetMap=number("cF","W",short.class,null);
                Object accepted=r.invoke("B","e",boolean.class,null,new Class<?>[]{int.class,int.class},-1,targetMap);
                if(!Boolean.TRUE.equals(accepted))throw new IllegalStateException("GRIND_ACTIVATION_REJECTED");
                anchorAttackRange();
                r.invoke("B","J",void.class,r.get("B","a",type("B"),null),new Class<?>[0]);grinderActive=true;
            }
        }
        return Map.of("buffActive",bufferActive,"grindActive",grinderActive,"activated",true);
    }
    /**
     * The hunt only picks mobs within B.aF of the anchor (B.aD,B.aE) (c.a(aM,int,int,aM,boolean)); the client's own
     * "kts N" command sets all three from the character's position. B.aF alone (written by apply) left the anchor at
     * (0,0), the map corner, so the hunt found nothing. Anchor at the grind spot when grinding starts.
     */
    private void anchorAttackRange()throws Exception {
        Object self=character();if(self==null)throw new IllegalStateException("NOT_IN_GAME");
        r.put("B","aD",int.class,null,number("aM","ck",int.class,self));
        r.put("B","aE",int.class,null,number("aM","cl",int.class,self));
    }
    public void configureParty(Map<String,Object> profile)throws Exception {
        var party=Data.section(profile,"party");
        r.put("B","ae",boolean.class,null,Data.bool(party,"autoParty"));
        String leader="INVITE".equals(party.get("role"))?(String)r.get("aM","s",String.class,character()):Data.str(party,"leaderName");
        r.put("B","i",String.class,null,leader);
        Object members=r.get("B","g",type("cu"),null);members.getClass().getMethod("removeAllElements").invoke(members);
        for(Object name:(List<?>)party.get("members"))members.getClass().getMethod("addElement",Object.class).invoke(members,name);
    }
    public void tickParty()throws Exception {
        long before=(long)r.get("B","G",long.class,null);
        r.invoke("B","aW",void.class,null,new Class<?>[0]);
        if(before!=(long)r.get("B","G",long.class,null))partyCycles++;
    }
    /** Existing client API only: bK.di() enqueues command -9; never block on cF.iI(). */
    public Map<String,Object> returnToVillage()throws Exception {
        LegacyGuardAgent.require();
        if(!inGame())throw new IllegalStateException("NOT_IN_GAME");
        if(number("aM","cz",int.class,character())>0)throw new IllegalStateException("NOT_DEAD");
        if(travelThread!=null&&travelThread.isAlive()||Boolean.TRUE.equals(r.get("a","e",boolean.class,null)))throw new IllegalStateException("TRAVEL_IN_PROGRESS");
        r.invoke("bK","di",void.class,singleton("bK"),new Class<?>[0]);
        return Map.of("requested",true);
    }
    public Map<String,Object> travel(int map)throws Exception {
        LegacyGuardAgent.require();
        if(!inGame())throw new IllegalStateException("NOT_IN_GAME");
        if(map<0||map>255)throw new IllegalArgumentException("INVALID_TARGET_MAP");
        if(grindActive())throw new IllegalStateException("STOP_GRIND_BEFORE_TRAVEL");
        if(number("cF","W",short.class,null)==map)return Map.of("travel","ARRIVED","map",map);
        if(travelThread!=null&&travelThread.isAlive())return Map.of("travel","IN_PROGRESS","map",map);
        return startRoute("ab",map);
    }
    public Map<String,Object> huntZone(int zone)throws Exception{
        synchronized(type("B")){
            Object task=r.get("B","c",type("c"),null);
            if(!type("v").isInstance(task))return changeZone(zone);
            if(zone<0||zone>127)throw new IllegalArgumentException("INVALID_TARGET_ZONE");
            if(travelThread!=null&&travelThread.isAlive())throw new IllegalStateException("TRAVEL_IN_PROGRESS");
            // v.F() routes to c.G itself. A second aa thread would race it.
            r.put("c","G",int.class,task,zone);
            return Map.of("zone",zone);
        }
    }
    public Map<String,Object> changeZone(int zone)throws Exception {
        LegacyGuardAgent.require();if(!inGame())throw new IllegalStateException("NOT_IN_GAME");
        if(zone<0||zone>127)throw new IllegalArgumentException("INVALID_TARGET_ZONE");
        if(grindActive())throw new IllegalStateException("STOP_GRIND_BEFORE_TRAVEL");
        if(number("cF","Y",byte.class,null)==zone)return Map.of("travel","ARRIVED","zone",zone);
        if(travelThread!=null&&travelThread.isAlive())return Map.of("travel","IN_PROGRESS","zone",zone);
        return startRoute("aa",zone);
    }
    private Map<String,Object> startRoute(String owner,int destination)throws Exception {
        var constructor=type(owner).getDeclaredConstructor(int.class);constructor.setAccessible(true);
        Runnable route=(Runnable)constructor.newInstance(destination);
        travelError="";travelThread=new Thread(()->{try{route.run();}catch(Throwable failed){travelError="MAP_TRAVEL_FAILED";}},"farm-map-travel");
        travelThread.setDaemon(true);travelThread.start();return Map.of("travel","STARTED","destination",destination);
    }
    public Map<String,Object> telemetry(Map<String,Object> profile)throws Exception {
        Map<String,Object> out=new LinkedHashMap<>();out.put("buffCastsSent",buffCasts);out.put("reviveCastsSent",reviveCasts);
        out.put("partyCycles",partyCycles);out.put("lastCastAt",lastCastAt);out.put("lastCastSkillId",lastCastSkill);
        out.put("travelActive",travelThread!=null&&travelThread.isAlive());out.put("travelError",travelError);
        out.put("followGaveUpCount",gaveUpCount);out.put("followSearches",follower.searches(System.currentTimeMillis()));
        if(lastSeen!=null)out.put("lastSeenTarget",Map.of("map",lastSeen.map(),"zone",lastSeen.zone(),"at",lastSeenAt,"name",lastSeen.name()));
        out.put("followReason",followReason);out.put("followMoves",followMoves);out.put("followZoneRequests",followZoneRequests);
        List<String> members=new ArrayList<>();for(Object row:party())members.add(Objects.toString(r.get("bg","a",String.class,row),""));
        out.put("partyMembers",members);
        out.put("selfRecovering",recovery.recovering());out.put("selfReviveFailed",recovery.failed());out.put("selfVillageRequests",selfVillageRequests);
        out.put("visitPhase",visit.phase().name());out.put("visitReason",visitReason);
        out.put("sharedTargetManaged",Boolean.TRUE.equals(sharedTarget.get("managed")));
        out.put("sharedTargetAvailable",sharedFresh(System.currentTimeMillis()));
        out.put("sharedTargetSlot",Objects.toString(sharedTarget.get("sourceSlot"),""));
        out.put("remainingTargets",visit.queue.remaining());
        out.put("buffTiming",visit.queue.serverTimed()?"SERVER_EFFECTS":"CAST_ESTIMATE");
        Map<String,Object> bindings=new TreeMap<>();visit.queue.effects.bindings().forEach((skill,template)->bindings.put(String.valueOf(skill),template));
        out.put("buffEffectBindings",bindings);
        if(sharedFresh(System.currentTimeMillis())) {out.put("sharedTargetMap",sharedTarget.get("map"));out.put("sharedTargetZone",sharedTarget.get("zone"));}
        if(visit.home()!=null){var h=visit.home();out.put("homeAnchor",Map.of("map",h.map(),"zone",h.zone(),"x",h.x(),"y",h.y(),"source",anchorSource));}
        if(profile!=null&&inGame()) {
            Object self=character(),target=target(profile);
            out.put("characterId",number("aM","cq",int.class,self));
            out.put("selfX",number("aM","ck",int.class,self));out.put("selfY",number("aM","cl",int.class,self));
            if(target!=null)out.put("buffTarget",Map.of("name",Objects.toString(r.get("aM","s",String.class,target),""),
                "hp",number("aM","cz",int.class,target),"maxHp",number("aM","cB",int.class,target),
                "x",number("aM","ck",int.class,target),"y",number("aM","cl",int.class,target)));
        }
        return out;
    }
    public Map<String,Object> tickFollow(Map<String,Object> profile,long now)throws Exception {
        var buff=Data.section(profile,"buff");
        if("BUFFER".equals(profile.get("role"))&&Profiles.buffTrips(profile))return tickVisit(profile,now);
        if(!"BUFFER".equals(profile.get("role"))||!Boolean.TRUE.equals(buff.get("followTarget"))) {
            follower.reset();followReason="DISABLED";followSettlingUntil=0;return Map.of("reason",followReason);
        }
        LegacyGuardAgent.require();
        if(r.get("B","c",type("c"),null)!=null){deactivate();buffReason=followReason="BUFF_WATCHDOG_DISABLED";return Map.of("reason",followReason);}
        Object self=character(),seen=target(profile);
        if(self==null||!inGame()){followReason="WAITING_IN_GAME";return Map.of("reason",followReason);}
        Object job=r.get("aM","a",type("be"),self);
        if(job==null||number("be","E",int.class,job)!=6){followReason="FAN_CLASS_REQUIRED";return Map.of("reason",followReason);}
        boolean managed=!Profiles.targetSlots(profile).isEmpty();
        String name=managed?(sharedFresh(now)?Data.str(sharedTarget,"name"):""):Data.str(buff,"targetName");
        if(!managed&&"LEADER".equals(buff.get("target"))) {
            var members=party();name=members.isEmpty()?Data.str(Data.section(profile,"party"),"leaderName"):
                Objects.toString(r.get("bg","a",String.class,members.get(0)),"");
        }
        if(name.equals(r.get("aM","s",String.class,self))){followReason="FOLLOW_SELF_TARGET";return Map.of("reason",followReason);}
        int map=number("cF","W",short.class,null),zone=number("cF","Y",byte.class,null),rangeX=Integer.MAX_VALUE,rangeY=Integer.MAX_VALUE;
        buff=SkillScheduler.forTarget(buff,sharedTarget);
        Set<Integer> selected=null;
        if(!"ALL_BUFF".equals(buff.get("skills"))) {selected=new HashSet<>();for(Object value:(List<?>)buff.get("skills"))selected.add(((Number)value).intValue());}
        boolean alive=seen!=null?number("aM","cz",int.class,seen)>0:sharedFresh(now)&&((Number)sharedTarget.get("hp")).intValue()>0;
        boolean member=false;
        if(seen!=null||sharedFresh(now))for(Object row:party())if(number("bg","E",int.class,row)==(seen!=null?number("aM","cq",int.class,seen):((Number)sharedTarget.get("characterId")).intValue()))member=true;
        for(var skill:learnedSkills()) {
            if(selected!=null&&!selected.contains(skill.id()))continue;
            if((skill.type()==2&&Data.bool(buff,"buff")&&alive)||(skill.type()==4&&Data.bool(buff,"revive")&&!alive&&member)) {
                rangeX=Math.min(rangeX,Math.max(0,skill.rangeX()));rangeY=Math.min(rangeY,Math.max(0,skill.rangeY()));
            }
        }
        if(rangeX==Integer.MAX_VALUE){rangeX=-1;rangeY=-1;}
        FollowController.Target visible=seen==null?null:new FollowController.Target(Objects.toString(r.get("aM","s",String.class,seen),""),map,zone,
            number("aM","ck",int.class,seen),number("aM","cl",int.class,seen));
        int wantedMap=((Number)buff.getOrDefault("followMap",-1)).intValue();
        if(wantedMap<0)wantedMap=Integer.getInteger("nso.farm.targetMap",map);
        var context=new FollowController.Context(true,number("aM","cz",int.class,self)>0,
            travelThread!=null&&travelThread.isAlive(),map,zone,wantedMap,
            number("aM","ck",int.class,self),number("aM","cl",int.class,self),name,visible,rangeX,rangeY,
            ((Number)buff.getOrDefault("followZoneCount",30)).intValue());
        if(visible!=null){lastSeen=visible;lastSeenAt=now;}
        if(Boolean.TRUE.equals(sharedTarget.get("managed")))return executeMovement(follower.known(context,sharedPosition(now),now),now);
        if(searchHome==null&&context.alive()&&!context.travelling())
            searchHome=new FollowController.Target("home",map,zone,context.x(),context.y());
        int limit=((Number)buff.getOrDefault("followMaxSearchesPerHour",20)).intValue();
        follower.hourlyLimit(limit);
        if(visible!=null||follower.searches(now)<limit)gaveUp=false;
        var decision=gaveUp?null:follower.choose(context,now);
        if(gaveUp||"FOLLOW_GAVE_UP".equals(decision.reason())){
            if(!gaveUp){gaveUp=true;gaveUpCount++;returnNavigator.reset();}
            var back=new FollowController.Context(true,context.alive(),context.travelling(),map,zone,map,context.x(),context.y(),"home",null,12,12,128);
            executeMovement(returnNavigator.known(back,searchHome,now),now);
            followReason="FOLLOW_GAVE_UP";return Map.of("reason",followReason);
        }
        return executeMovement(decision,now);
    }
    private Map<String,Object> executeMovement(FollowController.Action decision,long now)throws Exception {
        followReason=decision.reason();
        switch(decision.kind()) {
            case MAP -> travel(decision.first());
            case ZONE -> {changeZone(decision.first());followZoneRequests++;}
            case MOVE -> {
                if(Boolean.TRUE.equals(r.invoke("aM","h",boolean.class,null,new Class<?>[]{int.class,int.class},decision.first(),decision.second()))) {
                    followMoves++;followSettlingUntil=now+300;
                }else followReason="FOLLOW_PATH_BLOCKED";
            }
            case WAIT -> {}
        }
        return Map.of("reason",followReason);
    }
    private FollowController.Target sharedPosition(long now) {
        if(!sharedFresh(now))return null;
        return new FollowController.Target(Data.str(sharedTarget,"name"),((Number)sharedTarget.get("map")).intValue(),
            ((Number)sharedTarget.get("zone")).intValue(),((Number)sharedTarget.get("selfX")).intValue(),((Number)sharedTarget.get("selfY")).intValue());
    }
    private List<SkillScheduler.Skill> visitSkills(long now)throws Exception {
        List<SkillScheduler.Skill> out=new ArrayList<>();
        for(var s:learnedSkills())out.add(visit.allowed(s.learnedId())&&(visit.queue.active().isEmpty()||visit.queue.due(visit.queue.active(),s,now))?s:
            new SkillScheduler.Skill(s.id(),s.learnedId(),s.name(),s.type(),s.mp(),Integer.MAX_VALUE,s.rangeX(),s.rangeY(),now,s.effectDurationMs()));
        return out;
    }
    /** Locate the same NPC template (13) used by the pinned aa zone-switch route. */
    public FollowController.Target zonePole()throws Exception {
        Object npc=r.invoke("bP","b",type("cD"),null,new Class<?>[]{int.class},13);
        if(npc==null||number("aM","co",int.class,npc)==15)return null;
        return new FollowController.Target("home",number("cF","W",short.class,null),number("cF","Y",byte.class,null),
            number("aM","ck",int.class,npc),number("aM","cl",int.class,npc));
    }
    private Map<String,Object> tickVisit(Map<String,Object> profile,long now)throws Exception {
        if(!bufferActive){followReason="WAITING_ACTIVATION";return Map.of("reason",followReason);}
        LegacyGuardAgent.require();
        if(r.get("B","c",type("c"),null)!=null){deactivate();buffReason=followReason="BUFF_WATCHDOG_DISABLED";return Map.of("reason",followReason);}
        Object self=character(),job=self==null?null:r.get("aM","a",type("be"),self);
        if(self==null||job==null||!inGame()||number("aM","cz",int.class,self)<=0){followReason="WAITING_IN_GAME";return Map.of("reason",followReason);}
        var buff=Data.section(profile,"buff");
        int map=number("cF","W",short.class,null),zone=number("cF","Y",byte.class,null),x=number("aM","ck",int.class,self),y=number("aM","cl",int.class,self);
        boolean travelling=travelThread!=null&&travelThread.isAlive();
        int homeMap=((Number)buff.getOrDefault("followMap",-1)).intValue();if(homeMap<0)homeMap=map;
        var navigation=new FollowController.Context(true,true,travelling,map,zone,homeMap,x,y,"target",null,12,12,128);
        if(visit.home()==null) {
            if(map!=homeMap)return executeMovement(returnNavigator.known(navigation,new FollowController.Target("home",homeMap,zone,x,y),now),now);
            if(travelling){followReason="FOLLOW_TRAVELLING";return Map.of("reason",followReason);}
            var anchor="START_POSITION".equals(buff.get("anchorMode"))?new FollowController.Target("home",map,zone,x,y):zonePole();
            if(anchor==null){visitReason=followReason="WAITING_ZONE_POLE";return Map.of("reason",followReason);}
            visit.home(anchor);anchorSource=Objects.toString(buff.getOrDefault("anchorMode","ZONE_POLE"));
        }
        boolean multiple=!Profiles.targetSlots(profile).isEmpty();
        String oldTarget=Objects.toString(sharedTarget.get("sourceSlot"),"");
        if(multiple) {
            List<Map<String,Object>> hints=new ArrayList<>();Set<Integer> members=new HashSet<>();
            for(Object row:party())members.add(number("bg","E",int.class,row));
            for(var hint:sharedTargets) {
                var row=Data.copy(hint);
                row.put("partyMember",row.get("characterId") instanceof Number id&&members.contains(id.intValue()));hints.add(row);
            }
            visit.queue.hints(hints);
            if(visit.phase()!=BuffVisitController.Phase.RETURNING) {
                var chosen=visit.queue.select(learnedSkills(),buff,map,zone,x,y,number("aM","cx",int.class,self),number("aM","cy",int.class,self),now,visit.phase()==BuffVisitController.Phase.OUTBOUND);
                sharedTarget=chosen.isEmpty()?Map.of("managed",true,"available",false):chosen;
                visit.target(Objects.toString(chosen.get("sourceSlot"),"")+":"+chosen.get("characterId"));
                if(!oldTarget.equals(Objects.toString(sharedTarget.get("sourceSlot"),"")))follower.reset();
            }
        }
        Object seen=target(profile);FollowController.Target destination=null;SkillScheduler.Target info=null;
        if(seen!=null) {
            int id=number("aM","cq",int.class,seen);boolean member=false;
            for(Object row:party())if(number("bg","E",int.class,row)==id)member=true;
            destination=new FollowController.Target((String)r.get("aM","s",String.class,seen),map,zone,number("aM","ck",int.class,seen),number("aM","cl",int.class,seen));
            info=new SkillScheduler.Target(id,destination.name(),destination.x(),destination.y(),number("aM","cz",int.class,seen)>0,member);
        }else if(Boolean.TRUE.equals(sharedTarget.get("managed"))&&sharedFresh(now)) {
            destination=sharedPosition(now);int id=((Number)sharedTarget.get("characterId")).intValue();boolean member=false;
            for(Object row:party())if(number("bg","E",int.class,row)==id)member=true;
            info=new SkillScheduler.Target(id,destination.name(),destination.x(),destination.y(),((Number)sharedTarget.get("hp")).intValue()>0,member);
        }
        var context=new SkillScheduler.Context(true,number("be","E",int.class,job),number("aM","cz",int.class,self),
            number("aM","cx",int.class,self),number("aM","cy",int.class,self),x,y,info);
        var navigationSkills=visitSkills(now);
        if(multiple&&visit.phase()==BuffVisitController.Phase.OUTBOUND)navigationSkills=navigationSkills.stream().map(s->s.cooldownMs()==Integer.MAX_VALUE?s:new SkillScheduler.Skill(s.id(),s.learnedId(),s.name(),s.type(),s.mp(),s.cooldownMs(),s.rangeX(),s.rangeY(),0,s.effectDurationMs())).toList();
        if(seen!=null){lastSeen=destination;lastSeenAt=now;}
        var ready=scheduler.preview(navigationSkills,SkillScheduler.forTarget(buff,sharedTarget),context,now);
        var home=visit.home();boolean atHome=map==home.map()&&zone==home.zone()&&Math.abs((long)x-home.x())<=12&&Math.abs((long)y-home.y())<=12;
        var previousPhase=visit.phase();
        boolean retreat=visit.retreat(number("aM","cz",int.class,self),number("aM","cB",int.class,self),
            ((Number)buff.getOrDefault("retreatHp",0)).intValue());
        visitReason=visit.update(atHome,destination!=null,!retreat&&ready.skill()!=null,travelling,now);
        if(retreat&&atHome&&!travelling)visitReason="BUFF_LOW_HP";
        if(previousPhase!=visit.phase()){
            follower.reset();returnNavigator.reset();
            if(multiple&&visit.phase()==BuffVisitController.Phase.OUTBOUND)visit.queue.begin();
            if(multiple&&visit.phase()==BuffVisitController.Phase.HOME)visit.queue.end();
        }
        boolean returning="BUFF_RETURNING".equals(visitReason)||visit.phase()==BuffVisitController.Phase.RETURNING;
        if(returning) {
            var action=returnNavigator.known(navigation,home,now);executeMovement(action,now);
            followReason=visitReason;return Map.of("reason",followReason);
        }
        if(visit.phase()==BuffVisitController.Phase.HOME){followReason=visitReason;return Map.of("reason",followReason);}
        // Shared coordinates guide movement. Only an actually visible matching character can be cast upon.
        var selected=ready.skill();
        var outbound=new FollowController.Context(true,true,travelling,map,zone,homeMap,x,y,"target",null,
            selected==null?0:Math.max(0,selected.rangeX()),selected==null?0:Math.max(0,selected.rangeY()),128);
        var action=follower.known(outbound,destination,now);executeMovement(action,now);
        if(multiple&&"ZONE_REJECTED".equals(action.reason()))visit.queue.reject(now);
        if(action.kind()==FollowController.Kind.WAIT&&"FOLLOW_IN_RANGE".equals(action.reason())&&seen==null)followReason="FOLLOW_WAITING_VISIBILITY";
        return Map.of("reason",followReason);
    }
    /** Returns true while death/recovery owns movement and casting. Keeps buffEnabled for the daemon watchdog. */
    public boolean tickSelfRecovery(Map<String,Object> profile,long now)throws Exception {
        if(!"BUFFER".equals(profile.get("role"))||!inGame())return false;
        if(r.get("B","c",type("c"),null)!=null){deactivate();buffReason=followReason="BUFF_WATCHDOG_DISABLED";return true;}
        Object self=character();var cfg=Data.section(profile,"buff");boolean alive=number("aM","cz",int.class,self)>0,enabled=Boolean.TRUE.equals(cfg.get("reviveSelf"));
        int map=number("cF","W",short.class,null),zone=number("cF","Y",byte.class,null),x=number("aM","ck",int.class,self),y=number("aM","cl",int.class,self);
        int stationMap=((Number)cfg.getOrDefault("followMap",-1)).intValue();
        if(enabled&&alive&&visit.home()==null&&Profiles.buffTrips(profile)&&stationMap>=0&&map!=stationMap){
            // Let tickVisit reach the selected map before setting a home after respawn.
            recovery.reset();return false;
        }
        if(enabled&&alive&&visit.home()==null) {
            if(recovery.recovering()&&"START_POSITION".equals(cfg.get("anchorMode")))
                throw new IllegalStateException("SELF_HOME_UNKNOWN");
            var anchor="START_POSITION".equals(cfg.get("anchorMode"))?new FollowController.Target("home",map,zone,x,y):zonePole();
            if(anchor==null){buffReason=followReason="WAITING_ZONE_POLE";return true;}
            visit.home(anchor);anchorSource=Data.str(cfg,"anchorMode");
        }
        var home=visit.home();boolean atHome=home!=null&&(travelThread==null||!travelThread.isAlive())&&map==home.map()&&zone==home.zone()&&Math.abs((long)x-home.x())<=12&&Math.abs((long)y-home.y())<=12;
        var action=recovery.tick(alive,enabled,atHome,((Number)cfg.getOrDefault("reviveSelfWaitSeconds",30)).intValue(),now);
        switch(action) {
            case READY: return false;
            case VILLAGE:
                try{returnToVillage();recovery.requested(now);selfVillageRequests++;}
                catch(IllegalStateException busy){if(!Set.of("NOT_DEAD","TRAVEL_IN_PROGRESS","NOT_IN_GAME").contains(busy.getMessage()))throw busy;}
                break;
            case HOME:
                if(home==null){recovery.reset();return false;}
                var ctx=new FollowController.Context(true,true,travelThread!=null&&travelThread.isAlive(),map,zone,home.map(),x,y,"home",null,12,12,128);
                executeMovement(returnNavigator.known(ctx,home,now),now);break;
            case WAIT: break;
        }
        buffReason=followReason=alive?"SELF_RETURNING":"SELF_DEAD";return true;
    }
    public long followGaveUpCount(){return gaveUpCount;}
    public boolean followSettled(long now){return now>=followSettlingUntil&&(travelThread==null||!travelThread.isAlive());}
    public Map<String,Object> tickBuff(Map<String,Object> profile,long now)throws Exception {
        if(!bufferActive)return Map.of("reason",buffReason);
        if(recovery.recovering()||number("aM","cz",int.class,character())<=0){buffReason="SELF_DEAD";return Map.of("reason",buffReason);}
        boolean station=Profiles.buffTrips(profile);
        var cfg=Data.section(profile,"buff");
        boolean homeOnly=station&&!visit.canCast();
        if(homeOnly&&(!Boolean.TRUE.equals(cfg.get("selfBuff"))||visit.phase()!=BuffVisitController.Phase.HOME||visit.home()==null||"BUFF_RETURNING".equals(visitReason)))
            return Map.of("reason",visitReason);
        if(r.get("B","c",type("c"),null)!=null) {
            deactivate();buffReason="BUFF_WATCHDOG_DISABLED";return Map.of("reason",buffReason);
        }
        Object self=character(),target=target(profile),job=self==null?null:r.get("aM","a",type("be"),self);
        SkillScheduler.Target info=null;
        if(target!=null) {
            int id=number("aM","cq",int.class,target);boolean member=false;
            for(Object row:party())if(number("bg","E",int.class,row)==id)member=true;
            info=new SkillScheduler.Target(id,(String)r.get("aM","s",String.class,target),number("aM","ck",int.class,target),
                number("aM","cl",int.class,target),number("aM","cz",int.class,target)>0,member);
        }
        if(self==null||job==null){buffReason="WAITING_IN_GAME";return Map.of("reason",buffReason);}
        var context=new SkillScheduler.Context(inGame(),number("be","E",int.class,job),number("aM","cz",int.class,self),
            number("aM","cx",int.class,self),number("aM","cy",int.class,self),number("aM","ck",int.class,self),number("aM","cl",int.class,self),info);
        if(info!=null){lastSeenAt=now;lastSeen=new FollowController.Target(info.name(),number("cF","W",short.class,null),number("cF","Y",byte.class,null),info.x(),info.y());}
        var decision=homeOnly?new SkillScheduler.Decision(null,"WAITING_TARGET"):
            scheduler.choose(station?visitSkills(now):learnedSkills(),SkillScheduler.forTarget(cfg,sharedTarget),context,now);
        boolean castSelf=false;
        var own=Boolean.TRUE.equals(cfg.get("selfBuff"))?BuffEffects.validate(effects(self)):List.<Map<String,Object>>of();
        if(Boolean.TRUE.equals(cfg.get("selfBuff"))){
            var effects=visit.queue.effects;
            effects.observe("self",own,now);
            if(decision.skill()==null&&(!station||homeOnly)&&followSettled(now)
                &&(info==null||info.alive())&&Set.of("WAITING_TARGET","WAITING_COOLDOWN_OR_TARGET").contains(decision.reason())){
                var selfConfig=new HashMap<>(cfg);selfConfig.put("skills",cfg.get("selfSkills"));
                selfConfig.put("revive",false);selfConfig.put("buff",true);
                var me=new SkillScheduler.Target(number("aM","cq",int.class,self),"self",context.x(),context.y(),true,true);
                var ready=new ArrayList<SkillScheduler.Skill>();
                for(var s:learnedSkills()){
                    Boolean covered=effects.covered(s.id(),own,now,now);
                    boolean skip=Boolean.TRUE.equals(covered)||covered==null&&now<selfDue.getOrDefault(s.id(),0L);
                    ready.add(!skip?s:new SkillScheduler.Skill(s.id(),s.learnedId(),s.name(),s.type(),s.mp(),Integer.MAX_VALUE,s.rangeX(),s.rangeY(),now));
                }
                decision=scheduler.chooseSelf(ready,selfConfig,new SkillScheduler.Context(context.inGame(),context.classId(),context.hp(),context.mp(),context.maxMp(),context.x(),context.y(),me),now);
                castSelf=decision.skill()!=null;
            }
        }
        buffReason=castSelf?"SELF_BUFFING":decision.reason();
        if(decision.skill()==null)return Map.of("reason",buffReason);
        var selected=decision.skill();
        // Resolve the learned instance again; only this character's currently learned support skills may be sent.
        for(Object skill:r.list(r.get("aM","y",type("cu"),self)))if(skill!=null&&number("bj","O",short.class,skill)==selected.learnedId()) {
            service("G",new Class<?>[]{int.class},selected.id());
            if(selected.type()==4)service("X",new Class<?>[]{int.class},info.id());else service("dp",new Class<?>[0]);
            if(castSelf){
                visit.queue.effects.sent("self",selected.id(),now,own);
                selfDue.put(selected.id(),now+Math.max(1000,selected.effectDurationMs()-10000));
            }else if(station){visit.cast(selected.learnedId());visit.queue.sent(selected,now);}
            r.put("bj","aH",long.class,skill,now);r.put("bj","cm",boolean.class,skill,true);scheduler.sent(now);
            if(selected.type()==4)reviveCasts++;else buffCasts++;lastCastAt=now;lastCastSkill=selected.id();
            return Map.of("reason",buffReason,"sentSkillId",selected.id(),"learnedId",selected.learnedId());
        }
        throw new IllegalStateException("SKILL_NOT_LEARNED");
    }
    /**
     * Start the client's own daily-quest task ({@code o}, what its chat command "anv" does: {@code o.ab(); B.a(o)}) on
     * an empty task stack, so it pops back to nothing when the server says today's quests are done. Grinding and
     * buffing are stopped first; the daemon re-activates grinding afterwards through {@link #activate}.
     */
    public Map<String,Object> mainQuestStatus()throws Exception {
        Object self=character();Object school=self==null?null:r.get("aM","a",type("be"),self);int index=self==null?-1:number("aM","cs",int.class,self);return Map.of("running",type("q").isInstance(r.get("B","c",type("c"),null)),"questIndex",index,"requiresSchool",school!=null&&number("be","E",int.class,school)==0&&index==9);
    }
    public Map<String,Object> startMainQuest(Map<String,Object> profile)throws Exception {
        LegacyGuardAgent.require();if(!inGame())throw new IllegalStateException("NOT_IN_GAME");
        if(!"GRINDER".equals(profile.get("role")))throw new IllegalStateException("PROGRESSION_GRINDER_ONLY");
        if(travelThread!=null&&travelThread.isAlive())throw new IllegalStateException("TRAVEL_IN_PROGRESS");
        int school=Data.integer(Data.section(profile,"newCharacter"),"school",0,6);
        Object task=school==0?type("r").getConstructor().newInstance():type("r").getConstructor(int.class).newInstance(school);
        deactivate();r.put("B","aF",int.class,null,-1);
        synchronized(type("B")){r.put("B","c",type("c"),null,null);r.invoke("B","a",void.class,null,new Class<?>[]{type("c")},task);}
        r.invoke("B","J",void.class,r.get("B","a",type("B"),null),new Class<?>[0]);return mainQuestStatus();
    }
    public Map<String,Object> stopMainQuest()throws Exception {
        synchronized(type("B")){if(type("q").isInstance(r.get("B","c",type("c"),null)))r.put("B","c",type("c"),null,null);}
        return mainQuestStatus();
    }
    public Map<String,Object> startDaily(Map<String,Object> profile)throws Exception {
        LegacyGuardAgent.require();
        if(!inGame())throw new IllegalStateException("NOT_IN_GAME");
        if(!"GRINDER".equals(profile.get("role")))throw new IllegalStateException("DAILY_GRINDER_ONLY");
        if(travelThread!=null&&travelThread.isAlive())throw new IllegalStateException("TRAVEL_IN_PROGRESS");
        r.method("o","ab",void.class);r.method("B","a",void.class,type("c"));r.method("B","J",void.class);r.field("o","g",int.class);r.field("o","a",type("bn"));
        Object task=r.get("B","a",type("o"),null);
        if(task==null)throw new IllegalStateException("MAPPING_MISMATCH");
        deactivate();
        // The quest hunts on its own map, far from the grind anchor: no attack-range limit while questing (the
        // activation after the trip home writes the profile's range and re-anchors).
        r.put("B","aF",int.class,null,-1);
        synchronized(type("B")) { // B.d(...) swaps the task stack under the same monitor
            r.put("B","c",type("c"),null,null);
            r.invoke("o","ab",void.class,task,new Class<?>[0]);
            r.invoke("B","a",void.class,null,new Class<?>[]{type("c")},task);
        }
        r.invoke("B","J",void.class,r.get("B","a",type("B"),null),new Class<?>[0]); // no-op when the auto loop already runs
        return dailyStatus();
    }
    /** Remove the daily-quest task if it is still on top of the stack (user stop, stall or timeout). */
    public Map<String,Object> stopDaily()throws Exception {
        synchronized(type("B")) { if(type("o").isInstance(r.get("B","c",type("c"),null)))r.put("B","c",type("c"),null,null); }
        return dailyStatus();
    }
    /** running: the quest task is the current task. count: the client's own counter (synced from the headmaster's text). */
    static String dailyKind(int mob,String title,String description){
        String raw=Objects.toString(title,"")+" "+Objects.toString(description,"");
        String text=Ameji.norm(raw.replaceAll("(?iu)\\b(mùa|múa|mưa)\\b"," "));
        if(text.matches("(?s).*\\b(nang cap|loi dai|chien truong|mua)\\b.*"))return "OTHER";
        return mob>=0&&mob<255?"KILL":"OTHER";
    }
    public Map<String,Object> dailyStatus()throws Exception {
        Map<String,Object> out=new LinkedHashMap<>();
        boolean running=type("o").isInstance(r.get("B","c",type("c"),null));
        out.put("running",running);
        out.put("count",number("o","g",int.class,null));out.put("questKind","UNKNOWN");
        Object task=r.get("B","a",type("o"),null),quest=task==null?null:r.get("o","a",type("bn"),task);
        if(running&&quest!=null) {
            out.put("questKind",dailyKind(number("bn","cc",int.class,quest),(String)r.get("bn","a",String.class,quest),(String)r.get("bn","B",String.class,quest)));
            out.put("progress",number("bn","bR",int.class,quest));out.put("target",number("bn","a",int.class,quest));
            out.put("questMap",number("bn","bS",int.class,quest));out.put("questMob",number("bn","cc",int.class,quest));
        }
        Object self=character();
        if(self!=null&&inGame())out.put("serverDoneToday",number("aM","cS",int.class,self)); // INFERRED: "Hoàn thành NV mỗi ngày: N/20"
        return out;
    }
    /**
     * Start the client's own Tà Thú task ({@code v}, what its chat command "att" does: {@code v.al(); B.a(v)}) on an
     * empty task stack. The engine takes a Tà Thú quest from the headmaster when it holds none (NPC 25, menu 2/0, in a
     * school; otherwise it walks to map 1 first), hunts the quest's mob on the quest map and pops itself with "Xong Tà
     * Thú" once the kill is counted. Refused when the server reports no turns left and no quest is held, because the
     * engine would then ask the headmaster on every tick.
     */
    public Map<String,Object> startTaThu(Map<String,Object> profile)throws Exception {
        LegacyGuardAgent.require();
        if(!inGame())throw new IllegalStateException("NOT_IN_GAME");
        if(!"GRINDER".equals(profile.get("role")))throw new IllegalStateException("TA_THU_GRINDER_ONLY");
        if(travelThread!=null&&travelThread.isAlive())throw new IllegalStateException("TRAVEL_IN_PROGRESS");
        r.method("v","al",void.class);r.method("B","a",void.class,type("c"));r.method("B","J",void.class);
        Object task=r.get("B","a",type("v"),null);
        if(task==null)throw new IllegalStateException("MAPPING_MISMATCH");
        if(taThuQuest()==null&&number("aM","cT",int.class,character())<=0)throw new IllegalStateException("TA_THU_NO_TURNS");
        deactivate();
        r.put("B","aF",int.class,null,-1); // the hunt is on the quest map: no grind-anchor range while it runs
        synchronized(type("B")) {
            r.put("B","c",type("c"),null,null);
            r.invoke("v","al",void.class,task,new Class<?>[0]);
            r.invoke("B","a",void.class,null,new Class<?>[]{type("c")},task);
        }
        r.invoke("B","J",void.class,r.get("B","a",type("B"),null),new Class<?>[0]);
        return taThuStatus();
    }
    /** Remove the Tà Thú task if it is still on top of the stack (user stop, stall, no quest or timeout). */
    public Map<String,Object> stopTaThu()throws Exception {
        synchronized(type("B")) { if(type("v").isInstance(r.get("B","c",type("c"),null)))r.put("B","c",type("c"),null,null); }
        return taThuStatus();
    }
    /** The character's Tà Thú quest, as the engine itself looks it up ({@code aM.a(1)}); null when none is held. */
    private Object taThuQuest()throws Exception{return r.invoke("aM","a",type("bn"),null,new Class<?>[]{int.class},1);}
    /**
     * running: the Tà Thú task is the current task. remaining: the server's "Truy bắt Tà Thú còn" counter
     * ({@code aM.cT}, INFERRED from the client's own Danh vọng labels). hasQuest/progress/target/questMap/questMob: the
     * held quest, read only while the task runs.
     */
    public Map<String,Object> taThuStatus()throws Exception {
        Map<String,Object> out=new LinkedHashMap<>();
        boolean running=type("v").isInstance(r.get("B","c",type("c"),null));
        out.put("running",running);
        Object self=character();
        if(self!=null&&inGame())out.put("remaining",number("aM","cT",int.class,self));
        if(running) {
            Object quest=taThuQuest();
            out.put("hasQuest",quest!=null);
            if(quest!=null) {
                int mob=number("bn","cc",int.class,quest);
                boolean visible=false;
                for(Object unit:r.list(r.get("bP","U",type("cu"),null)))
                    if(unit!=null&&number("cC","b",int.class,unit)==mob&&number("cC","dU",int.class,unit)>0&&number("cC","id",int.class,unit)>1){visible=true;break;}
                out.put("mobVisible",visible);
                out.put("progress",number("bn","bR",int.class,quest));out.put("target",number("bn","a",int.class,quest));
                out.put("questMap",number("bn","bS",int.class,quest));out.put("questMob",number("bn","cc",int.class,quest));
            }
        }
        return out;
    }
    public boolean buffActive(){return bufferActive;}
    public boolean grindActive()throws Exception{return grinderActive&&type("w").isInstance(r.get("B","c",type("c"),null));}
    public String buffReason(){return buffReason;}
    public void deactivate()throws Exception {
        stopCave();
        searchHome=lastSeen=null;lastSeenAt=0;gaveUp=false;selfDue.clear();
        bufferActive=false;grinderActive=false;scheduler.reset();recovery.reset();buffReason="DISABLED";
        follower.reset();returnNavigator.reset();visit.reset();sharedTarget=Map.of();sharedTargets=List.of();visitReason="DISABLED";followReason="DISABLED";followSettlingUntil=0;
        r.put("B","c",type("c"),null,null);r.put("B","as",boolean.class,null,false);
    }
}
