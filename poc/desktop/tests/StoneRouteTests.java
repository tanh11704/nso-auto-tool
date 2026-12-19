package nso.farm;

import java.lang.reflect.Array;
import java.util.*;
import org.microemu.MIDletBridge;
import static nso.farm.PacketMappingTests.*;
import static nso.farm.StoneRoute.*;

public final class StoneRouteTests {
    static Object[] array(String cls,int count)throws Exception{return (Object[])Array.newInstance(type(cls),count);}
    static Object stone(int slot,int id)throws Exception{
        Object s=observedItem(slot,id,26,1,1);put("aT","cg",boolean.class,s,true);return s;
    }
    public static void main(String[] args){
        try{test(args[0]);System.exit(0);}catch(Throwable e){e.printStackTrace();System.exit(1);}
    }
    static void test(String game)throws Exception{
        int[] weights={1,4,16,64,256,1024,4096,16384,65536,262144,1048576,3096576};
        int[] req={18,42,132,627,864,1360,2816,13824,17792,26880,54016,267264,315392,489472,1032192,4587520};
        int[] cap={80,75,70,65,60,55,50,45,40,35,30,25,20,15,10,5};
        int[] cost={540,1260,3960,18810,25920,40800,84480,414720,533760,806400,1620480,8017920,9461760,14684160,22026240,33039360};
        for(int i=0;i<16;i++){
            var recipe=WeaponRecipe.match(i,weights,req[i],cap[i]);
            check(recipe!=null&&recipe.grades().stream().mapToInt(g->weights[g-1]).sum()>=recipe.power(),"recipe "+i);
            Need need=calculate(i,weights,req,cap,cost,0);
            check(need.cap()==80-i*5&&need.power()*100>=cap[i]*(long)req[i]&&(need.power()-1)*100<cap[i]*(long)req[i],"wrong ceiling "+i);
            check(18L*weights[need.maxGrade()-1]>=need.power(),"not enough material slots");
        }
        ok("all 16 Bisento weapon steps, exact integer rounding and material capacity");
        var config=Data.section(Profiles.defaults("02"),"forge");
        config.putAll(Map.of("targetLevel",16,"maxStoneLevel",10,"preferWeaponRecipe",true,"useInsurance",false,"useCareful",false,"itemKinds",List.of(1)));
        var tables=new AutoUpgradePlanner.Tables(weights,null,null,req,null,null,cost,cap,null);
        var gearList=List.of(new AutoUpgradePlanner.Gear(0,94,1,0,16,true,"test"));
        var stones=new ArrayList<AutoUpgradePlanner.Stone>();
        for(int id:new int[]{1,1,1,0,0,0,2})stones.add(new AutoUpgradePlanner.Stone(stones.size(),id,id+1,weights[id]));
        java.util.function.Supplier<AutoUpgradePlanner.Plan> plan=()->AutoUpgradePlanner.plan(gearList,stones,List.of(),tables,18,100000,0,0,config);
        check(plan.get().stones().equals(List.of(stones.get(6))),"preferred grade 3 over exact 15 points");
        cap[0]=70;
        check(plan.get().stones().size()!=1&&plan.get().successPercent()==70,"changed server cap");
        cap[0]=80;stones.remove(6);
        check(plan.get().stones().size()==6&&plan.get().successPercent()==80,"missing grade fallback");
        ok("recipe first, recalculate on server or inventory conflict");
        org.microemu.app.Headless.main(new String[]{"--rms","memory",game});Thread.sleep(2500);
        r=new LegacyAccess(MIDletBridge.getCurrentMIDlet().getClass().getClassLoader());
        world();put("B","c",type("c"),null,null);put("a","a",type("ca"),null,null);put("a","e",boolean.class,null,false);
        put("aM","cw",int.class,self,50);put("aM","de",int.class,self,10000);put("cF","W",short.class,null,(short)22);
        Object[] bag=array("aT",8),gear=array("aT",16);
        put("aM","b",type("[LaT;"),self,bag);put("aM","d",type("[LaT;"),self,gear);
        gear[1]=observedItem(1,94,1,10,1);put("aT","cg",boolean.class,gear[1],true);
        for(int i=0;i<4;i++)bag[i]=stone(i,0);
        put("bP","W",int[].class,null,weights);put("bP","Z",int[].class,null,req);put("bP","ae",int[].class,null,cap);
        put("bP","ad",int[].class,null,cost);put("bP","aa",int[].class,null,new int[]{10,40,160,640,2560});
        Object template=construct("bf");put("bf","fc",int.class,template,6);
        Object[] templates=array("bf",1);templates[0]=template;put("cD","a",type("[Lbf;"),null,templates);
        Object npcs=construct("cu");add(npcs,type("cD").getConstructor(int.class,int.class,int.class,int.class,int.class).newInstance(0,0,100,100,0));
        put("bP","V",type("cu"),null,npcs);
        PlanCTests.client();
        SessionTests.policy();SessionTests.client();LevelTests.client();TouchTests.client();
        var inv=new LegacyInventory(r);var port=new LegacyGamePort(r);
        var route=new StoneRoute(r,inv,port);
        check(batch(inv.world(),weights,new int[]{10,40},1)==null,"exceeded max grade");
        put("aT","cg",boolean.class,bag[3],false);
        check(batch(inv.world(),weights,new int[]{10,40},2)==null,"mixed unbound stones");
        put("aT","cg",boolean.class,bag[3],true);
        ok("merge grade cap and bound-only policy");
        Settings cfg=new Settings(14,22,4,2,0,5000,4,2);
        route.start(cfg,weapon(inv.world()));route.tick();
        check(route.step()==Step.SHOP,"expected shop "+route.status);
        Object screen=singleton("bP");
        r.invoke("bP","aw",void.class,screen,new Class<?>[]{int.class},12);
        clear(queue);route.tick();
        check(route.step()==Step.MERGING&&packets().size()==1,"merge did not submit "+route.status+" "+packets().size());
        route.tick();check(packets().size()==1,"double spend");
        ok("native stone selection and single submission while waiting");
        Object[] slots=(Object[])r.get("bP","F",type("[LaT;"),null);
        Arrays.fill(slots,null);slots[0]=stone(0,1);put("aM","de",int.class,self,9960);
        r.invoke("a","k",void.class,null,new Class<?>[0]);route.tick();
        check(route.step()==Step.CHECK&&inv.world().count(1)==1,"output not returned "+route.status);
        ok("confirmed output from F[0] returned to bag and exact fee checked");
        route.tick();check(route.step()==Step.OUTBOUND,"did not resume farm "+route.status);
        put("cF","W",short.class,null,(short)14);route.tick();
        check(route.step()==Step.FARM&&port.grindActive(),"did not start native grind");
        ok("insufficient power resumes native monster grinding");
        long[] t={System.currentTimeMillis()};route.clock=()->t[0];route.reviveWait=()->60;
        put("aM","cz",int.class,self,0);
        Object rebuilt=observedItem(1,94,1,10,1);put("aT","cg",boolean.class,rebuilt,true);gear[1]=rebuilt;
        clear(queue);route.tick();
        check(route.active()&&route.step()==Step.FARM&&route.status.startsWith("Đã chết"),"death or rebuilt weapon stopped the route "+route.status);
        t[0]+=59000;route.tick();check(packets().isEmpty(),"returned before the wait");
        t[0]+=1000;route.tick();t[0]+=1000;route.tick();
        check(packets().size()==1&&route.active(),"one return to village "+packets().size()+" "+route.status);
        t[0]+=200000;put("aM","cz",int.class,self,100);put("cF","W",short.class,null,(short)22);route.tick();
        check(route.step()==Step.OUTBOUND&&route.status.contains("quay lại bãi"),"back to field after revive "+route.status);
        put("cF","W",short.class,null,(short)14);route.tick();
        check(route.step()==Step.FARM&&port.grindActive(),"farming again after revive "+route.status);
        ok("death keeps the stone route, rebuilt weapon object accepted, one return to village, back to the field");
        put("aM","cz",int.class,self,0);route.tick();t[0]+=60000;route.tick();t[0]+=60000;route.tick();
        check(!route.active()&&route.status.startsWith("Hồi sinh thất bại"),"revive failure "+route.status);
        put("aM","cz",int.class,self,100);
        ok("revive failure stops after one request");
        route.stop();check(!route.active()&&!port.grindActive(),"stop");
        ok("manual stop");
        put("cF","W",short.class,null,(short)22);bag[1]=stone(1,2);
        route.start(cfg,weapon(inv.world()));route.tick();
        check(route.step()==Step.FORGING,"enough power should forge, not keep merging");
        ok("enough power switches to blacksmith");
        put("bD","e",boolean.class,singleton("bD"),false);route.tick();
        check(!route.active(),"disconnect replay");
        ok("disconnect stops route");
    }
}
