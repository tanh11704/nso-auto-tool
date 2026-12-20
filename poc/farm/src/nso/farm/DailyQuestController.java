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
 * <p>
 * The same run shape drives the "Tà Thú" hunt ({@link Spec#TA_THU}): the client's own task {@code v} (its chat command
 * "att") takes a Tà Thú quest from the headmaster, hunts it on the quest map and leaves the stack when the kill is
 * counted ("Xong Tà Thú"). One task run is one turn, so the controller starts it again while the server still reports
 * turns left and the last round really used one; a quest the server will not hand out ({@code hasQuest} false while
 * the task runs) is stopped as NO_QUEST instead of letting the engine ask the headmaster forever.
 */
public final class DailyQuestController {
    /** prefix: reason/status code prefix. section: the snapshot key the worker reports the task in. */
    public record Spec(String prefix,String section,String countKey,boolean repeat) {
        public static final Spec MAIN_QUEST=new Spec("MAIN_QUEST","mainQuest","questIndex",false);
        public static final Spec CAVE=new Spec("CAVE","cave","score",false);
        public static final Spec REPUTATION=new Spec("REPUTATION","reputation","completed",false);
        public static final Spec REST=new Spec("REST","rest","minutes",false);
        public static final Spec DAILY=new Spec("DAILY","daily","count",false);
        public static final Spec TA_THU=new Spec("TA_THU","taThu","remaining",true);
    }
    public enum Phase { IDLE, STARTING, QUESTING, RETURNING, RESUMING }
    public enum Kind { NONE, START, STOP, TRAVEL, ZONE, RESUME }
    public record Action(Kind kind,int value,String reason) {
        static Action none(String reason){return new Action(Kind.NONE,-1,reason);}
    }
    static final long STALL_MS=10*60_000L,MAX_RUN_MS=3*60*60_000L,START_ACK_MS=30_000L,TRAVEL_RETRY_MS=30_000L,ARRIVE_LIMIT_MS=10*60_000L;
    static final int ZONE_TRIES=3,MAX_ROUNDS=20;
    static final long NO_QUEST_MS=90_000L;
    private final Spec spec;
    private Phase phase=Phase.IDLE;
    private String trigger="",result="",reason="";
    private int returnMap=-1,returnZone=-1,zoneTries,count=-1;
    private long startedAt,progressAt,phaseAt,lastCommandAt,zoneCommandAt;
    private List<Object> progressKey=List.of();
    private boolean sawRunning;
    private int rounds,roundStartCount=-1;
    private long noQuestSince,missingSince,deadline=Long.MAX_VALUE;
    static final int REST_MAP=22;
    private int lastRequested=-1;
    private int deathMap=-1,deathZone=-1,consecutiveDeaths;
    private boolean aliveSeen;
    private int maxSearches=5,waitMinutes=3,searches,lastProgress=-1;
    void limits(int tries,int minutes,long until){maxSearches=tries;waitMinutes=minutes;deadline=until;}

    public DailyQuestController(){this(Spec.DAILY);}
    public DailyQuestController(Spec spec){this.spec=Objects.requireNonNull(spec);}
    public Spec spec(){return spec;}

    public boolean active(){return phase!=Phase.IDLE;}
    public Phase phase(){return phase;}
    public String result(){return result;}

    /**
     * Begin a run. returnMap/zone: where to grind afterwards (-1 zone keeps whatever zone the travel lands in).
     * Refused while a run is active; the caller checks role and in-game state.
     */
    public void start(String trigger,int returnMap,int returnZone,long now) {
        if(active())throw new IllegalStateException(spec.prefix()+"_ALREADY_RUNNING");
        if(returnMap<0||returnMap>255||returnZone<-1||returnZone>127)throw new IllegalArgumentException("INVALID_RETURN_MAP");
        deathMap=deathZone=-1;consecutiveDeaths=0;aliveSeen=false;
        searches=0;missingSince=0;lastProgress=lastRequested=-1;deadline=Long.MAX_VALUE;
        this.trigger=trigger;this.returnMap=returnMap;this.returnZone=returnZone;
        phase=Phase.STARTING;startedAt=progressAt=phaseAt=now;lastCommandAt=zoneCommandAt=0;zoneTries=0;count=-1;
        progressKey=List.of();sawRunning=false;result="";reason=code("STARTING");rounds=0;roundStartCount=-1;noQuestSince=0;
    }
    public void returnTo(int map,int zone){if(active()){returnMap=map;returnZone=zone;}}
    /** User stop: end the quest task and go back to grinding at once (still travelling home first). */
    public void stop(long now) {
        if(!active())return;
        if(phase==Phase.STARTING||phase==Phase.QUESTING){finishQuests("STOPPED",now);lastCommandAt=0;}
    }
    /** Safety stop: the caller removes the worker task, then this controller returns home with the explicit result. */
    public void abort(String outcome,long now){if(phase==Phase.STARTING||phase==Phase.QUESTING)finishQuests(outcome,now);}
    /** The slot was stopped or failed for good: forget the run (the next start begins clean). */
    public void reset(){phase=Phase.IDLE;reason="";lastCommandAt=0;}
    /** The worker process was replaced (reconnect): its task stack is empty, so a quest phase is started again. */
    public void workerReplaced(long now) {
        consecutiveDeaths=0;aliveSeen=false;
        if(phase==Phase.QUESTING||phase==Phase.STARTING){phase=Phase.STARTING;phaseAt=now;lastCommandAt=0;sawRunning=false;noQuestSince=0;roundStartCount=-1;reason=code("RESTARTING");}
        else if(phase==Phase.RETURNING){lastCommandAt=0;}
    }
    /** The START command was accepted by the worker. */
    public void started(long now){if(phase==Phase.STARTING){phase=Phase.QUESTING;phaseAt=progressAt=now;noQuestSince=0;rounds++;reason=code("QUESTING");}}
    /** The worker refused START (for example NOT_IN_GAME): give up the run and resume grinding. */
    public void refused(String code,long now){if(phase==Phase.STARTING){finishQuests("REFUSED_"+code,now);}}

    /** Next action for this tick. snapshot is the slot's latest worker snapshot (in game). */
    public Action tick(Map<String,Object> snapshot,long now) {
        switch(phase) {
            case IDLE: return Action.none("");
            case STARTING:
                if(now-phaseAt>START_ACK_MS){finishQuests("START_TIMEOUT",now);return tick(snapshot,now);}
                if(lastCommandAt>0&&now-lastCommandAt<5_000L)return Action.none(reason);
                // The turn counter before this round's START: a round that did not lower it took no new quest.
                if(section(snapshot).get(spec.countKey()) instanceof Number n)roundStartCount=n.intValue();
                lastCommandAt=now;return new Action(Kind.START,-1,code("STARTING"));
            case QUESTING: {
                if(spec==Spec.REST){
                    if(now>=deadline){finishQuests(intValue(snapshot.get("map"))==REST_MAP?"DONE":"REST_NOT_REACHED",now);return tick(snapshot,now);}
                    if(intValue(snapshot.get("map"))!=REST_MAP&&!Boolean.TRUE.equals(snapshot.get("travelActive"))&&now-lastCommandAt>=TRAVEL_RETRY_MS){
                        lastCommandAt=now;return new Action(Kind.TRAVEL,REST_MAP,code("TRAVEL"));
                    }
                    return Action.none(code("RESTING"));
                }
                if(now>=deadline){finishQuests("TIMEOUT",now);return new Action(Kind.STOP,-1,reason);}
                Map<String,Object> quest=section(snapshot);
                boolean running=Boolean.TRUE.equals(quest.get("running"));
                if(spec==Spec.REPUTATION&&!running&&quest.get("result") instanceof String outcome&&!outcome.isEmpty()){
                    finishQuests(outcome,now);return tick(snapshot,now);
                }
                if(quest.get(spec.countKey()) instanceof Number n)count=n.intValue();
                if(running) {
                    sawRunning=true;
                    if(spec==Spec.DAILY&&"OTHER".equals(quest.get("questKind"))&&!(intValue(quest.get("target"))>0&&intValue(quest.get("progress"))>=intValue(quest.get("target")))){
                        finishQuests("UNSUPPORTED_QUEST_KIND",now);return new Action(Kind.STOP,-1,reason);
                    }
                    if(spec==Spec.TA_THU){
                        int progress=intValue(quest.get("progress")),zone=intValue(snapshot.get("zone"));
                        if(progress!=lastProgress)lastRequested=-1;
                        int here=intValue(snapshot.get("map")),hp=intValue(snapshot.get("hp"));
                        if(zone<0||here<0||here!=intValue(quest.get("questMap"))||Boolean.TRUE.equals(snapshot.get("travelActive"))){
                            aliveSeen=false;
                        }else{
                            if(here!=deathMap||zone!=deathZone||progress!=lastProgress){
                                deathMap=here;deathZone=zone;consecutiveDeaths=0;aliveSeen=false;
                            }
                            if(hp==0&&aliveSeen){consecutiveDeaths++;aliveSeen=false;}
                            if(hp>0){
                                aliveSeen=true;
                                if(consecutiveDeaths>=3){
                                    consecutiveDeaths=0;
                                    if(searches>=maxSearches){
                                        finishQuests("CONTESTED",now);return new Action(Kind.STOP,-1,reason);
                                    }
                                    searches++;missingSince=progressAt=now;lastRequested=(zone+1)%128;
                                    return new Action(Kind.ZONE,lastRequested,code("CONTESTED"));
                                }
                            }
                        }
                        if(hp==0||progress!=lastProgress||zone<0||!Boolean.FALSE.equals(quest.get("mobVisible"))||
                            intValue(quest.get("questMap"))!=intValue(snapshot.get("map"))||Boolean.TRUE.equals(snapshot.get("travelActive")))missingSince=0;
                        else if(missingSince==0)missingSince=now;
                        else if(now-missingSince>=waitMinutes*60000L&&searches<maxSearches){
                            searches++;missingSince=now;progressAt=now;
                            lastRequested=((lastRequested<0?zone:lastRequested)+1)%128;
                            return new Action(Kind.ZONE,lastRequested,code("SEARCH_ZONE"));
                        }
                        lastProgress=progress;
                    }
                    List<Object> key=Arrays.asList(quest.get(spec.countKey()),quest.get("skipped"),quest.get("progress"),quest.get("questMap"),snapshot.get("map"),snapshot.get("zone"),spec==Spec.DAILY||spec==Spec.TA_THU?null:snapshot.get("exp"));
                    if(!key.equals(progressKey)){progressKey=key;progressAt=now;}
                    if(now-progressAt>(spec==Spec.DAILY&&"KILL".equals(quest.get("questKind"))?300000L:STALL_MS)){finishQuests("STALLED",now);return new Action(Kind.STOP,-1,reason);}
                    if(deadline==Long.MAX_VALUE&&now-startedAt>MAX_RUN_MS){finishQuests("TIMEOUT",now);return new Action(Kind.STOP,-1,reason);}
                    // Only reported by engines that must first be handed a quest (Tà Thú): no quest for this long
                    // means the headmaster refused (no turns left, level too low), and the engine would retry forever.
                    if(Boolean.FALSE.equals(quest.get("hasQuest"))) {
                        if(noQuestSince==0)noQuestSince=now;
                        else if(now-noQuestSince>NO_QUEST_MS){finishQuests("NO_QUEST",now);return new Action(Kind.STOP,-1,reason);}
                    }else noQuestSince=0;
                    reason=code("QUESTING");return Action.none(reason);
                }
                // The daily engine pops itself only when the server says today's quests are done (its counter passes
                // 20); the Tà Thú engine after each kill, so it is started again while turns remain.
                if(sawRunning&&spec.repeat()&&quest.get(spec.countKey()) instanceof Number left&&left.intValue()>0
                    &&roundStartCount>=0&&left.intValue()<roundStartCount&&rounds<MAX_ROUNDS) {
                    phase=Phase.STARTING;phaseAt=now;lastCommandAt=0;sawRunning=false;noQuestSince=0;progressKey=List.of();
                    reason=code("STARTING");return tick(snapshot,now);
                }
                if(sawRunning){finishQuests("DONE",now);return tick(snapshot,now);}
                if(now-phaseAt>10_000L){finishQuests("NOT_STARTED",now);return tick(snapshot,now);}
                return Action.none(reason);
            }
            case RETURNING: {
                int map=intValue(snapshot.get("map")),zone=intValue(snapshot.get("zone"));
                boolean travelling=Boolean.TRUE.equals(snapshot.get("travelActive"));
                if(now-phaseAt>ARRIVE_LIMIT_MS){reason=code("RETURN_FAILED");result=result+"_RETURN_FAILED";return resume(now);}
                if(map!=returnMap) {
                    reason=code("RETURNING");
                    if(travelling||now-lastCommandAt<TRAVEL_RETRY_MS)return Action.none(reason);
                    lastCommandAt=now;return new Action(Kind.TRAVEL,returnMap,reason);
                }
                if(returnZone>=0&&zone!=returnZone&&zoneTries<ZONE_TRIES) {
                    reason=code("RETURNING_ZONE");
                    if(travelling||zoneCommandAt>0&&now-zoneCommandAt<TRAVEL_RETRY_MS/3)return Action.none(reason);
                    zoneCommandAt=now;zoneTries++;return new Action(Kind.ZONE,returnZone,reason);
                }
                return resume(now);
            }
            case RESUMING: phase=Phase.IDLE;reason="";return new Action(Kind.RESUME,-1,code(result));
            default: return Action.none("");
        }
    }
    private Action resume(long now){phase=Phase.RESUMING;phaseAt=now;return tick(Map.of(),now);}
    private void finishQuests(String outcome,long now){result=outcome;phase=Phase.RETURNING;phaseAt=now;lastCommandAt=0;reason=code("RETURNING");}
    private String code(String suffix){return spec.prefix()+"_"+suffix;}
    private Map<String,Object> section(Map<String,Object> snapshot){return snapshot.get(spec.section()) instanceof Map<?,?> m?Data.map(m):Map.of();}
    private static int intValue(Object v){return v instanceof Number n?n.intValue():-1;}

    public Map<String,Object> status() {
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("phase",phase.name());out.put("reason",reason);out.put("trigger",trigger);out.put("result",result);
        out.put("count",count);out.put("rounds",rounds);out.put("zoneSearches",searches);out.put("returnMap",returnMap);out.put("returnZone",returnZone);
        if(active())out.put("startedAt",startedAt);
        return out;
    }

    /** "HH:MM" (24 h) or "" for no schedule. */
    public static int minuteOfDay(String text){return minuteOfDay(text,"INVALID_DAILY_TIME");}
    static int minuteOfDay(String text,String error) {
        if(text==null||text.isEmpty())return -1;
        if(!text.matches("([01][0-9]|2[0-3]):[0-5][0-9]"))throw new IllegalArgumentException(error);
        return Integer.parseInt(text.substring(0,2))*60+Integer.parseInt(text.substring(3));
    }
    /** The schedule is due once per local day, from the set time until midnight (catch-up when the slot logs in late). */
    public static boolean due(Map<String,Object> profile,String lastDate,java.time.LocalDateTime now){return due(profile,"daily",lastDate,now);}
    /** section: the profile section holding schedule/time ("daily" or "taThu"). */
    public static boolean due(Map<String,Object> profile,String section,String lastDate,java.time.LocalDateTime now) {
        var daily=Data.section(profile,section);
        if(!Data.bool(daily,"schedule"))return false;
        int at=minuteOfDay(Data.str(daily,"time"));
        if(at<0)return false;
        return !now.toLocalDate().toString().equals(lastDate)&&now.getHour()*60+now.getMinute()>=at;
    }
}
