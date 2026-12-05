package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: mp, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Preview.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0519mp extends AbstractC0455kx {
    public static final b t = new b();
    public static final Jg u = C0505mb.E();
    public c n;
    public Executor o;
    public C0414js.b p;
    public C0955yu.a q;
    public C0955yu r;
    public Iu s;

    /* JADX INFO: renamed from: mp$a */
    /* JADX INFO: compiled from: Preview.java */
    public static final class a implements InterfaceC0527mx.a<C0519mp, C0555np, a> {
        public final Hm a;

        public a() {
            this(Hm.L());
        }

        @Override // defpackage.InterfaceC0073ae
        public final Cm a() {
            return this.a;
        }

        @Override // defpackage.InterfaceC0527mx.a
        public final InterfaceC0527mx b() {
            return new C0555np(Zn.K(this.a));
        }

        public a(Hm hm) {
            Object objJ;
            this.a = hm;
            Object objJ2 = null;
            try {
                objJ = hm.j(InterfaceC0561nv.r);
            } catch (IllegalArgumentException unused) {
                objJ = null;
            }
            Class cls = (Class) objJ;
            if (cls != null && !cls.equals(C0519mp.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            S3 s3 = InterfaceC0561nv.r;
            Hm hm2 = this.a;
            hm2.O(s3, C0519mp.class);
            try {
                objJ2 = hm2.j(InterfaceC0561nv.q);
            } catch (IllegalArgumentException unused2) {
            }
            if (objJ2 == null) {
                this.a.O(InterfaceC0561nv.q, C0519mp.class.getCanonicalName() + "-" + UUID.randomUUID());
            }
            hm.O(Lh.i, 2);
        }
    }

    /* JADX INFO: renamed from: mp$b */
    /* JADX INFO: compiled from: Preview.java */
    public static final class b {
        public static final C0555np a;

        static {
            Uq uq = new Uq(C0548ni.c, C0437kf.c, 0);
            a aVar = new a();
            S3 s3 = InterfaceC0527mx.x;
            Hm hm = aVar.a;
            hm.O(s3, 2);
            hm.O(Lh.f, 0);
            hm.O(Lh.n, uq);
            hm.O(InterfaceC0527mx.C, InterfaceC0563nx.b.PREVIEW);
            a = new C0555np(Zn.K(hm));
        }
    }

    /* JADX INFO: renamed from: mp$c */
    /* JADX INFO: compiled from: Preview.java */
    public interface c {
        void b(Iu iu);
    }

    public C0519mp(C0555np c0555np) {
        super(c0555np);
        this.o = u;
    }

    public final void C() {
        C0955yu.a aVar = this.q;
        if (aVar != null) {
            aVar.a();
            this.q = null;
        }
        C0955yu c0955yu = this.r;
        if (c0955yu != null) {
            Pv.a();
            c0955yu.l.a();
            Bu bu = c0955yu.i;
            if (bu != null) {
                bu.a();
                c0955yu.i = null;
            }
            c0955yu.n = true;
            this.r = null;
        }
        this.s = null;
    }

    public final C0414js.b D(final String str, final C0555np c0555np, final Lt lt) {
        Rect rect;
        Pv.a();
        InterfaceC0573o7 interfaceC0573o7B = b();
        interfaceC0573o7B.getClass();
        C();
        C0509mf.i(null, this.r == null);
        Matrix matrix = this.j;
        boolean zH = interfaceC0573o7B.h();
        Size sizeD = lt.d();
        Rect rect2 = this.i;
        if (rect2 != null) {
            rect = rect2;
        } else if (sizeD != null) {
            rect2 = new Rect(0, 0, sizeD.getWidth(), sizeD.getHeight());
            rect = rect2;
        } else {
            rect = null;
        }
        rect.getClass();
        C0955yu c0955yu = new C0955yu(1, 34, lt, matrix, zH, rect, g(interfaceC0573o7B, l(interfaceC0573o7B)), ((Lh) this.f).J(), interfaceC0573o7B.h() && l(interfaceC0573o7B));
        this.r = c0955yu;
        if (this.l != null) {
            throw null;
        }
        I i = new I(20, this);
        Pv.a();
        c0955yu.a();
        c0955yu.m.add(i);
        this.s = this.r.b(interfaceC0573o7B);
        C0955yu c0955yu2 = this.r;
        c0955yu2.getClass();
        Pv.a();
        c0955yu2.a();
        C0509mf.i("Consumer can only be linked once.", !c0955yu2.j);
        c0955yu2.j = true;
        this.q = c0955yu2.l;
        c cVar = this.n;
        if (cVar != null) {
            cVar.getClass();
            Iu iu = this.s;
            iu.getClass();
            this.o.execute(new RunnableC0459l1(cVar, 16, iu));
            InterfaceC0573o7 interfaceC0573o7B2 = b();
            C0955yu c0955yu3 = this.r;
            if (interfaceC0573o7B2 != null && c0955yu3 != null) {
                c0955yu3.e(g(interfaceC0573o7B2, l(interfaceC0573o7B2)), ((Lh) this.f).J());
            }
        }
        C0414js.b bVarD = C0414js.b.d(c0555np, lt.d());
        if (lt.c() != null) {
            bVarD.a(lt.c());
        }
        if (this.n != null) {
            bVarD.b(this.q, lt.a());
        }
        bVarD.e.add(new C0414js.c() { // from class: lp
            @Override // defpackage.C0414js.c
            public final void a() {
                C0519mp c0519mp = this.a;
                String str2 = str;
                if (c0519mp.j(str2)) {
                    c0519mp.B(c0519mp.D(str2, c0555np, lt).c());
                    c0519mp.o();
                }
            }
        });
        return bVarD;
    }

    public final void E(c cVar) {
        Pv.a();
        if (cVar == null) {
            this.n = null;
            this.c = 2;
            p();
            return;
        }
        this.n = cVar;
        this.o = u;
        n();
        Lt lt = this.g;
        if ((lt != null ? lt.d() : null) != null) {
            C0414js.b bVarD = D(d(), (C0555np) this.f, this.g);
            this.p = bVarD;
            B(bVarD.c());
            o();
        }
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx<?> e(boolean z, InterfaceC0563nx interfaceC0563nx) {
        t.getClass();
        C0555np c0555np = b.a;
        c0555np.getClass();
        W9 w9A = interfaceC0563nx.a(Wn.a(c0555np), 1);
        if (z) {
            w9A = V0.v(w9A, c0555np);
        }
        if (w9A == null) {
            return null;
        }
        return new C0555np(Zn.K(((a) i(w9A)).a));
    }

    @Override // defpackage.AbstractC0455kx
    public final int g(InterfaceC0573o7 interfaceC0573o7, boolean z) {
        if (interfaceC0573o7.h()) {
            return super.g(interfaceC0573o7, z);
        }
        return 0;
    }

    @Override // defpackage.AbstractC0455kx
    public final Set<Integer> h() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx.a<?, ?, ?> i(W9 w9) {
        return new a(Hm.M(w9));
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx<?> s(InterfaceC0537n7 interfaceC0537n7, InterfaceC0527mx.a<?, ?, ?> aVar) {
        ((Hm) aVar.a()).O(Fh.d, 34);
        return aVar.b();
    }

    public final String toString() {
        return "Preview:".concat(f());
    }

    @Override // defpackage.AbstractC0455kx
    public final C0248f4 v(W9 w9) {
        this.p.b.c(w9);
        B(this.p.c());
        C0248f4.a aVarE = this.g.e();
        aVarE.d = w9;
        return aVarE.a();
    }

    @Override // defpackage.AbstractC0455kx
    public final Lt w(Lt lt) {
        C0414js.b bVarD = D(d(), (C0555np) this.f, lt);
        this.p = bVarD;
        B(bVarD.c());
        return lt;
    }

    @Override // defpackage.AbstractC0455kx
    public final void x() {
        C();
    }

    @Override // defpackage.AbstractC0455kx
    public final void z(Rect rect) {
        this.i = rect;
        InterfaceC0573o7 interfaceC0573o7B = b();
        C0955yu c0955yu = this.r;
        if (interfaceC0573o7B == null || c0955yu == null) {
            return;
        }
        c0955yu.e(g(interfaceC0573o7B, l(interfaceC0573o7B)), ((Lh) this.f).J());
    }
}
