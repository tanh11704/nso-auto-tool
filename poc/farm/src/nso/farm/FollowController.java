package nso.farm;

import java.util.*;

/** Bounded movement/search decisions; casting remains subject to SkillScheduler's real range. */
public final class FollowController {
    public enum Kind { WAIT, MAP, ZONE, MOVE }
    public record Target(String name,int map,int zone,int x,int y) {}
    public record Context(boolean inGame,boolean alive,boolean travelling,int map,int zone,int wantedMap,
                          int x,int y,String wantedName,Target target,int rangeX,int rangeY,int zoneCount) {}
    public record Action(Kind kind,String reason,int first,int second) {}
    private final ArrayDeque<Long> searches=new ArrayDeque<>();
    private int hourlyLimit=20;
    private int blockedMoves,fromY;
    private String climbRoute="";
    private Action approach(Context c,Target target,long dx,long dy,long now){
        String route=c.map+"/"+c.zone+"/"+target.name;
        if(!route.equals(climbRoute)||fromY!=c.y||dy>=-c.rangeY)blockedMoves=0;
        fromY=c.y;climbRoute=route;
        nextAction=now+1500;
        if(dy< -c.rangeY&&++blockedMoves>3){
            blockedMoves=0;nextAction=now+4500;
            // Try an intermediate point on the current floor instead of repeating a vertical move.
            int offset=dx<0||dx==0&&c.x>120?-96:96;
            int nextX=Math.max(0,Math.min(32767,c.x+offset));
            return new Action(Kind.MOVE,"FOLLOW_REPOSITION",nextX,c.y);
        }
        long span=Math.max(Math.abs(dx),Math.abs(dy));
        return new Action(Kind.MOVE,"FOLLOW_APPROACHING",span<=300?target.x:c.x+(int)(dx*300/span),
            span<=300?target.y:c.y+(int)(dy*300/span));
    }
    public void hourlyLimit(int limit){hourlyLimit=limit;}
    public int searches(long now){
        while(!searches.isEmpty()&&now-searches.peekFirst()>=3600000L)searches.removeFirst();
        return searches.size();
    }
    private String wanted="";
    private String knownRoute="";
    private int zoneAttempts;
    private long rejectedUntil,rejectionPendingUntil;
    private long lostSince=-1,nextAction,pendingUntil;
    private int previousMap=-1,previousZone=-1,pendingZone=-1,lastSeenZone=-1,searchCount=-1,searchAt;
    private final Random random;
    private final List<Integer> searchOrder=new ArrayList<>();
    public FollowController(){this(new Random());}
    FollowController(Random random){this.random=Objects.requireNonNull(random);}
    public void reset(){blockedMoves=0;climbRoute="";knownRoute="";zoneAttempts=0;rejectedUntil=0;rejectionPendingUntil=0;wanted="";lostSince=-1;nextAction=0;pendingUntil=0;previousMap=previousZone=pendingZone=lastSeenZone=searchCount=-1;searchAt=0;searchOrder.clear();}
    private int nextZone(Context c) {
        while(true) {
            if(searchAt>=searchOrder.size()) {
                searchOrder.clear();searchAt=0;
                for(int zone=0;zone<c.zoneCount;zone++)if(zone!=c.zone)searchOrder.add(zone);
                Collections.shuffle(searchOrder,random);
                int preferred=lastSeenZone>=0&&lastSeenZone<c.zoneCount&&lastSeenZone!=c.zone?lastSeenZone:(c.zone+1)%c.zoneCount;
                searchOrder.remove(Integer.valueOf(preferred));searchOrder.add(0,preferred);
            }
            int zone=searchOrder.get(searchAt++);if(zone!=c.zone)return zone;
        }
    }
    private Action waitFor(String reason){return new Action(Kind.WAIT,reason,0,0);}
    /** A managed destination is authoritative for routing, never an invitation to scan other zones. */
    public Action known(Context c,Target destination,long now) {
        if(!c.inGame||!c.alive)return waitFor("WAITING_IN_GAME");
        if(destination==null)return waitFor("WAITING_SHARED_TARGET");
        if(destination.map<0||destination.map>255||destination.zone<0||destination.zone>127||
            destination.x<0||destination.x>32767||destination.y<0||destination.y>32767)
            return waitFor("FOLLOW_INVALID_POSITION");
        if(c.x<0||c.x>32767||c.y<0||c.y>32767)return waitFor("FOLLOW_INVALID_POSITION");
        if(c.rangeX<0||c.rangeY<0)return waitFor("WAITING_SUPPORT_SKILL");
        if(c.travelling)return waitFor("FOLLOW_TRAVELLING");
        if(c.map!=destination.map) {
            if(now<nextAction)return waitFor("FOLLOW_MAP_COOLDOWN");
            nextAction=now+6000;return new Action(Kind.MAP,"FOLLOW_TARGET_MAP",destination.map,0);
        }
        String route=destination.map+":"+destination.zone;
        if(!knownRoute.equals(route)){knownRoute=route;zoneAttempts=0;pendingZone=-1;rejectedUntil=0;rejectionPendingUntil=0;}
        if(c.zone==destination.zone){pendingZone=-1;zoneAttempts=0;rejectedUntil=0;rejectionPendingUntil=0;}
        if(now<rejectedUntil)return waitFor("ZONE_REJECTED");
        if(rejectedUntil>0){zoneAttempts=0;rejectedUntil=0;rejectionPendingUntil=0;}
        if(rejectionPendingUntil>0) {
            if(now<rejectionPendingUntil)return waitFor("FOLLOW_ZONE_COOLDOWN");
            rejectionPendingUntil=0;rejectedUntil=now+30000;return waitFor("ZONE_REJECTED");
        }
        if(pendingZone>=0) {
            if(now<pendingUntil)return waitFor("FOLLOW_WAITING_ZONE_ACK");
            pendingZone=-1;
            if(zoneAttempts>=3){rejectionPendingUntil=now+24000;return waitFor("FOLLOW_ZONE_COOLDOWN");}
            nextAction=Math.max(nextAction,now+(6000L<<(zoneAttempts-1)));
        }
        if(c.zone!=destination.zone) {
            if(now<nextAction)return waitFor("FOLLOW_ZONE_COOLDOWN");
            zoneAttempts++;pendingZone=destination.zone;pendingUntil=now+12000;nextAction=now+6000;
            return new Action(Kind.ZONE,"FOLLOW_SHARED_ZONE",destination.zone,0);
        }
        long dx=(long)destination.x-c.x,dy=(long)destination.y-c.y;
        if(Math.abs(dx)<=Math.max(0,c.rangeX)&&Math.abs(dy)<=Math.max(0,c.rangeY))return waitFor("FOLLOW_IN_RANGE");
        if(now<nextAction)return waitFor("FOLLOW_MOVE_COOLDOWN");
        return approach(c,destination,dx,dy,now);
    }
    public Action choose(Context c,long now) {
        if(c.zoneCount<1||c.zoneCount>128)throw new IllegalArgumentException("INVALID_ZONE_COUNT");
        if(!c.inGame||!c.alive)return waitFor("WAITING_IN_GAME");
        if(c.x<0||c.x>32767||c.y<0||c.y>32767)return waitFor("FOLLOW_INVALID_POSITION");
        if(c.wantedName==null||c.wantedName.isBlank())return waitFor("WAITING_TARGET_NAME");
        if(!wanted.equals(c.wantedName)){reset();wanted=c.wantedName;}
        if(searchCount!=c.zoneCount){searchCount=c.zoneCount;searchOrder.clear();searchAt=0;pendingZone=-1;}
        if(c.travelling)return waitFor("FOLLOW_TRAVELLING");
        if(c.map!=c.wantedMap) {
            if(now<nextAction)return waitFor("FOLLOW_MAP_COOLDOWN");
            nextAction=now+6000;return new Action(Kind.MAP,"FOLLOW_TARGET_MAP",c.wantedMap,0);
        }
        if(c.map!=previousMap||c.zone!=previousZone) {
            lostSince=now;previousMap=c.map;previousZone=c.zone;
        }
        if(pendingZone>=0) {
            if(c.zone==pendingZone)pendingZone=-1;
            else if(now<pendingUntil)return waitFor("FOLLOW_WAITING_ZONE_ACK");
            else pendingZone=-1;
        }
        Target target=c.target;
        if(target!=null&&wanted.equals(target.name)&&target.map==c.map&&target.zone==c.zone) {
            lostSince=now;lastSeenZone=c.zone;searchOrder.clear();searchAt=0;
            if(target.x<0||target.x>32767||target.y<0||target.y>32767)return waitFor("FOLLOW_INVALID_POSITION");
            if(c.rangeX<0||c.rangeY<0)return waitFor("WAITING_SUPPORT_SKILL");
            long dx=(long)target.x-c.x,dy=(long)target.y-c.y;
            if(Math.abs(dx)<=c.rangeX&&Math.abs(dy)<=c.rangeY)return waitFor("FOLLOW_IN_RANGE");
            if(now<nextAction)return waitFor("FOLLOW_MOVE_COOLDOWN");
            return approach(c,target,dx,dy,now);
        }
        if(lostSince<0)lostSince=now;
        if(now-lostSince<3000)return waitFor("FOLLOW_WAITING_VISIBILITY");
        if(now<nextAction)return waitFor("FOLLOW_ZONE_COOLDOWN");
        if(c.zoneCount==1)return waitFor("WAITING_TARGET");
        if(searches(now)>=hourlyLimit)return waitFor("FOLLOW_GAVE_UP");
        searches.addLast(now);
        pendingZone=nextZone(c);pendingUntil=now+12000;nextAction=now+6000;
        return new Action(Kind.ZONE,"FOLLOW_SEARCHING_ZONE",pendingZone,0);
    }
}
