package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ImageReader;
import android.util.Size;
import androidx.camera.core.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: oh, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageAnalysis.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0583oh extends AbstractC0455kx {
    public static final c p = new c();
    public C0414js.b n;
    public Uh o;

    /* JADX INFO: renamed from: oh$a */
    /* JADX INFO: compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: renamed from: oh$b */
    /* JADX INFO: compiled from: ImageAnalysis.java */
    public static final class b implements InterfaceC0527mx.a<C0583oh, C0619ph, b> {
        public final Hm a;

        public b(Hm hm) {
            Object objJ;
            this.a = hm;
            Object objJ2 = null;
            try {
                objJ = hm.j(InterfaceC0561nv.r);
            } catch (IllegalArgumentException unused) {
                objJ = null;
            }
            Class cls = (Class) objJ;
            if (cls != null && !cls.equals(C0583oh.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            S3 s3 = InterfaceC0561nv.r;
            Hm hm2 = this.a;
            hm2.O(s3, C0583oh.class);
            try {
                objJ2 = hm2.j(InterfaceC0561nv.q);
            } catch (IllegalArgumentException unused2) {
            }
            if (objJ2 == null) {
                hm2.O(InterfaceC0561nv.q, C0583oh.class.getCanonicalName() + "-" + UUID.randomUUID());
            }
        }

        @Override // defpackage.InterfaceC0073ae
        public final Cm a() {
            return this.a;
        }

        @Override // defpackage.InterfaceC0527mx.a
        public final InterfaceC0527mx b() {
            return new C0619ph(Zn.K(this.a));
        }
    }

    /* JADX INFO: renamed from: oh$c */
    /* JADX INFO: compiled from: ImageAnalysis.java */
    public static final class c {
        public static final C0619ph a;

        static {
            Size size = new Size(640, 480);
            Nc nc = Nc.d;
            Uq uq = new Uq(C0548ni.c, new C0437kf(C0131bt.b, 1), 0);
            Hm hmL = Hm.L();
            new b(hmL);
            hmL.O(Lh.k, size);
            hmL.O(InterfaceC0527mx.x, 1);
            hmL.O(Lh.f, 0);
            hmL.O(Lh.n, uq);
            hmL.O(InterfaceC0527mx.C, InterfaceC0563nx.b.IMAGE_ANALYSIS);
            hmL.O(Fh.e, nc);
            a = new C0619ph(Zn.K(hmL));
        }
    }

    /* JADX INFO: renamed from: oh$d */
    /* JADX INFO: compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx<?> e(boolean z, InterfaceC0563nx interfaceC0563nx) {
        p.getClass();
        C0619ph c0619ph = c.a;
        c0619ph.getClass();
        W9 w9A = interfaceC0563nx.a(Wn.a(c0619ph), 1);
        if (z) {
            w9A = V0.v(w9A, c0619ph);
        }
        if (w9A == null) {
            return null;
        }
        return new C0619ph(Zn.K(((b) i(w9A)).a));
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx.a<?, ?, ?> i(W9 w9) {
        return new b(Hm.M(w9));
    }

    @Override // defpackage.AbstractC0455kx
    public final void q() {
        throw null;
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx<?> s(InterfaceC0537n7 interfaceC0537n7, InterfaceC0527mx.a<?, ?, ?> aVar) {
        C0619ph c0619ph = (C0619ph) this.f;
        c0619ph.getClass();
        interfaceC0537n7.i().a(Tn.class);
        throw null;
    }

    public final String toString() {
        return "ImageAnalysis:".concat(f());
    }

    @Override // defpackage.AbstractC0455kx
    public final C0248f4 v(W9 w9) {
        this.n.b.c(w9);
        B(this.n.c());
        C0248f4.a aVarE = this.g.e();
        aVarE.d = w9;
        return aVarE.a();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:45:0x0162  */
    /* JADX WARN: Code duplicated, block: B:55:0x019b  */
    @Override // defpackage.AbstractC0455kx
    public final Lt w(final Lt lt) {
        Ug ug;
        int iIntValue;
        e eVar;
        boolean z;
        boolean z2;
        final C0619ph c0619ph = (C0619ph) this.f;
        final String strD = d();
        Pv.a();
        Size sizeD = lt.d();
        if (Ug.c != null) {
            ug = Ug.c;
        } else {
            synchronized (Ug.class) {
                try {
                    if (Ug.c == null) {
                        Ug.c = new Ug();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ug = Ug.c;
        }
        c0619ph.getClass();
        Executor executor = (Executor) c0619ph.q(Iv.s, ug);
        executor.getClass();
        C0619ph c0619ph2 = (C0619ph) this.f;
        c0619ph2.getClass();
        boolean z3 = true;
        if (((Integer) ((Zn) c0619ph2.r()).q(C0619ph.F, 0)).intValue() == 1) {
            C0619ph c0619ph3 = (C0619ph) this.f;
            c0619ph3.getClass();
            iIntValue = ((Integer) ((Zn) c0619ph3.r()).q(C0619ph.G, 6)).intValue();
        } else {
            iIntValue = 4;
        }
        Zn zn = (Zn) c0619ph.r();
        S3 s3 = C0619ph.H;
        if (((Oh) zn.q(s3, null)) != null) {
            Oh oh = (Oh) ((Zn) c0619ph.r()).q(s3, null);
            sizeD.getWidth();
            sizeD.getHeight();
            this.f.t();
            eVar = new e(oh.a());
        } else {
            eVar = new e(new C0495m1(ImageReader.newInstance(sizeD.getWidth(), sizeD.getHeight(), this.f.t(), iIntValue)));
        }
        if (b() != null) {
            InterfaceC0573o7 interfaceC0573o7B = b();
            C0619ph c0619ph4 = (C0619ph) this.f;
            Boolean bool = Boolean.FALSE;
            c0619ph4.getClass();
            if (!((Boolean) ((Zn) c0619ph4.r()).q(C0619ph.K, bool)).booleanValue() || g(interfaceC0573o7B, false) % 180 == 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        int height = z ? sizeD.getHeight() : sizeD.getWidth();
        int width = z ? sizeD.getWidth() : sizeD.getHeight();
        C0619ph c0619ph5 = (C0619ph) this.f;
        c0619ph5.getClass();
        S3 s4 = C0619ph.I;
        int i = ((Integer) ((Zn) c0619ph5.r()).q(s4, 1)).intValue() == 2 ? 1 : 35;
        if (this.f.t() == 35) {
            C0619ph c0619ph6 = (C0619ph) this.f;
            c0619ph6.getClass();
            if (((Integer) ((Zn) c0619ph6.r()).q(s4, 1)).intValue() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (this.f.t() != 35) {
            z3 = false;
        } else if (b() == null || g(b(), false) == 0) {
            Boolean bool2 = Boolean.TRUE;
            C0619ph c0619ph7 = (C0619ph) this.f;
            c0619ph7.getClass();
            if (!bool2.equals((Boolean) ((Zn) c0619ph7.r()).q(C0619ph.J, null))) {
                z3 = false;
            }
        }
        e eVar2 = (z2 || z3) ? new e(new C0495m1(ImageReader.newInstance(height, width, i, eVar.i()))) : null;
        if (eVar2 != null) {
            throw null;
        }
        InterfaceC0573o7 interfaceC0573o7B2 = b();
        if (interfaceC0573o7B2 != null) {
            g(interfaceC0573o7B2, false);
            throw null;
        }
        eVar.h(null, executor);
        C0414js.b bVarD = C0414js.b.d(c0619ph, lt.d());
        if (lt.c() != null) {
            bVarD.a(lt.c());
        }
        Uh uh = this.o;
        if (uh != null) {
            uh.a();
        }
        Uh uh2 = new Uh(eVar.a(), sizeD, this.f.t());
        this.o = uh2;
        C0797ug.d(uh2.e).a(new N2(eVar, 11, eVar2), C0505mb.E());
        bVarD.b.d = lt.b();
        bVarD.b(this.o, lt.a());
        bVarD.e.add(new C0414js.c(strD, c0619ph, lt) { // from class: nh
            @Override // defpackage.C0414js.c
            public final void a() {
                C0583oh c0583oh = this.a;
                c0583oh.getClass();
                Pv.a();
                Uh uh3 = c0583oh.o;
                if (uh3 == null) {
                    throw null;
                }
                uh3.a();
                c0583oh.o = null;
                throw null;
            }
        });
        this.n = bVarD;
        B(bVarD.c());
        return lt;
    }

    @Override // defpackage.AbstractC0455kx
    public final void x() {
        Pv.a();
        Uh uh = this.o;
        if (uh == null) {
            throw null;
        }
        uh.a();
        this.o = null;
        throw null;
    }

    @Override // defpackage.AbstractC0455kx
    public final void y(Matrix matrix) {
        super.y(matrix);
        throw null;
    }

    @Override // defpackage.AbstractC0455kx
    public final void z(Rect rect) {
        this.i = rect;
        throw null;
    }
}
