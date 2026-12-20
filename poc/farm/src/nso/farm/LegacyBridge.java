package nso.farm;
import java.lang.reflect.*;
import java.nio.file.Path;
import java.util.*;
import nso.poc.launcher.NsoPoc;
/** PC-only reflection boundary. Always resolve by BOTH name and descriptor. */
public final class LegacyBridge {
    private final ClassLoader loader;
    private final LegacyAccess access;
    private final LegacyGamePort port;
    private final LoginController login;
    private final boolean gameplayAllowed;
    private final NativeApp nativeApp;
    private final LegacyProgression progression;
    private final LegacyInventory inventory;
    private final FarmPolicy farmPolicy;
    private final FarmTrip trip;
    private final MarkedSales sales;
    private final LegacyObservation observation;
    private final LegacyAutomation automation;
    private final AutoUpgradeController forge;
    private boolean appControl,forgeAttemptedInVisit;
    private Map<String,Object> profile;
    public LegacyBridge(Path game,ClassLoader loader) throws Exception {
        this(game,loader,false);
    }
    public LegacyBridge(Path game,ClassLoader loader,boolean gameplayAllowed) throws Exception {
        String expected=System.getProperty("nso.farm.gameSha256",NsoPoc.PINNED.get("game.jar"));
        if(!expected.equals(NsoPoc.sha256(game)))throw new IllegalStateException("UNSUPPORTED_GAME_HASH");
        this.loader=loader;
        this.gameplayAllowed=gameplayAllowed;
        access=new LegacyAccess(loader);farmPolicy=new FarmPolicy(access);port=new LegacyGamePort(access);login=new LoginController(port);nativeApp=new NativeApp(access);progression=new LegacyProgression(access);inventory=new LegacyInventory(access);trip=new FarmTrip(inventory,port);sales=new MarkedSales(trip,inventory,port);trip.deferred=sales::marked;observation=new LegacyObservation(inventory);automation=new LegacyAutomation(inventory,observation);automation.stopBeforeUse(port::deactivate);forge=new AutoUpgradeController(access,inventory,port::deactivate);
    }
    private Class<?> cls(String s) throws Exception{
        return Class.forName(s,true,loader);
    }
    private Field field(String c,String n,Class<?> type) throws Exception {
        for(Field f:cls(c).getDeclaredFields())if(f.getName().equals(n)&&f.getType()==type){
            f.setAccessible(true);
            return f;
        }
        throw new NoSuchFieldException("MAPPING_MISMATCH: "+c+"."+n+":"+type.getTypeName());
    }
    private Object get(String c,String n,Class<?> t,Object obj)throws Exception{
        return field(c,n,t).get(obj);
    }
    private void set(String c,String n,Class<?> t,Object v)throws Exception{
        field(c,n,t).set(null,v);
        if(!Objects.deepEquals(get(c,n,t,null),v))throw new IllegalStateException("READBACK_FAILED");
    }
    private Object call(String c,String n,Class<?> ret,Class<?>[] types,Object... args)throws Exception {
        for(Method m:cls(c).getDeclaredMethods())if(m.getName().equals(n)&&m.getReturnType()==ret&&Arrays.equals(m.getParameterTypes(),types)){
            m.setAccessible(true);
            return m.invoke(null,args);
        }
        throw new NoSuchMethodException("MAPPING_MISMATCH: "+c+"."+n);
    }
    public Map<String,Object> apply(Map<String,Object> p) throws Exception {
        // Offline config only. Activating gameplay is gated until P5 and complete skill mapping.
        var support=Data.section(p,"support");
        var combat=Data.section(p,"combat");
        var buff=Data.section(p,"buff");
        var party=Data.section(p,"party");
        Map<String,Object> writes=new LinkedHashMap<>();
        writes.put("aM.bZ",false);writes.put("aM.ca",false); // daemon owns point spending, including during as20
        writes.put("aM.bq",Data.bool(Data.section(support,"autoHp"),"enabled"));
        writes.put("aM.br",Data.bool(Data.section(support,"autoMp"),"enabled"));
        writes.put("aM.dn",Data.integer(Data.section(support,"autoHp"),"belowPercent",1,100));
        writes.put("aM.do",Data.integer(Data.section(support,"autoMp"),"belowPercent",1,100));
        // Food: the client eats aM.dp-level food from the bag when its food effect is gone (aM.bN, gated by aM.bs) and,
        // standing in a school/village during auto, buys that level (B.aV, gated by aM.bO, levels up to 50 only).
        writes.put("aM.bs",Data.bool(Data.section(support,"autoFood"),"enabled")||Data.bool(support,"autoBuyFood"));
        writes.put("aM.dp",foodLevel(p));
        writes.put("aM.bO",observation.nativeFood(Data.bool(support,"autoBuyFood")&&!Data.bool(Data.section(support,"foodPurchase"),"enabled")));
        // Support skills (aM.bt): idle self-buff in aM.bN when no task runs, and support skills mixed into the auto task
        // (c.E / c.a). Never for a Fan: its buff scheduler runs with no task, so the client would cast over it.
        writes.put("aM.bt",Data.bool(support,"useSupportSkill")&&!"BUFFER".equals(p.get("role")));
        // The client's own auto menu toggles. Its defaults are ON (aM static init) and RMS may restore them, so they are
        // always written from the profile: with "Chuyển map hết boss" (bK) left on, the hunt rotates zones whenever it
        // finds no target or has to dodge (c.a / c.B), and with "Né PK" (bJ) it dodges every nearby player.
        boolean grinder=!"BUFFER".equals(p.get("role"));
        writes.put("aM.bG",Data.bool(combat,"normal"));
        writes.put("aM.bH",Data.bool(combat,"elite"));
        writes.put("aM.bI",Data.bool(combat,"leader"));
        writes.put("B.aw",grinder&&Data.bool(combat,"usePill"));
        writes.put("B.aq",grinder&&Data.bool(combat,"autoHsl"));
        var loot=Data.section(p,"loot");
        for(var entry:FarmPolicy.GROUPS.entrySet())
            writes.put("aM."+entry.getValue(),grinder&&Data.bool(loot,entry.getKey())&&FarmPolicy.ids(loot,"filter").isEmpty());
        writes.put("aM.eE",Data.integer(loot,"mergeTo",4,7));
        writes.put("aM.bS",grinder&&Data.bool(loot,"mergeStones")&&Data.integer(loot,"mergeMinYen",0,Integer.MAX_VALUE)==0);
        writes.put("aM.eD",Data.integer(loot,"stoneLevel",1,7));
        writes.put("aM.eC",Data.integer(loot,"potionLevel",1,70));
        writes.put("aM.eF",Data.integer(loot,"equipmentLevel",1,60));
        writes.put("aM.bK",Data.bool(support,"changeMapWhenNoBoss"));
        // "Remap" (aM.bW) is supported: the grind task w.F() handles a dead character only when it is on (c.a(true):
        // wait "Chờ hồi sinh" for a living Fan in the party when "Đánh theo nhóm" aM.bL is on, otherwise return to the
        // village with bK.di()); w then walks back to its own map c.F and zone c.G set at activation (B.e(-1,map) ->
        // w.a(-1,map,cF.Y)). Off, w.F() returns at once and the character lies dead for good.
        writes.put("aM.bW",Data.bool(support,"remap")||grinder&&Data.bool(combat,"autoHsl"));
        writes.put("aM.bN",Data.bool(support,"suicideWhenOutOfMp"));
        writes.put("aM.bM",Data.bool(combat,"huntTatl"));
        writes.put("aM.bJ",Data.bool(combat,"dodgePk"));
        writes.put("aM.bL",Data.bool(combat,"followParty"));
        writes.put("aM.bY",Data.bool(combat,"useClone"));
        // 0 = no limit, as the client's own "kts 0" (-1). Otherwise a radius around the anchor set at grind start.
        int range=Data.integer(combat,"attackRange",0,2000);
        writes.put("B.aF",range==0?-1:range);
        writes.put("B.aI",Data.integer(Data.section(p,"loot"),"range",0,2000));
        // B.at exists with descriptors I and Z. Never use getDeclaredField(name).
        set("B","as",boolean.class,false);
        // do not activate auto during offline configuration
        set("B","at",boolean.class,Data.bool(buff,"buff"));
        set("B","au",boolean.class,Data.bool(buff,"revive"));
        set("B","aL",int.class,"BY_NAME".equals(buff.get("target"))?1:0);
        set("B","l",String.class,Data.str(buff,"targetName"));
        set("B","ae",boolean.class,Data.bool(party,"autoParty"));
        set("B","at",int.class,"REQUEST".equals(party.get("role"))?1:0);
        set("B","i",String.class,Data.str(party,"leaderName"));
        // Preflight every scalar descriptor before the batch to detect an incompatible mapping.
        for(var e:writes.entrySet()){
            String[] k=e.getKey().split("\\.");
            field(k[0],k[1],e.getValue() instanceof Boolean?boolean.class:int.class);
        }
        for(var e:writes.entrySet()){
            String[] k=e.getKey().split("\\.");
            set(k[0],k[1],e.getValue() instanceof Boolean?boolean.class:int.class,e.getValue());
        }
        call("B","aQ",void.class,new Class<?>[0]);
        return Map.of("configurationOnly",true,"activated",false,"readback",configuration(),"pending",List.of("configuration-only: call activate after confirmed in-game login","P5 login gate"));
    }
    public Map<String,Object> configuration()throws Exception {
        Map<String,Object> m=new LinkedHashMap<>();
        for(String name:List.of("as","at","au","ae","aw","aq"))m.put("B."+name+":Z",get("B",name,boolean.class,null));
        for(String name:List.of("aF","aI","aL","at"))m.put("B."+name+":I",get("B",name,int.class,null));
        m.put("B.l",get("B","l",String.class,null));
        m.put("B.i",get("B","i",String.class,null));
        for(String name:List.of("dn","do","dp","eD","eC","eF","eE"))m.put("aM."+name,get("aM",name,int.class,null));
        for(String name:List.of("bq","br","bs","bO","bt","bK","bW","bN","bM","bJ","bL","bY","bG","bH","bI","bQ","bR","bP","bS","bT","bU","bV"))m.put("aM."+name,get("aM",name,boolean.class,null));
        return m;
    }
    public Map<String,Object> setServers(List<?> rows)throws Exception {
        int size=rows.size();
        if(size<1||size>32)throw new IllegalArgumentException("INVALID_SERVERS");
        String[] names=new String[size],hosts=new String[size];
        short[] ports=new short[size];
        byte[] indexes=new byte[size];
        int[] order=new int[size];
        for(int i=0;i<size;i++){
            var r=Data.map(rows.get(i));
            names[i]=Data.str(r,"name");
            hosts[i]=Data.str(r,"host");
            if(!hosts[i].matches("[a-zA-Z0-9.-]+")||names[i].isBlank())throw new IllegalArgumentException("INVALID_SERVER");
            ports[i]=(short)Data.integer(r,"port",1,65535);
            indexes[i]=(byte)Data.integer(r,"index",0,127);
            order[i]=i;
        }
        set("nso.GameMidlet","a",String[].class,names);
        set("nso.GameMidlet","b",String[].class,hosts);
        set("nso.GameMidlet","a",short[].class,ports);
        set("nso.GameMidlet","a",byte[].class,indexes);
        set("nso.GameMidlet","a",int[].class,order);
        call("nso.GameMidlet","a",void.class,new Class<?>[0]);
        // replace NJlink, including any stale third-party list
        return Map.of("count",size,"names",List.of(names),"hosts",List.of(hosts));
    }
    private long showElementsUntil;
    private List<Map<String,Object>> detailedRows(List<LegacyInventory.Item> items)throws Exception{
        var rows=inventoryRows(items).stream().<Map<String,Object>>map(LinkedHashMap::new).toList();
        for(int n=0;n<items.size();n++){
            var i=items.get(n);
            if(LegacyInventory.equipment(i))rows.get(n).put("element",i.details()?inventory.element(i):0);
        }
        return rows;
    }
    /** Request only native read-only item details. Inventory objects stay out of SSE. */
    public Map<String,Object> inventoryView()throws Exception{
        if(!port.inGame())throw new IllegalStateException("NOT_IN_GAME");
        var world=inventory.world();
        if(gameplayAllowed&&!appControl)showElementsUntil=System.currentTimeMillis()+30000;
        var rows=detailedRows(world.bag());
        if(!appControl&&profile!=null)sales.describe(world,rows,Data.section(profile,"inventory"));
        return Map.of("gearKnown",world.gearKnown(),"gear",detailedRows(world.gear()),"bag",rows);
    }
    public Map<String,Object> markSale(Map<String,Object> request)throws Exception{
        if(!gameplayAllowed||appControl||!port.inGame()||trip.busy())throw new IllegalStateException("ACTIVITY_NOT_READY");
        sales.mark(Data.integer(request,"slot",0,127),Data.str(request,"key"),Data.bool(request,"marked"),Data.section(profile,"inventory"));
        return Map.of("ok",true);
    }
    static List<Map<String,Object>> inventoryRows(List<LegacyInventory.Item> items){
        return items.stream().map(i->Map.<String,Object>of(
            "id",i.id(),"type",i.type(),"slot",i.slot(),"level",i.level(),"count",i.count(),"upgrade",i.upgrade(),
            "bound",i.bound(),"timed",i.timed(),"details",i.details(),
            "options",i.options().stream().limit(32).map(o->Map.of("id",o.id(),"label",o.label(),"value",o.param(),"active",o.active())).toList()
        )).toList();
    }
    private long nextSurvey;
    private int surveyMap=-1,surveyZone=-1;
    private void survey(Map<String,Object> snapshot){
        long now=System.currentTimeMillis();
        int map=((Number)snapshot.get("map")).intValue(),zone=((Number)snapshot.get("zone")).intValue();
        if(map!=surveyMap||zone!=surveyZone){surveyMap=map;surveyZone=zone;nextSurvey=now+5000;return;}
        if(now<nextSurvey)return;
        nextSurvey=now+5000;
        try{
            if(Boolean.TRUE.equals(get("a","e",boolean.class,null))){surveyMap=-1;return;}
            Set<Integer> npcs=new TreeSet<>();
            for(Object npc:access.list(get("bP","V",cls("cu"),null))){
                if(npc==null)continue;
                Object template=get("cD","a",cls("bf"),npc);
                if(template!=null)npcId(npcs,(int)get("bf","fc",int.class,template));
            }
            var mobs=new LinkedHashSet<Map<String,Integer>>();
            for(Object mob:access.list(get("bP","U",cls("cu"),null))){
                if(mob==null)continue;
                int id=(int)get("cC","b",int.class,mob),level=(short)get("cC","U",short.class,mob);
                if(id>=0&&id<=32767&&level>0&&level<=255)mobs.add(Map.of("id",id,"level",level));
                if(mobs.size()>=64)break;
            }
            if(map==(short)get("cF","W",short.class,null)&&zone==(byte)get("cF","Y",byte.class,null)
                &&!Boolean.TRUE.equals(get("a","e",boolean.class,null)))
                snapshot.put("survey",Map.of("map",map,"zone",zone,"npcs",List.copyOf(npcs),"mobs",List.copyOf(mobs)));
        }catch(Exception unavailable){surveyMap=-1;}
    }
    private static void npcId(Set<Integer> ids,int id){if(id>=0&&id<=255)ids.add(id);}

    // Targeting evidence only, not proof of the last hit.
    private String pressure(Object self){
        try{
            int id=(int)get("aM","cq",int.class,self);
            boolean pk=false,mob=false;
            for(Object other:port.visibleCharacters())
                if(other!=null&&other!=self&&id>0&&(int)get("aM","dh",int.class,other)==id)pk=true;
            for(Object enemy:access.list(get("bP","U",cls("cu"),null)))
                if(enemy!=null&&get("cC","k",cls("aM"),enemy)==self){mob=true;break;}
            return pk?(mob?"BOTH_TARGETING":"PK_TARGETING"):(mob?"MOB_TARGETING":"UNKNOWN");
        }catch(Exception unavailable){return "UNKNOWN";}
    }
    private int previousFanHp=-1;
    public Map<String,Object> snapshot()throws Exception {
        if(gameplayAllowed)tick();
        Object ch=call("aM","f",cls("aM"),new Class<?>[0]);
        Map<String,Object> m=new LinkedHashMap<>();
        String name=ch==null?null:(String)get("aM","s",String.class,ch);
        Object session=call("bD","a",cls("bD"),new Class<?>[0]);
        boolean connected=get("bD","a",cls("javax.microedition.io.SocketConnection"),session)!=null
            && get("bD","c",java.io.DataInputStream.class,session)!=null;
        boolean inGame=port.inGame();
        m.put("connected",connected);
        m.put("inGame",inGame);if(!inGame)surveyMap=-1;
        m.put("characterName",inGame?name:"");
        m.put("map",get("cF","W",short.class,null));
        m.put("zone",get("cF","Y",byte.class,null));
        if(inGame){
            for(var e:Map.of("hp","cz","maxHp","cB","mp","cx","maxMp","cy","level","cw","yen","de").entrySet())m.put(e.getKey(),get("aM",e.getValue(),int.class,ch));
            if(profile!=null&&"BUFFER".equals(profile.get("role"))){
                int hp=(int)m.get("hp");
                if(hp<previousFanHp)m.put("hpPressure",pressure(ch));
                previousFanHp=hp;
            }
            Object[] bag=(Object[])get("aM","b",cls("[LaT;"),ch);
            if(bag!=null){m.put("bagSize",bag.length);m.put("bagFree",Arrays.stream(bag).filter(Objects::isNull).count());}
            m.put("exp",get("aM","ar",long.class,ch));
            // bP.a(JZ)V subtracts c[level] from cumulative EXP, storing the remainder in aM.at.
            int level=((Number)m.get("level")).intValue();
            long[] costs=(long[])get("bP","c",long[].class,null);
            long earned=(long)get("aM","at",long.class,ch);
            if(costs!=null&&level>=0&&level<costs.length&&earned>=0&&earned<costs[level]){
                m.put("levelExp",earned);m.put("levelCost",costs[level]);
            }
            List<Object> schools=new ArrayList<>();Object[] schoolRows=(Object[])access.get("bP","a",cls("[Lbe;"),null);if(schoolRows!=null)for(Object school:schoolRows)if(school!=null){int id=(int)access.get("be","E",int.class,school);String label=Objects.toString(access.get("be","n",String.class,school),"");if(id>=1&&id<=6)schools.add(Map.of("id",id,"name",label));}m.put("schools",schools);
            survey(m);
            var world=inventory.world();m.put("school",world.school());m.put("gender",world.gender());
            m.put("hpPotions",world.bag().stream().filter(i->i.type()==16).mapToInt(LegacyInventory.Item::count).sum());m.put("mpPotions",world.bag().stream().filter(i->i.type()==17).mapToInt(LegacyInventory.Item::count).sum());
            m.put("hpPotionsUsable",world.bag().stream().filter(i->i.type()==16&&i.level()<=world.level()&&(i.gender()==2||i.gender()==world.gender())).mapToInt(LegacyInventory.Item::count).sum());m.put("mpPotionsUsable",world.bag().stream().filter(i->i.type()==17&&i.level()<=world.level()&&(i.gender()==2||i.gender()==world.gender())).mapToInt(LegacyInventory.Item::count).sum());
            m.put("forgeItems",java.util.stream.Stream.concat(world.bag().stream(),world.gear().stream())
                .filter(i->i.type()>=0&&i.type()<10||i.type()==26||i.type()==18)
                .map(i->Map.of("id",i.id(),"slot",i.slot(),"kind",i.type(),"level",i.level(),"upgrade",i.upgrade(),"bound",i.bound(),"worn",world.gear().contains(i))).toList());
            m.put("xu",world.xu());m.put("gold",world.gold());
            if(appControl)observation.poll(System.currentTimeMillis());
            m.put("farmTrip",trip.busy()?trip.status():"");
            m.put("farmReport",trip.report());sales.snapshot(m);
            m.put("observation",observation.snapshot());m.put("automation",automation.telemetry());m.put("forge",forge.telemetry());
            m.put("equipmentSignature",world.gearKnown()?equipmentSignature(world):"UNKNOWN");m.put("skillBarModel",Arrays.stream((int[])access.get("V","H",int[].class,null)).boxed().toList());
            m.put("effects",port.effects(ch));
            m.putAll(progression.telemetry());
            m.put("mainQuest",port.mainQuestStatus());
            m.put("daily",port.dailyStatus());
            m.put("taThu",port.taThuStatus());m.put("cave",port.caveStatus());m.put("reputation",port.ameji.status());
            m.put("questObjectives",port.ameji.objectives(ch));
        }
        m.put("hudHidden",LegacyGuardAgent.hudHidden());
        m.put("loginPhase",login.phase().name());
        if(!login.error().isEmpty())m.put("fatalError",login.error());
        if(!inGame){String alert=port.alertText();if(!alert.isEmpty())m.put("loginMessage",alert);}
        m.put("visibleCharacters",port.visibleNames());
        m.put("buffReason",port.buffReason());
        m.put("grindActive",port.grindActive());
        m.put("buffEnabled",port.buffActive());
        m.put("buffActive",port.buffActive());
        m.put("skills",skills(ch));
        m.putAll(port.telemetry(profile));
        return m;
    }
    private List<Object> skills(Object ch)throws Exception {
        if(ch==null)return List.of();
        Object list=get("aM","y",cls("cu"),ch);
        if(list==null)return List.of();
        return new ArrayList<>(port.skillSnapshot());
    }

    public boolean serverSelectionReady()throws Exception {
        return profile!=null||cls("bW").isInstance(get("a","a",cls("cq"),null));
    }
    public Map<String,Object> configure(Map<String,Object> p)throws Exception {
        port.preflight();
        if(gameplayAllowed) { cls("bv"); LegacyGuardAgent.require(); }
        List<?> servers=(List<?>)Data.parse(new String(LegacyBridge.class.getResourceAsStream("/farm/servers.json").readAllBytes(),java.nio.charset.StandardCharsets.UTF_8));
        String server=Data.str(Data.section(p,"account"),"server");Map<String,Object> selected=null;
        for(int n=0;n<servers.size();n++)if(server.equals(Data.str(Data.map(servers.get(n)),"name"))) {
            selected=Data.copy(Data.map(servers.get(n)));selected.put("position",n);
        }
        if(selected==null)throw new IllegalArgumentException("UNKNOWN_SERVER");
        setServers(servers);port.configureServer(selected);profile=Data.copy(p);
        apply(profile);
        return Map.of("configured",true,"guarded",LegacyGuardAgent.blocked(),"gameplayAllowed",gameplayAllowed);
    }
    public Map<String,Object> login(String username,char[] password)throws Exception {
        try {
            requireGameplay();
            if(profile==null)throw new IllegalStateException("CONFIGURE_REQUIRED");
            if(!username.equals(Data.str(Data.section(profile,"account"),"username")))throw new IllegalArgumentException("ACCOUNT_MISMATCH");
            login.begin(username,password,Objects.toString(Data.section(profile,"account").get("characterName"),""),System.currentTimeMillis());
            return Map.of("loginPhase",login.phase().name());
        } finally { Arrays.fill(password,'\0'); }
    }
    private void requireGameplay() {
        if(!gameplayAllowed)throw new IllegalStateException("NETWORK_GATE_P5");
        LegacyGuardAgent.require();
    }
    public Map<String,Object> travel(int map)throws Exception {
        requireGameplay();
        if(profile==null||!"BUFFER".equals(profile.get("role")))throw new IllegalStateException("BUFFER_ROLE_REQUIRED");
        return port.travel(map);
    }
    public Map<String,Object> changeZone(int zone)throws Exception {
        requireGameplay();
        if(profile==null||!"BUFFER".equals(profile.get("role")))throw new IllegalStateException("BUFFER_ROLE_REQUIRED");
        return port.changeZone(zone);
    }
    /**
     * Daily quests for a GRINDER: start/stop the client's own quest task, and travel back to the grinding map/zone
     * afterwards (only while grinding is off; activation resumes it). Other actions are rejected.
     */
    public Map<String,Object> mainQuest(Map<String,Object> command)throws Exception {
        requireGameplay();if(appControl)throw new IllegalStateException("APP_CONTROL_ACTIVE");
        if(profile==null)throw new IllegalStateException("CONFIGURE_REQUIRED");
        return switch(Data.str(command,"action")) {
            case "start"->{
                var current=Data.copy(profile);if(command.containsKey("school"))Data.section(current,"newCharacter").put("school",Data.integer(command,"school",0,6));
                validateActivation(current);progression.validateSkills(current);progression.skillBar(current);yield port.startMainQuest(current);
            }
            case "stop"->port.stopMainQuest();
            case "travel"->port.travel(Data.integer(command,"map",0,255));
            case "zone"->port.changeZone(Data.integer(command,"zone",0,29));
            default->throw new IllegalArgumentException("UNSUPPORTED_DAILY_ACTION");
        };
    }
    public Map<String,Object> daily(Map<String,Object> command)throws Exception {
        requireGameplay();
        if(trip.busy())throw new IllegalStateException("FARM_TRIP_ACTIVE");
        if(appControl)throw new IllegalStateException("APP_CONTROL_ACTIVE");
        if(profile==null)throw new IllegalStateException("CONFIGURE_REQUIRED");
        if(!"GRINDER".equals(profile.get("role")))throw new IllegalStateException("DAILY_GRINDER_ONLY");
        switch(Data.str(command,"action")) {
            case "start": return port.startDaily(profile);
            case "stop": return port.stopDaily();
            case "travel": return port.travel(Data.integer(command,"map",0,255));
            case "zone": return port.changeZone(Data.integer(command,"zone",0,127));
            default: throw new IllegalArgumentException("UNSUPPORTED_DAILY_ACTION");
        }
    }
    /** Mutually exclusive activities use the same travel and return commands as the daily task. */
    public Map<String,Object> activity(Map<String,Object> command)throws Exception{
        requireGameplay();
        if(trip.busy()||appControl||profile==null||!"GRINDER".equals(profile.get("role")))throw new IllegalStateException("ACTIVITY_NOT_READY");
        String kind=Data.str(command,"cmd");
        switch(Data.str(command,"action")){
            case "start"->{
                switch(kind){
                    case "cave"->{
                        int min=Data.integer(Data.section(profile,"cave"),"minWeaponLevel",0,150);
                        if(min>0){
                            var w=inventory.world();
                            if(!w.gearKnown()||w.gear().stream().noneMatch(i->i.type()==1&&i.level()>=min))
                                throw new IllegalStateException("CAVE_WEAPON_REQUIRED");
                        }
                        port.startCave(profile);
                    }
                    case "reputation"->port.ameji.start(Data.section(profile,kind),System.currentTimeMillis());
                    case "rest"->{port.deactivate();port.travel(DailyQuestController.REST_MAP);}
                    default->throw new IllegalArgumentException("INVALID_ACTIVITY");
                }
            }
            case "stop"->{if(kind.equals("cave"))port.stopCave();if(kind.equals("reputation"))port.ameji.finish("STOPPED");}
            case "travel"->{return port.travel(Data.integer(command,"map",0,255));}
            case "zone"->{return port.changeZone(Data.integer(command,"zone",0,127));}
            default->throw new IllegalArgumentException("INVALID_ACTIVITY");
        }
        return Map.of("accepted",true);
    }
    public Map<String,Object> taThu(Map<String,Object> command)throws Exception {
        requireGameplay();
        if(trip.busy())throw new IllegalStateException("FARM_TRIP_ACTIVE");
        if(appControl)throw new IllegalStateException("APP_CONTROL_ACTIVE");
        if(profile==null)throw new IllegalStateException("CONFIGURE_REQUIRED");
        if(!"GRINDER".equals(profile.get("role")))throw new IllegalStateException("TA_THU_GRINDER_ONLY");
        switch(Data.str(command,"action")) {
            case "start": return port.startTaThu(profile);
            case "stop": return port.stopTaThu();
            case "travel": return port.travel(Data.integer(command,"map",0,255));
            case "zone": return port.huntZone(Data.integer(command,"zone",0,127));
            default: throw new IllegalArgumentException("UNSUPPORTED_TA_THU_ACTION");
        }
    }
    public Map<String,Object> coordination(Map<String,Object> target,Map<String,Object> home)throws Exception {
        return coordination(target,home,List.of());
    }
    public Map<String,Object> coordination(Map<String,Object> target,Map<String,Object> home,List<?> targets)throws Exception {
        return coordination(target,home,targets,Map.of());
    }
    /** buffEffects: skill template id → effect template id, learned earlier and persisted by the daemon for this server. */
    public Map<String,Object> coordination(Map<String,Object> target,Map<String,Object> home,List<?> targets,Map<?,?> buffEffects)throws Exception {
        requireGameplay();
        if(profile==null||!"BUFFER".equals(profile.get("role")))throw new IllegalStateException("BUFFER_ROLE_REQUIRED");
        port.buffEffects(buffEffects);
        port.coordination(profile,target,home,targets);return Map.of("updated",true);
    }
    public Map<String,Object> activate(Map<String,Object> p,boolean buffActive)throws Exception {return activate(p,buffActive,-1);}
    public Map<String,Object> activate(Map<String,Object> p,boolean buffActive,int targetMap)throws Exception {
        if(targetMap < -1||targetMap>255)throw new IllegalArgumentException("INVALID_TARGET_MAP");
        requireGameplay();
        if(trip.busy())throw new IllegalStateException("FARM_TRIP_ACTIVE");
        if(appControl)throw new IllegalStateException("APP_CONTROL_ACTIVE");
        if(profile==null)throw new IllegalStateException("CONFIGURE_REQUIRED");
        for(String key:List.of("account","network","role","party"))
            if(!Objects.equals(profile.get(key),p.get(key)))throw new IllegalStateException("RECONFIGURE_REQUIRED");
        validateActivation(p);
        try {
            progression.validateSkills(p);progression.skillBar(p);
            apply(p);profile=Data.copy(p);
            if("GRINDER".equals(profile.get("role")))farmPolicy.filter(FarmPolicy.ids(Data.section(profile,"loot"),"filter"));
            var result=port.activate(profile,buffActive,targetMap);automation.activated();forge.activated();forgeAttemptedInVisit=false;return result;
        }catch(Exception failed){port.deactivate();trip.reset();farmPolicy.restore();throw failed;}
    }
    /** Settings with no client mapping yet: must stay off. Single source for validation and the dashboard (/api/info). */
    public static final List<String> UNSUPPORTED_SUPPORT=List.of();
    /** The food levels the client's own menu offers (bP.b): it eats exactly this level. */
    public static final List<Integer> FOOD_LEVELS=List.of(1,10,20,30,40,50,60,70,90);
    /** B.aV buys only levels up to 50 (level 50 is shop item 7, lower ones level/10). */
    public static final int MAX_BUY_FOOD_LEVEL=50;
    static int foodLevel(Map<String,Object> p) {
        var support=Data.section(p,"support");
        int level=Data.integer(Data.section(support,"autoFood"),"foodLevel",1,130);
        boolean used=Data.bool(Data.section(support,"autoFood"),"enabled")||Data.bool(support,"autoBuyFood");
        if(used&&!FOOD_LEVELS.contains(level))throw new IllegalArgumentException("UNSUPPORTED_FOOD_LEVEL");
        if(Data.bool(support,"autoBuyFood")&&level>MAX_BUY_FOOD_LEVEL&&!Data.bool(Data.section(support,"foodPurchase"),"enabled"))throw new IllegalArgumentException("FOOD_LEVEL_NOT_BUYABLE");
        return level;
    }
    public static final List<String> UNSUPPORTED_COMBAT=List.of();
    public static final List<String> GRINDER_MOB_FILTER=List.of("normal","elite","leader");
    /** Dotted profile paths the dashboard must keep off, and those a GRINDER must keep on. */
    public static List<String> unsupportedPaths(){
        var paths=new ArrayList<String>();for(String f:UNSUPPORTED_SUPPORT)paths.add("support."+f);
        for(String f:UNSUPPORTED_COMBAT)paths.add("combat."+f);paths.add("buff.grindWhenIdle");return List.copyOf(paths);
    }
    public static List<String> grinderRequiredPaths(){
        return List.of();
    }
    public static void validateActivation(Map<String,Object> p) {
        var support=Data.section(p,"support");var combat=Data.section(p,"combat");var buff=Data.section(p,"buff");
        if(Boolean.TRUE.equals(buff.get("grindWhenIdle")))throw new IllegalArgumentException("UNSUPPORTED_IDLE_GRIND");
        for(String field:UNSUPPORTED_SUPPORT)
            if(Data.bool(support,field))throw new IllegalArgumentException("UNSUPPORTED_SETTING");
        foodLevel(p);
        if(!"BUFFER".equals(p.get("role"))&&Boolean.TRUE.equals(buff.get("reviveSelf")))throw new IllegalArgumentException("SELF_REVIVE_BUFFER_ONLY");
        if("BUFFER".equals(p.get("role"))&&Data.bool(support,"useSupportSkill"))throw new IllegalArgumentException("SUPPORT_SKILL_GRINDER_ONLY");
        // A Fan runs no client task, so the client's remap would never act for it.
        if("BUFFER".equals(p.get("role"))&&Data.bool(support,"remap"))throw new IllegalArgumentException("REMAP_GRINDER_ONLY");
        for(String field:UNSUPPORTED_COMBAT)
            if(Data.bool(combat,field))throw new IllegalArgumentException("UNSUPPORTED_COMBAT_SETTING");
        if(!"BUFFER".equals(p.get("role"))) {
            if(GRINDER_MOB_FILTER.stream().noneMatch(k->Data.bool(combat,k)))throw new IllegalArgumentException("MOB_FILTER_EMPTY");
            // HP/MP potions are optional: the client's A.w()/A.u() check aM.bq/aM.br before using a potion.
        }
        if((Data.bool(buff,"farBuff")||Data.bool(buff,"farRevive"))&&!Boolean.TRUE.equals(buff.get("returnAfterBuff")))throw new IllegalArgumentException("UNSUPPORTED_FAR_BUFF");
        FarmPolicy.ids(Data.section(p,"loot"),"filter");
        if(Data.bool(Data.section(support,"foodPurchase"),"enabled")&&(Data.integer(Data.section(support,"foodPurchase"),"item",-1,32767)<0||Data.integer(Data.section(support,"foodPurchase"),"maxUnitPrice",0,Integer.MAX_VALUE)==0))throw new IllegalArgumentException("PURCHASE_CONFIG_REQUIRED");
    }
    public Map<String,Object> tick()throws Exception {
        login.tick(System.currentTimeMillis());
        if(forge.running()&&!port.connected())forge.disconnected();
        automation.expirePurchase(System.currentTimeMillis());
        if(appControl){if(profile!=null&&port.inGame())observation.poll(System.currentTimeMillis());return Map.of("reason","APP_CONTROL");}
        if(profile!=null && port.inGame()) {
            var loot=Data.section(profile,"loot");
            if("GRINDER".equals(profile.get("role"))&&Data.bool(loot,"mergeStones")){
                int minimum=Data.integer(loot,"mergeMinYen",0,Integer.MAX_VALUE);
                if(minimum>0){
                    Object self=call("aM","f",cls("aM"),new Class<?>[0]);
                    boolean allow=self!=null&&port.grindActive()&&!forge.running()&&!trip.busy()
                        &&(int)get("aM","de",int.class,self)>minimum;
                    if((boolean)get("aM","bS",boolean.class,null)!=allow)set("aM","bS",boolean.class,allow);
                }
            }
            observation.checkFoodMap();
            Object me=call("aM","f",cls("aM"),new Class<?>[0]);
            if(sales.tick((int)get("aM","cz",int.class,me),(short)get("cF","W",short.class,null),
                !trip.busy()&&!automation.busy()&&!forge.running()&&!port.ameji.active(),
                Data.section(profile,"inventory"),System.currentTimeMillis()))return Map.of("reason","SELLING_MARKED");
            if(port.ameji.active()){port.ameji.tick(System.currentTimeMillis());return port.ameji.status();}
            if(port.tickCave(profile,System.currentTimeMillis()))return port.caveStatus();
            if(port.tickSelfRecovery(profile,System.currentTimeMillis()))return Map.of("reason",port.buffReason());
            if(forge.running()){forge.tick(profile,System.currentTimeMillis());return Map.of("reason","FORGE_RUNNING");}
            long now=System.currentTimeMillis();
            if(!automation.busy()&&!trip.busy()&&(now<showElementsUntil||
                ("SELL_OTHER".equals(Data.section(profile,"inventory").get("action"))&&
                 "CLEAN".equals(Data.section(profile,"support").get("onBagFull")))))
                inventory.refreshElements(now<showElementsUntil,now);
            if("GRINDER".equals(profile.get("role"))&&!automation.busy()&&trip.tick(profile,System.currentTimeMillis()))
                return Map.of("reason",trip.status());
            if(port.grindActive()||Boolean.TRUE.equals(port.mainQuestStatus().get("running")))progression.tick(profile,System.currentTimeMillis());
            automation.tick(profile,System.currentTimeMillis(),port.grindActive());
            if(!port.grindActive())port.tickParty();
            port.tickFollow(profile,System.currentTimeMillis());
            if(port.buffActive()&&port.followSettled(System.currentTimeMillis()))return port.tickBuff(profile,System.currentTimeMillis());
        }
        return Map.of("reason",port.buffReason());
    }
    private static String equipmentSignature(LegacyInventory.World world)throws Exception {
        String key=world.gear().stream().map(i->i.signature()+":"+i.upgrade()+":"+i.bound()).sorted().toList().toString();
        return HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest(key.getBytes(java.nio.charset.StandardCharsets.UTF_8)));
    }
    public void observed(Map<String,Object> data){automation.catalog(data);port.ameji.catalog(data);}
    public Map<String,Object> resupply(Map<String,Object> p)throws Exception {
        requireGameplay();if(appControl)throw new IllegalStateException("APP_CONTROL_ACTIVE");
        if(trip.busy()||!port.inGame()||!"GRINDER".equals(p.get("role")))return Map.of("busy",false,"deactivated",false);
        validateActivation(p);var world=inventory.world();Object self=access.invoke("aM","f",cls("aM"),null,new Class<?>[0]);
        if(forge.running())return Map.of("busy",true,"deactivated",true,"forging",true);
        boolean buyEnabled=Data.bool(Data.section(p,"support"),"autoBuyFood")&&Data.bool(Data.section(Data.section(p,"support"),"foodPurchase"),"enabled");
        var forgeCfg=Data.section(p,"forge");
        boolean forgeEnabled=Data.bool(forgeCfg,"enabled")&&Data.bool(forgeCfg,"runAtVillage")&&!forgeAttemptedInVisit;
        if((!buyEnabled&&!forgeEnabled)||!inventory.village(world.map())||(int)access.get("aM","cz",int.class,self)<=0)return Map.of("busy",false,"deactivated",false);
        Object task=access.get("B","c",cls("c"),null);if(task!=null&&!cls("w").isInstance(task))return Map.of("busy",false,"deactivated",false);
        port.deactivate();
        if(buyEnabled&&automation.resupply(p,System.currentTimeMillis()))return Map.of("busy",true,"deactivated",true);
        if(forgeEnabled&&!automation.busy()){
            forgeAttemptedInVisit=true;
            try{
                forge.start(p,System.currentTimeMillis());
                profile=Data.copy(p);
                return Map.of("busy",true,"deactivated",true,"forging",true);
            }catch(IllegalStateException unavailable){
                if(!unavailable.getMessage().startsWith("FORGE_"))throw unavailable;
                return Map.of("busy",false,"deactivated",true,"forgeSkipped",unavailable.getMessage());
            }
        }
        return Map.of("busy",false,"deactivated",true);
    }
    public Map<String,Object> forge(Map<String,Object> command)throws Exception {
        requireGameplay();
        if(trip.busy())throw new IllegalStateException("FARM_TRIP_ACTIVE");
        if(appControl)throw new IllegalStateException("APP_CONTROL_ACTIVE");
        if(profile==null)throw new IllegalStateException("CONFIGURE_REQUIRED");
        return switch(Data.str(command,"action")) {
            case "start"->{
                if(!port.inGame())throw new IllegalStateException("NOT_IN_GAME");
                if(automation.busy())throw new IllegalStateException("ITEM_ACTION_PENDING");
                yield forge.start(profile,System.currentTimeMillis());
            }
            case "stop"->forge.stop("STOPPED");
            default->throw new IllegalArgumentException("UNSUPPORTED_FORGE_ACTION");
        };
    }
    public Map<String,Object> returnToVillage()throws Exception {requireGameplay();return port.returnToVillage();}
    public Map<String,Object> deactivate()throws Exception {
        if(port.ameji.active())port.ameji.finish("STOPPED");
        login.close();if(forge.running())forge.stop("STOPPED");port.deactivate();trip.reset();farmPolicy.restore();return Map.of("activated",false,"buffActive",false,"grindActive",false);
    }
    public Map<String,Object> appControl(boolean enabled)throws Exception {
        requireGameplay();
        if(!port.inGame())throw new IllegalStateException("APP_REQUIRES_IN_GAME");
        if(enabled&&trip.busy())throw new IllegalStateException("FARM_TRIP_ACTIVE");
        if(enabled&&automation.busy())throw new IllegalStateException("ITEM_ACTION_PENDING");
        if(enabled&&forge.running())throw new IllegalStateException("FORGE_ACTIVE");
        if(appControl!=enabled) {
            if(enabled){nativeApp.rememberManaged();automation.activated();}
            port.deactivate();trip.reset();farmPolicy.restore();
            if(!enabled) {
                observation.enabled(false);
                nativeApp.open("game");
                nativeApp.restoreManaged();
            }
            appControl=enabled;
        }
        return Map.of("control",appControl,"entries",NativeApp.entries());
    }
    public Map<String,Object> app(Map<String,Object> request)throws Exception {
        requireGameplay();
        if(!port.inGame())throw new IllegalStateException("APP_REQUIRES_IN_GAME");
        if(!appControl){
            if(!request.isEmpty())throw new IllegalStateException("APP_CONTROL_REQUIRED");
            return Map.of("control",false,"entries",NativeApp.entries());
        }
        if("record".equals(request.get("op"))){observation.enabled(Data.bool(request,"enabled"));request=Map.of();}
        var view=request.isEmpty()?nativeApp.snapshot():nativeApp.operate(request);
        var result=new LinkedHashMap<String,Object>(view);result.put("observation",observation.snapshot());result.put("control",true);result.put("entries",NativeApp.entries());return result;
    }
}
