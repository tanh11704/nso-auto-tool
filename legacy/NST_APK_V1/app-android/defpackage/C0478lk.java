package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: lk, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0478lk {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(C0478lk.class, Object.class, "_next");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(C0478lk.class, Object.class, "_prev");
    public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(C0478lk.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    /* JADX INFO: renamed from: lk$a */
    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    public static abstract class a extends AbstractC0856w3<C0478lk> {
        public final C0478lk b;
        public C0478lk c;

        public a(C0478lk c0478lk) {
            this.b = c0478lk;
        }

        @Override // defpackage.AbstractC0856w3
        public final void b(C0478lk c0478lk, Object obj) {
            C0478lk c0478lk2 = c0478lk;
            boolean z = obj == null;
            C0478lk c0478lk3 = this.b;
            C0478lk c0478lk4 = z ? c0478lk3 : this.c;
            if (c0478lk4 != null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0478lk.b;
                while (!atomicReferenceFieldUpdater.compareAndSet(c0478lk2, this, c0478lk4)) {
                    if (atomicReferenceFieldUpdater.get(c0478lk2) != this) {
                        return;
                    }
                }
                if (z) {
                    C0478lk c0478lk5 = this.c;
                    Bi.b(c0478lk5);
                    c0478lk3.h(c0478lk5);
                }
            }
        }
    }

    public final C0478lk g() {
        Object obj;
        while (true) {
            C0478lk c0478lk = (C0478lk) this._prev;
            C0478lk c0478lk2 = c0478lk;
            while (true) {
                C0478lk c0478lk3 = null;
                while (true) {
                    obj = c0478lk2._next;
                    if (obj == this) {
                        if (c0478lk == c0478lk2) {
                            return c0478lk2;
                        }
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, c0478lk, c0478lk2)) {
                            if (atomicReferenceFieldUpdater.get(this) != c0478lk) {
                                break;
                            }
                        }
                        return c0478lk2;
                    }
                    if (l()) {
                        return null;
                    }
                    if (obj == null) {
                        return c0478lk2;
                    }
                    if (obj instanceof Vn) {
                        ((Vn) obj).a(c0478lk2);
                        break;
                    }
                    if (!(obj instanceof Bq)) {
                        c0478lk3 = c0478lk2;
                        c0478lk2 = (C0478lk) obj;
                    } else {
                        if (c0478lk3 != null) {
                            break;
                        }
                        c0478lk2 = (C0478lk) c0478lk2._prev;
                    }
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b;
                C0478lk c0478lk4 = ((Bq) obj).a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(c0478lk3, c0478lk2, c0478lk4)) {
                    if (atomicReferenceFieldUpdater2.get(c0478lk3) != c0478lk2) {
                        break;
                    }
                }
                c0478lk2 = c0478lk3;
            }
        }
    }

    public final void h(C0478lk c0478lk) {
        while (true) {
            C0478lk c0478lk2 = (C0478lk) c0478lk._prev;
            if (i() != c0478lk) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(c0478lk, c0478lk2, this)) {
                    if (l()) {
                        c0478lk.g();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(c0478lk) == c0478lk2);
        }
    }

    public final Object i() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof Vn)) {
                return obj;
            }
            ((Vn) obj).a(this);
        }
    }

    public final C0478lk j() {
        Object objI = i();
        Bq bq = objI instanceof Bq ? (Bq) objI : null;
        C0478lk c0478lk = bq != null ? bq.a : null;
        return c0478lk == null ? (C0478lk) objI : c0478lk;
    }

    public final C0478lk k() {
        C0478lk c0478lkG = g();
        if (c0478lkG == null) {
            Object obj = this._prev;
            while (true) {
                c0478lkG = (C0478lk) obj;
                if (!c0478lkG.l()) {
                    break;
                }
                obj = c0478lkG._prev;
            }
        }
        return c0478lkG;
    }

    public boolean l() {
        return i() instanceof Bq;
    }

    public final void m() {
        while (true) {
            Object objI = i();
            if (objI instanceof Bq) {
                C0478lk c0478lk = ((Bq) objI).a;
                return;
            }
            if (objI == this) {
                return;
            }
            C0478lk c0478lk2 = (C0478lk) objI;
            Bq bq = (Bq) c0478lk2._removedRef;
            if (bq == null) {
                bq = new Bq(c0478lk2);
                d.lazySet(c0478lk2, bq);
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, objI, bq)) {
                    c0478lk2.g();
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == objI);
        }
    }

    public String toString() {
        return new Mp(this) { // from class: lk.b
        } + '@' + C0505mb.u(this);
    }
}
