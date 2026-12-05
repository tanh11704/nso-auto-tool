package nso.farm;

import java.util.*;
import java.text.Normalizer;

/** Pinned PC login/skill/activation boundary; no passwords are placed in bW/RMS. */
public final class LegacyGamePort implements LoginController.Port {
    private final LegacyAccess r;
    private final SkillScheduler scheduler = new SkillScheduler();
    private final FollowController follower=new FollowController();
    private final FollowController returnNavigator=new FollowController();
    private final BuffVisitController visit=new BuffVisitController();
    private Map<String,Object> sharedTarget=Map.of();
    private String visitReason="DISABLED",anchorSource="";
    private String followReason="DISABLED";
    private long followMoves,followZoneRequests,followSettlingUntil;
    private Map<String,Object> server;
    private String selectedCharacter="",buffReason="DISABLED";
    private boolean bufferActive,grinderActive;
    private long buffCasts,reviveCasts,partyCycles,lastCastAt;
    private int lastCastSkill=-1;
    private Thread travelThread;
    private volatile String travelError="";
    public LegacyGamePort(LegacyAccess reflection) { r=reflection; }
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
        r.method("bK","G",void.class,int.class);r.method("bK","dp",void.class);r.method("bK","X",void.class,int.class);
        r.method("bB","t",int.class,int.class);r.method("B","e",boolean.class,int.class,int.class);
        r.field("aM","a",type("be"));r.field("aM","y",type("cu"));r.field("bt","n",String.class);
        r.field("bj","a",type("bt"));r.field("bj","aH",long.class);r.field("bj","cm",boolean.class);
        r.field("bg","a",String.class);r.field("B","G",long.class);
        type("ab").getConstructor(int.class);type("aa").getDeclaredConstructor(int.class);r.method("cF","r",boolean.class,int.class);
        r.method("aM","h",boolean.class,int.class,int.class);
        r.method("bP","b",type("cD"),int.class);r.field("aM","co",byte.class);
    }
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
    public static String classifyError(String text) {
        if(text==null)return "";
        String normalized=Normalizer.normalize(text,Normalizer.Form.NFD).replaceAll("\\p{M}+","").toLowerCase(Locale.ROOT).replace('đ','d');
        if(normalized.contains("bao tri")||normalized.contains("maintenance"))return "MAINTENANCE";
        if(normalized.contains("bi khoa")||normalized.contains("account locked"))return "ACCOUNT_LOCKED";
        if(normalized.contains("sai mat khau")||normalized.contains("sai tai khoan")||normalized.contains("incorrect password"))return "BAD_PASSWORD";
        if(normalized.contains("captcha")||normalized.contains("xac minh"))return "MANUAL_VERIFICATION_REQUIRED";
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
                (long)r.get("bj","aH",long.class,skill)));
        }
        return out;
    }
    public List<Map<String,Object>> skillSnapshot()throws Exception {
        List<Map<String,Object>> out=new ArrayList<>();
        for(var s:learnedSkills())out.add(Map.of("id",s.id(),"learnedId",s.learnedId(),"name",s.name(),"type",s.type(),
            "mp",s.mp(),"cooldownMs",s.cooldownMs(),"rangeX",s.rangeX(),"rangeY",s.rangeY(),"eligible",true));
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
    public void coordination(Map<String,Object> profile,Map<String,Object> hint,Map<String,Object> home) {
        if(Boolean.TRUE.equals(hint.get("available"))) {
            if(!Data.str(Data.section(profile,"account"),"server").equals(Data.str(hint,"server")))throw new IllegalArgumentException("BUFF_TARGET_SERVER_MISMATCH");
            var buff=Data.section(profile,"buff");
            String expected="BY_NAME".equals(buff.get("target"))?Data.str(buff,"targetName"):Data.str(Data.section(profile,"party"),"leaderName");
            if(!expected.isBlank()&&!expected.equals(Data.str(hint,"name")))throw new IllegalArgumentException("BUFF_TARGET_NAME_MISMATCH");
            Data.integer(hint,"map",0,255);Data.integer(hint,"zone",0,127);Data.integer(hint,"selfX",0,32767);Data.integer(hint,"selfY",0,32767);
            Data.integer(hint,"characterId",0,Integer.MAX_VALUE);Data.integer(hint,"hp",0,Integer.MAX_VALUE);
        }
        sharedTarget=Data.copy(hint);
        if(visit.home()==null&&!home.isEmpty()) {
            visit.home(new FollowController.Target("home",Data.integer(home,"map",0,255),Data.integer(home,"zone",0,127),Data.integer(home,"x",0,32767),Data.integer(home,"y",0,32767)));
            anchorSource=Objects.toString(home.get("source"),"RESTORED");
        }
    }
    private Object target(Map<String,Object> profile)throws Exception {
        var buff=Data.section(profile,"buff");String name=Data.str(buff,"targetName");Integer leader=null;
        if("LEADER".equals(buff.get("target"))) {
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
    public Map<String,Object> activate(Map<String,Object> profile,boolean enableBuff)throws Exception {
        LegacyGuardAgent.require();
        if(!inGame())throw new IllegalStateException("NOT_IN_GAME");preflight();configureParty(profile);
        if("BUFFER".equals(profile.get("role"))) {
            Object job=r.get("aM","a",type("be"),character());
            if(job==null||number("be","E",int.class,job)!=6)throw new IllegalStateException("FAN_CLASS_REQUIRED");
            Object selection=Data.section(profile,"buff").get("skills");
            if(!"ALL_BUFF".equals(selection)) {
                Set<Integer> known=new HashSet<>();for(var skill:learnedSkills())known.add(skill.id());
                for(Object id:(List<?>)selection)if(!known.contains(((Number)id).intValue()))throw new IllegalStateException("SKILL_NOT_LEARNED");
            }
            // The scheduler owns buff execution; clear every legacy task, including Tàn sát.
            r.put("B","c",type("c"),null,null);r.put("B","as",boolean.class,null,false);
            grinderActive=false;bufferActive=enableBuff;
            if(!enableBuff){scheduler.reset();buffReason="WAITING_TARGET_OR_MP";}
        }else {
            bufferActive=false;scheduler.reset();
            if(!grindActive()) {
                int targetMap=Integer.getInteger("nso.farm.targetMap",-1);
                if(targetMap < -1||targetMap>255)throw new IllegalStateException("INVALID_TARGET_MAP");
                if(targetMap<0)targetMap=number("cF","W",short.class,null);
                Object accepted=r.invoke("B","e",boolean.class,null,new Class<?>[]{int.class,int.class},-1,targetMap);
                if(!Boolean.TRUE.equals(accepted))throw new IllegalStateException("GRIND_ACTIVATION_REJECTED");
                r.invoke("B","J",void.class,r.get("B","a",type("B"),null),new Class<?>[0]);grinderActive=true;
            }
        }
        return Map.of("buffActive",bufferActive,"grindActive",grinderActive,"activated",true);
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
    public Map<String,Object> travel(int map)throws Exception {
        LegacyGuardAgent.require();
        if(!inGame())throw new IllegalStateException("NOT_IN_GAME");
        if(map<0||map>255)throw new IllegalArgumentException("INVALID_TARGET_MAP");
        if(grindActive())throw new IllegalStateException("STOP_GRIND_BEFORE_TRAVEL");
        if(number("cF","W",short.class,null)==map)return Map.of("travel","ARRIVED","map",map);
        if(travelThread!=null&&travelThread.isAlive())return Map.of("travel","IN_PROGRESS","map",map);
        return startRoute("ab",map);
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
        out.put("followReason",followReason);out.put("followMoves",followMoves);out.put("followZoneRequests",followZoneRequests);
        List<String> members=new ArrayList<>();for(Object row:party())members.add(Objects.toString(r.get("bg","a",String.class,row),""));
        out.put("partyMembers",members);
        out.put("visitPhase",visit.phase().name());out.put("visitReason",visitReason);
        out.put("sharedTargetManaged",Boolean.TRUE.equals(sharedTarget.get("managed")));
        out.put("sharedTargetAvailable",sharedFresh(System.currentTimeMillis()));
        out.put("sharedTargetSlot",Objects.toString(sharedTarget.get("sourceSlot"),""));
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
        if("BUFFER".equals(profile.get("role"))&&Boolean.TRUE.equals(buff.get("returnAfterBuff")))return tickVisit(profile,now);
        if(!"BUFFER".equals(profile.get("role"))||!Boolean.TRUE.equals(buff.get("followTarget"))) {
            follower.reset();followReason="DISABLED";followSettlingUntil=0;return Map.of("reason",followReason);
        }
        LegacyGuardAgent.require();
        if(r.get("B","c",type("c"),null)!=null){followReason="BUFF_WATCHDOG_DISABLED";return Map.of("reason",followReason);}
        Object self=character(),seen=target(profile);
        if(self==null||!inGame()){followReason="WAITING_IN_GAME";return Map.of("reason",followReason);}
        Object job=r.get("aM","a",type("be"),self);
        if(job==null||number("be","E",int.class,job)!=6){followReason="FAN_CLASS_REQUIRED";return Map.of("reason",followReason);}
        String name=Data.str(buff,"targetName");
        if("LEADER".equals(buff.get("target"))) {
            var members=party();name=members.isEmpty()?Data.str(Data.section(profile,"party"),"leaderName"):
                Objects.toString(r.get("bg","a",String.class,members.get(0)),"");
        }
        if(name.equals(r.get("aM","s",String.class,self))){followReason="FOLLOW_SELF_TARGET";return Map.of("reason",followReason);}
        int map=number("cF","W",short.class,null),zone=number("cF","Y",byte.class,null),rangeX=Integer.MAX_VALUE,rangeY=Integer.MAX_VALUE;
        Set<Integer> selected=null;
        if(!"ALL_BUFF".equals(buff.get("skills"))) {selected=new HashSet<>();for(Object value:(List<?>)buff.get("skills"))selected.add(((Number)value).intValue());}
        boolean alive=seen!=null?number("aM","cz",int.class,seen)>0:sharedFresh(now)&&((Number)sharedTarget.get("hp")).intValue()>0;
        boolean member=false;
        if(seen!=null)for(Object row:party())if(number("bg","E",int.class,row)==number("aM","cq",int.class,seen))member=true;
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
        var decision=Boolean.TRUE.equals(sharedTarget.get("managed"))?follower.known(context,sharedPosition(now),now):follower.choose(context,now);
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
    public boolean followSettled(long now){return now>=followSettlingUntil;}
    public Map<String,Object> tickBuff(Map<String,Object> profile,long now)throws Exception {
        if(!bufferActive)return Map.of("reason",buffReason);
        boolean station=Boolean.TRUE.equals(Data.section(profile,"buff").get("returnAfterBuff"));
        if(station&&!visit.canCast())return Map.of("reason",visitReason);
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
        var decision=scheduler.choose(learnedSkills().stream().filter(skill->!station||visit.allowed(skill.learnedId())).toList(),Data.section(profile,"buff"),context,now);buffReason=decision.reason();
        if(decision.skill()==null)return Map.of("reason",buffReason);
        var selected=decision.skill();
        // Resolve the learned instance again; only this character's currently learned support skills may be sent.
        for(Object skill:r.list(r.get("aM","y",type("cu"),self)))if(skill!=null&&number("bj","O",short.class,skill)==selected.learnedId()) {
            service("G",new Class<?>[]{int.class},selected.id());
            if(selected.type()==4)service("X",new Class<?>[]{int.class},info.id());else service("dp",new Class<?>[0]);
            if(station)visit.cast(selected.learnedId());
            r.put("bj","aH",long.class,skill,now);r.put("bj","cm",boolean.class,skill,true);scheduler.sent(now);
            if(selected.type()==4)reviveCasts++;else buffCasts++;lastCastAt=now;lastCastSkill=selected.id();
            return Map.of("reason",buffReason,"sentSkillId",selected.id(),"learnedId",selected.learnedId());
        }
        throw new IllegalStateException("SKILL_NOT_LEARNED");
    }
    public boolean buffActive(){return bufferActive;}
    public boolean grindActive()throws Exception{return grinderActive&&type("w").isInstance(r.get("B","c",type("c"),null));}
    public String buffReason(){return buffReason;}
    public void deactivate()throws Exception {
        bufferActive=false;grinderActive=false;scheduler.reset();buffReason="DISABLED";
        follower.reset();returnNavigator.reset();visit.reset();sharedTarget=Map.of();visitReason="DISABLED";followReason="DISABLED";followSettlingUntil=0;
        r.put("B","c",type("c"),null,null);r.put("B","as",boolean.class,null,false);
    }
}
