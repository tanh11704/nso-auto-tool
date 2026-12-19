package nso.farm;

import java.nio.file.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import static java.nio.charset.StandardCharsets.UTF_8;

/** One active character, serialized by the MIDP event thread. */
final class DesktopSession {
    record Options(int mode,int field,boolean remap,int waitSeconds,int bagThreshold,int bagAction,
                   int deathLimit,int deathAction,String target,ZoneId zone){}
    static final int WATCH=0,GRIND=1,FAN=2;
    private final LegacyAccess r;
    private final LegacyGamePort port;
    private final StoneRoute route;
    private final Secrets.Memory secrets=new Secrets.Memory();
    final FarmTrip trip;
    private long farmSequence;
    final Map<String,Object> profile=Profiles.defaults("01");
    private final SlotEvents events;
    final Leveling levels;
    final FarmMenu farm;
    final FanMenu fan;
    final DayMenu day;
    private long followGaveUp;
    final Path root;
    final String character;
    private final String identity;
    private final Map<String,Object> server;
    SessionPolicy policy=new SessionPolicy();
    Options options;
    Notifier notifier;
    ZoneId zone;
    boolean active;
    String status="Chưa bật",notice="";
    private String username="";
    private LoginController login;
    private final LoginController.Port loginPort;
    private boolean savedReconnect,savedRemap,resumeRoute,paused,started;
    private int level,free,size;
    private long resumeAt=-1;
    private Map<String,Object> anchor=Map.of();

    static String current(LegacyAccess r)throws Exception{
        Object self=r.invoke("aM","f",r.type("aM"),null,new Class<?>[0]);
        return r.get("nso.GameMidlet","a",String.class,null)+"/"+r.get("nso.GameMidlet","a",int.class,null)+"/"+
            r.get("nso.GameMidlet","b",byte.class,null)+"/"+r.get("aM","s",String.class,self);
    }
    DesktopSession(AutoMenu ui,String key)throws Exception{this(ui,key,ui.port);}
    DesktopSession(AutoMenu ui,String key,LoginController.Port loginPort)throws Exception{
        this.loginPort=loginPort;
        r=ui.r;port=ui.port;route=ui.route;identity=key;character=key.substring(key.lastIndexOf('/')+1);
        root=Path.of(System.getProperty("user.home"),".nso-auto",UUID.nameUUIDFromBytes(key.getBytes(UTF_8)).toString());
        events=new SlotEvents(root);levels=new Leveling(this,ui,key);farm=new FarmMenu(ui,this);fan=new FanMenu(ui,this);day=new DayMenu(ui,this);trip=new FarmTrip(ui.inv,port);
        zone=ZoneId.of(System.getProperty("nso.zone",ui.prefs.get("zone",ZoneId.systemDefault().getId())));
        server=Map.of("host",r.get("nso.GameMidlet","a",String.class,null),"port",r.get("nso.GameMidlet","a",int.class,null),
            "index",((Number)r.get("nso.GameMidlet","b",byte.class,null)).intValue());
    }
    boolean matches(String key){return identity.equals(key);}
    private boolean knownServer()throws Exception{
        try(var in=DesktopSession.class.getResourceAsStream("/farm/servers.json")){
            for(Object item:(List<?>)Data.parse(new String(in.readAllBytes(),UTF_8))){
                var row=Data.map(item);
                if(server.get("host").equals(row.get("host"))&&Data.integer(row,"port",1,65535)==(int)server.get("port")
                    &&Data.integer(row,"index",0,127)==(int)server.get("index"))return true;
            }
        }
        return false;
    }
    void configureNotice(String kind,String chat,char[] token,boolean enabled)throws Exception{
        try{
            if(notifier!=null){notifier.close();notifier=null;}
            secrets.delete("notify");
            if(!enabled)return;
            Notifier next=new Notifier(root,secrets,zone);
            try{
                var cfg=Notifier.defaults();cfg.put("kind",kind);cfg.put("chatId",chat);
                next.configure(cfg);next.credentials(token);cfg.put("enabled",true);next.configure(cfg);notifier=next;
            }catch(Exception bad){next.close();secrets.delete("notify");throw bad;}
        }finally{Arrays.fill(token,'\0');}
    }
    void event(String code,Map<String,Object> details){
        var row=events.add("01",System.currentTimeMillis(),code,details);
        if(notifier!=null)notifier.offer("01",row,"");
    }
    private void event(String code){event(code,Map.of());}
    String time(long at){return DateTimeFormatter.ofPattern("HH:mm:ss").withZone(zone).format(Instant.ofEpochMilli(at));}
    String history(){
        var rows=events.since("01",-1);StringBuilder b=new StringBuilder();
        for(int i=rows.size()-1;i>=0;i--){
            var e=rows.get(i);b.append(time((long)e.get("at"))).append(" ").append(e.get("code"));
            if(!Data.section(e,"detail").isEmpty())b.append(" ").append(e.get("detail"));
            b.append('\n');
        }
        return b.length()==0?"Chưa có sự kiện":b.toString();
    }
    void start(Options cfg,String user,char[] password)throws Exception{
        try{
            if(active||!port.inGame()||!matches(current(r)))throw new IllegalStateException("Hãy chọn lại nhân vật");
            if(cfg.deathAction()==2&&(!levels.enabled()||cfg.mode()==FAN||!cfg.remap()||cfg.deathLimit()==0))
                throw new IllegalArgumentException("Lùi bãi cần bật Lên cấp, về làng và giới hạn chết > 0");
            if(cfg.mode()!=WATCH&&(route.active()||r.get("B","c",r.type("c"),null)!=null))
                throw new IllegalStateException("Hãy dừng tác vụ đang chạy");
            if(cfg.mode()==FAN&&(cfg.target().isBlank()||cfg.target().equals(character)))
                throw new IllegalArgumentException("Nhập tên đồng đội để buff");
            if(!user.isBlank()||password.length>0){
                if(user.isBlank()||password.length==0)throw new IllegalArgumentException("Cần cả tài khoản và mật khẩu");
                if(!knownServer())throw new IllegalStateException("Server chưa có trong danh sách");
                port.pinCurrentServer(server);
            }
            savedReconnect=(boolean)r.get("B","aC",boolean.class,null);
            savedRemap=(boolean)r.get("aM","bW",boolean.class,null);
            options=cfg;zone=cfg.zone();if(notifier!=null)notifier.useZone(zone);username=user;policy=new SessionPolicy();
            if(password.length>0)secrets.put("slot-01",password);
            anchor=Map.of();resumeRoute=paused=started=false;level=0;notice="";active=true;
            r.put("B","aC",boolean.class,null,false);
            profile.put("role",cfg.mode()==FAN?"BUFFER":"GRINDER");
            Data.section(profile,"buff").putAll(Map.of("reviveSelf",true,"reviveSelfWaitSeconds",cfg.waitSeconds(),
                "anchorMode","START_POSITION","targetName",cfg.target()));
            levels.begin(cfg);entered(System.currentTimeMillis(),false);
        }catch(Exception e){if(active&&options==cfg)stop("Không khởi động được");throw e;}
        finally{Arrays.fill(password,'\0');}
    }
    private void entered(long now,boolean reconnect)throws Exception{
        if(!matches(current(r)))throw new IllegalStateException("Sai nhân vật hoặc server");
        if(policy.maintenance>=0)event("MAINTENANCE_ENDED");
        policy.entered(now);event("IN_GAME");status="Đang theo dõi";
        r.put("B","aC",boolean.class,null,false);
        // w.F() otherwise calls c.a(true) before our deadline and duplicates bK.di().
        r.put("aM","bW",boolean.class,null,false);
        resumeAt=reconnect?now+1500:now;
        if(!reconnect)activate();
    }
    private void activate()throws Exception{
        resumeAt=-1;
        if(paused)return;
        if(options.mode()==FAN){
            fan.apply();port.activate(profile,true);started=true;
            if(!anchor.isEmpty())port.restoreFanAnchor(profile,anchor);
            status="Quạt · "+options.target();
        }else if(options.mode()==GRIND){
            farm.apply();started=true;status="Đánh quái";levels.activateGrind();
        }else if(resumeRoute){
            resumeRoute=false;route.resumeAfterLogin();
        }
    }
    void stop(String reason)throws Exception{
        if(!active)return;
        active=false;resumeRoute=false;resumeAt=-1;status=reason;
        if(login!=null){login.close();login=null;try{port.resetDesktopAttempt();}catch(Exception ignored){}}
        secrets.delete("slot-01");username="";port.releaseDesktopLogin();
        r.put("B","aC",boolean.class,null,savedReconnect);
        r.put("aM","bW",boolean.class,null,savedRemap);
        day.cancel();levels.end();
        if(started)port.deactivate();
        trip.reset();farm.restore();fan.restore();
        if(route.active())route.stop();
        event("STOPPED");
    }
    void dispose()throws Exception{
        stop("Đã dừng");if(notifier!=null)notifier.close();secrets.delete("notify");
    }
    private void error(String code)throws Exception{
        event("ERROR",Map.of("error",code));stop("Đã dừng · "+code);notice=status;
    }
    private void failure(String code,long now)throws Exception{
        if(login!=null){login.close();login=null;port.resetDesktopAttempt();}
        if(policy.online>=0){
            event("DISCONNECTED",Map.of("error",code));
            if(trip.busy()){error("TRIP_DISCONNECTED");return;}
            if(levels.pendingItem()){if(route.active())route.finish("Kiểm tra hành trang");error("ITEM_UNCONFIRMED");return;}
            day.cancel();levels.cancel();
            if(route.active()){
                resumeRoute=route.resumable();route.finish("Mất kết nối. Kiểm tra túi.");
                if(!resumeRoute){error("FORGE_DISCONNECTED");return;}
            }
            if(started){port.deactivate();started=false;}
        }
        boolean was=policy.maintenance>=0;
        String fatal=policy.failed(code,now,secrets.has("slot-01"));
        if(!fatal.isEmpty()){
            if(fatal.equals("MAINTENANCE_TOO_LONG"))event(fatal);
            error(fatal);return;
        }
        if(!was&&policy.maintenance>=0)event("MAINTENANCE_STARTED");
        status=policy.maintenance>=0?"Bảo trì":"Chờ kết nối · "+code;
    }
    private void reconnect(long now)throws Exception{
        if(policy.maintenance>=0&&now-policy.maintenance>=SessionPolicy.MAX_WAIT){
            failure("MAINTENANCE",now);return;
        }
        if(login==null){
            if(now<policy.next)return;
            if(port.connected()){error("SESSION_ALREADY_CONNECTED");return;}
            port.pinCurrentServer(server);port.prepareDesktopLogin();
            policy.next=-1;policy.reconnects++;status="Đang đăng nhập";
            login=new LoginController(loginPort);
            try{login.begin(username,secrets.read("slot-01"),character,now);}
            catch(Exception e){failure("CONNECT_FAILED",now);}
            return;
        }
        login.tick(now);
        if(login.phase()==LoginController.Phase.ERROR){failure(login.error(),now);return;}
        if(login.phase()==LoginController.Phase.IN_GAME){
            login.close();login=null;entered(now,true);
        }
    }
    void pause()throws Exception{
        day.cancel();levels.cancel();
        paused=true;resumeRoute=false;
        if(route.active())route.stop();
        if(started){port.deactivate();started=false;}
        trip.reset();farm.restore();fan.restore();
        status="Đã dừng tác vụ · cần bật lại";
    }
    /** Revive wait for an active stone route: the 24/7 setting when watching, otherwise 60 seconds. */
    int reviveWait(){
        return active&&options!=null&&options.remap()?options.waitSeconds():60;
    }
    boolean paused(){return paused;}
    boolean allowsFarm(){return !day.busy()&&!levels.busy()&&(!active||options.mode()==WATCH&&!paused&&policy.online>=0&&resumeAt<0);}
    String summary(){
        long now=System.currentTimeMillis();
        return status+(active&&!levels.status.isEmpty()?" · "+levels.status:"")+(active&&policy.next>=0?" · "+time(policy.next)+" ("+Math.max(0,(policy.next-now+999)/1000)+"s)":"")+
            "\n"+time(now)+" · "+zone+"\nTúi "+free+"/"+size+" ô trống"+(policy.full?" · ĐẦY":"")+
            "\nChết/giờ "+policy.deaths.count(now)+" · Kết nối lại "+policy.reconnects+
            (events.writeFailures()>0?"\nKhông ghi được nhật ký":"");
    }
    void tick(long now)throws Exception{
        if(!active)return;
        if(policy.online<0){reconnect(now);return;}
        if(!port.connected()){
            String code=port.fatalError();failure(code.isEmpty()?"DISCONNECTED":code,now);return;
        }
        if(!port.inGame()){
            String fatal=port.fatalError();
            if(!fatal.isEmpty()){
                if(fatal.equals("MAINTENANCE")&&secrets.has("slot-01"))port.resetDesktopAttempt();
                failure(fatal,now);
            }
            return;
        }
        if(!matches(current(r))){error("CHARACTER_CHANGED");return;}
        policy.stable(now);
        Object self=r.invoke("aM","f",r.type("aM"),null,new Class<?>[0]);
        int hp=(int)r.get("aM","cz",int.class,self),lv=(int)r.get("aM","cw",int.class,self);
        if(level>0&&lv>level)event("LEVEL_UP",Map.of("level",lv));
        level=lv;
        Object[] bag=(Object[])r.get("aM","b",r.type("[LaT;"),self);
        if(bag!=null&&bag.length>0){
            size=bag.length;free=(int)Arrays.stream(bag).filter(Objects::isNull).count();
            if(policy.bag(free,options.bagThreshold())){
                event("BAG_FULL",Map.of("bagFree",free,"bagSize",size));
                if(options.bagAction()!=2)notice="Hành trang còn "+free+" ô";
                if(options.bagAction()==1&&!(options.mode()==GRIND&&"CLEAN".equals(Data.section(profile,"support").get("onBagFull"))))pause();
            }
        }
        String change=policy.health(hp,now);
        if(!change.isEmpty())event(change,Map.of("map",r.get("cF","W",short.class,null),"zone",r.get("cF","Y",byte.class,null)));
        if(policy.limit(options.deathLimit(),now)){
            event("DEATH_LIMIT",Map.of("deaths",policy.deaths.count(now)));notice="Đạt giới hạn chết trong giờ";
            if(options.deathAction()==1)pause();
            else if(options.deathAction()==2)levels.lower(lv,now);
        }
        if(paused)return;
        if(resumeAt>=0){
            if(now<resumeAt)return;
            if(Boolean.TRUE.equals(r.get("a","e",boolean.class,null))){
                if(now-resumeAt>30000)error("MAP_TIMEOUT");return;
            }
            activate();
        }
        if(day.tick(now,hp))return;
        if(options.mode()==GRIND&&!levels.busy()){
            boolean busy=trip.tick(profile,now);
            var report=trip.report();
            if(report.get("sequence") instanceof Number seq&&seq.longValue()>farmSequence){
                farmSequence=seq.longValue();event(Data.str(report,"code"),Data.section(report,"details"));
                if("FARM_PAUSED".equals(report.get("code")))notice=trip.status();
            }
            status=trip.status();
            if(busy)return;
            if(hp<=0&&policy.requested<0&&port.grindActive()&&(boolean)r.get("B","aq",boolean.class,null)&&(int)r.get("aM","df",int.class,self)>0){
                r.invoke("c","a",void.class,null,new Class<?>[]{boolean.class},true);
                policy.requested=now;event("REVIVE_HSL");
            }
        }
        levels.tick(self,hp,lv,now);
        if(paused)return;
        if(options.mode()==FAN){
            long requests=port.villageRequests();
            boolean busy=port.tickSelfRecovery(profile,now);
            if(!port.buffActive()){error("BUFF_WATCHDOG_DISABLED");return;}
            if(anchor.isEmpty()){
                var info=port.telemetry(profile);
                if(info.containsKey("homeAnchor"))anchor=Data.section(info,"homeAnchor");
            }
            if(port.villageRequests()>requests){
                event("REVIVE_TIMEOUT");policy.requested=now;
            }
            if(!busy){
                port.tickFollow(profile,now);
                if(port.followSettled(now))port.tickBuff(profile,now);
                if(port.followGaveUpCount()>followGaveUp){
                    followGaveUp=port.followGaveUpCount();event("FOLLOW_GAVE_UP");
                    notice="Hết lượt dò khu trong giờ, quay về điểm chờ";
                }
            }
            status=busy?"Quạt · chờ hồi sinh hoặc về chỗ":"Quạt · "+options.target();
        }else if(options.remap()&&(!route.active()||levels.busy())&&(port.grindActive()||levels.waitingForRevive())&&policy.due(now,options.waitSeconds())){
            // While stone farming, StoneRoute owns the return to village and the trip back to its field.
            try{port.returnToVillage();policy.requested=now;event("REVIVE_TIMEOUT");}
            catch(IllegalStateException e){if(!Set.of("NOT_DEAD","TRAVEL_IN_PROGRESS","NOT_IN_GAME").contains(e.getMessage()))throw e;}
        }
        if(policy.requested>=0&&now-policy.requested>=60_000&&!policy.reviveFailed){
            policy.reviveFailed=true;event("REVIVE_FAILED");notice="Hồi sinh thất bại";pause();
        }
    }
}
