package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: rh, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageCapture.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0690rh extends AbstractC0455kx {
    public static final c w = new c();
    public final int n;
    public final AtomicReference<Integer> o;
    public final int p;
    public final int q;
    public Rational r;
    public C0414js.b s;
    public Mh t;
    public C0489lv u;
    public final a v;

    /* JADX INFO: renamed from: rh$a */
    /* JADX INFO: compiled from: ImageCapture.java */
    public class a implements InterfaceC0762th {
        public a() {
        }

        public final void a() {
            C0690rh c0690rh = C0690rh.this;
            synchronized (c0690rh.o) {
                try {
                    Integer andSet = c0690rh.o.getAndSet(null);
                    if (andSet == null) {
                        return;
                    }
                    if (andSet.intValue() != c0690rh.E()) {
                        c0690rh.I();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: rh$b */
    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class b implements InterfaceC0527mx.a<C0690rh, C0726sh, b> {
        public final Hm a;

        public b() {
            this(Hm.L());
        }

        @Override // defpackage.InterfaceC0073ae
        public final Cm a() {
            return this.a;
        }

        @Override // defpackage.InterfaceC0527mx.a
        public final InterfaceC0527mx b() {
            return new C0726sh(Zn.K(this.a));
        }

        public final C0690rh c() {
            Object objJ;
            Integer num;
            S3 s3 = C0726sh.I;
            Hm hm = this.a;
            hm.getClass();
            Object objJ2 = null;
            try {
                objJ = hm.j(s3);
            } catch (IllegalArgumentException unused) {
                objJ = null;
            }
            Integer num2 = (Integer) objJ;
            if (num2 != null) {
                hm.O(Fh.d, num2);
            } else {
                hm.O(Fh.d, 256);
            }
            C0726sh c0726sh = new C0726sh(Zn.K(hm));
            Kh.e(c0726sh);
            C0690rh c0690rh = new C0690rh(c0726sh);
            try {
                objJ2 = hm.j(Lh.j);
            } catch (IllegalArgumentException unused2) {
            }
            Size size = (Size) objJ2;
            if (size != null) {
                c0690rh.r = new Rational(size.getWidth(), size.getHeight());
            }
            S3 s4 = Gi.p;
            Object objZ = C0505mb.z();
            try {
                objZ = hm.j(s4);
            } catch (IllegalArgumentException unused3) {
            }
            C0509mf.g("The IO executor can't be null", (Executor) objZ);
            S3 s5 = C0726sh.G;
            if (!hm.E.containsKey(s5) || ((num = (Integer) hm.j(s5)) != null && (num.intValue() == 0 || num.intValue() == 1 || num.intValue() == 2))) {
                return c0690rh;
            }
            throw new IllegalArgumentException("The flash mode is not allowed to set: " + num);
        }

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
            if (cls != null && !cls.equals(C0690rh.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            S3 s3 = InterfaceC0561nv.r;
            Hm hm2 = this.a;
            hm2.O(s3, C0690rh.class);
            try {
                objJ2 = hm2.j(InterfaceC0561nv.q);
            } catch (IllegalArgumentException unused2) {
            }
            if (objJ2 == null) {
                this.a.O(InterfaceC0561nv.q, C0690rh.class.getCanonicalName() + "-" + UUID.randomUUID());
            }
        }
    }

    /* JADX INFO: renamed from: rh$c */
    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class c {
        public static final C0726sh a;

        static {
            Uq uq = new Uq(C0548ni.c, C0437kf.c, 0);
            Nc nc = Nc.d;
            b bVar = new b();
            S3 s3 = InterfaceC0527mx.x;
            Hm hm = bVar.a;
            hm.O(s3, 4);
            hm.O(Lh.f, 0);
            hm.O(Lh.n, uq);
            hm.O(InterfaceC0527mx.C, InterfaceC0563nx.b.IMAGE_CAPTURE);
            hm.O(Fh.e, nc);
            a = new C0726sh(Zn.K(hm));
        }
    }

    /* JADX INFO: renamed from: rh$e */
    /* JADX INFO: compiled from: ImageCapture.java */
    public interface e {
        void a();
    }

    /* JADX INFO: renamed from: rh$f */
    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class f {
    }

    public C0690rh(C0726sh c0726sh) {
        super(c0726sh);
        this.o = new AtomicReference<>(null);
        this.q = -1;
        this.r = null;
        this.v = new a();
        C0726sh c0726sh2 = (C0726sh) this.f;
        S3 s3 = C0726sh.F;
        c0726sh2.getClass();
        if (((Zn) c0726sh2.r()).C(s3)) {
            this.n = ((Integer) ((Zn) c0726sh2.r()).j(s3)).intValue();
        } else {
            this.n = 1;
        }
        this.p = ((Integer) ((Zn) c0726sh2.r()).q(C0726sh.L, 0)).intValue();
    }

    public static boolean F(List<Pair<Integer, Size[]>> list, int i) {
        Iterator<Pair<Integer, Size[]>> it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) it.next().first).equals(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final void C(boolean z) {
        C0489lv c0489lv;
        Pv.a();
        Mh mh = this.t;
        if (mh != null) {
            Pv.a();
            C0110b8 c0110b8 = mh.c;
            c0110b8.getClass();
            Pv.a();
            C0110b8.b bVar = c0110b8.e;
            bVar.getClass();
            androidx.camera.core.e eVar = c0110b8.c;
            eVar.getClass();
            Uh uh = bVar.b;
            uh.getClass();
            uh.a();
            Uh uh2 = bVar.b;
            uh2.getClass();
            C0797ug.d(uh2.e).a(new RunnableC0240ew(3, eVar), C0505mb.E());
            mh.d.getClass();
            mh.e.getClass();
            this.t = null;
        }
        if (z || (c0489lv = this.u) == null) {
            return;
        }
        c0489lv.a();
        this.u = null;
    }

    public final C0414js.b D(String str, C0726sh c0726sh, Lt lt) {
        Pv.a();
        String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, lt);
        Size sizeD = lt.d();
        C0509mf.i(null, this.t == null);
        InterfaceC0573o7 interfaceC0573o7B = b();
        interfaceC0573o7B.getClass();
        this.t = new Mh(c0726sh, sizeD, this.l, !interfaceC0573o7B.h() || G());
        if (this.u == null) {
            this.u = new C0489lv(this.v);
        }
        C0489lv c0489lv = this.u;
        Mh mh = this.t;
        c0489lv.getClass();
        Pv.a();
        c0489lv.c = mh;
        mh.getClass();
        Pv.a();
        C0110b8 c0110b8 = mh.c;
        c0110b8.getClass();
        Pv.a();
        C0509mf.i("The ImageReader is not initialized.", c0110b8.c != null);
        androidx.camera.core.e eVar = c0110b8.c;
        synchronized (eVar.a) {
            eVar.f = c0489lv;
        }
        Mh mh2 = this.t;
        C0414js.b bVarD = C0414js.b.d(mh2.a, lt.d());
        Uh uh = mh2.f.b;
        uh.getClass();
        Nc nc = Nc.d;
        C0212e4.a aVarA = C0414js.e.a(uh);
        aVarA.e = nc;
        bVarD.a.add(aVarA.a());
        if (Build.VERSION.SDK_INT >= 23 && this.n == 2) {
            c().a(bVarD);
        }
        if (lt.c() != null) {
            bVarD.a(lt.c());
        }
        bVarD.e.add(new C0655qh(this, str, c0726sh, lt, 0));
        return bVarD;
    }

    public final int E() {
        int iIntValue;
        synchronized (this.o) {
            iIntValue = this.q;
            if (iIntValue == -1) {
                C0726sh c0726sh = (C0726sh) this.f;
                c0726sh.getClass();
                iIntValue = ((Integer) ((Zn) c0726sh.r()).q(C0726sh.G, 2)).intValue();
            }
        }
        return iIntValue;
    }

    public final boolean G() {
        return (b() == null || ((InterfaceC0486ls) ((Zn) ((P6.a) b().n()).r()).q(M6.c, null)) == null) ? false : true;
    }

    public final void H(ExecutorService executorService, d dVar) {
        int iIntValue;
        int iRound;
        int i;
        int i2;
        int i3;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            C0505mb.E().execute(new RunnableC0221ed(this, executorService, dVar, 2));
            return;
        }
        Pv.a();
        InterfaceC0573o7 interfaceC0573o7B = b();
        Rect rect = null;
        if (interfaceC0573o7B == null) {
            dVar.onError(new C0798uh("Not bound to a valid Camera [" + this + "]", null));
            return;
        }
        C0489lv c0489lv = this.u;
        c0489lv.getClass();
        Rect rect2 = this.i;
        Lt lt = this.g;
        Size sizeD = lt != null ? lt.d() : null;
        sizeD.getClass();
        if (rect2 == null) {
            Rational rational = this.r;
            if (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) {
                rect = new Rect(0, 0, sizeD.getWidth(), sizeD.getHeight());
            } else {
                InterfaceC0573o7 interfaceC0573o7B2 = b();
                interfaceC0573o7B2.getClass();
                int iG = g(interfaceC0573o7B2, false);
                Rational rational2 = new Rational(this.r.getDenominator(), this.r.getNumerator());
                if (!C0777tw.c(iG)) {
                    rational2 = this.r;
                }
                if (rational2 == null || rational2.floatValue() <= 0.0f || rational2.isNaN()) {
                    C0622pk.g("ImageUtil", "Invalid view ratio.");
                } else {
                    int width = sizeD.getWidth();
                    int height = sizeD.getHeight();
                    float f2 = width;
                    float f3 = height;
                    float f4 = f2 / f3;
                    int numerator = rational2.getNumerator();
                    int denominator = rational2.getDenominator();
                    if (rational2.floatValue() > f4) {
                        int iRound2 = Math.round((f2 / numerator) * denominator);
                        i3 = (height - iRound2) / 2;
                        i2 = iRound2;
                        iRound = width;
                        i = 0;
                    } else {
                        iRound = Math.round((f3 / denominator) * numerator);
                        i = (width - iRound) / 2;
                        i2 = height;
                        i3 = 0;
                    }
                    rect = new Rect(i, i3, iRound + i, i2 + i3);
                }
                rect.getClass();
            }
            rect2 = rect;
        }
        Matrix matrix = this.j;
        int iG2 = g(interfaceC0573o7B, false);
        C0726sh c0726sh = (C0726sh) this.f;
        S3 s3 = C0726sh.M;
        c0726sh.getClass();
        if (((Zn) c0726sh.r()).C(s3)) {
            iIntValue = ((Integer) ((Zn) c0726sh.r()).j(s3)).intValue();
        } else {
            int i4 = this.n;
            if (i4 == 0) {
                iIntValue = 100;
            } else {
                if (i4 != 1 && i4 != 2) {
                    throw new IllegalStateException(V0.p("CaptureMode ", i4, " is invalid"));
                }
                iIntValue = 95;
            }
        }
        C0570o4 c0570o4 = new C0570o4(executorService, dVar, rect2, matrix, iG2, iIntValue, this.n, Collections.unmodifiableList(this.s.f));
        Pv.a();
        c0489lv.a.offer(c0570o4);
        c0489lv.b();
    }

    public final void I() {
        synchronized (this.o) {
            try {
                if (this.o.get() != null) {
                    return;
                }
                c().f(E());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx<?> e(boolean z, InterfaceC0563nx interfaceC0563nx) {
        w.getClass();
        C0726sh c0726sh = c.a;
        c0726sh.getClass();
        W9 w9A = interfaceC0563nx.a(Wn.a(c0726sh), this.n);
        if (z) {
            w9A = V0.v(w9A, c0726sh);
        }
        if (w9A == null) {
            return null;
        }
        return new C0726sh(Zn.K(((b) i(w9A)).a));
    }

    @Override // defpackage.AbstractC0455kx
    public final Set<Integer> h() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx.a<?, ?, ?> i(W9 w9) {
        return new b(Hm.M(w9));
    }

    @Override // defpackage.AbstractC0455kx
    public final void q() {
        C0509mf.g("Attached camera cannot be null", b());
    }

    @Override // defpackage.AbstractC0455kx
    public final void r() {
        I();
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx<?> s(InterfaceC0537n7 interfaceC0537n7, InterfaceC0527mx.a<?, ?, ?> aVar) {
        boolean z;
        Object objJ;
        Object objJ2;
        if (interfaceC0537n7.i().a(InterfaceC0451kt.class)) {
            Boolean bool = Boolean.FALSE;
            W9 w9A = aVar.a();
            S3 s3 = C0726sh.K;
            Object objJ3 = Boolean.TRUE;
            Zn zn = (Zn) w9A;
            zn.getClass();
            try {
                objJ3 = zn.j(s3);
            } catch (IllegalArgumentException unused) {
            }
            if (bool.equals(objJ3)) {
                C0622pk.g("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                C0622pk.e(4, C0622pk.f("ImageCapture"));
                ((Hm) aVar.a()).O(C0726sh.K, Boolean.TRUE);
            }
        }
        W9 w9A2 = aVar.a();
        Boolean bool2 = Boolean.TRUE;
        S3 s4 = C0726sh.K;
        Object objJ4 = Boolean.FALSE;
        Zn zn2 = (Zn) w9A2;
        zn2.getClass();
        try {
            objJ4 = zn2.j(s4);
        } catch (IllegalArgumentException unused2) {
        }
        boolean z2 = true;
        Object objJ5 = null;
        if (bool2.equals(objJ4)) {
            if (G()) {
                C0622pk.g("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z = false;
            } else {
                z = true;
            }
            try {
                objJ2 = zn2.j(C0726sh.I);
            } catch (IllegalArgumentException unused3) {
                objJ2 = null;
            }
            Integer num = (Integer) objJ2;
            if (num != null && num.intValue() != 256) {
                C0622pk.g("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
                z = false;
            }
            if (!z) {
                C0622pk.g("ImageCapture", "Unable to support software JPEG. Disabling.");
                ((Hm) w9A2).O(C0726sh.K, Boolean.FALSE);
            }
        } else {
            z = false;
        }
        W9 w9A3 = aVar.a();
        S3 s5 = C0726sh.I;
        Zn zn3 = (Zn) w9A3;
        zn3.getClass();
        try {
            objJ = zn3.j(s5);
        } catch (IllegalArgumentException unused4) {
            objJ = null;
        }
        Integer num2 = (Integer) objJ;
        if (num2 != null) {
            if (G() && num2.intValue() != 256) {
                z2 = false;
            }
            C0509mf.c("Cannot set non-JPEG buffer format with Extensions enabled.", z2);
            ((Hm) aVar.a()).O(Fh.d, Integer.valueOf(z ? 35 : num2.intValue()));
        } else if (z) {
            ((Hm) aVar.a()).O(Fh.d, 35);
        } else {
            W9 w9A4 = aVar.a();
            S3 s6 = Lh.m;
            Zn zn4 = (Zn) w9A4;
            zn4.getClass();
            try {
                objJ5 = zn4.j(s6);
            } catch (IllegalArgumentException unused5) {
            }
            List list = (List) objJ5;
            if (list == null) {
                ((Hm) aVar.a()).O(Fh.d, 256);
            } else if (F(list, 256)) {
                ((Hm) aVar.a()).O(Fh.d, 256);
            } else if (F(list, 35)) {
                ((Hm) aVar.a()).O(Fh.d, 35);
            }
        }
        return aVar.b();
    }

    public final String toString() {
        return "ImageCapture:".concat(f());
    }

    @Override // defpackage.AbstractC0455kx
    public final void u() {
        C0489lv c0489lv = this.u;
        if (c0489lv != null) {
            c0489lv.a();
        }
    }

    @Override // defpackage.AbstractC0455kx
    public final C0248f4 v(W9 w9) {
        this.s.b.c(w9);
        B(this.s.c());
        C0248f4.a aVarE = this.g.e();
        aVarE.d = w9;
        return aVarE.a();
    }

    @Override // defpackage.AbstractC0455kx
    public final Lt w(Lt lt) {
        C0414js.b bVarD = D(d(), (C0726sh) this.f, lt);
        this.s = bVarD;
        B(bVarD.c());
        n();
        return lt;
    }

    @Override // defpackage.AbstractC0455kx
    public final void x() {
        C0489lv c0489lv = this.u;
        if (c0489lv != null) {
            c0489lv.a();
        }
        C(false);
    }

    /* JADX INFO: renamed from: rh$d */
    /* JADX INFO: compiled from: ImageCapture.java */
    public static abstract class d {
        public void onCaptureSuccess(androidx.camera.core.c cVar) {
        }

        public void onError(C0798uh c0798uh) {
        }
    }
}
