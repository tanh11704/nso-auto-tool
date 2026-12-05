package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: WorkQueue.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Zy {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(Zy.class, Object.class, "lastScheduledTask");
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(Zy.class, "producerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(Zy.class, "consumerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(Zy.class, "blockingTasksInBuffer");
    public final AtomicReferenceArray<AbstractRunnableC0597ov> a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public final AbstractRunnableC0597ov a(AbstractRunnableC0597ov abstractRunnableC0597ov) {
        if (abstractRunnableC0597ov.c.a() == 1) {
            e.incrementAndGet(this);
        }
        if (this.producerIndex - this.consumerIndex == 127) {
            return abstractRunnableC0597ov;
        }
        int i = this.producerIndex & 127;
        while (this.a.get(i) != null) {
            Thread.yield();
        }
        this.a.lazySet(i, abstractRunnableC0597ov);
        c.incrementAndGet(this);
        return null;
    }

    public final int b() {
        return this.lastScheduledTask != null ? (this.producerIndex - this.consumerIndex) + 1 : this.producerIndex - this.consumerIndex;
    }

    public final AbstractRunnableC0597ov c() {
        AbstractRunnableC0597ov andSet;
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & 127;
            if (d.compareAndSet(this, i, i + 1) && (andSet = this.a.getAndSet(i2, null)) != null) {
                if (andSet.c.a() == 1) {
                    e.decrementAndGet(this);
                }
                return andSet;
            }
        }
    }

    public final long d(Zy zy) {
        int i = zy.producerIndex;
        AtomicReferenceArray<AbstractRunnableC0597ov> atomicReferenceArray = zy.a;
        for (int i2 = zy.consumerIndex; i2 != i; i2++) {
            int i3 = i2 & 127;
            if (zy.blockingTasksInBuffer == 0) {
                break;
            }
            AbstractRunnableC0597ov abstractRunnableC0597ov = atomicReferenceArray.get(i3);
            if (abstractRunnableC0597ov != null && abstractRunnableC0597ov.c.a() == 1) {
                do {
                    if (atomicReferenceArray.compareAndSet(i3, abstractRunnableC0597ov, null)) {
                        e.decrementAndGet(zy);
                        AbstractRunnableC0597ov abstractRunnableC0597ov2 = (AbstractRunnableC0597ov) b.getAndSet(this, abstractRunnableC0597ov);
                        if (abstractRunnableC0597ov2 == null) {
                            return -1L;
                        }
                        a(abstractRunnableC0597ov2);
                        return -1L;
                    }
                } while (atomicReferenceArray.get(i3) == abstractRunnableC0597ov);
            }
        }
        return e(zy, true);
    }

    public final long e(Zy zy, boolean z) {
        while (true) {
            AbstractRunnableC0597ov abstractRunnableC0597ov = (AbstractRunnableC0597ov) zy.lastScheduledTask;
            if (abstractRunnableC0597ov == null) {
                return -2L;
            }
            if (z && abstractRunnableC0597ov.c.a() != 1) {
                return -2L;
            }
            C0740sv.e.getClass();
            long jNanoTime = System.nanoTime() - abstractRunnableC0597ov.b;
            long j = C0740sv.a;
            if (jNanoTime < j) {
                return j - jNanoTime;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(zy, abstractRunnableC0597ov, null)) {
                    AbstractRunnableC0597ov abstractRunnableC0597ov2 = (AbstractRunnableC0597ov) b.getAndSet(this, abstractRunnableC0597ov);
                    if (abstractRunnableC0597ov2 == null) {
                        return -1L;
                    }
                    a(abstractRunnableC0597ov2);
                    return -1L;
                }
            } while (atomicReferenceFieldUpdater.get(zy) == abstractRunnableC0597ov);
        }
    }
}
