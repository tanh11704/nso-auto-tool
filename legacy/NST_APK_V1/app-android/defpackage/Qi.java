package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Qi implements Mi, B8, InterfaceC0662qo {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(Qi.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    /* JADX INFO: compiled from: JobSupport.kt */
    public static final class a extends Pi {
        public final Qi f;
        public final b g;
        public final A8 h;
        public final Object i;

        public a(Qi qi, b bVar, A8 a8, Object obj) {
            this.f = qi;
            this.g = bVar;
            this.h = a8;
            this.i = obj;
        }

        @Override // defpackage.Uf
        public final /* bridge */ /* synthetic */ C0505mb d(Throwable th) {
            n(th);
            return C0505mb.p;
        }

        @Override // defpackage.H9
        public final void n(Throwable th) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Qi.b;
            Qi qi = this.f;
            qi.getClass();
            A8 a8A = Qi.A(this.h);
            b bVar = this.g;
            Object obj = this.i;
            if (a8A != null) {
                do {
                    a aVar = new a(qi, bVar, a8A, obj);
                    a8A.getClass();
                    if (Mi.a.a(null, false, aVar, 1) != C0409jn.b) {
                        return;
                    } else {
                        a8A = Qi.A(a8A);
                    }
                } while (a8A != null);
            }
            qi.f(qi.m(bVar, obj));
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    public static final class b implements Zh {
        private volatile /* synthetic */ Object _rootCause;
        public final C0374in b;
        private volatile /* synthetic */ int _isCompleting = 0;
        private volatile /* synthetic */ Object _exceptionsHolder = null;

        public b(C0374in c0374in, Throwable th) {
            this.b = c0374in;
            this._rootCause = th;
        }

        @Override // defpackage.Zh
        public final boolean a() {
            return ((Throwable) this._rootCause) == null;
        }

        public final void b(Throwable th) {
            Throwable th2 = (Throwable) this._rootCause;
            if (th2 == null) {
                this._rootCause = th;
                return;
            }
            if (th == th2) {
                return;
            }
            Object obj = this._exceptionsHolder;
            if (obj == null) {
                this._exceptionsHolder = th;
                return;
            }
            if (!(obj instanceof Throwable)) {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(Bi.g("State is ", obj).toString());
                }
                ((ArrayList) obj).add(th);
            } else {
                if (th == obj) {
                    return;
                }
                ArrayList arrayList = new ArrayList(4);
                arrayList.add(obj);
                arrayList.add(th);
                this._exceptionsHolder = arrayList;
            }
        }

        public final Throwable c() {
            return (Throwable) this._rootCause;
        }

        public final boolean d() {
            return ((Throwable) this._rootCause) != null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean e() {
            return this._isCompleting;
        }

        @Override // defpackage.Zh
        public final C0374in f() {
            return this.b;
        }

        public final boolean g() {
            return this._exceptionsHolder == C0505mb.m;
        }

        public final ArrayList h(Throwable th) {
            ArrayList arrayList;
            Object obj = this._exceptionsHolder;
            if (obj == null) {
                arrayList = new ArrayList(4);
            } else if (obj instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(obj);
                arrayList = arrayList2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(Bi.g("State is ", obj).toString());
                }
                arrayList = (ArrayList) obj;
            }
            Throwable th2 = (Throwable) this._rootCause;
            if (th2 != null) {
                arrayList.add(0, th2);
            }
            if (th != null && !th.equals(th2)) {
                arrayList.add(th);
            }
            this._exceptionsHolder = C0505mb.m;
            return arrayList;
        }

        public final void i() {
            this._isCompleting = 1;
        }

        public final String toString() {
            return "Finishing[cancelling=" + d() + ", completing=" + e() + ", rootCause=" + ((Throwable) this._rootCause) + ", exceptions=" + this._exceptionsHolder + ", list=" + this.b + ']';
        }
    }

    public static A8 A(C0478lk c0478lk) {
        while (c0478lk.l()) {
            c0478lk = c0478lk.k();
        }
        while (true) {
            c0478lk = c0478lk.j();
            if (!c0478lk.l()) {
                if (c0478lk instanceof A8) {
                    return (A8) c0478lk;
                }
                if (c0478lk instanceof C0374in) {
                    return null;
                }
            }
        }
    }

    public static String H(Object obj) {
        if (!(obj instanceof b)) {
            if (obj instanceof Zh) {
                return ((Zh) obj).a() ? "Active" : "New";
            }
            return obj instanceof F9 ? "Cancelled" : "Completed";
        }
        b bVar = (b) obj;
        if (bVar.d()) {
            return "Cancelling";
        }
        return bVar.e() ? "Completing" : "Active";
    }

    public final void B(C0374in c0374in, Throwable th) {
        I9 i9;
        I9 i10 = null;
        for (C0478lk c0478lkJ = (C0478lk) c0374in.i(); !Bi.a(c0478lkJ, c0374in); c0478lkJ = c0478lkJ.j()) {
            if (c0478lkJ instanceof Oi) {
                Pi pi = (Pi) c0478lkJ;
                try {
                    pi.n(th);
                } catch (Throwable th2) {
                    if (i10 == null) {
                        i9 = null;
                    } else {
                        C0548ni.b(i10, th2);
                        i9 = i10;
                    }
                    if (i9 == null) {
                        i10 = new I9("Exception in completion handler " + pi + " for " + this, th2);
                    }
                }
            }
        }
        if (i10 != null) {
            s(i10);
        }
        i(th);
    }

    @Override // defpackage.Mi
    public final void D(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new Ni(j(), null, this);
        }
        h(cancellationException);
    }

    public final void F(Pi pi) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0374in c0374in = new C0374in();
        pi.getClass();
        C0478lk.c.lazySet(c0374in, pi);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0478lk.b;
        atomicReferenceFieldUpdater2.lazySet(c0374in, pi);
        loop0: while (pi.i() == pi) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(pi, pi, c0374in)) {
                    c0374in.h(pi);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(pi) == pi);
        }
        C0478lk c0478lkJ = pi.j();
        do {
            atomicReferenceFieldUpdater = b;
            if (atomicReferenceFieldUpdater.compareAndSet(this, pi, c0478lkJ)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == pi);
    }

    public final Object I(Object obj, Object obj2) {
        Object c0646q8;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof Zh)) {
            return C0505mb.i;
        }
        if (((obj instanceof C0615pd) || (obj instanceof Pi)) && !(obj instanceof A8) && !(obj2 instanceof F9)) {
            Zh zh = (Zh) obj;
            if (obj2 instanceof Zh) {
                c0646q8 = new C0646q8(4, (Zh) obj2);
            } else {
                c0646q8 = obj2;
            }
            do {
                atomicReferenceFieldUpdater = b;
                if (atomicReferenceFieldUpdater.compareAndSet(this, zh, c0646q8)) {
                    C(obj2);
                    k(zh, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == zh);
            return C0505mb.k;
        }
        Zh zh2 = (Zh) obj;
        C0374in c0374inN = n(zh2);
        if (c0374inN == null) {
            return C0505mb.k;
        }
        A8 a8A = null;
        b bVar = zh2 instanceof b ? (b) zh2 : null;
        if (bVar == null) {
            bVar = new b(c0374inN, null);
        }
        synchronized (bVar) {
            if (bVar.e()) {
                return C0505mb.i;
            }
            bVar.i();
            if (bVar != zh2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, zh2, bVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != zh2) {
                        return C0505mb.k;
                    }
                }
            }
            boolean zD = bVar.d();
            F9 f9 = obj2 instanceof F9 ? (F9) obj2 : null;
            if (f9 != null) {
                bVar.b(f9.a);
            }
            Throwable thC = bVar.c();
            if (!(!zD)) {
                thC = null;
            }
            if (thC != null) {
                B(c0374inN, thC);
            }
            A8 a8 = zh2 instanceof A8 ? (A8) zh2 : null;
            if (a8 == null) {
                C0374in c0374inF = zh2.f();
                if (c0374inF != null) {
                    a8A = A(c0374inF);
                }
            } else {
                a8A = a8;
            }
            if (a8A != null) {
                do {
                    a aVar = new a(this, bVar, a8A, obj2);
                    a8A.getClass();
                    if (Mi.a.a(null, false, aVar, 1) != C0409jn.b) {
                        return C0505mb.j;
                    }
                    a8A = A(a8A);
                } while (a8A != null);
            }
            return m(bVar, obj2);
        }
    }

    @Override // defpackage.Mi
    public boolean a() {
        Object objP = p();
        return (objP instanceof Zh) && ((Zh) objP).a();
    }

    public final boolean e(Zh zh, C0374in c0374in, Pi pi) {
        char c;
        Ri ri = new Ri(pi, this, zh);
        do {
            C0478lk c0478lkK = c0374in.k();
            C0478lk.c.lazySet(pi, c0478lkK);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0478lk.b;
            atomicReferenceFieldUpdater.lazySet(pi, c0374in);
            ri.c = c0374in;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(c0478lkK, c0374in, ri)) {
                    if (ri.a(c0478lkK) != null) {
                        c = 2;
                        break;
                    }
                    c = 1;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(c0478lkK) != c0374in) {
                    c = 0;
                    break;
                }
            }
            if (c == 1) {
                return true;
            }
        } while (c != 2);
        return false;
    }

    @Override // defpackage.Ma
    public final <R> R fold(R r, InterfaceC0367ig<? super R, ? super Ma.b, ? extends R> interfaceC0367ig) {
        return interfaceC0367ig.a(r, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // defpackage.Ma
    public final <E extends Ma.b> E get(Ma.c<E> cVar) {
        return (E) Ma.b.a.a(this, cVar);
    }

    @Override // Ma.b
    public final Ma.c<?> getKey() {
        return Mi.b.b;
    }

    public final boolean h(Object obj) {
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thL = null;
        loop0: while (true) {
            Object objP = p();
            if (!(objP instanceof b)) {
                if (!(objP instanceof Zh)) {
                    obj2 = C0505mb.l;
                    break;
                }
                if (thL == null) {
                    thL = l(obj);
                }
                Zh zh = (Zh) objP;
                if (zh.a()) {
                    C0374in c0374inN = n(zh);
                    if (c0374inN == null) {
                        continue;
                    } else {
                        b bVar = new b(c0374inN, thL);
                        do {
                            atomicReferenceFieldUpdater = b;
                            if (atomicReferenceFieldUpdater.compareAndSet(this, zh, bVar)) {
                                B(c0374inN, thL);
                                obj2 = C0505mb.i;
                                break loop0;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == zh);
                    }
                } else {
                    Object objI = I(objP, new F9(thL));
                    if (objI == C0505mb.i) {
                        throw new IllegalStateException(Bi.g("Cannot happen in ", objP).toString());
                    }
                    if (objI != C0505mb.k) {
                        obj2 = objI;
                        break;
                    }
                }
            } else {
                synchronized (objP) {
                    try {
                        if (!((b) objP).g()) {
                            boolean zD = ((b) objP).d();
                            if (obj != null || !zD) {
                                if (thL == null) {
                                    thL = l(obj);
                                }
                                ((b) objP).b(thL);
                            }
                            Throwable thC = zD ^ true ? ((b) objP).c() : null;
                            if (thC != null) {
                                B(((b) objP).b, thC);
                            }
                            obj2 = C0505mb.i;
                            break;
                        }
                        obj2 = C0505mb.l;
                        break;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        if (obj2 == C0505mb.i || obj2 == C0505mb.j) {
            return true;
        }
        if (obj2 == C0505mb.l) {
            return false;
        }
        f(obj2);
        return true;
    }

    public final boolean i(Throwable th) {
        if (w()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        InterfaceC0969z8 interfaceC0969z8 = (InterfaceC0969z8) this._parentHandle;
        if (interfaceC0969z8 == null || interfaceC0969z8 == C0409jn.b) {
            return z;
        }
        return interfaceC0969z8.e(th) || z;
    }

    public String j() {
        return "Job was cancelled";
    }

    public final void k(Zh zh, Object obj) {
        I9 i9;
        InterfaceC0969z8 interfaceC0969z8 = (InterfaceC0969z8) this._parentHandle;
        if (interfaceC0969z8 != null) {
            interfaceC0969z8.c();
            this._parentHandle = C0409jn.b;
        }
        F9 f9 = obj instanceof F9 ? (F9) obj : null;
        Throwable th = f9 == null ? null : f9.a;
        if (zh instanceof Pi) {
            try {
                ((Pi) zh).n(th);
                return;
            } catch (Throwable th2) {
                s(new I9("Exception in completion handler " + zh + " for " + this, th2));
                return;
            }
        }
        C0374in c0374inF = zh.f();
        if (c0374inF == null) {
            return;
        }
        I9 i10 = null;
        for (C0478lk c0478lkJ = (C0478lk) c0374inF.i(); !Bi.a(c0478lkJ, c0374inF); c0478lkJ = c0478lkJ.j()) {
            if (c0478lkJ instanceof Pi) {
                Pi pi = (Pi) c0478lkJ;
                try {
                    pi.n(th);
                } catch (Throwable th3) {
                    if (i10 == null) {
                        i9 = null;
                    } else {
                        C0548ni.b(i10, th3);
                        i9 = i10;
                    }
                    if (i9 == null) {
                        i10 = new I9("Exception in completion handler " + pi + " for " + this, th3);
                    }
                }
            }
        }
        if (i10 == null) {
            return;
        }
        s(i10);
    }

    public final Throwable l(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new Ni(j(), null, this) : th;
        }
        if (obj != null) {
            return ((InterfaceC0662qo) obj).v();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    public final Object m(b bVar, Object obj) {
        Object obj2 = null;
        Throwable ni = null;
        F9 f9 = obj instanceof F9 ? (F9) obj : null;
        Throwable th = f9 == null ? null : f9.a;
        synchronized (bVar) {
            bVar.d();
            ArrayList<Throwable> arrayListH = bVar.h(th);
            if (!arrayListH.isEmpty()) {
                for (Object obj3 : arrayListH) {
                    if (!(((Throwable) obj3) instanceof CancellationException)) {
                        obj2 = obj3;
                        break;
                    }
                }
                ni = (Throwable) obj2;
                if (ni == null) {
                    ni = (Throwable) arrayListH.get(0);
                }
            } else if (bVar.d()) {
                ni = new Ni(j(), null, this);
            }
            if (ni != null && arrayListH.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListH.size()));
                for (Throwable th2 : arrayListH) {
                    if (th2 != ni && th2 != ni && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        C0548ni.b(ni, th2);
                    }
                }
            }
        }
        if (ni != null && ni != th) {
            obj = new F9(ni);
        }
        if (ni != null && (i(ni) || r(ni))) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            }
            F9.b.compareAndSet((F9) obj, 0, 1);
        }
        C(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        Object c0646q8 = obj instanceof Zh ? new C0646q8(4, (Zh) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, bVar, c0646q8) && atomicReferenceFieldUpdater.get(this) == bVar) {
        }
        k(bVar, obj);
        return obj;
    }

    @Override // defpackage.Ma
    public final Ma minusKey(Ma.c<?> cVar) {
        return Ma.b.a.b(this, cVar);
    }

    public final C0374in n(Zh zh) {
        C0374in c0374inF = zh.f();
        if (c0374inF != null) {
            return c0374inF;
        }
        if (zh instanceof C0615pd) {
            return new C0374in();
        }
        if (!(zh instanceof Pi)) {
            throw new IllegalStateException(Bi.g("State should have list: ", zh).toString());
        }
        F((Pi) zh);
        return null;
    }

    public final Object p() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof Vn)) {
                return obj;
            }
            ((Vn) obj).a(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00af  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:96:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00bb A[SYNTHETIC] */
    @Override // defpackage.Mi
    public final InterfaceC0937yc q(boolean z, boolean z2, Pi pi) {
        Pi fi;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thC;
        if (z) {
            fi = pi instanceof Oi ? (Oi) pi : null;
            if (fi == null) {
                fi = new Fi(pi);
            }
        } else {
            fi = pi;
        }
        fi.e = this;
        while (true) {
            Object objP = p();
            if (objP instanceof C0615pd) {
                C0615pd c0615pd = (C0615pd) objP;
                if (c0615pd.b) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, objP, fi)) {
                        if (atomicReferenceFieldUpdater2.get(this) != objP) {
                        }
                    }
                    return fi;
                }
                C0374in c0374in = new C0374in();
                Object yh = c0615pd.b ? c0374in : new Yh(c0374in);
                do {
                    atomicReferenceFieldUpdater = b;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, c0615pd, yh)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == c0615pd);
            } else {
                if (!(objP instanceof Zh)) {
                    if (z2) {
                        F9 f9 = objP instanceof F9 ? (F9) objP : null;
                        pi.d(f9 != null ? f9.a : null);
                    }
                    return C0409jn.b;
                }
                C0374in c0374inF = ((Zh) objP).f();
                if (c0374inF != null) {
                    InterfaceC0937yc interfaceC0937yc = C0409jn.b;
                    if (z && (objP instanceof b)) {
                        synchronized (objP) {
                            try {
                                thC = ((b) objP).c();
                                if (thC == null || ((pi instanceof A8) && !((b) objP).e())) {
                                    if (e((Zh) objP, c0374inF, fi)) {
                                        if (thC == null) {
                                            return fi;
                                        }
                                        interfaceC0937yc = fi;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thC != null) {
                            if (z2) {
                                pi.d(thC);
                            }
                            return interfaceC0937yc;
                        }
                        if (e((Zh) objP, c0374inF, fi)) {
                            return fi;
                        }
                    } else {
                        thC = null;
                        if (thC != null) {
                            if (z2) {
                                pi.d(thC);
                            }
                            return interfaceC0937yc;
                        }
                        if (e((Zh) objP, c0374inF, fi)) {
                            return fi;
                        }
                    }
                } else {
                    if (objP == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    F((Pi) objP);
                }
            }
        }
    }

    public boolean r(Throwable th) {
        return false;
    }

    @Override // defpackage.B8
    public final void t(Qi qi) {
        h(qi);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(z() + '{' + H(p()) + '}');
        sb.append('@');
        sb.append(C0505mb.u(this));
        return sb.toString();
    }

    @Override // defpackage.InterfaceC0662qo
    public final CancellationException v() {
        Throwable thC;
        Object objP = p();
        if (objP instanceof b) {
            thC = ((b) objP).c();
        } else if (objP instanceof F9) {
            thC = ((F9) objP).a;
        } else {
            if (objP instanceof Zh) {
                throw new IllegalStateException(Bi.g("Cannot be cancelling child in this state: ", objP).toString());
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new Ni(Bi.g("Parent job is ", H(objP)), thC, this) : cancellationException;
    }

    public boolean w() {
        return false;
    }

    @Override // defpackage.Mi
    public final CancellationException x() {
        Object objP = p();
        CancellationException ni = null;
        if (!(objP instanceof b)) {
            if (objP instanceof Zh) {
                throw new IllegalStateException(Bi.g("Job is still new or active: ", this).toString());
            }
            if (!(objP instanceof F9)) {
                return new Ni(Bi.g(getClass().getSimpleName(), " has completed normally"), null, this);
            }
            Throwable th = ((F9) objP).a;
            ni = th instanceof CancellationException ? (CancellationException) th : null;
            return ni == null ? new Ni(j(), th, this) : ni;
        }
        Throwable thC = ((b) objP).c();
        if (thC != null) {
            String strG = Bi.g(getClass().getSimpleName(), " is cancelling");
            ni = thC instanceof CancellationException ? (CancellationException) thC : null;
            if (ni == null) {
                if (strG == null) {
                    strG = j();
                }
                ni = new Ni(strG, thC, this);
            }
        }
        if (ni != null) {
            return ni;
        }
        throw new IllegalStateException(Bi.g("Job is still new or active: ", this).toString());
    }

    public final Object y(Object obj) {
        Object objI;
        do {
            objI = I(p(), obj);
            if (objI == C0505mb.i) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                F9 f9 = obj instanceof F9 ? (F9) obj : null;
                throw new IllegalStateException(str, f9 != null ? f9.a : null);
            }
        } while (objI == C0505mb.k);
        return objI;
    }

    public String z() {
        return getClass().getSimpleName();
    }

    public void C(Object obj) {
    }

    public void f(Object obj) {
    }

    public void s(I9 i9) {
        throw i9;
    }
}
