package nso.farm;

import java.util.*;

/**
 * EXP/hour, yen/hour and levels/hour over a sliding window of in-game snapshots. Pure and clock-injected.
 * <p>
 * EXP: only increases between two samples at the same level count. Whether the client's {@code exp} restarts at a
 * level-up is not verified, so an interval that crosses a level change (or shows EXP going down) is left out instead of
 * guessing. Yen: the net change, so deaths and purchases show as lower income. A gap longer than {@link #MAX_GAP_MS}
 * (disconnect, worker restart) is never bridged. A rate is reported only once the counted time reaches
 * {@link #MIN_WINDOW_MS}.
 */
public final class FarmRates {
    public static final long WINDOW_MS=60*60_000L,MIN_WINDOW_MS=2*60_000L,MAX_GAP_MS=30_000L,SAMPLE_MS=5_000L;
    private record Sample(long at,int level,long exp,long yen) {}
    private record Step(long at,long ms,long exp,long yen,int levels) {}
    private final ArrayDeque<Step> steps=new ArrayDeque<>();
    private Sample last;

    /** Takes level/exp/yen from an in-game snapshot; anything else (out of game, missing fields) ends the segment. */
    public void add(long now,Map<String,Object> snapshot) {
        if(!Boolean.TRUE.equals(snapshot.get("inGame"))||!(snapshot.get("level") instanceof Number level)
            ||!(snapshot.get("exp") instanceof Number exp)||!(snapshot.get("yen") instanceof Number yen)){last=null;return;}
        Sample s=new Sample(now,level.intValue(),exp.longValue(),yen.longValue());
        if(last!=null&&now-last.at<SAMPLE_MS)return;
        if(last!=null&&now>last.at&&now-last.at<=MAX_GAP_MS) {
            boolean sameLevel=s.level==last.level;
            long gained=sameLevel&&s.exp>=last.exp?s.exp-last.exp:0;
            steps.addLast(new Step(now,now-last.at,gained,s.yen-last.yen,Math.max(0,s.level-last.level)));
        }
        last=s;
        while(!steps.isEmpty()&&steps.peekFirst().at<=now-WINDOW_MS)steps.removeFirst();
    }
    public void reset(){steps.clear();last=null;}
    /** windowSeconds is the counted time; the per-hour values are absent until it reaches MIN_WINDOW_MS. */
    public Map<String,Object> summary(long now) {
        long ms=0,exp=0,yen=0;int levels=0;
        for(Step s:steps)if(s.at>now-WINDOW_MS){ms+=s.ms;exp+=s.exp;yen+=s.yen;levels+=s.levels;}
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("windowSeconds",ms/1000);
        if(ms>=MIN_WINDOW_MS) {
            double hours=ms/3_600_000.0;
            out.put("expPerHour",Math.round(exp/hours));
            out.put("yenPerHour",Math.round(yen/hours));
            out.put("levelsPerHour",Math.round(levels/hours*100)/100.0);
        }
        return out;
    }
}
