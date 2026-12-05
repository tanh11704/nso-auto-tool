package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: rt, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpscArrayQueue.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0702rt<E> extends AtomicReferenceArray<E> implements Ns {
    public static final Integer g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    public final int b;
    public final AtomicLong c;
    public long d;
    public final AtomicLong e;
    public final int f;

    public C0702rt(int i) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i - 1)));
        this.b = length() - 1;
        this.c = new AtomicLong();
        this.e = new AtomicLong();
        this.f = Math.min(i / 4, g.intValue());
    }

    @Override // defpackage.Ns
    public final void clear() {
        while (true) {
            if (h() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // defpackage.Ns
    public final boolean e(E e) {
        if (e == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicLong atomicLong = this.c;
        long j = atomicLong.get();
        int i = this.b;
        int i2 = ((int) j) & i;
        if (j >= this.d) {
            long j2 = ((long) this.f) + j;
            if (get(i & ((int) j2)) == null) {
                this.d = j2;
            } else if (get(i2) != null) {
                return false;
            }
        }
        lazySet(i2, e);
        atomicLong.lazySet(j + 1);
        return true;
    }

    @Override // defpackage.Ns
    public final E h() {
        AtomicLong atomicLong = this.e;
        long j = atomicLong.get();
        int i = ((int) j) & this.b;
        E e = get(i);
        if (e == null) {
            return null;
        }
        atomicLong.lazySet(j + 1);
        lazySet(i, null);
        return e;
    }

    @Override // defpackage.Ns
    public final boolean isEmpty() {
        return this.c.get() == this.e.get();
    }
}
