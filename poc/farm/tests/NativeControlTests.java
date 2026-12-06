package nso.farm;

import java.nio.file.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

/** Supervisor regression: all workers, snapshots, secrets and clocks are local fixtures. */
public final class NativeControlTests {
    static final class Peer implements Worker {
        boolean alive,manual;int applyCalls,appCalls,keyCalls;
        public void start(){alive=true;}
        public boolean alive(){return alive;}
        public void close(){alive=false;}
        public Map<String,Object> request(Map<String,Object> command){
            Object result=Map.of();
            switch(Data.str(command,"cmd")){
                case "snapshot" -> result=Map.of("inGame",true,"characterName","fixture","map",1,"zone",0,"mp",100,"maxMp",100,"visibleCharacters",List.of(),"buffActive",false);
                case "appControl" -> {manual=Data.bool(command,"enabled");result=Map.of("control",manual);}
                case "applyConfig" -> {if(manual)throw new AssertionError("managed scheduler ran under app control");applyCalls++;result=Map.of("buffActive",false);}
                case "app" -> {appCalls++;result=Map.of("control",manual,"revision","fixture");}
                case "key","pointer" -> {if(!manual)throw new AssertionError("input without app ownership");keyCalls++;}
            }
            return Map.of("result",result);
        }
    }
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    interface Attempt{void run()throws Exception;}
    static void rejects(Attempt attempt,String expected)throws Exception{
        try{attempt.run();throw new AssertionError("accepted "+expected);}catch(IllegalStateException|IllegalArgumentException e){check(e.getMessage().equals(expected),"wrong error "+e);}
    }
    public static void main(String[] args)throws Exception {
        Path root=Files.createTempDirectory("nso-app-control-");var clock=new AtomicLong(1000);var peers=new ArrayList<Peer>();
        var secrets=new Secrets.Memory();
        try(var manager=new SlotManager(root,id->{var peer=new Peer();peers.add(peer);return peer;},secrets,false,clock::get,p->{})){
            var p=Profiles.defaults("01");Data.section(p,"account").put("username","fixture");manager.save("01",p);manager.credentials("01","fixture".toCharArray());
            rejects(()->manager.app("01",Map.of()),"APP_REQUIRES_IN_GAME");
            manager.start("01");manager.tick();Peer peer=peers.get(0);check(peer.applyCalls==1,"initial activation");
            rejects(()->manager.app("01",Map.of("op","open","entry","menu")),"APP_CONTROL_REQUIRED");
            rejects(()->manager.appKey("01",Map.of("key","FIRE")),"APP_CONTROL_REQUIRED");
            manager.app("01",Map.of("op","control","enabled",true));
            manager.tick();manager.tick();check(peer.applyCalls==1&&peer.manual,"managed scheduler resumed under app ownership");
            check(Data.map(manager.statuses().get(0)).get("reason").equals("APP_CONTROL"),"status hid app control");
            manager.app("01",Map.of("op","open","entry","skills"));
            manager.appKey("01",Map.of("key","FIRE"));manager.appPointer("01",Map.of("x",10,"y",10));
            rejects(()->manager.appKey("01",Map.of("key","arbitrary-method")),"INVALID_APP_KEY");
            check(peer.appCalls==1&&peer.keyCalls==2,"input not routed to chosen worker");
            peer.alive=false;manager.tick();clock.addAndGet(5000);manager.tick();
            Peer replacement=peers.get(1);check(replacement.manual&&replacement.applyCalls==0,"reconnect restarted farm during native session");
            manager.app("01",Map.of("op","control","enabled",false));manager.tick();
            check(!replacement.manual&&replacement.applyCalls==1,"managed profile did not resume");
            manager.app("01",Map.of("op","control","enabled",true));manager.stop("01");
            check(!replacement.alive&&!Boolean.TRUE.equals(Data.map(manager.statuses().get(0)).get("appControl")),"stop leaked native ownership");
            rejects(()->manager.app("01",Map.of()),"APP_REQUIRES_IN_GAME");
            System.out.println("PASS supervisor transfers ownership, gates native input, preserves it through reconnect, resumes managed config and clears it on stop");
        }
        try(var manager=new SlotManager(Files.createTempDirectory("nso-app-fake-"),id->new Peer(),new Secrets.Memory(),true,clock::get)){
            var p=Profiles.defaults("01");Data.section(p,"account").put("username","fixture");manager.save("01",p);manager.start("01");manager.tick();
            rejects(()->manager.app("01",Map.of("op","control","enabled",true)),"APP_UNAVAILABLE_IN_SIMULATION");
            System.out.println("PASS simulation cannot claim native app functionality");
        }
    }
}
