package nso.farm;

import java.util.*;

/** A chain of server-confirmed Ameji commissions. Never replay an unacknowledged menu action. */
final class Ameji {
    private final LegacyAccess r;
    private final LegacyGamePort port;
    private int school,progress,target,map,mob;
    private long since;
    private boolean hunting;
    private int farm,completed,skipped,spent;
    private Map<String,Object> cfg,catalog=Map.of();
    private final Map<String,Boolean> saved=new HashMap<>();
    private AmejiPurchase buy;
    private String currentKind="",pending="";
    void catalog(Map<String,Object> data){catalog=Data.copy(data);}
    private String phase="IDLE",result="";
    Ameji(LegacyAccess r,LegacyGamePort port){this.r=r;this.port=port;}
    boolean active(){return !phase.equals("IDLE");}
    Map<String,Object> status(){
        var out=new LinkedHashMap<String,Object>();out.put("completed",completed);out.put("skipped",skipped);out.put("spentYen",spent);out.put("kind",currentKind);
        out.putAll(Map.of("running",active(),"phase",phase,"result",result,"progress",progress,"target",target,"questMap",map,"questMob",mob));return out;
    }
    static String norm(String text){
        return java.text.Normalizer.normalize(Objects.toString(text,""),java.text.Normalizer.Form.NFD)
            .replaceAll("\\p{M}","").toLowerCase(Locale.ROOT).replace('đ','d').strip().replaceAll("\\s+"," ");
    }
    // The PC map loader appends the template ID to the display name.
    static boolean isAmeji(String raw,int id){
        String label=norm(raw);
        String suffix="("+id+")";
        if(label.endsWith(suffix))label=label.substring(0,label.length()-suffix.length()).strip();
        return label.equals("ameji");
    }
    record Menu(int row,int receive,int submit,int cancel){}
    static Menu findMenu(String[][] rows){
        Menu found=null;
        if(rows!=null)for(int i=0;i<rows.length;i++){
            String[] row=rows[i];
            if(row==null||row.length<3||!norm(row[0]).equals("nhiem vu danh vong"))continue;
            int receive=-1,submit=-1,cancel=-1;
            for(int j=1;j<row.length;j++){
                String label=norm(row[j]);
                if(Set.of("huy","huy nhiem vu","bo nhiem vu").contains(label)){if(cancel>=0)return null;cancel=j-1;}
                if(label.equals("nhan")||label.equals("nhan nhiem vu")){if(receive>=0)return null;receive=j-1;}
                if(label.equals("tra")||label.equals("tra nhiem vu")||label.equals("hoan thanh nhiem vu")){if(submit>=0)return null;submit=j-1;}
            }
            if(found!=null||receive<0||submit<0)return null;
            found=new Menu(i,receive,submit,cancel);
        }
        return found;
    }
    void start(Map<String,Object> settings,long now)throws Exception{
        int school=Data.integer(settings,"schoolMap",0,254);
        if(active()||!port.inGame())throw new IllegalStateException("REPUTATION_NOT_READY");
        if(!Boolean.TRUE.equals(r.invoke("cF","p",boolean.class,null,new Class<?>[]{int.class},school)))throw new IllegalStateException("SCHOOL_REQUIRED");
        cfg=Data.copy(settings);farm=(short)r.get("cF","W",short.class,null);
        completed=skipped=spent=0;buy=null;currentKind=pending="";
        port.deactivate();this.school=school;progress=target=0;map=mob=-1;result="";hunting=false;
        phase="TO_AMEJI";since=now;retry=0;searchSince=-1;
    }
    void finish(String outcome)throws Exception{
        stopHunt();buy=null;
        hunting=false;phase="IDLE";result=outcome;
    }
    private void stopHunt()throws Exception{
        if(hunting&&port.grindActive())port.deactivate();
        hunting=false;
        for(var row:saved.entrySet())r.put("aM",row.getKey(),boolean.class,null,row.getValue());
        saved.clear();
    }
    private void flag(String field,boolean enabled)throws Exception{
        saved.putIfAbsent(field,(boolean)r.get("aM",field,boolean.class,null));
        r.put("aM",field,boolean.class,null,enabled);
    }
    private String label(Object q)throws Exception{
        return norm((String)r.get("bn","a",String.class,q))+" "+norm((String)r.get("bn","B",String.class,q));
    }
    static String classify(String text,int dest,int farm){
        if(text.matches(".*\\b(pk|nguoi choi|nhan vat khac|doi thu)\\b.*"))return "Pk";
        if(text.matches(".*\\b(boss|trum)\\b.*"))return "Boss";
        if(text.contains("dat tien")||text.contains("gia cao"))return "Expensive";
        if(text.matches(".*\\b(mua|nop vat pham|giao vat pham)\\b.*"))return "Buy";
        if(text.contains("ti le roi thap")||text.contains("ty le roi thap")||text.matches(".*\\bhiem\\b.*"))return "Rare";
        if(text.contains("thu thap")||text.contains("nhat ")||text.contains("vat pham roi"))return "Collect";
        if(text.contains("tinh anh"))return "Elite";
        if(text.contains("thu linh"))return "Leader";
        return dest==farm?"Farm":"Normal";
    }
    private String identity(Object q)throws Exception{
        return value(q,"E")+":"+value(q,"cc")+":"+value(q,"bS")+":"+value(q,"a")+":"+norm((String)r.get("bn","a",String.class,q));
    }
    private int value(Object q,String field)throws Exception{return (int)r.get("bn",field,int.class,q);}
    // bP draws the objective from bn.E. Codes 0, 1 and 2 belong to other tasks.
    static boolean commission(int code,String label){
        return code>=3&&code<=6||code>6&&(label.contains("danh vong")||label.contains("ameji"));
    }
    List<Map<String,Integer>> objectives(Object self)throws Exception{
        List<Map<String,Integer>> rows=new ArrayList<>();
        for(Object q:r.list(r.get("aM","D",r.type("cu"),self))){
            if(q==null||rows.size()>=12)continue;
            rows.add(Map.of("code",value(q,"E"),"progress",value(q,"bR"),"target",value(q,"a"),
                "map",value(q,"bS"),"mob",value(q,"cc")));
        }
        return rows;
    }
    private Object held(Object self)throws Exception{
        Object found=null;
        for(Object q:r.list(r.get("aM","D",r.type("cu"),self))){
            if(q==null)continue;
            String label=label(q);
            if(!commission(value(q,"E"),label))continue;
            if(found!=null)throw new IllegalStateException("AMBIGUOUS_QUEST");
            found=q;
        }
        return found;
    }
    void tick(long now)throws Exception{
        if(!active())return;
        if(!port.followSettled(System.currentTimeMillis()))return;
        try{advance(now);}catch(IllegalStateException invalid){finish("REPUTATION_NOT_READY");}
    }
    private void advance(long now)throws Exception{
        Object self=r.invoke("aM","f",r.type("aM"),null,new Class<?>[0]);
        if(self==null||(int)r.get("aM","cz",int.class,self)<=0)return;
        Object q=held(self);
        if(phase.equals("SUBMITTED")||phase.equals("CANCELLED")){
            if(q!=null&&pending.equals(identity(q))){
                if(now-since>=15000)finish(phase.equals("SUBMITTED")?"RETURN_UNCONFIRMED":"CANCEL_UNCONFIRMED");
                return;
            }
            if(phase.equals("SUBMITTED"))completed++;else skipped++;
            phase="NEXT";since=now;retry=0;buy=null;pending=currentKind="";
            progress=target=0;map=mob=-1;
            return;
        }
        if(phase.equals("NEXT")){
            if(now-since<1000)return;
            phase="TO_AMEJI";
        }
        if(q==null&&!phase.equals("TO_AMEJI")){
            if(!phase.equals("REQUESTED"))finish("QUEST_CHANGED");
            else if(now-since>=15000)finish("NO_QUEST");
            return;
        }
        int here=(short)r.get("cF","W",short.class,null);
        boolean skip=false;
        if(q!=null){
            if(!pending.isEmpty()&&!pending.equals(identity(q))){finish("QUEST_CHANGED");return;}
            pending=identity(q);
            progress=value(q,"bR");target=value(q,"a");
            int dest=value(q,"bS"),id=value(q,"cc");
            String text=label(q);
            int code=value(q,"E");
            if(currentKind.isEmpty()){
                currentKind=classify(text,dest,farm);
                if(Set.of("Normal","Farm").contains(currentKind)){
                    if(code==4)currentKind="Elite";
                    if(code==5)currentKind="Leader";
                }
                if(code==6)currentKind="Escort";
                retry=0;
            }
            boolean done=target>0&&progress>=target;
            if(buy!=null&&buy.waiting()&&!phase.equals("BOUGHT")){
                phase=buy.tick(now,spent,cfg);
                if(phase.equals("WAITING_BUY"))return;
                if(!phase.equals("BOUGHT")){finish(phase);return;}
                spent+=buy.cost();since=now;
            }
            if(!done&&code==6){finish("MANUAL_QUEST");return;}
            skip=!done&&Boolean.TRUE.equals(cfg.get("skip"+currentKind));
            if(!done&&!skip&&(currentKind.equals("Buy")||currentKind.equals("Expensive"))){
                if(here!=school){route(school,now);return;}
                int item=AmejiPurchase.itemId(text);
                if(item<0||target-progress!=1){finish("ITEM_UNKNOWN");return;}
                if(phase.equals("BOUGHT")){
                    if(now-since>=15000)finish("ITEM_PROGRESS_UNKNOWN");
                    return;
                }
                if(buy==null){
                    buy=new AmejiPurchase(r,item,now);
                    phase=buy.open(catalog,cfg,spent);
                }else phase=buy.tick(now,spent,cfg);
                if(phase.startsWith("WAITING_"))return;
                if(phase.equals("BUY_LIMIT")&&Data.bool(cfg,"skipExpensive")){skip=true;currentKind="Expensive";}
                else {finish(phase);return;}
            }
            if(!done&&!skip){
                if(currentKind.equals("Pk")||currentKind.equals("Boss")){finish("MANUAL_QUEST");return;}
                if(target<=0||progress<0||dest<0||dest>=255||id<0||id>=255||Boolean.TRUE.equals(r.invoke("cF","p",boolean.class,null,new Class<?>[]{int.class},dest))){
                    finish("UNSUPPORTED_QUEST_KIND");return;
                }
                if(hunting){
                    if(map!=dest||mob!=id||!port.grindActive())finish("QUEST_CHANGED");
                    return;
                }
                map=dest;mob=id;phase="TO_HUNT";
                if(here!=map){route(map,now);return;}
                boolean elite=code==4||text.contains("tinh anh"),leader=code==5||text.contains("thu linh");
                flag("bG",!elite&&!leader);flag("bH",elite);flag("bI",leader);
                if(currentKind.equals("Collect")||currentKind.equals("Rare"))flag("bU",true);
                hunting=true;port.huntMob(mob,map);phase="HUNTING";return;
            }
            if(hunting){stopHunt();retry=0;}
            if(skip&&skipped>=Data.integer(cfg,"maxSkips",0,50)){finish("SKIP_LIMIT");return;}
            if(!phase.equals("RETURNING")){phase="RETURNING";since=now;}
        }
        if(here!=school){searchSince=-1;route(school,now);return;}
        if(searchSince<0)searchSince=now;
        for(Object npc:r.list(r.get("bP","V",r.type("cu"),null))){
            if(npc==null)continue;
            Object template=r.get("cD","a",r.type("bf"),npc);
            if(template==null)continue;
            int id=(int)r.get("bf","fc",int.class,template);
            if(!isAmeji((String)r.get("bf","C",String.class,template),id))continue;
            Menu menu=findMenu((String[][])r.get("bf","a",String[][].class,template));
            if(menu==null){finish("AMEJI_MENU_UNKNOWN");return;}
            if(skip&&menu.cancel()<0){finish("CANCEL_UNAVAILABLE");return;}
            searchSince=-1;phase=q==null?"REQUESTED":skip?"CANCELLED":"SUBMITTED";since=now;
            r.invoke("bP","e",void.class,null,new Class<?>[]{int.class,int.class,int.class},id,menu.row(),q==null?menu.receive():skip?menu.cancel():menu.submit());
            return;
        }
        if(now-searchSince>15000)finish("AMEJI_NOT_FOUND");
    }
    private long retry,searchSince=-1;
    private void route(int destination,long now)throws Exception{
        if(now<retry)return;
        retry=now+30000;port.travel(destination);
    }
}
