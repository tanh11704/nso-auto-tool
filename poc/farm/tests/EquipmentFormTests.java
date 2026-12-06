package nso.farm;

import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

/** Native upgrade UI, original packet21 and reputation fields; only synthetic inventory/socket data. */
public final class EquipmentFormTests {
    static LegacyAccess r;
    static Object self;
    static Object[] bag;
    static void check(boolean condition,String reason){NativeAppTests.check(condition,reason);}
    static void put(String owner,String name,Class<?> type,Object object,Object value)throws Exception{r.put(owner,name,type,object,value);}
    static Object gear(int slot,int id,int kind,String name,boolean bound)throws Exception {
        Object template=r.type("aW").getConstructor(short.class,byte.class,byte.class,String.class,String.class,byte.class,short.class,short.class,boolean.class)
            .newInstance((short)id,(byte)kind,(byte)0,name,"fixture",(byte)10,(short)0,(short)0,false);
        Object item=r.type("aT").getConstructor().newInstance();
        put("aT","a",r.type("aW"),item,template);put("aT","eQ",int.class,item,slot);put("aT","eR",int.class,item,1);put("aT","eT",int.class,item,0);put("aT","cg",boolean.class,item,bound);
        bag[slot]=item;return item;
    }
    static Map<String,Object> open()throws Exception{return NativeAppTests.open("upgrade");}
    static Map<String,Object> view()throws Exception{return NativeAppTests.snapshot();}
    static Map<String,Object> edit(String key,List<Boolean> values)throws Exception{return NativeAppTests.edit(view(),Map.of(key,values));}
    static List<Boolean> one(int length,int index){List<Boolean> flags=new ArrayList<>(Collections.nCopies(length,false));flags.set(index,true);return flags;}
    static Map<String,Object> equipment(Object item)throws Exception {
        ForgeModel model=new ForgeModel(r);int index=-1;
        for(int i=0;i<model.equipment.size();i++)if(model.equipment.get(i).object()==item)index=i+1;
        check(index>=0,"equipment missing from real form");return edit("upgrade-equipment",one(model.equipment.size()+1,index));
    }
    static Map<String,Object> materials(Object... items)throws Exception {
        ForgeModel model=new ForgeModel(r);Set<Object> wanted=Collections.newSetFromMap(new IdentityHashMap<>());wanted.addAll(Arrays.asList(items));
        return edit("upgrade-materials",model.resources.stream().map(item->wanted.contains(item.object())).toList());
    }
    static long upgrades()throws Exception{return PacketMappingTests.packets().stream().filter(packet->{try{return PacketMappingTests.command(packet)==21;}catch(Exception e){throw new RuntimeException(e);}}).count();}
    static void clearQueue()throws Exception{PacketMappingTests.clear(PacketMappingTests.queue);}
    static void acknowledge(Object item)throws Exception {
        put("aT","eT",int.class,item,(int)r.get("aT","eT",int.class,item)+1);
        Object[] selected=(Object[])r.get("bP","G",r.type("[LaT;"),null);Arrays.fill(selected,null);
        put("a","a",r.type("ca"),null,null);
    }
    static String popupCommand(int code)throws Exception {
        Object popup=r.get("a","a",r.type("ca"),null);
        for(String name:List.of("aw","b","a")) {
            Object command=r.get("ca",name,r.type("bZ"),popup);
            if(command!=null&&(int)r.get("bZ","ca",int.class,command)==code)return (String)r.get("bZ","u",String.class,command);
        }
        throw new AssertionError("native confirmation command not found: "+code);
    }
    static void exercise(LegacyAccess access,NativeApp app)throws Exception {
        r=access;self=r.invoke("aM","f",r.type("aM"),null,new Class<?>[0]);
        Object previousBag=r.get("aM","b",r.type("[LaT;"),self);
        Map<String,int[]> previousTables=new LinkedHashMap<>();
        int oldYen=(int)r.get("aM","de",int.class,self),oldXu=(int)r.get("aM","dc",int.class,self),oldGold=(int)r.get("aM","df",int.class,self);
        try {
            NativeAppTests.open("game");bag=(Object[])Array.newInstance(r.type("aT"),32);put("aM","b",r.type("[LaT;"),self,bag);
            if(r.get("a","a",r.type("ck"),null)==null)put("a","a",r.type("ck"),null,r.type("ck").getConstructor().newInstance());
            for(String field:List.of("W","X","Y","Z","ab","ac","ad","ae","af")) {
                int[] actual=(int[])r.get("bP",field,int[].class,null);previousTables.put(field,actual);
                int[] fixture=actual==null?new int[17]:actual.clone();
                if(field.equals("W")){fixture[0]=50;}
                else fixture[0]=switch(field){case "X","Y","Z"->100;case "ab","ac","ad"->10;case "ae"->60;default->7;};
                put("bP",field,int[].class,null,fixture);
            }
            Object first=gear(0,800,1,"Fixture kiếm",true),second=gear(1,801,1,"Fixture kiếm chưa khóa",false);
            Object stone1=gear(2,0,26,"Fixture đá 1",true),stone2=gear(3,0,26,"Fixture đá 2",true);
            Object insurance1=gear(4,500,28,"Fixture bảo hiểm 1",true),insurance2=gear(5,501,28,"Fixture bảo hiểm 2",true);
            gear(6,900,20,"Fixture thức ăn",true);
            put("aM","de",int.class,self,1000);put("aM","dc",int.class,self,1000);put("aM","df",int.class,self,1000);
            clearQueue();
            Map<String,Object> initial=open();check(initial.get("kind").equals("upgrade"),"upgrade HTML form missing");
            check(((List<?>)NativeAppTests.field(initial,"Trang bị").get("options")).size()==3,"non-equipment leaked into selector");
            check(((List<?>)NativeAppTests.field(initial,"Đá và").get("options")).size()==4,"material kinds not filtered");
            check(Boolean.TRUE.equals(NativeAppTests.action(initial,"Nâng cấp").get("disabled")),"empty upgrade should be disabled");
            equipment(first);check(bag[0]==null&&r.get("bP","d",r.type("aT"),null)==first,"original fW selection was not used");
            NativeAppTests.rejects(()->NativeAppTests.act(view(),"Nâng cấp",Map.of()),"APP_UPGRADE_STONES_REQUIRED");
            materials(stone1,stone2);edit("upgrade-mode",List.of(false,true));
            var quote=Data.section(view(),"quote");
            check(quote.get("successPercent").equals(90)&&quote.get("goldCost").equals(7)&&quote.get("moneyCost").equals(10),"quote must use native cap, 1.5 multiplier and currency tables: "+quote);
            check(upgrades()==0,"opening or selecting items sent an upgrade");
            int[] serverRates=(int[])r.get("bP","Z",int[].class,null);put("bP","Z",int[].class,null,null);
            NativeAppTests.rejects(()->NativeAppTests.act(view(),"Nâng cấp",Map.of()),"APP_UPGRADE_TABLE_UNAVAILABLE");
            check(upgrades()==0,"missing server table emitted an upgrade");put("bP","Z",int[].class,null,serverRates);
            put("aT","eT",int.class,first,4);
            NativeAppTests.rejects(()->NativeAppTests.act(view(),"Nâng cấp",Map.of()),"APP_UPGRADE_MAX_LEVEL");
            put("aT","eT",int.class,first,0);
            NativeAppTests.rejects(()->materials(insurance1,insurance2),"APP_UPGRADE_INSURANCE_LIMIT");
            check(((Number)Data.section(view(),"quote").get("stones")).intValue()==2,"invalid material request partially changed selection");
            put("aM","de",int.class,self,0);put("aM","dc",int.class,self,0);
            NativeAppTests.rejects(()->NativeAppTests.act(view(),"Nâng cấp",Map.of()),"APP_UPGRADE_FUNDS_REQUIRED");
            check(upgrades()==0,"funds rejection sent a packet");
            put("aM","de",int.class,self,1000);put("aM","dc",int.class,self,1000);
            var stale=view();put("aT","eR",int.class,stone1,2);
            NativeAppTests.rejects(()->NativeAppTests.act(stale,"Nâng cấp",Map.of()),"APP_VIEW_CHANGED");
            check(upgrades()==0,"stale item confirmation emitted a packet");
            NativeAppTests.pass("upgrade form filters actual inventory, reserves through native handlers, quotes native costs/rate and preflights money/insurance/stale inventory without packets");
            NativeAppTests.act(view(),"Nâng cấp",Map.of());check(upgrades()==1,"bound upgrade did not enqueue exactly one packet21");
            Object packet=PacketMappingTests.packets().stream().filter(p->{try{return PacketMappingTests.command(p)==21;}catch(Exception e){return false;}}).findFirst().orElseThrow();
            var payload=new DataInputStream(new ByteArrayInputStream(PacketMappingTests.payload(packet)));
            check(payload.readBoolean()&&payload.readUnsignedByte()==0&&payload.readUnsignedByte()==2&&payload.readUnsignedByte()==3&&payload.available()==0,"original upgrade payload does not match mode/equipment/material slots");
            NativeAppTests.rejects(()->NativeAppTests.open("upgrade"),"APP_UPGRADE_PENDING");check(upgrades()==1,"pending request was replayed");
            acknowledge(first);check(!Boolean.TRUE.equals(view().get("upgradePending")),"native result did not release pending state");
            NativeAppTests.open("game");check(bag[0]==first&&(int)r.get("aT","eT",int.class,first)==1,"result readback or native close lost equipment");
            NativeAppTests.pass("original packet21 carries exact selected bag slots/mode; in-flight requests cannot replay and native result unlocks the form");
            Object newStone1=gear(7,0,26,"Fixture đá 3",true),newStone2=gear(8,0,26,"Fixture đá 4",true);
            clearQueue();open();equipment(second);materials(newStone1,newStone2);
            var confirmation=NativeAppTests.act(view(),"Nâng cấp",Map.of());check(confirmation.get("kind").equals("dialog")&&upgrades()==0,"unbound item skipped native lock confirmation");
            NativeAppTests.act(confirmation,popupCommand(1),Map.of());check(upgrades()==0,"cancelling native confirmation sent an upgrade");
            NativeAppTests.act(view(),"Nâng cấp",Map.of());
            NativeAppTests.act(view(),popupCommand(11063),Map.of());check(upgrades()==1,"native lock confirmation did not enqueue upgrade");
            acknowledge(second);NativeAppTests.open("game");
            NativeAppTests.pass("unbound equipment retains the game's lock-item confirmation and cancellation emits no packet");
            // The form also retains the excess-stones confirmation before any locking prompt.
            Object plenty=gear(9,0,26,"Fixture nhiều đá",true);int[] weights=(int[])r.get("bP","W",int[].class,null);weights[0]=500;
            clearQueue();open();equipment(first);materials(plenty);
            // Use a valid low-level item with the controlled level-zero table.
            put("aT","eT",int.class,first,0);
            var excess=NativeAppTests.act(view(),"Nâng cấp",Map.of());check(excess.get("kind").equals("dialog")&&upgrades()==0,"excess-stones prompt was skipped");
            NativeAppTests.act(excess,popupCommand(8882),Map.of());check(upgrades()==0,"cancel excess-stones prompt sent a packet");
            NativeAppTests.open("game");
            NativeAppTests.pass("excess stones still use the original native confirmation, without spending before confirmation");
            for(int slot=10;slot<30;slot++)gear(slot,0,26,"Fixture đá giới hạn "+slot,true);
            clearQueue();open();ForgeModel limit=new ForgeModel(r);
            var overLimit=limit.resources.stream().map(item->item.slot()>=10).toList();
            NativeAppTests.rejects(()->edit("upgrade-materials",overLimit),"APP_UPGRADE_MATERIAL_LIMIT");
            check(upgrades()==0&&Arrays.stream((Object[])r.get("bP","G",r.type("[LaT;"),null)).allMatch(Objects::isNull),"material-limit rejection changed reserved inventory");
            NativeAppTests.open("game");
            NativeAppTests.pass("missing server tables, max upgrade level and material capacity are enforced before any consumption request");
            clearQueue();for(int i=0;i<10;i++)put("aM",new String[]{"cJ","cL","cN","cP","cR","cI","cK","cM","cO","cQ"}[i],int.class,self,101+i);
            put("aM","cS",int.class,self,13);
            var reputation=NativeAppTests.open("reputation");check(reputation.get("kind").equals("reputation"),"reputation HTML form missing");
            for(int i=0;i<10;i++){
                final String id="reputation-"+i;
                var field=((List<?>)reputation.get("fields")).stream().map(Data::map).filter(f->id.equals(f.get("id"))).findFirst().orElseThrow();
                check(field.get("value").equals(String.valueOf(101+i))&&Boolean.TRUE.equals(field.get("readOnly")),"wrong reputation part "+i);
            }
            NativeAppTests.rejects(()->NativeAppTests.edit(reputation,Map.of("reputation-0","999")),"INVALID_APP_TEXT");
            put("aM","cJ",int.class,self,777);
            var updated=NativeAppTests.act(view(),"Làm mới số liệu",Map.of());check(NativeAppTests.field(updated,"Danh vọng vũ khí").get("value").equals("777"),"refresh did not read model update");
            NativeAppTests.act(view(),"Yêu cầu cập nhật từ server",Map.of());
            var info=PacketMappingTests.packets().stream().filter(p->{try{return PacketMappingTests.command(p)==93;}catch(Exception e){return false;}}).findFirst().orElseThrow();
            var infoData=new DataInputStream(new ByteArrayInputStream(PacketMappingTests.payload(info)));
            check(infoData.readUTF().equals("fixtureSelf")&&infoData.readByte()==0&&infoData.available()==0,"character-info read request must use own name and native packet93");
            check(upgrades()==0,"reputation lookup modified equipment");
            NativeAppTests.pass("reputation form matches all ten native character fields, remains read-only and refreshes model updates without starting quests or upgrades");
        }finally{
            put("a","a",r.type("ca"),null,null);NativeAppTests.open("game");
            put("aM","b",r.type("[LaT;"),self,previousBag);
            for(var entry:previousTables.entrySet())put("bP",entry.getKey(),int[].class,null,entry.getValue());
            put("aM","de",int.class,self,oldYen);put("aM","dc",int.class,self,oldXu);put("aM","df",int.class,self,oldGold);
        }
    }
}
