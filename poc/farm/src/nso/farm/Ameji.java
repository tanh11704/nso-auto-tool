package nso.farm;

import java.util.*;

/** One server-confirmed Ameji commission. Never replay an unacknowledged menu action. */
final class Ameji {
    private final LegacyAccess r;
    private final LegacyGamePort port;
    private int school,progress,target,map,mob;
    private long since;
    private boolean hunting;
    private String phase="IDLE",result="";
    Ameji(LegacyAccess r,LegacyGamePort port){this.r=r;this.port=port;}
    boolean active(){return !phase.equals("IDLE");}
    Map<String,Object> status(){
        return Map.of("running",active(),"phase",phase,"result",result,"progress",progress,"target",target,"questMap",map,"questMob",mob);
    }
    static String norm(String text){
        return java.text.Normalizer.normalize(Objects.toString(text,""),java.text.Normalizer.Form.NFD)
            .replaceAll("\\p{M}","").replace('đ','d').toLowerCase(Locale.ROOT).strip().replaceAll("\\s+"," ");
    }
    record Menu(int row,int receive,int submit){}
    static Menu findMenu(String[][] rows){
        Menu found=null;
        if(rows!=null)for(int i=0;i<rows.length;i++){
            String[] row=rows[i];
            if(row==null||row.length<3||!norm(row[0]).equals("nhiem vu danh vong"))continue;
            int receive=-1,submit=-1;
            for(int j=1;j<row.length;j++){
                String label=norm(row[j]);
                if(label.equals("nhan nhiem vu")){if(receive>=0)return null;receive=j-1;}
                if(label.equals("tra nhiem vu")||label.equals("hoan thanh nhiem vu")){if(submit>=0)return null;submit=j-1;}
            }
            if(found!=null||receive<0||submit<0)return null;
            found=new Menu(i,receive,submit);
        }
        return found;
    }
    void start(int school,long now)throws Exception{
        if(active()||!port.inGame())throw new IllegalStateException("REPUTATION_NOT_READY");
        if(!Boolean.TRUE.equals(r.invoke("cF","p",boolean.class,null,new Class<?>[]{int.class},school)))throw new IllegalStateException("SCHOOL_REQUIRED");
        port.deactivate();this.school=school;progress=target=0;map=mob=-1;result="";hunting=false;
        phase="TO_AMEJI";since=now;retry=0;
    }
    void finish(String outcome)throws Exception{
        if(hunting&&port.grindActive())port.deactivate();
        hunting=false;phase="IDLE";result=outcome;
    }
    private int value(Object q,String field)throws Exception{return (int)r.get("bn",field,int.class,q);}
    private Object held(Object self)throws Exception{
        Object found=null;
        for(Object q:r.list(r.get("aM","D",r.type("cu"),self))){
            if(q==null)continue;
            String label=norm((String)r.get("bn","a",String.class,q))+" "+norm((String)r.get("bn","B",String.class,q));
            if(!label.contains("danh vong")&&!label.contains("ameji"))continue;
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
        if(phase.equals("SUBMITTED")){
            if(q==null)finish("DONE");else if(now-since>=15000)finish("RETURN_UNCONFIRMED");
            return;
        }
        if(q==null&&!phase.equals("TO_AMEJI")){
            if(!phase.equals("REQUESTED")||now-since>=15000)finish("NO_QUEST");
            return;
        }
        if(q!=null){
            progress=value(q,"bR");target=value(q,"a");
            if(target<=0||progress<0){finish("UNSUPPORTED_QUEST_KIND");return;}
            if(progress<target){
                int dest=value(q,"bS"),id=value(q,"cc");
                if(dest<0||dest>=255||id<0||id>=255||Boolean.TRUE.equals(r.invoke("cF","p",boolean.class,null,new Class<?>[]{int.class},dest))){
                    finish("UNSUPPORTED_QUEST_KIND");return;
                }
                if(hunting){
                    if(map!=dest||mob!=id||!port.grindActive())finish("QUEST_CHANGED");
                    return;
                }
                map=dest;mob=id;
                if((short)r.get("cF","W",short.class,null)!=map){route(map,now);return;}
                port.huntMob(mob,map);hunting=true;phase="HUNTING";return;
            }
            if(hunting){port.deactivate();hunting=false;since=now;retry=0;}
            phase="RETURNING";
        }
        if((short)r.get("cF","W",short.class,null)!=school){route(school,now);return;}
        for(Object npc:r.list(r.get("bP","V",r.type("cu"),null))){
            if(npc==null)continue;
            Object template=r.get("cD","a",r.type("bf"),npc);
            if(template==null||!norm((String)r.get("bf","C",String.class,template)).equals("ameji"))continue;
            Menu menu=findMenu((String[][])r.get("bf","a",String[][].class,template));
            if(menu==null){finish("AMEJI_MENU_UNKNOWN");return;}
            int id=(int)r.get("bf","fc",int.class,template);
            phase=q==null?"REQUESTED":"SUBMITTED";since=now;
            r.invoke("bP","e",void.class,null,new Class<?>[]{int.class,int.class,int.class},id,menu.row(),q==null?menu.receive():menu.submit());
            return;
        }
        if(now-since>15000)finish("AMEJI_NOT_FOUND");
    }
    private long retry;
    private void route(int destination,long now)throws Exception{
        if(now<retry)return;
        retry=now+30000;port.travel(destination);
    }
}
