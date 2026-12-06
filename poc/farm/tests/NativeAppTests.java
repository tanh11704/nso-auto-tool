package nso.farm;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import javax.microedition.lcdui.*;
import org.microemu.MIDletBridge;
import org.microemu.app.Headless;
import nso.poc.worker.NetAudit;

/** Real pinned PC UI and command listeners, memory RMS/socket fixture and OS deny-all. No login. */
public final class NativeAppTests {
    static final PrintStream REPORT=System.out;
    static LegacyAccess r;
    static NativeApp app;
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    static void pass(String message){REPORT.println("PASS "+message);}
    static Map<String,Object> field(Map<String,Object> view,String label){
        return ((java.util.List<?>)view.get("fields")).stream().map(Data::map).filter(f->f.get("label").toString().contains(label)).findFirst().orElseThrow(()->new AssertionError("missing field "+label+": "+view));
    }
    static Map<String,Object> action(Map<String,Object> view,String label){
        return ((java.util.List<?>)view.get("actions")).stream().map(Data::map).filter(a->a.get("label").toString().contains(label)).findFirst().orElseThrow(()->new AssertionError("missing action "+label+": "+view));
    }
    static <T>T ui(Callable<T> callable)throws Exception {
        FutureTask<T> task=new FutureTask<>(callable);
        MIDletBridge.getMIDletAccess().getDisplayAccess().getDisplay().callSerially(task);
        try{return task.get(5,TimeUnit.SECONDS);}catch(ExecutionException e){if(e.getCause() instanceof Exception cause)throw cause;if(e.getCause() instanceof Error cause)throw cause;throw e;}
    }
    static Map<String,Object> open(String entry)throws Exception {ui(()->app.open(entry));return snapshot();}
    static Map<String,Object> snapshot()throws Exception {return ui(()->app.snapshot());}
    static Map<String,Object> act(Map<String,Object> view,String label,Map<String,Object> values)throws Exception {
        ui(()->app.operate(Map.of("op","action","revision",view.get("revision"),"action",action(view,label).get("id"),"values",values)));return snapshot();
    }
    static Map<String,Object> edit(Map<String,Object> view,Map<String,Object> values)throws Exception {
        ui(()->app.operate(Map.of("op","edit","revision",view.get("revision"),"values",values)));return snapshot();
    }
    interface Attempt {void run()throws Exception;}
    static void rejects(Attempt attempt,String expected)throws Exception {
        try{attempt.run();throw new AssertionError("accepted "+expected);}catch(IllegalArgumentException|IllegalStateException e){check(expected.equals(e.getMessage()),"expected "+expected+" got "+e);}
    }
    static void exercise(Path game)throws Exception {
        r=new LegacyAccess(MIDletBridge.getCurrentMIDlet().getClass().getClassLoader());app=new NativeApp(r);
        r.type("bv");LegacyGuardAgent.require();
        PacketMappingTests.r=r;ui(()->{PacketMappingTests.world();return null;});
        // The login screen has not built in-game text dialogs yet. Construct only those UI fixtures.
        for(String type:java.util.List.of("ch","cg"))r.put("a","a",r.type(type),null,r.type(type).getConstructor().newInstance());
        for(var entry:NativeApp.entries()){
            var view=open(entry.get("id"));
            check(view.get("revision") instanceof String&&view.get("fields") instanceof java.util.List<?>,"bad schema "+entry);
        }
        pass("all 22 native entry points resolve against the pinned game.jar without a login");
        EquipmentFormTests.exercise(r,app);
        var automation=open("automation");
        var flags=field(automation,"Tính năng");
        check(((java.util.List<?>)flags.get("options")).size()==29,"automation flag parity");
        var selected=new java.util.ArrayList<Object>((java.util.List<?>)flags.get("selected"));selected.set(17,false);
        edit(automation,Map.of("auto-flags",selected));
        check(r.get("aM","bG",boolean.class,null).equals(false),"normal monster flag not mapped");
        var autoSaved=snapshot();act(autoSaved,"Lưu cài đặt",Map.of("auto-dn","63"));
        check(r.get("aM","dn",int.class,null).equals(63),"native HP threshold");
        ui(()->{r.put("aM","dn",int.class,null,10);r.invoke("y","aq",void.class,null,new Class<?>[0]);return null;});
        check(r.get("aM","dn",int.class,null).equals(63),"original RMS reload lost the native edit");
        check(!((java.util.List<?>)field(open("automation"),"Tính năng").get("selected")).get(17).equals(true),"native flag readback");
        pass("canvas automation projects all 29 flags and original level selectors; actual aM fields and RMS read back correctly");
        ui(()->{r.put("aM","bq",boolean.class,null,false);r.put("bP","O",byte.class,null,(byte)1);return null;});
        var locked=open("automation");var lockedFlags=new java.util.ArrayList<Object>((java.util.List<?>)field(locked,"Tính năng").get("selected"));lockedFlags.set(0,true);
        rejects(()->edit(locked,Map.of("auto-flags",lockedFlags,"auto-dn","72")),"APP_RECOVERY_UNAVAILABLE");
        check(r.get("aM","dn",int.class,null).equals(63),"locked recovery failed after a partial edit");
        ui(()->{r.put("bP","O",byte.class,null,(byte)0);return null;});
        pass("native recovery restriction preflights the entire edit without partially applying other values");
        var view=open("menu");
        check(((java.util.List<?>)view.get("actions")).size()==16,"root menu lost entries");
        var input=act(view,"KC Đánh",Map.of());
        check(input.get("kind").equals("dialog")&&input.get("title").toString().contains("KC"),"native text dialog not projected: "+input);
        String key=Data.str(Data.map(((java.util.List<?>)input.get("fields")).get(0)),"id");
        act(input,"Đặt",Map.of(key,"321"));
        check(r.get("B","aF",int.class,null).equals(321),"native numeric command did not write actual field");
        pass("native menu payload opens original text dialog; original save handler changes B.aF");
        var pk=open("pk-negative");
        String pkId=Data.str(field(pk,"Khu chờ"),"id");
        // Reject all invalid edits before changing any field; native handlers often swallow parse errors.
        String old=(String)field(pk,"Khu chờ").get("value");
        rejects(()->edit(pk,Map.of(pkId,"abc")),"INVALID_APP_NUMBER");
        check(field(snapshot(),"Khu chờ").get("value").equals(old),"invalid input partially applied");
        open("cave");
        rejects(()->act(pk,"Lưu",Map.of()),"APP_VIEW_CHANGED");
        pass("invalid numeric inputs and stale views fail before invoking native handlers");
        var cave=open("cave");
        act(cave,"Save",Map.of(Data.str(field(cave,"Phút hang động"),"id"),"17"));
        check(r.get("N","bo",int.class,null).equals(17),"cave setting not saved");
        check(field(open("cave"),"Phút hang động").get("value").equals("17"),"cave readback");
        pass("cave form save uses original command and reopens with actual readback");
        var party=open("party");
        String role=Data.str(field(party,"Vai trò"),"id");
        var request=edit(party,Map.of(role,java.util.List.of(false,true)));
        check(((java.util.List<?>)request.get("fields")).size()==3,"dynamic party fields did not switch");
        var leader=field(request,"Tên");
        act(request,"Lưu",Map.of(Data.str(leader,"id"),"fixtureLeader"));
        check(r.get("B","i",String.class,null).equals("fixtureLeader"),"party dynamic text was discarded on save");
        pass("party choice runs native item-state listener and preserves dynamic text when saving");
        var list=open("pk-list");
        var add=act(list,"Thêm",Map.of());
        var name=field(add,"Tên");
        act(add,"OK",Map.of(Data.str(name,"id"),"fixturePk"));
        check(snapshot().toString().contains("fixturePk"),"list add not reflected");
        act(snapshot(),"Xóa",Map.of());
        check(!snapshot().toString().contains("fixturePk"),"list delete not reflected");
        pass("multi-step native PK list add/delete retain exact command receiver and item selection");
        var skills=open("skills");
        var skillInput=field(skills,"ID");
        act(skills,"Lưu",Map.of(Data.str(skillInput,"id"),"-1"));
        check(field(open("skills"),"ID").get("value").equals("-1"),"skill readback");
        pass("skill form accepts the app's -1 sentinel and persists through native RMS handler");
        // Password-like MIDP fields must never be read back in clear text.
        Form sensitive=new Form("fixture");sensitive.append(new TextField("Password","fixture-private",32,TextField.PASSWORD));
        ui(()->{Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent(sensitive);return null;});
        check(!snapshot().toString().contains("fixture-private"),"sensitive text leaked");
        pass("password fields are redacted from the HTML projection");
        // The public bridge keeps read/write authorization and the managed scheduler boundary.
        var bridge=new LegacyBridge(game,MIDletBridge.getCurrentMIDlet().getClass().getClassLoader(),false);
        rejects(()->bridge.appControl(true),"NETWORK_GATE_P5");
        var live=new LegacyBridge(game,MIDletBridge.getCurrentMIDlet().getClass().getClassLoader(),true);
        PacketMappingTests.r=r;
        var profile=Profiles.defaults("01");Data.section(profile,"account").put("username","fixture");ui(()->{live.configure(profile);PacketMappingTests.world();return null;});
        r.put("B","c",r.type("c"),null,r.type("w").getConstructor().newInstance());
        Object before=r.get("aM","bG",boolean.class,null);
        ui(()->live.appControl(true));
        r.put("aM","bG",boolean.class,null,!((boolean)before));
        check(r.get("B","c",r.type("c"),null)==null,"native mode left managed task active");
        rejects(()->ui(()->live.activate(profile,false)),"APP_CONTROL_ACTIVE");
        check(ui(live::tick).get("reason").equals("APP_CONTROL"),"managed tick ran in native mode");
        ui(()->live.app(Map.of("op","open","entry","skills")));
        ui(()->live.appControl(false));
        check(r.get("aM","bG",boolean.class,null).equals(before),"native setting contaminated managed profile");
        check(ui(()->live.app(Map.of())).get("control").equals(false),"native mode did not exit");
        rejects(()->ui(()->live.app(Map.of("op","open","entry","menu"))),"APP_CONTROL_REQUIRED");
        pass("bridge enforces gameplay gate, app ownership and farm/buff mutual exclusion");
        REPORT.println("PASS native UI mapping complete; all network access denied, no real login");
    }
    public static void main(String[] args)throws Exception {
        try{
            System.setOut(new PrintStream(OutputStream.nullOutputStream()));System.setErr(new PrintStream(OutputStream.nullOutputStream()));
            NetAudit.setSink(s->{});NetAudit.installGcf(false);NetAudit.installProxySelector();
            Path game=Path.of(args[0]);Headless.main(new String[]{"--rms","memory",game.toString()});
            long deadline=System.currentTimeMillis()+15000;
            while(System.currentTimeMillis()<deadline&&(MIDletBridge.getMIDletAccess()==null||MIDletBridge.getMIDletAccess().getDisplayAccess()==null||MIDletBridge.getMIDletAccess().getDisplayAccess().getCurrent()==null))Thread.sleep(20);
            check(MIDletBridge.getMIDletAccess()!=null,"MIDlet did not start");
            exercise(game);
            System.exit(0);
        }catch(Throwable e){e.printStackTrace(REPORT);System.exit(1);}
    }
}
