package nso.farm;

import java.nio.file.*;
import java.util.*;

/** Pure/offline evidence store, profile migration and comparable map measurements. No game class or socket is loaded. */
public final class ObservedTests {
    static int passed;
    interface Test {void run()throws Exception;}
    static void check(boolean ok,String why){if(!ok)throw new AssertionError(why);}
    static void test(String name,Test body)throws Exception{body.run();System.out.println("PASS "+name);passed++;}
    static void rejects(Test body)throws Exception{try{body.run();throw new AssertionError("accepted invalid value");}catch(IllegalArgumentException|IllegalStateException expected){}}
    static Map<String,Object> book(int skill){return new LinkedHashMap<>(Map.of("item",90,"signature","a".repeat(64),"type",24,"level",30,"gender",0,"school",6,"skill",skill));}
    public static void main(String[] args)throws Exception {
        test("profile migration: automation opt-in, strict purchase limits, explicit book rules",()->{
            var p=Profiles.defaults("01");Data.section(p,"account").put("username","fixture");Data.section(p,"support").remove("potion");Data.section(p,"support").remove("foodPurchase");Data.section(p,"support").remove("onPotionLow");Data.section(p,"combat").remove("books");Data.section(p,"combat").remove("autoSkillOrder");Data.section(p,"equip").remove("allowUpgradeLoss");
            var migrated=Profiles.validate("01",p,Map.of(),Map.of(),Set.of("Bokken"));check(!Data.bool(Data.section(Data.section(migrated,"support"),"potion"),"monitor")&&!Data.bool(Data.section(migrated,"equip"),"allowUpgradeLoss"),"migration enabled new actions");
            Data.section(migrated,"support").put("autoBuyPotion",true);
            var oldPotion=Data.section(Data.section(migrated,"support"),"potion");
            oldPotion.putAll(Map.of("hpItem",1,"maxUnitPrice",100,"buyTo",1));
            var upgraded=Profiles.validate("01",migrated,Map.of(),Map.of(),Set.of("Bokken"));
            check(!Data.section(upgraded,"support").containsKey("autoBuyPotion")&&!Data.section(Data.section(upgraded,"support"),"potion").containsKey("hpItem"),"removed purchase settings survived migration");
            LegacyBridge.validateActivation(upgraded);
            Data.section(migrated,"combat").put("books",List.of(Map.of("item",90,"minLevel",20,"school",6,"gender",2)));Profiles.validate("01",migrated,Map.of(),Map.of(),Set.of("Bokken"));
            Data.section(migrated,"combat").put("books",List.of(Map.of("item",90,"minLevel",20,"school",6,"gender",2,"guess",true)));rejects(()->Profiles.validate("01",migrated,Map.of(),Map.of(),Set.of("Bokken")));
        });
        test("observed store: per-server evidence, strict keys, conflict quarantine and owner-only persistence",()->{
            Path root=Files.createTempDirectory("nso-observed");var store=new ObservedCatalog(root);store.merge("Bokken","books",book(99));
            check(((List<?>)store.get("Tessen").get("books")).isEmpty(),"cross-server contamination");
            store.merge("Bokken","books",book(98));check(ObservedCatalog.blocked(store.get("Bokken"),"BOOK",90,6),"conflicting mapping not quarantined");
            var restored=new ObservedCatalog(root);check(ObservedCatalog.blocked(restored.get("Bokken"),"BOOK",90,6),"blacklist did not survive restart");
            restored.clearBlocks("Bokken");check(!ObservedCatalog.blocked(new ObservedCatalog(root).get("Bokken"),"BOOK",90,6),"explicit reset ignored");
            Path file=root.resolve("catalog/Bokken-observed.json");check(Files.getPosixFilePermissions(file).equals(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")),"public evidence file");
            var bad=book(99);bad.put("username","not allowed");rejects(()->store.merge("Bokken","books",bad));
        });
        test("map proposals never mix equipment/loot/skill/Fan contexts or silently save a table",()->{
            var profile=Profiles.defaults("01");var snapshot=Map.<String,Object>of("equipmentSignature","a".repeat(64),"skillBarModel",List.of(99,-1),"school",6);String context=MapStats.fingerprint(profile,snapshot,false);
            check(!context.equals(MapStats.fingerprint(profile,snapshot,true)),"Fan presence ignored");var changed=Data.copy(profile);Data.section(changed,"loot").put("range",2);check(!context.equals(MapStats.fingerprint(changed,snapshot,false)),"loot ignored");
            var stats=new MapStats(Files.createTempDirectory("nso-context"));stats.add("Bokken",1,46,100,600,0,context,"without Fan");stats.add("Bokken",2,46,200,600,0,context,"without Fan");stats.add("Bokken",3,46,1000,600,3,context,"without Fan");stats.add("Bokken",4,46,9999,600,0,"b".repeat(64),"different gear");
            var request=Map.<String,Object>of("fingerprint",context,"maxDeathsPerHour",2,"minMinutes",10);var proposal=stats.propose("Bokken",request);var rows=(List<?>)proposal.get("bands");check(rows.size()==1&&((Number)Data.map(rows.get(0)).get("map")).intValue()==2,"unsafe or incomparable map selected "+proposal);check(Boolean.TRUE.equals(proposal.get("reviewRequired")),"proposal auto-applied");rejects(()->stats.propose("Bokken",Map.of("fingerprint","UNSPECIFIED","maxDeathsPerHour",2,"minMinutes",10)));
        });
        test("potential templates remain user supplied, per server and school, without spawning a worker",()->{
            Path root=Files.createTempDirectory("nso-point-templates");try(var m=new SlotManager(root,id->{throw new AssertionError("spawned");},new Secrets.Memory(),true,()->0L)) {
                var plan=Map.<String,Object>of("str",10,"agi",20,"vit",30,"chakra",40);m.savePointTemplate("Bokken",6,plan);
                check(((Number)m.pointTemplate("Bokken",6).get("chakra")).intValue()==40,"template roundtrip");check(((Number)m.pointTemplate("Bokken",5).get("chakra")).intValue()==0,"class preset invented");check(((Number)m.pointTemplate("Tessen",6).get("chakra")).intValue()==0,"server preset leaked");
                rejects(()->m.savePointTemplate("Bokken",6,Map.of("str",0,"agi",0,"vit",0,"chakra",0)));
            }
        });
        test("potion low safety: one event per shortage, stop/resume without repeated commands",()->{
            var snapshot=new LinkedHashMap<String,Object>(Map.of("inGame",true,"hp",100,"level",50,"map",2,"zone",0,"hpPotions",0,"mpPotions",2));var commands=new ArrayList<Map<String,Object>>();
            Worker worker=new Worker(){boolean alive;public void start(){alive=true;}public boolean alive(){return alive;}public void close(){alive=false;}public Map<String,Object> request(Map<String,Object> cmd){commands.add(Data.copy(cmd));return Map.of("result","snapshot".equals(cmd.get("cmd"))?snapshot:Map.of("buffActive",false));}};
            try(var m=new SlotManager(Files.createTempDirectory("nso-low-potion"),id->worker,new Secrets.Memory(),true,()->100_000L)){
                var p=Profiles.defaults("01");Data.section(p,"account").put("username","fixture");Data.section(Data.section(p,"support"),"potion").put("monitor",true);Data.section(p,"support").put("onPotionLow","STOP_GRIND");m.save("01",p);m.start("01");m.tick();m.tick();
                check("POTION_LOW".equals(Data.map(m.statuses().get(0)).get("reason")),"did not hold grinding");check(m.events("01",0).stream().filter(e->"POTION_LOW".equals(e.get("code"))).count()==1,"shortage event flooded");check(commands.stream().filter(c->"deactivate".equals(c.get("cmd"))).count()==1,"deactivate repeated");
                snapshot.put("hpPotions",2);m.tick();check(commands.stream().anyMatch(c->"applyConfig".equals(c.get("cmd"))),"did not resume after refill");
            }
        });
        for(String failure:List.of("BAD_PASSWORD","FORGE_DISCONNECTED"))test("no automatic retry after "+failure,()->{
            var snapshot=new LinkedHashMap<String,Object>(Map.of("inGame",true,"hp",100,"level",50,"map",1,"zone",0));
            var starts=new java.util.concurrent.atomic.AtomicInteger();
            var clock=new java.util.concurrent.atomic.AtomicLong(100000);
            Worker worker=new Worker(){
                boolean alive;
                public void start(){alive=true;starts.incrementAndGet();}
                public boolean alive(){return alive;}
                public void close(){alive=false;}
                public Map<String,Object> request(Map<String,Object> cmd){
                    return Map.of("result","snapshot".equals(cmd.get("cmd"))?snapshot:Map.of("buffActive",false));
                }
            };
            try(var m=new SlotManager(Files.createTempDirectory("nso-no-replay"),id->worker,new Secrets.Memory(),true,clock::get)){
                var p=Profiles.defaults("01");Data.section(p,"account").put("username","fixture");
                m.save("01",p);m.start("01");
                if(failure.equals("FORGE_DISCONNECTED")){
                    snapshot.put("forge",Map.of("running",true));m.tick();snapshot.remove("forge");
                }else snapshot.put("fatalError","BAD_PASSWORD");
                snapshot.put("inGame",false);m.tick();clock.addAndGet(60000);m.tick();
                var row=Data.map(m.statuses().get(0));
                check(starts.get()==1&&failure.equals(row.get("error"))&&"ERROR".equals(row.get("state")),"unexpected reconnect "+row.get("error"));
            }
        });
        test("school selection: stop at native wait state, one event, explicit class continues original task",()->{
            var commands=new ArrayList<Map<String,Object>>();var snapshot=Map.<String,Object>of("inGame",true,"hp",100,"level",10,"map",28,"zone",0,"school",0,"mainQuest",Map.of("running",false,"questIndex",9,"requiresSchool",true));
            Worker worker=new Worker(){boolean alive;public void start(){alive=true;}public boolean alive(){return alive;}public void close(){alive=false;}public Map<String,Object> request(Map<String,Object> cmd){commands.add(Data.copy(cmd));return Map.of("result","snapshot".equals(cmd.get("cmd"))?snapshot:Map.of("buffActive",false));}};
            try(var m=new SlotManager(Files.createTempDirectory("nso-school-select"),id->worker,new Secrets.Memory(),true,()->100_000L)){
                var p=Profiles.defaults("01");Data.section(p,"account").put("username","fixture");Data.section(p,"progression").putAll(Map.of("enabled",true,"bands",List.of(Map.of("minLevel",1,"maxLevel",20,"map",2,"zone",-1))));Data.section(p,"newCharacter").put("enabled",true);m.save("01",p);m.start("01");m.tick();m.tick();
                check(Boolean.TRUE.equals(Data.map(m.statuses().get(0)).get("schoolWaiting")),"wait state not visible");check(m.events("01",0).stream().filter(e->"SCHOOL_SELECTION_REQUIRED".equals(e.get("code"))).count()==1,"school event repeated");
                m.chooseSchool("01",6);m.tick();check(commands.stream().anyMatch(c->"mainQuest".equals(c.get("cmd"))&&"start".equals(c.get("action"))&&((Number)c.get("school")).intValue()==6),"selected class not passed to native engine");rejects(()->m.chooseSchool("01",1));
            }
        });
        test("observation wrappers: original class retained on disk, exact hook descriptors required",()->{
            try(var jar=new java.util.jar.JarFile(Path.of(System.getProperty("nso.poc.game","NSO-CLI/lib/game.jar")).toFile())) {
                byte[] original=jar.getInputStream(jar.getEntry("bK.class")).readAllBytes(),patched=ObservedPatch.patch(original);
                check(patched.length>original.length,"no wrappers appended");Files.createDirectories(nso.poc.common.Platform.runtimeRoot().resolve("build-observed-inspect"));Files.write(nso.poc.common.Platform.runtimeRoot().resolve("build-observed-inspect/bK.class"),patched);
                try{ObservedPatch.patch(jar.getInputStream(jar.getEntry("bv.class")).readAllBytes());throw new AssertionError("wrong class patched");}catch(java.io.IOException expected){}
                check(Arrays.equals(original,jar.getInputStream(jar.getEntry("bK.class")).readAllBytes()),"original binary modified");
            }
        });
        System.out.println("TOTAL pass="+passed+" fail=0");
    }
}
