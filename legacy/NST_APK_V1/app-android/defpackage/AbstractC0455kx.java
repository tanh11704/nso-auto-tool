package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import ru.playsoftware.j2meloader.BuildConfig;

/* JADX INFO: renamed from: kx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UseCase.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0455kx {
    public InterfaceC0527mx<?> d;
    public final InterfaceC0527mx<?> e;
    public InterfaceC0527mx<?> f;
    public Lt g;
    public InterfaceC0527mx<?> h;
    public Rect i;
    public InterfaceC0573o7 k;
    public AbstractC0251f7 l;
    public final HashSet a = new HashSet();
    public final Object b = new Object();
    public int c = 2;
    public Matrix j = new Matrix();
    public C0414js m = C0414js.a();

    /* JADX INFO: renamed from: kx$a */
    /* JADX INFO: compiled from: UseCase.java */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: renamed from: kx$b */
    /* JADX INFO: compiled from: UseCase.java */
    public interface b {
        void d(AbstractC0455kx abstractC0455kx);

        void j(AbstractC0455kx abstractC0455kx);

        void m(AbstractC0455kx abstractC0455kx);
    }

    public AbstractC0455kx(InterfaceC0527mx<?> interfaceC0527mx) {
        this.e = interfaceC0527mx;
        this.f = interfaceC0527mx;
    }

    public final void A(InterfaceC0573o7 interfaceC0573o7) {
        x();
        a aVarH = this.f.h();
        if (aVarH != null) {
            aVarH.a();
        }
        synchronized (this.b) {
            C0509mf.d(interfaceC0573o7 == this.k);
            this.a.remove(this.k);
            this.k = null;
        }
        this.g = null;
        this.i = null;
        this.f = this.e;
        this.d = null;
        this.h = null;
    }

    public final void B(C0414js c0414js) {
        this.m = c0414js;
        for (Eb eb : c0414js.b()) {
            if (eb.h == null) {
                eb.h = getClass();
            }
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void a(InterfaceC0573o7 interfaceC0573o7, InterfaceC0527mx<?> interfaceC0527mx, InterfaceC0527mx<?> interfaceC0527mx2) {
        synchronized (this.b) {
            this.k = interfaceC0573o7;
            this.a.add(interfaceC0573o7);
        }
        this.d = interfaceC0527mx;
        this.h = interfaceC0527mx2;
        InterfaceC0527mx<?> interfaceC0527mxM = m(interfaceC0573o7.i(), this.d, this.h);
        this.f = interfaceC0527mxM;
        a aVarH = interfaceC0527mxM.h();
        if (aVarH != null) {
            interfaceC0573o7.i();
            aVarH.b();
        }
        q();
    }

    public final InterfaceC0573o7 b() {
        InterfaceC0573o7 interfaceC0573o7;
        synchronized (this.b) {
            interfaceC0573o7 = this.k;
        }
        return interfaceC0573o7;
    }

    public final R6 c() {
        synchronized (this.b) {
            try {
                InterfaceC0573o7 interfaceC0573o7 = this.k;
                if (interfaceC0573o7 == null) {
                    return R6.a;
                }
                return interfaceC0573o7.l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String d() {
        InterfaceC0573o7 interfaceC0573o7B = b();
        C0509mf.g("No camera attached to use case: " + this, interfaceC0573o7B);
        return interfaceC0573o7B.i().c();
    }

    public abstract InterfaceC0527mx<?> e(boolean z, InterfaceC0563nx interfaceC0563nx);

    public final String f() {
        String strE = this.f.E("<UnknownUseCase-" + hashCode() + ">");
        strE.getClass();
        return strE;
    }

    public int g(InterfaceC0573o7 interfaceC0573o7, boolean z) {
        int iG = interfaceC0573o7.i().g(((Lh) this.f).b());
        if (interfaceC0573o7.h() || !z) {
            return iG;
        }
        RectF rectF = C0777tw.a;
        return (((-iG) % BuildConfig.GAME_SCREEN_HEIGHT) + BuildConfig.GAME_SCREEN_HEIGHT) % BuildConfig.GAME_SCREEN_HEIGHT;
    }

    public Set<Integer> h() {
        return Collections.emptySet();
    }

    public abstract InterfaceC0527mx.a<?, ?, ?> i(W9 w9);

    public final boolean j(String str) {
        if (b() == null) {
            return false;
        }
        String strD = d();
        return str == strD || (str != null && str.equals(strD));
    }

    public final boolean k(int i) {
        Iterator<Integer> it = h().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if ((i & iIntValue) == iIntValue) {
                return true;
            }
        }
        return false;
    }

    public final boolean l(InterfaceC0573o7 interfaceC0573o7) {
        int iU = ((Lh) this.f).u();
        if (iU == 0) {
            return false;
        }
        if (iU == 1) {
            return true;
        }
        if (iU == 2) {
            return interfaceC0573o7.e();
        }
        throw new AssertionError(Yt.c(iU, "Unknown mirrorMode: "));
    }

    public final InterfaceC0527mx<?> m(InterfaceC0537n7 interfaceC0537n7, InterfaceC0527mx<?> interfaceC0527mx, InterfaceC0527mx<?> interfaceC0527mx2) {
        Hm hmL;
        if (interfaceC0527mx2 != null) {
            hmL = Hm.M(interfaceC0527mx2);
            hmL.E.remove(InterfaceC0561nv.q);
        } else {
            hmL = Hm.L();
        }
        S3 s3 = Lh.f;
        InterfaceC0527mx<?> interfaceC0527mx3 = this.e;
        boolean zC = interfaceC0527mx3.C(s3);
        TreeMap<W9.a<?>, Map<W9.b, Object>> treeMap = hmL.E;
        if (zC || interfaceC0527mx3.C(Lh.j)) {
            S3 s4 = Lh.n;
            if (treeMap.containsKey(s4)) {
                treeMap.remove(s4);
            }
        }
        for (W9.a<?> aVar : interfaceC0527mx3.w()) {
            hmL.N(aVar, interfaceC0527mx3.I(aVar), interfaceC0527mx3.j(aVar));
        }
        if (interfaceC0527mx != null) {
            for (W9.a<?> aVar2 : interfaceC0527mx.w()) {
                if (!aVar2.b().equals(InterfaceC0561nv.q.a)) {
                    hmL.N(aVar2, interfaceC0527mx.I(aVar2), interfaceC0527mx.j(aVar2));
                }
            }
        }
        if (treeMap.containsKey(Lh.j)) {
            S3 s5 = Lh.f;
            if (treeMap.containsKey(s5)) {
                treeMap.remove(s5);
            }
        }
        S3 s6 = Lh.n;
        if (treeMap.containsKey(s6) && ((Uq) hmL.j(s6)).c != 0) {
            hmL.O(InterfaceC0527mx.A, Boolean.TRUE);
        }
        return s(interfaceC0537n7, i(hmL));
    }

    public final void n() {
        this.c = 1;
        p();
    }

    public final void o() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).d(this);
        }
    }

    public final void p() {
        int iS = P5.s(this.c);
        HashSet hashSet = this.a;
        if (iS == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((b) it.next()).j(this);
            }
        } else {
            if (iS != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).m(this);
            }
        }
    }

    public InterfaceC0527mx<?> s(InterfaceC0537n7 interfaceC0537n7, InterfaceC0527mx.a<?, ?, ?> aVar) {
        return aVar.b();
    }

    public C0248f4 v(W9 w9) {
        Lt lt = this.g;
        if (lt == null) {
            throw new UnsupportedOperationException("Attempt to update the implementation options for a use case without attached stream specifications.");
        }
        C0248f4.a aVarE = lt.e();
        aVarE.d = w9;
        return aVarE.a();
    }

    public void y(Matrix matrix) {
        this.j = new Matrix(matrix);
    }

    public void z(Rect rect) {
        this.i = rect;
    }

    public void q() {
    }

    public void r() {
    }

    public void t() {
    }

    public void u() {
    }

    public void x() {
    }

    public Lt w(Lt lt) {
        return lt;
    }
}
