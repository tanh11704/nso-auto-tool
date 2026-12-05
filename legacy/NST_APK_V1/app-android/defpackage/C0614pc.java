package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: pc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0614pc<T> extends AbstractC0685rc<T> implements Sa, Ga<T> {
    private volatile /* synthetic */ Object _reusableCancellableContinuation;
    public final Na e;
    public final Ga<T> f;
    public Object g = C0548ni.h;
    public final Object h;

    static {
        AtomicReferenceFieldUpdater.newUpdater(C0614pc.class, Object.class, "_reusableCancellableContinuation");
    }

    public C0614pc(Na na, Ha ha) {
        this.e = na;
        this.f = ha;
        ha.getClass();
        Bi.b(null);
        throw null;
    }

    @Override // defpackage.AbstractC0685rc
    public final void a(Object obj, CancellationException cancellationException) {
        if (obj instanceof G9) {
            ((G9) obj).getClass();
            throw null;
        }
    }

    @Override // defpackage.Sa
    public final Sa b() {
        Ga<T> ga = this.f;
        if (ga instanceof Sa) {
            return (Sa) ga;
        }
        return null;
    }

    @Override // defpackage.Ga
    public final Ma c() {
        return this.f.c();
    }

    @Override // defpackage.Ga
    public final void d(Object obj) {
        Ga<T> ga = this.f;
        Ma maC = ga.c();
        Throwable thA = C0271fr.a(obj);
        Object f9 = thA == null ? obj : new F9(thA);
        Na na = this.e;
        if (na.K()) {
            this.g = f9;
            this.d = 0;
            na.J(maC, this);
            return;
        }
        ThreadLocal<Dd> threadLocal = Lv.a;
        Dd f4 = threadLocal.get();
        if (f4 == null) {
            f4 = new F4(Thread.currentThread());
            threadLocal.set(f4);
        }
        long j = f4.c;
        if (j >= 4294967296L) {
            this.g = f9;
            this.d = 0;
            f4.M(this);
            return;
        }
        f4.c = 4294967296L + j;
        try {
            Ma maC2 = ga.c();
            Object objB = Kv.b(maC2, this.h);
            try {
                ga.d(obj);
                Kv.a(maC2, objB);
                while (f4.N()) {
                }
            } catch (Throwable th) {
                Kv.a(maC2, objB);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                h(th2, null);
            } finally {
                f4.L();
            }
        }
    }

    @Override // defpackage.AbstractC0685rc
    public final Object i() {
        Object obj = this.g;
        this.g = C0548ni.h;
        return obj;
    }

    public final void j() {
        Object obj = this._reusableCancellableContinuation;
        N7 n7 = obj instanceof N7 ? (N7) obj : null;
        if (n7 == null || n7.e == null) {
            return;
        }
        n7.e = C0409jn.b;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.e + ", " + C0505mb.N((Ha) this.f) + ']';
    }

    @Override // defpackage.AbstractC0685rc
    public final Ga<T> e() {
        return this;
    }
}
