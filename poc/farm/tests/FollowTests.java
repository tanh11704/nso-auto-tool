package nso.farm;

import java.util.*;

public final class FollowTests {
    private static int pass;
    private static void check(boolean value,String message){if(!value)throw new AssertionError(message);}
    private static FollowController.Context context(int map,int zone,int x,int y,FollowController.Target target) {
        return new FollowController.Context(true,true,false,map,zone,15,x,y,"leader",target,110,80,30);
    }
    private static FollowController.Target target(int x,int y){return new FollowController.Target("leader",15,5,x,y);}
    private static void ok(String name){pass++;System.out.println("PASS "+name);}
    public static void main(String[] args)throws Exception {
        var limited=new FollowController();limited.hourlyLimit(1);
        var missing=context(15,5,10,10,null);
        limited.choose(missing,0);
        check(limited.choose(missing,3000).kind()==FollowController.Kind.ZONE,"first search");
        limited.reset();limited.choose(missing,16000);
        check(limited.choose(missing,20000).reason().equals("FOLLOW_GAVE_UP"),"reset bypassed hourly limit");
        check(limited.choose(missing,3603000).kind()==FollowController.Kind.ZONE,"rolling hour");
        ok("Plan D external searches stop at the hourly budget, then resume");
        var f=new FollowController();var c=context(15,5,100,100,target(150,100));
        check(f.choose(c,0).reason().equals("FOLLOW_IN_RANGE"),"in-range movement");ok("visible target already in skill range causes no movement");
        f.reset();c=context(15,5,0,100,target(1000,100));var a=f.choose(c,0);
        check(a.kind()==FollowController.Kind.MOVE&&a.first()==300&&a.second()==100,"unbounded approach");
        check(f.choose(c,1000).kind()==FollowController.Kind.WAIT,"move rate limit");
        check(f.choose(context(15,5,300,100,target(1000,100)),1500).first()==600,"next bounded approach");ok("approach uses bounded 300px steps and 1.5s throttle");
        f.reset();c=context(15,5,100,100,null);
        check(f.choose(c,0).kind()==FollowController.Kind.WAIT&&f.choose(c,2999).kind()==FollowController.Kind.WAIT,"no visibility grace");
        a=f.choose(c,3000);check(a.kind()==FollowController.Kind.ZONE&&a.first()==6,"search next zone");
        check(f.choose(c,9000).reason().equals("FOLLOW_WAITING_ZONE_ACK"),"zone request spam");
        check(f.choose(context(15,6,100,100,null),9001).kind()==FollowController.Kind.WAIT,"no zone-load grace");
        var next=f.choose(context(15,6,100,100,null),12001);check(next.kind()==FollowController.Kind.ZONE&&next.first()!=6&&next.first()!=5,"zone search did not progress");ok("lost target waits for visibility, searches sequentially and waits for zone ack");
        f.reset();f.choose(c,0);check(f.choose(c,3000).first()==6,"first zone");
        var retry=f.choose(c,15000);check(retry.kind()==FollowController.Kind.ZONE&&retry.first()!=6&&retry.first()!=5,"failed zone retry loop");ok("zone timeout advances search instead of hammering one rejected zone");
        f.reset();var stale=new FollowController.Target("leader",15,9,500,100);
        check(f.choose(context(15,5,100,100,stale),0).kind()==FollowController.Kind.WAIT,"stale target used");
        check(f.choose(context(15,5,100,100,stale),3000).kind()==FollowController.Kind.ZONE,"remote zone coordinates used for approach");ok("stale target from another zone never supplies movement coordinates");
        f.reset();var stranger=new FollowController.Target("other",15,5,500,100);
        check(f.choose(context(15,5,100,100,stranger),0).kind()!=FollowController.Kind.MOVE,"wrong name followed");ok("only exact configured target name is followed");
        f.reset();a=f.choose(context(14,1,100,100,null),0);
        check(a.kind()==FollowController.Kind.MAP&&a.first()==15,"wrong map chosen");
        check(f.choose(context(14,1,100,100,null),5999).kind()==FollowController.Kind.WAIT,"map travel spam");ok("map travel stays at configured destination with six-second throttle");
        f.reset();var loading=new FollowController.Context(true,true,true,15,5,15,100,100,"leader",target(900,100),110,80,30);
        check(f.choose(loading,0).reason().equals("FOLLOW_TRAVELLING"),"overlapping travel");
        var dead=new FollowController.Context(true,false,false,15,5,15,100,100,"leader",target(900,100),110,80,30);
        check(f.choose(dead,0).reason().equals("WAITING_IN_GAME"),"dead self moved");ok("dead/loading character never overlaps movement");
        f.reset();check(f.choose(context(15,5,100,100,target(40000,100)),0).reason().equals("FOLLOW_INVALID_POSITION"),"invalid target coordinate");
        check(f.choose(context(15,5,-1,100,target(100,100)),1).reason().equals("FOLLOW_INVALID_POSITION"),"invalid self coordinate");ok("invalid coordinates never emit movement");
        f.reset();var missingSkill=new FollowController.Context(true,true,false,15,5,15,100,100,"leader",target(900,100),-1,-1,30);
        check(f.choose(missingSkill,0).reason().equals("WAITING_SUPPORT_SKILL"),"moved without learned selected support skill");ok("approach requires a learned enabled support skill range");
        f.reset();var oneZone=new FollowController.Context(true,true,false,15,0,15,100,100,"leader",null,110,80,1);
        f.choose(oneZone,0);check(f.choose(oneZone,3000).reason().equals("WAITING_TARGET"),"searched nonexistent zone");ok("single-zone map waits without selecting a nonexistent zone");
        var p=Profiles.defaults("01");Data.section(p,"account").put("username","fixture");Data.section(p,"buff").remove("followTarget");Data.section(p,"buff").remove("followZoneCount");
        var migrated=Profiles.validate("01",p,Map.of(),Map.of(),Set.of("Bokken"));
        check(Boolean.FALSE.equals(Data.section(migrated,"buff").get("followTarget")),"migration enabled follow");
        Data.section(migrated,"buff").put("followTarget",true);check(!Data.bool(Data.section(Profiles.validate("01",migrated,Map.of(),Map.of(),Set.of("Bokken")),"buff"),"followTarget"),"grinder follows buffer target");
        ok("old profiles migrate with follow off; grinder role clears follow");
        f=new FollowController(new Random(7));int zone=0;long time=0;Set<Integer> visited=new HashSet<>();
        f.choose(new FollowController.Context(true,true,false,15,zone,15,100,100,"leader",null,110,80,5),time);
        for(int n=0;n<4;n++) {
            time+=9000;a=f.choose(new FollowController.Context(true,true,false,15,zone,15,100,100,"leader",null,110,80,5),time);
            check(a.kind()==FollowController.Kind.ZONE&&visited.add(a.first())&&a.first()!=0,"repeated or skipped zone in sweep");zone=a.first();
            f.choose(new FollowController.Context(true,true,false,15,zone,15,100,100,"leader",null,110,80,5),++time);
        }
        check(visited.equals(Set.of(1,2,3,4)),"incomplete shuffled sweep");ok("shuffled search covers each candidate once and avoids fixed phase locking");
        Data.section(migrated,"buff").put("followMap",256);
        try{Profiles.validate("01",migrated,Map.of(),Map.of(),Set.of("Bokken"));throw new AssertionError("invalid follow map accepted");}catch(IllegalArgumentException expected){}
        ok("configured follow map is range checked");
        System.out.println("TOTAL pass="+pass+" fail=0");
    }
}
