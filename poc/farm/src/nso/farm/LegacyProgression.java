package nso.farm;

import java.util.*;
import javax.microedition.lcdui.TextField;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Displayable;

/** Verified native point handlers and V skill form. Runs only while the managed grinder owns the client. */
final class LegacyProgression {
    private final LegacyAccess r;
    private int[] potentialBefore,potentialAllocation;
    private int potentialBudget,pendingSkill=-1,pendingRank;
    private final double[] potentialCredit=new double[4];private String potentialWeights="";
    private long potentialAt,skillAt,pointsSpent;
    /** Kinds of point whose last command the server never acknowledged: not sent again by this worker. */
    private boolean potentialPaused,skillPaused;
    static final int BAR_SIZE=5;
    LegacyProgression(LegacyAccess r)throws Exception {
        this.r=r;
        r.field("aM","cF",int.class);r.field("aM","cG",int.class);r.field("aM","Q",int[].class);
        r.field("aM","cw",int.class);r.field("aM","cz",int.class);r.field("aM","y",r.type("cu"));
        r.field("bj","fh",int.class);r.field("bj","fg",int.class);r.field("bj","fj",int.class);r.field("bt","ao",int.class);r.field("bt","fl",int.class);r.field("bt","a",r.type("[Lbj;"));
        r.method("bK","q",void.class,int.class,int.class);r.method("bK","r",void.class,int.class,int.class);
        r.method("V","a",r.type("V"));r.field("V","H",int[].class);r.field("V","aU",boolean.class);
        r.field("V","b",TextField[].class);r.field("V","k",ChoiceGroup.class);r.field("V","o",Command.class);
        r.method("V","commandAction",void.class,Command.class,Displayable.class);r.method("V","d",void.class,boolean.class);
    }
    private Class<?> type(String s)throws Exception{return r.type(s);}
    private int n(String c,String f,Object o)throws Exception{return (int)r.get(c,f,int.class,o);}
    private Object self()throws Exception{return r.invoke("aM","f",type("aM"),null,new Class<?>[0]);}
    private List<Object> learned()throws Exception{return r.list(r.get("aM","y",type("cu"),self()));}
    private int templateId(Object skill)throws Exception{return (byte)r.get("bt","B",byte.class,r.get("bj","a",type("bt"),skill));}
    private List<Object> attacks()throws Exception {
        List<Object> out=new ArrayList<>();for(Object s:learned())if(n("bt","ao",r.get("bj","a",type("bt"),s))==1)out.add(s);
        return out;
    }
    void validateSkills(Map<String,Object> p)throws Exception {
        Object selection=Data.section(p,"combat").get("skillBar");
        if(selection instanceof List<?> ids)for(Object id:ids) {
            boolean found=false;for(Object skill:attacks())if(templateId(skill)==((Number)id).intValue())found=true;
            if(!found)throw new IllegalArgumentException("SKILL_NOT_LEARNED");
        }
    }
    private int[] chosen(Map<String,Object> p)throws Exception {
        Object selection=Data.section(p,"combat").get("skillBar");
        if(selection instanceof List<?> ids&&ids.isEmpty())return null; // migration/default: keep the user's native bar
        validateSkills(p);List<Integer> ids=new ArrayList<>();
        if("AUTO".equals(selection)) {
            // Up to five learned attacks, highest level requirement first (ties: lower template ID), one per template.
            List<Object> sorted=new ArrayList<>(attacks());
            sorted.sort((a,b)->{try{if("AREA".equals(Data.section(p,"combat").get("autoSkillOrder"))&&Data.bool(Data.section(p,"combat"),"normal")){int area=Boolean.compare(n("bj","fj",b)>1,n("bj","fj",a)>1);if(area!=0)return area;}int c=Integer.compare(n("bj","fh",b),n("bj","fh",a));return c!=0?c:Integer.compare(templateId(a),templateId(b));}catch(Exception e){throw new IllegalStateException("MAPPING_MISMATCH");}});
            for(Object skill:sorted){int id=templateId(skill);if(ids.size()<BAR_SIZE&&!ids.contains(id))ids.add(id);}
        }else for(Object id:(List<?>)selection)ids.add(((Number)id).intValue());
        int[] out=new int[5];Arrays.fill(out,-1);for(int i=0;i<ids.size();i++)out[i]=ids.get(i);return out;
    }
    void skillBar(Map<String,Object> p)throws Exception {
        int[] ids=chosen(p);if(ids==null)return;
        int[] old=(int[])r.get("V","H",int[].class,null);
        if(Arrays.equals(old,ids)&&(boolean)r.get("V","aU",boolean.class,null))return;
        Object form=r.invoke("V","a",type("V"),null,new Class<?>[0]);
        TextField[] fields=(TextField[])r.get("V","b",TextField[].class,form);
        if(fields.length!=5)throw new IllegalStateException("MAPPING_MISMATCH");
        ChoiceGroup enabled=(ChoiceGroup)r.get("V","k",ChoiceGroup.class,form);enabled.setSelectedIndex(0,true);
        for(int i=0;i<5;i++)fields[i].setString(Integer.toString(ids[i]));
        Command save=(Command)r.get("V","o",Command.class,form);
        r.invoke("V","commandAction",void.class,form,new Class<?>[]{Command.class,Displayable.class},save,form);
        if(!Arrays.equals(ids,(int[])r.get("V","H",int[].class,null))||!(boolean)r.get("V","aU",boolean.class,null))throw new IllegalStateException("READBACK_FAILED");
        r.invoke("V","d",void.class,null,new Class<?>[]{boolean.class},false);
    }
    void tick(Map<String,Object> p,long now)throws Exception {
        Object self=self();if(self==null||n("aM","cz",self)<=0)return;
        // A pending command is never retried on an unchanged server model. Count only acknowledged balance changes.
        if(potentialBefore!=null) {
            int[] current=(int[])r.get("aM","Q",int[].class,self);boolean acknowledged=current!=null&&current.length>=4;
            for(int i=0;acknowledged&&i<4;i++)if(potentialAllocation[i]>0&&current[i]-potentialBefore[i]<potentialAllocation[i])acknowledged=false;
            if(acknowledged){pointsSpent+=potentialBudget;potentialBefore=null;}
            else if(now-potentialAt>30_000){potentialBefore=null;potentialPaused=true;}
        }
        if(pendingSkill>=0) {
            boolean acknowledged=false;for(Object skill:learned())if(templateId(skill)==pendingSkill&&n("bj","fg",skill)>=pendingRank)acknowledged=true;
            if(acknowledged){pointsSpent++;pendingSkill=-1;}
            else if(now-skillAt>30_000){pendingSkill=-1;skillPaused=true;}
        }
        skillBar(p);var points=Data.section(p,"points");
        if(Data.bool(points,"autoPotential")&&!potentialPaused&&potentialBefore==null&&n("aM","cF",self)>0) {
            var weights=Data.section(points,"potentialPlan");String[] names={"str","agi","vit","chakra"};
            int total=0;for(String name:names)total+=Data.integer(weights,name,0,100);
            if(total==0)throw new IllegalArgumentException("POTENTIAL_PLAN_REQUIRED");
            int budget=Math.min(10,n("aM","cF",self));int[] allocation=new int[4];
            String key=weights.toString();if(!key.equals(potentialWeights)){Arrays.fill(potentialCredit,0);potentialWeights=key;}
            // Carry rounding credit between batches so small balances still converge to the user's ratio.
            for(int i=0;i<budget;i++) {int best=-1;
                for(int j=0;j<4;j++){int weight=((Number)weights.get(names[j])).intValue();potentialCredit[j]+=weight/(double)total;if(weight>0&&(best<0||potentialCredit[j]>potentialCredit[best]))best=j;}
                allocation[best]++;potentialCredit[best]--;
            }
            int[] base=(int[])r.get("aM","Q",int[].class,self);if(base==null||base.length!=4)throw new IllegalStateException("MAPPING_MISMATCH");
            potentialBefore=base.clone();potentialAllocation=allocation.clone();potentialBudget=budget;potentialAt=now;
            Object service=r.invoke("bK","a",type("bK"),null,new Class<?>[0]);
            for(int i=0;i<4;i++)if(allocation[i]>0)r.invoke("bK","q",void.class,service,new Class<?>[]{int.class,int.class},i,allocation[i]);
        }
        if(Data.bool(points,"autoSkill")&&!skillPaused&&pendingSkill<0&&n("aM","cG",self)>0) {
            // Walk the bar in order: the first skill that can still rank up at this level gets the point.
            int[] ids=chosen(p);Object chosen=null;int next=-1;
            for(int slot=0;ids!=null&&chosen==null&&slot<ids.length;slot++){
                if(ids[slot]<0)continue;
                for(Object s:attacks()){
                    if(templateId(s)!=ids[slot])continue;
                    Object template=r.get("bj","a",type("bt"),s);int rank=n("bj","fg",s)+1;
                    Object[] ranks=(Object[])r.get("bt","a",type("[Lbj;"),template);
                    if(rank<=n("bt","fl",template)&&ranks!=null&&rank<ranks.length&&ranks[rank]!=null&&n("bj","fh",ranks[rank])<=n("aM","cw",self)){chosen=s;next=rank;}
                    break;
                }
            }
            if(chosen==null)return;
            pendingSkill=templateId(chosen);pendingRank=next;skillAt=now;
            Object service=r.invoke("bK","a",type("bK"),null,new Class<?>[0]);
            r.invoke("bK","r",void.class,service,new Class<?>[]{int.class,int.class},templateId(chosen),1);
        }
    }
    Map<String,Object> telemetry(){
        List<String> paused=new ArrayList<>();if(potentialPaused)paused.add("POTENTIAL_ACK_TIMEOUT");if(skillPaused)paused.add("SKILL_ACK_TIMEOUT");
        return Map.of("pointsSpent",pointsSpent,"pointsPaused",paused);
    }
}
