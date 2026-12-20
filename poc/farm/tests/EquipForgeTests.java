package nso.farm;

import java.io.*;
import java.lang.reflect.Array;
import java.net.*;
import java.nio.file.*;
import java.util.*;
import javax.microedition.io.SocketConnection;
import org.microemu.MIDletBridge;
import org.microemu.app.Headless;
import nso.poc.common.Json;
import nso.poc.worker.NetAudit;

/** Tests for stat-aware auto-equip (EquipmentScore), AutoUpgradePlanner/Controller, Profiles migration, and Forge API. */
public final class EquipForgeTests {
    static int pass,fail;
    interface Test{void run()throws Exception;}
    static void test(String name,Test body){
        try{body.run();pass++;System.out.println("PASS "+name);}
        catch(Throwable e){fail++;System.out.println("FAIL "+name+" "+e);e.printStackTrace();}
    }
    static void check(boolean cond,String msg){if(!cond)throw new AssertionError(msg);}
    static void rejects(Test body,String code)throws Exception {
        try{body.run();throw new AssertionError("expected "+code);}
        catch(IllegalArgumentException|IllegalStateException e){check(e.getMessage()!=null&&e.getMessage().contains(code),"expected "+code+" got "+e.getMessage());}
    }
    static LegacyInventory.Item item(int slot,int id,int kind,int level,int upgrade,LegacyInventory.Option... opts){
        return new LegacyInventory.Item(new Object(),id,kind,slot,level,2,1,upgrade,false,false,true,"sig-"+id,"",List.of(opts));
    }
    static LegacyInventory.Option opt(int type,String label,int param,boolean active){
        return new LegacyInventory.Option(1,type,label,param,active);
    }

    public static void main(String[] args)throws Exception {
        test("EquipmentScore protects 3x HP+MP gear against 4x MP-only gear and prioritizes MP over HP",()->{
            var cfg=Map.<String,Object>of("rule","SUSTAIN_MP_HP","keepHpMp",true,"mpWeight",3,"hpWeight",2,"atkWeight",2,"defWeight",1,"minScoreGain",1,"allowUpgradeLoss",false);
            var worn3x=item(0,100,2,30,4,opt(0,"HP tối đa: +#",200,true),opt(0,"MP tối đa: +#",150,true));
            var cand4xMpOnly=item(1,101,2,40,4,opt(0,"MP tối đa: +#",250,true));
            check(!EquipmentScore.shouldReplace(cand4xMpOnly,worn3x,3,cfg),"4x MP-only must not replace 3x HP+MP when keepHpMp=true");

            var cand4xBoth=item(2,102,2,40,4,opt(0,"HP tối đa: +#",220,true),opt(0,"MP tối đa: +#",200,true));
            check(EquipmentScore.shouldReplace(cand4xBoth,worn3x,3,cfg),"4x HP+MP with higher stats should replace 3x HP+MP");

            var mpStick=item(3,103,2,30,0,opt(0,"MP tối đa: +#",200,true));
            var hpStick=item(4,104,2,30,0,opt(0,"HP tối đa: +#",200,true));
            check(EquipmentScore.compareCandidates(mpStick,hpStick,3,cfg)>0,"MP weight (3) must beat HP weight (2)");
        });

        test("EquipmentScore respects physical vs magical school attack and ignores inactive +4/+8 options",()->{
            var cfg=Map.<String,Object>of("rule","SUSTAIN_MP_HP","keepHpMp",true,"mpWeight",3,"hpWeight",2,"atkWeight",2,"defWeight",1,"minScoreGain",1);
            check(FarmTrip.storagePriority(item(1,3,26,1,0))>FarmTrip.storagePriority(item(2,2,26,1,0)),"stone grade priority");
            check(FarmTrip.storagePriority(item(2,5,2,50,0))==0,"ignore non-stones");
            var defensive=item(2,202,1,30,0,opt(0,"Kháng băng",5,true),opt(0,"Né tránh",8,true),opt(0,"Giảm trừ sát thương",10,true),opt(0,"Né đòn",80,false));
            var weighted=Map.<String,Object>of("resistWeight",2,"dodgeWeight",3,"reductionWeight",4);
            check(EquipmentScore.evaluate(defensive,3,weighted).score()==104,"independent defensive stats");
            var physOnly=item(0,200,1,30,0,opt(0,"Tấn công ngoại: +#",100,true),opt(3,"Chí mạng: +#",50,false));
            var magOnly=item(1,201,1,30,0,opt(0,"Tấn công nội: +#",500,true));
            check(EquipmentScore.evaluate(physOnly,3,cfg).atk()==100,"Kunai (3) must count ngoại công");
            check(EquipmentScore.evaluate(physOnly,3,cfg).critAcc()==0,"inactive option must be ignored");
            check(EquipmentScore.evaluate(magOnly,3,cfg).atk()==0,"Kunai (3) must ignore nội công");
            check(EquipmentScore.evaluate(magOnly,4,cfg).atk()==500,"Cung (4) must count nội công");

            var legacyCfg=Map.<String,Object>of("rule","LEVEL_HIGHER","allowUpgradeLoss",false);
            var low=item(0,10,2,30,0,opt(0,"HP tối đa: +#",500,true));
            var high=item(1,11,2,40,0);
            check(EquipmentScore.shouldReplace(high,low,3,legacyCfg),"LEVEL_HIGHER keeps legacy level behavior");
        });

        test("AutoUpgradePlanner selects minimum-waste stones and enforces lock, funds, cap and excess rules",()->{
            int[] weights={10,30,90,270,810,2430};
            int[] req={100,200,300,400,600,800};
            int[] cost={1000,2000,3000,4000,5000,6000};
            int[] cap={100,90,80,70,60,50};
            int[] goldCost={2,4,6,8,10,12};
            var tables=new AutoUpgradePlanner.Tables(weights,req,req,req,cost,cost,cost,cap,goldCost);
            var cfg=Data.copy(Data.section(Profiles.defaults("01"),"forge"));
            cfg.put("enabled",true);cfg.put("runAtVillage",false);cfg.put("targetLevel",4);cfg.put("minSuccessPercent",80);cfg.put("maxStoneLevel",4);
            cfg.put("useCareful",false);cfg.put("useInsurance",false);cfg.put("insuranceFromLevel",8);cfg.put("allowLockUnbound",false);
            cfg.put("allowExcessStones",false);cfg.put("reserveYen",5000);cfg.put("reserveGold",0);cfg.put("maxAttempts",10);cfg.put("stopOnFailStreak",3);
            cfg.put("itemKinds",List.of(1));
            var boundWeapon=new AutoUpgradePlanner.Gear(0,800,1,1,12,true,"Kiếm");
            var unboundWeapon=new AutoUpgradePlanner.Gear(1,801,1,0,12,false,"Kiếm chưa khoá");
            var stones=List.of(
                new AutoUpgradePlanner.Stone(2,0,1,10),
                new AutoUpgradePlanner.Stone(3,1,2,30),
                new AutoUpgradePlanner.Stone(4,2,3,90),
                new AutoUpgradePlanner.Stone(5,3,4,270)
            );
            // Only unbound item -> refused
            var lockRefused=AutoUpgradePlanner.plan(List.of(unboundWeapon),stones,List.of(),tables,10,50000,0,0,cfg);
            check("FORGE_LOCK_CONFIRM_REQUIRED".equals(lockRefused.stopReason()),"expected lock refusal got "+lockRefused.stopReason());

            // Level 1 weapon needs 80% of req[1]=200 => 160 power. Best minimal subset is 90 + 90? Wait only one 90 and one 270 -> picks 270 (135% raw, <= 250% excess) over 90+30+10!
            // Wait: 270*100/200 = 135% <= 250%, and maxStoneLevel=4 allows stone4.
            var plan=AutoUpgradePlanner.plan(List.of(boundWeapon),stones,List.of(),tables,10,50000,0,0,cfg);
            check(plan.ready()&&plan.gear().slot()==0&&plan.successPercent()==90,"expected valid plan capped at 90% got "+plan);
            check(plan.stones().size()==1&&plan.stones().get(0).template()==3,"expected single stone4 (270) got "+plan.stones());

            // With maxStoneLevel=3, stones 10+30+90=130 < 160 -> FORGE_STONES_INSUFFICIENT
            cfg.put("maxStoneLevel",3);
            var shortStones=AutoUpgradePlanner.plan(List.of(boundWeapon),stones,List.of(),tables,10,50000,0,0,cfg);
            check("FORGE_STONES_INSUFFICIENT".equals(shortStones.stopReason()),"expected stones insufficient got "+shortStones.stopReason());
            cfg.put("maxStoneLevel",4);

            // Reserve yen check: 6000 yen - 2000 cost < 5000 reserve => FORGE_FUNDS_REQUIRED
            var lowYen=AutoUpgradePlanner.plan(List.of(boundWeapon),stones,List.of(),tables,10,6000,0,0,cfg);
            check("FORGE_FUNDS_REQUIRED".equals(lowYen.stopReason()),"expected funds refusal got "+lowYen.stopReason());

            check(!AutoUpgradePlanner.plan(List.of(boundWeapon),stones,List.of(),tables,10,6000,999999,0,cfg).ready(),"xu covered yen reserve");
            // Target level 4 when weapon is level 4 => FORGE_DONE
            var atTarget=new AutoUpgradePlanner.Gear(0,800,1,4,12,true,"Kiếm");
            var done=AutoUpgradePlanner.plan(List.of(atTarget),stones,List.of(),tables,10,50000,0,0,cfg);
            check("FORGE_DONE".equals(done.stopReason()),"expected FORGE_DONE got "+done.stopReason());

            // The cap changes with the current level, regardless of old profile thresholds.
            var lv4=new AutoUpgradePlanner.Gear(0,800,1,4,12,true,"Kiếm");
            cfg.put("targetLevel",6);cfg.put("maxStoneLevel",5);
            var normalLow=AutoUpgradePlanner.plan(List.of(lv4),List.of(new AutoUpgradePlanner.Stone(5,4,5,810)),List.of(),tables,10,50000,0,20,cfg);
            check(normalLow.ready()&&normalLow.successPercent()==60,"new cap ignored");
            cfg.put("useCareful",true);cfg.put("maxStoneLevel",5);
            check("FORGE_YEN_ONLY".equals(AutoUpgradePlanner.plan(List.of(lv4),stones,List.of(),tables,10,50000,0,20,cfg).stopReason()),"careful spent gold");
            cfg.put("yenOnly",false);
            var carefulOk=AutoUpgradePlanner.plan(List.of(lv4),List.of(new AutoUpgradePlanner.Stone(5,4,5,810)),List.of(),tables,10,50000,0,20,cfg);
            check(carefulOk.ready()&&carefulOk.careful()&&carefulOk.goldCost()==10&&carefulOk.successPercent()==90,"careful plan failed: "+carefulOk);
        });

        test("Profiles migrates old profiles cleanly and validates equip/forge bounds",()->{
            var old=Profiles.defaults("01");Data.section(old,"account").put("username","fixture");
            old.remove("forge");Data.section(old,"equip").remove("rule");Data.section(old,"equip").remove("keepHpMp");
            var migrated=Profiles.validate("01",old,Map.of(),Map.of(),Set.of("Bokken"));
            check("LEVEL_HIGHER".equals(Data.section(migrated,"equip").get("rule")),"old profile rule migration");
            check(Boolean.TRUE.equals(Data.section(migrated,"equip").get("keepHpMp")),"keepHpMp default");
            check(!Data.bool(Data.section(migrated,"forge"),"enabled"),"forge defaults off");

            var badRule=Profiles.defaults("01");Data.section(badRule,"account").put("username","fixture");
            Data.section(badRule,"equip").put("rule","MAGIC_ONLY");
            rejects(()->Profiles.validate("01",badRule,Map.of(),Map.of(),Set.of("Bokken")),"INVALID_OPTION");

            var emptyKinds=Profiles.defaults("01");Data.section(emptyKinds,"account").put("username","fixture");
            Data.section(emptyKinds,"forge").put("enabled",true);Data.section(emptyKinds,"forge").put("itemKinds",List.of());
            rejects(()->Profiles.validate("01",emptyKinds,Map.of(),Map.of(),Set.of("Bokken")),"FORGE_ITEM_KINDS_REQUIRED");

            var fanVillage=Profiles.defaults("02");Data.section(fanVillage,"account").put("username","fan");
            fanVillage.put("role","BUFFER");Data.section(fanVillage,"buff").put("targetName","x");
            Data.section(fanVillage,"forge").put("runAtVillage",true);
            rejects(()->Profiles.validate("02",fanVillage,Map.of(),Map.of(),Set.of("Bokken")),"FORGE_GRINDER_ONLY");
        });

        if(args.length==0) {
            test("FarmDaemon POST /api/slots/01/forge starts/stops simulated forge and rejects viewer",()->{
                Path root=Files.createTempDirectory("nso-forge-daemon");
                var secrets=new Secrets.Memory();
                var remote=new RemoteAccess(List.of(),false,true);
                try(var daemon=new FarmDaemon(root,0,true,secrets,null,false,FarmDaemon.LIVE_DNS,remote)) {
                    daemon.start();
                    String admin=Files.readString(root.resolve("token")).trim();
                    String viewer=Files.readString(root.resolve("viewer-token")).trim();
                    String host="127.0.0.1:"+daemon.port();
                    var p=Profiles.defaults("01");Data.section(p,"account").put("username","u01");
                    check(FarmTests.raw(daemon.port(),"PUT","/api/slots/01/profile",host,null,admin,Json.write(p)).startsWith("HTTP/1.1 200"),"save");
                    check(FarmTests.raw(daemon.port(),"POST","/api/slots/01/start",host,null,admin,"{}").startsWith("HTTP/1.1 200"),"start");
                    String started="";
                    for(int i=0;i<30;i++){
                        String s=FarmTests.raw(daemon.port(),"GET","/api/slots",host,null,admin);
                        if(s.contains("\"RUNNING\""))break;
                        Thread.sleep(100);
                    }
                    check(FarmTests.raw(daemon.port(),"POST","/api/slots/01/forge",host,null,viewer,"{\"action\":\"start\"}").contains("VIEWER_READ_ONLY"),"viewer must be refused");
                    started=FarmTests.raw(daemon.port(),"POST","/api/slots/01/forge",host,null,admin,"{\"action\":\"start\"}");
                    check(started.contains("\"running\":true"),"forge start failed: "+started);
                    String stopped=FarmTests.raw(daemon.port(),"POST","/api/slots/01/forge",host,null,admin,"{\"action\":\"stop\"}");
                    check(stopped.contains("\"running\":false"),"forge stop failed: "+stopped);
                    FarmTests.raw(daemon.port(),"POST","/api/slots/01/stop",host,null,admin,"{}");

                    // Static image assets served safely under strict CSP without auth
                    var http=java.net.http.HttpClient.newHttpClient();
                    var logoRes=http.send(java.net.http.HttpRequest.newBuilder(URI.create("http://"+host+"/assets/brand-logo.png")).build(),java.net.http.HttpResponse.BodyHandlers.ofByteArray());
                    check(logoRes.statusCode()==200,"expected 200 for /assets/brand-logo.png got "+logoRes.statusCode());
                    check("image/png".equals(logoRes.headers().firstValue("Content-Type").orElse("")),"unexpected Content-Type");
                    check(logoRes.headers().firstValue("Content-Security-Policy").orElse("").contains("img-src 'self' blob:"),"missing CSP img-src");
                    byte[] png=logoRes.body();
                    check(png.length>100&&(png[0]&0xff)==0x89&&png[1]=='P'&&png[2]=='N'&&png[3]=='G',"invalid PNG bytes from daemon");
                    var missRes=http.send(java.net.http.HttpRequest.newBuilder(URI.create("http://"+host+"/assets/missing.png")).build(),java.net.http.HttpResponse.BodyHandlers.discarding());
                    check(missRes.statusCode()==404,"expected 404 for missing asset");
                    var travRes=http.send(java.net.http.HttpRequest.newBuilder(URI.create("http://"+host+"/assets/..%2Fservers.json")).build(),java.net.http.HttpResponse.BodyHandlers.discarding());
                    check(travRes.statusCode()==404,"expected 404 for traversal asset");
                }
            });
        }

        if(args.length>0) {
            test("Real game.jar: LegacyInventory reads active/inactive item options and AutoUpgradeController drives packet 21 safely",()->{
                exerciseRealBinary(Path.of(args[0]));
            });
        }

        System.out.println("TOTAL pass="+pass+" fail="+fail);
        if(args.length>0||fail!=0)System.exit(fail==0?0:1);
    }

    private static void exerciseRealBinary(Path game)throws Exception {
        NetAudit.setSink(s->{});NetAudit.installGcf(false);NetAudit.installProxySelector();
        Headless.main(new String[]{"--rms","memory",game.toString()});
        long deadline=System.currentTimeMillis()+15000;
        while(MIDletBridge.getCurrentMIDlet()==null&&System.currentTimeMillis()<deadline)Thread.sleep(10);
        var midlet=MIDletBridge.getCurrentMIDlet();check(midlet!=null,"MIDlet startup");
        while(System.currentTimeMillis()<deadline&&(MIDletBridge.getMIDletAccess()==null||MIDletBridge.getMIDletAccess().getDisplayAccess()==null||MIDletBridge.getMIDletAccess().getDisplayAccess().getCurrent()==null))Thread.sleep(10);
        ClassLoader loader=midlet.getClass().getClassLoader();
        var r=new LegacyAccess(loader);
        PacketMappingTests.r=r;
        PacketMappingTests.world();
        Object self=PacketMappingTests.self;
        r.put("aM","cw",int.class,self,50);r.put("aM","cr",int.class,self,0);
        Object[] bag=(Object[])Array.newInstance(r.type("aT"),32);
        r.put("aM","b",r.type("[LaT;"),self,bag);
        r.put("aM","de",int.class,self,100_000);r.put("aM","dc",int.class,self,0);r.put("aM","df",int.class,self,0);
        r.put("cF","W",short.class,null,(short)1); // village/school map 1
        if(r.get("a","a",r.type("ck"),null)==null)r.put("a","a",r.type("ck"),null,r.type("ck").getConstructor().newInstance());
        for(String f:List.of("W","X","Y","Z","ab","ac","ad","ae","af")) {
            int[] table=new int[17];
            if(f.equals("W")){table[0]=50;table[1]=150;}
            else if(Set.of("X","Y","Z").contains(f))Arrays.fill(table,100);
            else if(Set.of("ab","ac","ad").contains(f))Arrays.fill(table,1000);
            else if(f.equals("ae"))Arrays.fill(table,85);
            else Arrays.fill(table,5);
            r.put("bP",f,int[].class,null,table);
        }

        // Verify LegacyInventory.readOptions on real aT + aU + bq instances
        Object bqMp=r.type("bq").getConstructor().newInstance();
        r.put("bq","E",int.class,bqMp,10);r.put("bq","a",int.class,bqMp,0);r.put("bq","n",String.class,bqMp,"MP tối đa: +#");
        Object bqHide=r.type("bq").getConstructor().newInstance();
        r.put("bq","E",int.class,bqHide,20);r.put("bq","a",int.class,bqHide,3);r.put("bq","n",String.class,bqHide,"Chí mạng: +#");

        Object gearBound=makeItem(r,bag,0,800,1,"Fixture kiếm khoá",true,0,List.of(new Object[]{bqMp,200},new Object[]{bqHide,40}));
        Object stone=makeItem(r,bag,2,1,26,"Fixture đá 2",true,0,List.of());

        var inv=new LegacyInventory(r);
        var world=inv.world();
        var bag0=world.bagSlot(0);
        check(bag0!=null&&bag0.options().size()==2,"options missing from LegacyInventory.Item");
        check(bag0.options().get(0).active()&&!bag0.options().get(1).active(),"upgrade=0 must activate type=0 and keep type=3 (+4) inactive");

        Object template=PacketMappingTests.construct("bf");
        r.put("bf","fc",int.class,template,6);
        Object[] templates=(Object[])Array.newInstance(r.type("bf"),1);templates[0]=template;
        r.put("cD","a",r.type("[Lbf;"),null,templates);
        Object npc=r.type("cD").getConstructor(int.class,int.class,int.class,int.class,int.class).newInstance(0,0,100,100,0);
        Object npcs=PacketMappingTests.construct("cu");PacketMappingTests.add(npcs,npc);
        r.put("bP","V",r.type("cu"),null,npcs);
        var timeout=new AutoUpgradeController(r,inv,()->{});
        var ctrl=new AutoUpgradeController(r,inv,()->{});
        var profile=Profiles.defaults("01");
        Data.section(profile,"forge").putAll(Map.of("enabled",true,"targetLevel",2,"minSuccessPercent",80,"maxStoneLevel",4,"itemKinds",List.of(1),"reserveYen",0));
        PacketMappingTests.clear(PacketMappingTests.queue);
        timeout.start(profile,0);
        timeout.tick(profile,10000);
        check("FORGE_NPC_TIMEOUT".equals(timeout.telemetry().get("lastReason"))&&bag[0]==gearBound,"NPC timeout moved gear");
        ctrl.start(profile,1000L);
        ctrl.tick(profile,1000L);
        check("WAITING_SMITH".equals(ctrl.telemetry().get("phase")),"submitted without blacksmith");
        smithReply(r);
        ctrl.tick(profile,1000L);
        check(ctrl.running()&&"WAITING_ACK".equals(ctrl.telemetry().get("phase")),"controller did not enter WAITING_ACK");
        check(PacketMappingTests.packets().stream().anyMatch(p->{try{return PacketMappingTests.command(p)==21;}catch(Exception e){return false;}}),"real packet 21 not enqueued");
        // While native "Xin chờ..." modal (ck.ie()) is open without buttons, controller must wait instead of aborting
        ctrl.tick(profile,1500L);
        check(ctrl.running()&&"WAITING_ACK".equals(ctrl.telemetry().get("phase")),"controller must wait during ck.ie() wait dialog");
        // Simulate server ACK upgrading gear to +1, clearing materials, and dismissing ck.ie() via a.k()
        r.put("aT","eT",int.class,gearBound,1);
        Arrays.fill((Object[])r.get("bP","G",r.type("[LaT;"),null),null);
        r.invoke("a","k",void.class,null,new Class<?>[0]);
        ctrl.tick(profile,2000L);
        check(((Number)ctrl.telemetry().get("successes")).intValue()==1,"success count not incremented");
        ctrl.stop("STOPPED");
        var cfg=Data.section(profile,"forge");
        cfg.put("targetSlot",0);cfg.put("targetItem",801);
        rejects(()->ctrl.start(profile,3000),"FORGE_TARGET_CHANGED");
        cfg.put("targetItem",800);cfg.put("stopOnFailStreak",1);
        Object decoy=makeItem(r,bag,5,800,1,"Same template",true,0,List.of());
        Object[] worn=(Object[])Array.newInstance(r.type("aT"),16);
        r.put("aM","d",r.type("[LaT;"),self,worn);
        for(String scenario:List.of("FAIL_STREAK","DOWNGRADED","NO_ACK","DISCONNECTED","RESTORE")){
            boolean restore=scenario.equals("RESTORE");
            cfg.put("fromEquipment",restore);cfg.put("targetSlot",restore?1:0);
            r.put("aT","eT",int.class,gearBound,1);
            r.put("aT","eQ",int.class,gearBound,restore?1:0);
            bag[0]=restore?null:gearBound;worn[1]=restore?gearBound:null;
            bag[2]=stone;bag[5]=decoy;
            r.invoke("a","k",void.class,null,new Class<?>[0]);
            r.put("bP","d",r.type("aT"),null,null);
            Arrays.fill((Object[])r.get("bP","G",r.type("[LaT;"),null),null);
            var c=new AutoUpgradeController(r,inv,()->{});
            PacketMappingTests.clear(PacketMappingTests.queue);
            c.start(profile,5000);
            smithReply(r);
            if(restore)c.tick(profile,5050);
            if(restore){
                check("REMOVING".equals(c.telemetry().get("phase"))&&!PacketMappingTests.packets().isEmpty(),"remove request missing");
                c.tick(profile,5100);check("REMOVING".equals(c.telemetry().get("phase")),"did not wait for removal");
                worn[1]=null;bag[0]=gearBound;r.put("aT","eQ",int.class,gearBound,0);
                r.invoke("a","k",void.class,null,new Class<?>[0]);
            }
            c.tick(profile,5500);
            check("WAITING_ACK".equals(c.telemetry().get("phase"))&&r.get("bP","d",r.type("aT"),null)==gearBound,"wrong item "+c.telemetry());
            if(scenario.equals("DISCONNECTED")){
                c.disconnected();c.tick(profile,6000);
                check(((Number)c.telemetry().get("attempts")).intValue()==0,"invented a response");
            }else if(scenario.equals("NO_ACK")){
                c.tick(profile,35500);
            }else{
                r.put("aT","eT",int.class,gearBound,restore?2:scenario.equals("DOWNGRADED")?0:1);
                Arrays.fill((Object[])r.get("bP","G",r.type("[LaT;"),null),null);
                r.invoke("a","k",void.class,null,new Class<?>[0]);
                c.tick(profile,6000);
                if(restore){
                    PacketMappingTests.clear(PacketMappingTests.queue);
                    c.tick(profile,7000);
                    check("RESTORING".equals(c.telemetry().get("phase"))&&!PacketMappingTests.packets().isEmpty(),"no restore "+c.telemetry());
                    bag[0]=null;
                    makeItem(r,worn,1,800,1,"Fixture kiếm khoá",true,2,List.of());
                    c.tick(profile,8000);
                }
            }
            check(!c.running()&&("FORGE_"+(restore?"DONE":scenario)).equals(c.telemetry().get("lastReason")),"unexpected "+c.telemetry());
            check(bag[5]==decoy,"other identical template moved");
            System.out.println("PASS exact item "+scenario);
        }
        check(SlotManager.loginWaitMs("Vui lòng chờ 30 giây rồi đăng nhập lại")==32000,"login cooldown");
    }

    private static void smithReply(LegacyAccess r)throws Exception{
        Object screen=r.invoke("bP","a",r.type("bP"),null,new Class<?>[0]);
        r.invoke("bP","aw",void.class,screen,new Class<?>[]{int.class},10);
    }
    private static Object makeItem(LegacyAccess r,Object[] bag,int slot,int id,int kind,String name,boolean bound,int upgrade,List<Object[]> options)throws Exception {
        Object template=r.type("aW").getConstructor(short.class,byte.class,byte.class,String.class,String.class,byte.class,short.class,short.class,boolean.class)
            .newInstance((short)id,(byte)kind,(byte)0,name,"fixture",(byte)10,(short)0,(short)0,false);
        Object item=r.type("aT").getConstructor().newInstance();
        r.put("aT","a",r.type("aW"),item,template);r.put("aT","eQ",int.class,item,slot);r.put("aT","eR",int.class,item,1);r.put("aT","eT",int.class,item,upgrade);r.put("aT","cg",boolean.class,item,bound);
        if(!options.isEmpty()){
            Object vec=r.type("cu").getConstructor().newInstance();
            for(Object[] pair:options){
                Object au=r.type("aU").getConstructor().newInstance();
                r.put("aU","a",r.type("bq"),au,pair[0]);r.put("aU","E",int.class,au,(Integer)pair[1]);
                vec.getClass().getMethod("addElement",Object.class).invoke(vec,au);
            }
            r.put("aT","F",r.type("cu"),item,vec);
        }
        bag[slot]=item;
        return item;
    }
}
