package nso.farm;
import java.util.ArrayDeque;
/** One death per positive -> nonpositive HP transition; observed by the serialized supervisor. */
public final class DeathTracker {
    static final long WINDOW_MS=60*60_000L;
    private final ArrayDeque<Long> times=new ArrayDeque<>();
    public void died(long now){prune(now);times.addLast(now);}
    public int count(long now){prune(now);return times.size();}
    private void prune(long now){while(!times.isEmpty()&&times.peekFirst()<=now-WINDOW_MS)times.removeFirst();}
    public void reset(){times.clear();}
}
