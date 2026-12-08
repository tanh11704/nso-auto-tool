package nso.farm;

import java.util.*;

/**
 * Daily quests ("Nhiệm vụ hằng ngày") for one GRINDER slot, owned by the daemon's serialized tick. Pure: it reads the
 * slot snapshot and returns the next worker action; SlotManager performs it.
 * <p>
 * The quest itself is the client's own engine (task {@code o}, the one its chat command "anv" starts): it walks to the
 * school/village, takes a quest from the headmaster, hunts, hands it in, up to 20 a day, and leaves the task stack when
 * the server says the day is done. The worker reports {@code daily.running} while that task is on the stack.
 * <pre>
 * STARTING -> QUESTING -> RETURNING -> RESUMING -> IDLE (last result recorded for the day)
 * </pre>
 * Before starting, the slot's map/zone is remembered (or the profile's {@code daily.returnMap}); after the quests the
 * character travels back there and grinding is re-activated by the normal activation path. A run that makes no
 * progress for {@link #STALL_MS} (inventory full, a quest kind the engine cannot do) or exceeds {@link #MAX_RUN_MS} is
 * stopped and the slot still returns to grinding; it is recorded as STALLED/TIMEOUT, not DONE.
 */
public final class DailyQuestController {
    public enum Phase { IDLE, STARTING, QUESTING, RETURNING, RESUMING }
    public enum Kind { NONE, START, STOP, TRAVEL, ZONE, RESUME }
    public record Action(Kind kind,int value,String reason) {
        static Action none(String reason){return new Action(Kind.NONE,-1,reason);}
    }
    static final long STALL_MS=10*60_000L,MAX_RUN_MS=3*60*60_000L,START_ACK_MS=30_000L,TRAVEL_RETRY_MS=30_000L,ARRIVE_LIMIT_MS=10*60_000L;
    static final int ZONE_TRIES=3;
    private Phase phase=Phase.IDLE;
    private String trigger="",result="",reason="";
    private int returnMap=-1,returnZone=-1,zoneTries,count=-1;
    private long startedAt,progressAt,phaseAt,lastCommandAt,zoneCommandAt;
    private List<Object> progressKey=List.of();
    private boolean sawRunning;

    public boolean active(){return phase!=Phase.IDLE;}
    public Phase phase(){return phase;}
    public String result(){return result;}

    /**
     * Begin a run. returnMap/zone: where to grind afterwards (-1 zone keeps whatever zone the travel lands in).
     * Refused while a run is active; the caller checks role and in-game state.
     */
    public void start(String trigger,int returnMap,int returnZone,long now) {
        if(active())throw new IllegalStateException("DAILY_ALREADY_RUNNING");
        if(returnMap<0||returnMap>255||returnZone<-1||returnZone>127)throw new IllegalArgumentException("INVALID_RETURN_MAP");
        this.trigger=trigger;this.returnMap=returnMap;this.returnZone=returnZone;
        phase=Phase.STARTING;startedAt=progressAt=phaseAt=now;lastCommandAt=zoneCommandAt=0;zoneTries=0;count=-1;
        progressKey=List.of();sawRunning=false;result="";reason="DAILY_STARTING";
    }
    /** User stop: end the quest task and go back to grinding at once (still travelling home first). */
    public void stop(long now) {
        if(!active())return;
        if(phase==Phase.STARTING||phase==Phase.QUESTING){finishQuests("STOPPED",now);lastCommandAt=0;}
    }
    /** The slot was stopped or failed for good: forget the run (the next start begins clean). */
    public void reset(){phase=Phase.IDLE;reason="";lastCommandAt=0;}
    /** The worker process was replaced (reconnect): its task stack is empty, so a quest phase is started again. */
    public void workerReplaced(long now) {
        if(phase==Phase.QUESTING||phase==Phase.STARTING){phase=Phase.STARTING;phaseAt=now;lastCommandAt=0;sawRunning=false;reason="DAILY_RESTARTING";}
        else if(phase==Phase.RETURNING){lastCommandAt=0;}
    }
    /** The START command was accepted by the worker. */
    public void started(long now){if(phase==Phase.STARTING){phase=Phase.QUESTING;phaseAt=progressAt=now;reason="DAILY_QUESTING";}}
    /** The worker refused START (for example NOT_IN_GAME): give up the run and resume grinding. */
    public void refused(String code,long now){if(phase==Phase.STARTING){finishQuests("REFUSED_"+code,now);}}

    /** Next action for this tick. snapshot is the slot's latest worker snapshot (in game). */
    public Action tick(Map<String,Object> snapshot,long now) {
        switch(phase) {
            case IDLE: return Action.none("");
            case STARTING:
                if(now-phaseAt>START_ACK_MS){finishQuests("START_TIMEOUT",now);return tick(snapshot,now);}
                if(now-lastCommandAt<5_000L)return Action.none(reason);
                lastCommandAt=now;return new Action(Kind.START,-1,"DAILY_STARTING");
            case QUESTING: {
                Map<String,Object> daily=snapshot.get("daily") instanceof Map<?,?> m?Data.map(m):Map.of();
                boolean running=Boolean.TRUE.equals(daily.get("running"));
                if(daily.get("count") instanceof Number n)count=n.intValue();
                if(running) {
                    sawRunning=true;
                    List<Object> key=Arrays.asList(daily.get("count"),daily.get("progress"),daily.get("questMap"),snapshot.get("map"),snapshot.get("zone"),snapshot.get("exp"));
                    if(!key.equals(progressKey)){progressKey=key;progressAt=now;}
                    if(now-progressAt>STALL_MS){finishQuests("STALLED",now);return new Action(Kind.STOP,-1,reason);}
                    if(now-startedAt>MAX_RUN_MS){finishQuests("TIMEOUT",now);return new Action(Kind.STOP,-1,reason);}
                    reason="DAILY_QUESTING";return Action.none(reason);
                }
                // The engine pops itself only when the server says today's quests are done (its counter passes 20).
                if(sawRunning){finishQuests("DONE",now);return tick(snapshot,now);}
                if(now-phaseAt>10_000L){finishQuests("NOT_STARTED",now);return tick(snapshot,now);}
                return Action.none(reason);
            }
            case RETURNING: {
                int map=intValue(snapshot.get("map")),zone=intValue(snapshot.get("zone"));
                boolean travelling=Boolean.TRUE.equals(snapshot.get("travelActive"));
                if(now-phaseAt>ARRIVE_LIMIT_MS){reason="DAILY_RETURN_FAILED";result=result+"_RETURN_FAILED";return resume(now);}
                if(map!=returnMap) {
                    reason="DAILY_RETURNING";
                    if(travelling||now-lastCommandAt<TRAVEL_RETRY_MS)return Action.none(reason);
                    lastCommandAt=now;return new Action(Kind.TRAVEL,returnMap,reason);
                }
                if(returnZone>=0&&zone!=returnZone&&zoneTries<ZONE_TRIES) {
                    reason="DAILY_RETURNING_ZONE";
                    if(travelling||zoneCommandAt>0&&now-zoneCommandAt<TRAVEL_RETRY_MS/3)return Action.none(reason);
                    zoneCommandAt=now;zoneTries++;return new Action(Kind.ZONE,returnZone,reason);
                }
                return resume(now);
            }
            case RESUMING: phase=Phase.IDLE;reason="";return new Action(Kind.RESUME,-1,"DAILY_"+result);
            default: return Action.none("");
        }
    }
    private Action resume(long now){phase=Phase.RESUMING;phaseAt=now;return tick(Map.of(),now);}
    private void finishQuests(String outcome,long now){result=outcome;phase=Phase.RETURNING;phaseAt=now;lastCommandAt=0;reason="DAILY_RETURNING";}
    private static int intValue(Object v){return v instanceof Number n?n.intValue():-1;}

    public Map<String,Object> status() {
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("phase",phase.name());out.put("reason",reason);out.put("trigger",trigger);out.put("result",result);
        out.put("count",count);out.put("returnMap",returnMap);out.put("returnZone",returnZone);
        if(active())out.put("startedAt",startedAt);
        return out;
    }

    /** "HH:MM" (24 h) or "" for no schedule. */
    public static int minuteOfDay(String text) {
        if(text==null||text.isEmpty())return -1;
        if(!text.matches("([01][0-9]|2[0-3]):[0-5][0-9]"))throw new IllegalArgumentException("INVALID_DAILY_TIME");
        return Integer.parseInt(text.substring(0,2))*60+Integer.parseInt(text.substring(3));
    }
    /** The schedule is due once per local day, from the set time until midnight (catch-up when the slot logs in late). */
    public static boolean due(Map<String,Object> profile,String lastDate,java.time.LocalDateTime now) {
        var daily=Data.section(profile,"daily");
        if(!Data.bool(daily,"schedule"))return false;
        int at=minuteOfDay(Data.str(daily,"time"));
        if(at<0)return false;
        return !now.toLocalDate().toString().equals(lastDate)&&now.getHour()*60+now.getMinute()>=at;
    }
}
