package nso.core;

import java.util.Hashtable;
import java.util.Vector;

/** Platform-neutral runtime pieces proposed for the shared core: lifecycle FSM, timer port, resource/persistence ports. */
public final class Runtime {
    private Runtime() {}

    // ------------------------------------------------------------------ lifecycle FSM

    public static final int CREATED = 0, STARTING = 1, READY = 2, PAUSED = 3, STOPPING = 4, STOPPED = 5, FAILED = 6;
    static final String[] NAMES = {"CREATED", "STARTING", "READY", "PAUSED", "STOPPING", "STOPPED", "FAILED"};

    public static final int EV_START = 0, EV_READY = 1, EV_PAUSE = 2, EV_RESUME = 3, EV_STOP = 4, EV_EXITED = 5, EV_ERROR = 6, EV_RESTART = 7;
    static final String[] EVENTS = {"start", "ready", "pause", "resume", "stop", "exited", "error", "restart"};

    /**
     * Explicit transition table. `pauseSupported=false` encodes the macOS PoC finding (legacy pauseApp is a no-op):
     * the machine refuses PAUSE instead of pretending.
     */
    public static final class Lifecycle {
        private int state = CREATED;
        private final boolean pauseSupported;
        private int generation;
        private final Vector log = new Vector();

        public Lifecycle(boolean pauseSupported) { this.pauseSupported = pauseSupported; }
        public int state() { return state; }
        public int generation() { return generation; }
        public Vector log() { return log; }

        public boolean fire(int ev) {
            int next = next(state, ev);
            String line = NAMES[state] + " --" + EVENTS[ev] + "--> " + (next < 0 ? "REJECTED" : NAMES[next]);
            log.addElement(line);
            if (next < 0) return false;
            if (next == STARTING && (state == STOPPED || state == FAILED || state == CREATED)) generation++;
            state = next;
            return true;
        }

        private int next(int s, int ev) {
            if (ev == EV_ERROR && s != STOPPED && s != CREATED) return FAILED;
            switch (s) {
                case CREATED: return ev == EV_START ? STARTING : -1;
                case STARTING: return ev == EV_READY ? READY : ev == EV_STOP ? STOPPING : -1;
                case READY:
                    if (ev == EV_PAUSE) return pauseSupported ? PAUSED : -1;
                    return ev == EV_STOP ? STOPPING : -1;
                case PAUSED: return ev == EV_RESUME ? READY : ev == EV_STOP ? STOPPING : -1;
                case STOPPING: return ev == EV_EXITED ? STOPPED : -1;
                case STOPPED: return ev == EV_START || ev == EV_RESTART ? STARTING : -1;
                case FAILED: return ev == EV_RESTART ? STARTING : ev == EV_EXITED ? FAILED : -1;
                default: return -1;
            }
        }
    }

    // ------------------------------------------------------------------ timers

    public interface Task { void run(long nowMs); }

    /** Timer port: platform supplies the real implementation (DispatchSourceTimer on Apple, ScheduledExecutor on JVM). */
    public interface TimerPort {
        int schedule(long delayMs, long periodMs, Task t);
        void cancel(int id);
    }

    /** Deterministic fake clock implementing TimerPort; used by shared-core tests on every platform. */
    public static final class FakeTimers implements TimerPort {
        private long now;
        private int seq;
        private final Vector entries = new Vector(); // long[]{id, due, period}
        private final Hashtable tasks = new Hashtable();

        public int schedule(long delayMs, long periodMs, Task t) {
            int id = ++seq;
            entries.addElement(new long[] {id, now + delayMs, periodMs});
            tasks.put(Integer.valueOf(id), t);
            return id;
        }

        public void cancel(int id) {
            tasks.remove(Integer.valueOf(id));
            for (int i = entries.size() - 1; i >= 0; i--) if (((long[]) entries.elementAt(i))[0] == id) entries.removeElementAt(i);
        }

        /** Advance time, firing due tasks in (due, id) order. */
        public void advance(long ms) {
            long target = now + ms;
            while (true) {
                int best = -1;
                for (int i = 0; i < entries.size(); i++) {
                    long[] e = (long[]) entries.elementAt(i);
                    if (e[1] > target) continue;
                    if (best < 0) { best = i; continue; }
                    long[] b = (long[]) entries.elementAt(best);
                    if (e[1] < b[1] || (e[1] == b[1] && e[0] < b[0])) best = i;
                }
                if (best < 0) break;
                long[] e = (long[]) entries.elementAt(best);
                now = e[1];
                Task t = (Task) tasks.get(Integer.valueOf((int) e[0]));
                if (e[2] > 0) e[1] += e[2]; else entries.removeElementAt(best);
                if (t != null) t.run(now);
            }
            now = target;
        }
        public long now() { return now; }
    }

    // ------------------------------------------------------------------ ports

    public interface ResourcePort { byte[] load(String name) throws Bytes.FormatException; }

    /** Persistence contract (what RMS needs): byte records keyed by store + id. */
    public interface KeyValueStore {
        int add(String store, byte[] data);
        byte[] get(String store, int id);   // null if missing
        boolean set(String store, int id, byte[] data);
        boolean delete(String store, int id);
        int count(String store);
    }

    public static final class MemoryStore implements KeyValueStore {
        private final Hashtable stores = new Hashtable(); // name -> Hashtable(Integer->byte[]) ; next ids
        private final Hashtable next = new Hashtable();

        private Hashtable s(String n) {
            Hashtable h = (Hashtable) stores.get(n);
            if (h == null) { h = new Hashtable(); stores.put(n, h); next.put(n, Integer.valueOf(1)); }
            return h;
        }
        public int add(String store, byte[] d) {
            Hashtable h = s(store);
            int id = ((Integer) next.get(store)).intValue();
            next.put(store, Integer.valueOf(id + 1));
            h.put(Integer.valueOf(id), copy(d));
            return id;
        }
        public byte[] get(String store, int id) { byte[] v = (byte[]) s(store).get(Integer.valueOf(id)); return v == null ? null : copy(v); }
        public boolean set(String store, int id, byte[] d) {
            Hashtable h = s(store);
            if (!h.containsKey(Integer.valueOf(id))) return false;
            h.put(Integer.valueOf(id), copy(d));
            return true;
        }
        public boolean delete(String store, int id) { return s(store).remove(Integer.valueOf(id)) != null; }
        public int count(String store) { return s(store).size(); }
        private static byte[] copy(byte[] d) { byte[] c = new byte[d.length]; System.arraycopy(d, 0, c, 0, d.length); return c; }
    }

    /** Contract every platform store must satisfy; returns canonical result lines. */
    public static Vector storeContract(KeyValueStore kv) {
        Vector out = new Vector();
        int a = kv.add("s", new byte[] {1, 2});
        int b = kv.add("s", new byte[] {3});
        int c = kv.add("other", new byte[] {9});
        out.addElement("ids " + a + "," + b + "," + c);
        out.addElement("get " + Bytes.hex(kv.get("s", a)) + "," + Bytes.hex(kv.get("s", b)));
        out.addElement("set " + kv.set("s", a, new byte[] {7, 7, 7}) + " " + Bytes.hex(kv.get("s", a)) + " setMissing=" + kv.set("s", 99, new byte[0]));
        out.addElement("delete " + kv.delete("s", b) + " again=" + kv.delete("s", b) + " getDeleted=" + (kv.get("s", b) == null));
        int d = kv.add("s", new byte[0]);
        out.addElement("idAfterDelete " + d + " count=" + kv.count("s") + " isolation=" + kv.count("other"));
        byte[] g = kv.get("s", a);
        g[0] = 0;
        out.addElement("defensiveCopy " + Bytes.hex(kv.get("s", a)));
        return out;
    }
}
