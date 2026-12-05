package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class N7<T> extends AbstractC0685rc<T> implements Ga, Sa {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(N7.class, "_decision");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(N7.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;
    public C0409jn e;

    @Override // defpackage.AbstractC0685rc
    public final void a(Object obj, CancellationException cancellationException) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof InterfaceC0445kn) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof F9) {
                return;
            }
            if (!(obj2 instanceof E9)) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
                E9 e9 = new E9(obj2, (K7) null, (Uf) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, e9)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            E9 e10 = (E9) obj2;
            if (!(!(e10.e != null))) {
                throw new IllegalStateException("Must be called at most once".toString());
            }
            E9 e11 = new E9(e10.a, e10.b, e10.c, e10.d, cancellationException);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = g;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, e11)) {
                    K7 k7 = e10.b;
                    if (k7 != null) {
                        try {
                            k7.a(cancellationException);
                        } catch (Throwable th) {
                            C0505mb.w(null, new I9(Bi.g("Exception in invokeOnCancellation handler for ", this), th));
                        }
                    }
                    Uf<Throwable, C0505mb> uf = e10.c;
                    if (uf == null) {
                        return;
                    }
                    try {
                        uf.d(cancellationException);
                        return;
                    } catch (Throwable th2) {
                        C0505mb.w(null, new I9(Bi.g("Exception in resume onCancellation handler for ", this), th2));
                        return;
                    }
                }
            } while (atomicReferenceFieldUpdater2.get(this) == obj2);
        }
    }

    @Override // defpackage.Sa
    public final Sa b() {
        return null;
    }

    @Override // defpackage.Ga
    public final Ma c() {
        return null;
    }

    @Override // defpackage.Ga
    public final void d(Object obj) {
        Object e9;
        Throwable thA = C0271fr.a(obj);
        if (thA != null) {
            obj = new F9(thA);
        }
        int i = this.d;
        while (true) {
            Object obj2 = this._state;
            if (!(obj2 instanceof InterfaceC0445kn)) {
                if (obj2 instanceof P7) {
                    P7 p7 = (P7) obj2;
                    p7.getClass();
                    if (P7.c.compareAndSet(p7, 0, 1)) {
                        return;
                    }
                }
                throw new IllegalStateException(Bi.g("Already resumed, but proposed with update ", obj).toString());
            }
            InterfaceC0445kn interfaceC0445kn = (InterfaceC0445kn) obj2;
            if (!(obj instanceof F9) && ((i == 1 || i == 2) && (interfaceC0445kn instanceof K7))) {
                e9 = new E9(obj, interfaceC0445kn instanceof K7 ? (K7) interfaceC0445kn : null, (Uf) null, (CancellationException) null, 16);
            } else {
                e9 = obj;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, e9)) {
                    if (this.d == 2) {
                        throw null;
                    }
                    if (this.e != null) {
                        this.e = C0409jn.b;
                    }
                    do {
                        int i2 = this._decision;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                throw new IllegalStateException("Already resumed".toString());
                            }
                            boolean z = i == 4;
                            Object objI = i();
                            Throwable thF = f(objI);
                            if (thF != null) {
                                C0509mf.n(thF);
                            } else {
                                g(objI);
                            }
                            if (!z) {
                                throw null;
                            }
                            throw null;
                        }
                    } while (!f.compareAndSet(this, 0, 2));
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // defpackage.AbstractC0685rc
    public final Ga<T> e() {
        return null;
    }

    @Override // defpackage.AbstractC0685rc
    public final Throwable f(Object obj) {
        Throwable thF = super.f(obj);
        if (thF == null) {
            return null;
        }
        return thF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC0685rc
    public final <T> T g(Object obj) {
        return obj instanceof E9 ? (T) ((E9) obj).a : obj;
    }

    @Override // defpackage.AbstractC0685rc
    public final Object i() {
        return this._state;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(C0505mb.N(null));
        sb.append("){");
        Object obj = this._state;
        if (obj instanceof InterfaceC0445kn) {
            str = "Active";
        } else {
            str = obj instanceof P7 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(C0505mb.u(this));
        return sb.toString();
    }
}
