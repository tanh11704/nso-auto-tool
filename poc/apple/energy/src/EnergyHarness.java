import java.lang.management.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.LockSupport;

/** Independent, offline workload. No legacy/runtime classes, graphics APIs or networking. */
public final class EnergyHarness {
    static final com.sun.management.OperatingSystemMXBean OS =
        (com.sun.management.OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
    static volatile long sink;
    static final class Job {
        final int id; final long due; long released;
        Job(int id, long due) { this.id = id; this.due = due; }
    }
    static long work(int id, int rounds) {
        long x = id + 0x9e3779b97f4a7c15L;
        for (int i = 0; i < rounds; i++) x = Long.rotateLeft(x ^ (x >>> 7), 13) * 6364136223846793005L + i;
        return x;
    }
    static long render(int[] pixels, long value) {
        long result = 0;
        for (int i = 0; i < pixels.length; i++) {
            pixels[i] = (int) (value + i * 31L) ^ (i >>> 3);
            result = result * 31 + pixels[i];
        }
        return result;
    }
    static long[] gc() {
        long n = 0, ms = 0;
        for (GarbageCollectorMXBean b : ManagementFactory.getGarbageCollectorMXBeans()) {
            n += Math.max(0, b.getCollectionCount()); ms += Math.max(0, b.getCollectionTime());
        }
        return new long[]{n, ms};
    }
    static long allocated(com.sun.management.ThreadMXBean bean) {
        return bean.isThreadAllocatedMemorySupported() && bean.isThreadAllocatedMemoryEnabled()
            ? bean.getThreadAllocatedBytes(Thread.currentThread().getId()) : -1;
    }
    static Map<String, Object> run(String mode, int count, int gapMs, int burst, int rounds, int capacity) throws Exception {
        ArrayBlockingQueue<Job> queue = new ArrayBlockingQueue<>(capacity);
        long epoch = System.nanoTime() + 20_000_000L;
        long deadline = epoch + ((count - 1L) / burst * gapMs + 5000L) * 1_000_000L;
        AtomicReference<Throwable> failure = new AtomicReference<>();
        AtomicBoolean finished = new AtomicBoolean();
        AtomicLong producerMaxLag = new AtomicLong(), heapSum = new AtomicLong(), heapPeak = new AtomicLong(), heapSamples = new AtomicLong();
        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i < count; i++) {
                    long due = epoch + (i / burst) * gapMs * 1_000_000L;
                    long remaining;
                    while ((remaining = due - System.nanoTime()) > 0) {
                        LockSupport.parkNanos(remaining);
                        if (Thread.interrupted()) throw new InterruptedException();
                    }
                    Job job = new Job(i, due); job.released = System.nanoTime();
                    producerMaxLag.accumulateAndGet(Math.max(0, job.released - due), Math::max);
                    if (!queue.offer(job, Math.max(1, deadline - System.nanoTime()), TimeUnit.NANOSECONDS))
                        throw new TimeoutException("producer backpressure deadline");
                }
            } catch (Throwable t) { failure.set(t); }
        }, "synthetic-producer");
        Thread sampler = new Thread(() -> {
            while (!finished.get()) {
                long used = ManagementFactory.getMemoryMXBean().getHeapMemoryUsage().getUsed();
                heapSum.addAndGet(used); heapPeak.accumulateAndGet(used, Math::max); heapSamples.incrementAndGet();
                LockSupport.parkNanos(20_000_000L);
            }
        }, "heap-observer");
        producer.setDaemon(true); sampler.setDaemon(true);
        com.sun.management.ThreadMXBean threads = (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();
        long alloc0 = allocated(threads), cpu0 = OS.getProcessCpuTime(); long[] gc0 = gc();
        long start = System.nanoTime();
        producer.start(); sampler.start();
        long checksum = 0, expected = 0, renderChecksum = 0, empty = 0, waits = 0, takes = 0;
        long adaptiveNs = 1_000_000L;
        int[] pixels = mode.equals("render") ? new int[176 * 220] : null;
        List<long[]> timeline = new ArrayList<>();
        BitSet seen = new BitSet(count);
        int next = 0;
        try {
            while (next < count) {
                if (System.nanoTime() > deadline) throw new TimeoutException("consumer deadline");
                if (failure.get() != null) throw new IllegalStateException("producer failed", failure.get());
                Job job;
                if (mode.equals("event") || mode.equals("render") || mode.equals("no-render")) {
                    takes++;
                    // Blocking queue with bounded deadline: no periodic wakeup while idle.
                    job = queue.poll(Math.max(1, deadline - System.nanoTime()), TimeUnit.NANOSECONDS);
                } else job = queue.poll();
                if (job == null) {
                    empty++;
                    if (mode.equals("busy")) Thread.onSpinWait();
                    else {
                        waits++;
                        LockSupport.parkNanos(mode.equals("fixed") ? 5_000_000L : adaptiveNs);
                        if (mode.equals("adaptive")) adaptiveNs = Math.min(20_000_000L, adaptiveNs * 2);
                    }
                    continue;
                }
                adaptiveNs = 1_000_000L;
                if (job.id != next || seen.get(job.id)) throw new AssertionError("loss/duplicate/order");
                seen.set(job.id);
                long value = work(job.id, rounds);
                checksum = checksum * 31 + value;
                if (pixels != null) renderChecksum ^= render(pixels, value);
                long done = System.nanoTime();
                timeline.add(new long[]{job.id, job.due - epoch, job.released - epoch, done - epoch});
                next++;
            }
        } finally {
            finished.set(true); producer.interrupt(); sampler.interrupt(); producer.join(1000); sampler.join(1000);
        }
        long end = System.nanoTime(), cpu1 = OS.getProcessCpuTime(), alloc1 = allocated(threads); long[] gc1 = gc();
        for (int i = 0; i < count; i++) expected = expected * 31 + work(i, rounds);
        if (seen.cardinality() != count || !queue.isEmpty() || checksum != expected || failure.get() != null)
            throw new AssertionError("correctness invariant failed");
        sink = checksum ^ renderChecksum;
        long[] latency = timeline.stream().mapToLong(a -> a[3] - a[1]).sorted().toArray();
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("schema", 1); out.put("mode", mode); out.put("useful_operations", count);
        out.put("gap_ms", gapMs); out.put("burst", burst); out.put("rounds", rounds); out.put("queue_capacity", capacity);
        out.put("correct", true); out.put("checksum", Long.toUnsignedString(checksum));
        out.put("render_checksum", Long.toUnsignedString(renderChecksum));
        out.put("rendered_frames", pixels == null ? 0 : count);
        out.put("wall_seconds", (end - start) / 1e9);
        out.put("process_cpu_seconds", cpu0 < 0 || cpu1 < 0 ? null : (cpu1 - cpu0) / 1e9);
        out.put("empty_polls", empty); out.put("timed_wait_calls", waits); out.put("blocking_take_calls", takes);
        out.put("os_timer_wakeups", null); out.put("energy_impact", null);
        out.put("heap_sample_count", heapSamples.get());
        out.put("sampled_heap_peak_bytes", heapPeak.get());
        out.put("sampled_heap_mean_bytes", heapSamples.get() == 0 ? null : heapSum.get() / heapSamples.get());
        out.put("consumer_allocated_bytes", alloc0 < 0 || alloc1 < 0 ? null : alloc1 - alloc0);
        out.put("gc_collections", gc1[0] - gc0[0]); out.put("gc_ms", gc1[1] - gc0[1]);
        out.put("latency_p50_ms", latency[(count - 1) / 2] / 1e6);
        out.put("latency_p95_ms", latency[(int)Math.ceil(count * .95) - 1] / 1e6);
        out.put("latency_max_ms", latency[count - 1] / 1e6);
        out.put("producer_max_release_lag_ms", producerMaxLag.get() / 1e6);
        out.put("timeline_columns", List.of("id", "due_ns", "released_ns", "completed_ns"));
        out.put("timeline", timeline);
        return out;
    }
    static String json(Object value) {
        if (value == null) return "null";
        if (value instanceof String) return "\"" + ((String)value).replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
        if (value instanceof Map) {
            List<String> entries = new ArrayList<>();
            ((Map<?, ?>)value).forEach((k,v) -> entries.add(json(k.toString()) + ":" + json(v)));
            return "{" + String.join(",", entries) + "}";
        }
        if (value instanceof Iterable) { List<String> a = new ArrayList<>(); for (Object v : (Iterable<?>)value) a.add(json(v)); return "[" + String.join(",", a) + "]"; }
        if (value instanceof long[]) { List<String> a = new ArrayList<>(); for (long v : (long[])value) a.add(Long.toString(v)); return "[" + String.join(",", a) + "]"; }
        return value.toString();
    }
    public static void main(String[] args) throws Exception {
        if (args.length != 7) throw new IllegalArgumentException("mode count gap_ms burst rounds capacity warmups");
        String mode = args[0];
        if (!List.of("busy", "fixed", "adaptive", "event", "render", "no-render").contains(mode)) throw new IllegalArgumentException("mode");
        int n = Integer.parseInt(args[1]), gap = Integer.parseInt(args[2]), burst = Integer.parseInt(args[3]);
        int rounds = Integer.parseInt(args[4]), capacity = Integer.parseInt(args[5]), warmups = Integer.parseInt(args[6]);
        if (n < 1 || n > 5000 || gap < 1 || gap > 1000 || burst < 1 || burst > n || rounds < 1 || rounds > 100000 || capacity < 1 || capacity > 5000 || warmups < 0 || warmups > 3 || (n - 1L) / burst * gap > 60000)
            throw new IllegalArgumentException("bounded workload limits");
        for (int i = 0; i < warmups; i++) run(mode, n, gap, burst, rounds, capacity);
        Map<String,Object> result = run(mode, n, gap, burst, rounds, capacity);
        result.put("warmups", warmups); result.put("java_version", System.getProperty("java.version"));
        result.put("arch", System.getProperty("os.arch")); result.put("pid", ProcessHandle.current().pid());
        System.out.println(json(result));
    }
}
