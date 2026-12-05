package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.Surface;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: yu, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SurfaceEdge.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0955yu {
    public final int a;
    public final Matrix b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final Lt f;
    public int g;
    public int h;
    public Bu i;
    public Iu k;
    public a l;
    public boolean j = false;
    public final HashSet m = new HashSet();
    public boolean n = false;

    /* JADX INFO: renamed from: yu$a */
    /* JADX INFO: compiled from: SurfaceEdge.java */
    public static class a extends Eb {
        public final C0607p5.d m;
        public C0607p5.a<Surface> n;
        public Eb o;

        public a(Size size, int i) {
            super(size, i);
            this.m = C0607p5.a(new S2(23, this));
        }

        @Override // defpackage.Eb
        public final Xj<Surface> f() {
            return this.m;
        }

        public final boolean g(Eb eb) {
            boolean z;
            Pv.a();
            eb.getClass();
            Eb eb2 = this.o;
            if (eb2 == eb) {
                return false;
            }
            C0509mf.i("A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider", eb2 == null);
            C0509mf.c("The provider's size must match the parent", this.f.equals(eb.f));
            C0509mf.c("The provider's format must match the parent", this.g == eb.g);
            synchronized (this.a) {
                z = this.c;
            }
            C0509mf.i("The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.", !z);
            this.o = eb;
            C0797ug.e(true, eb.c(), this.n, C0505mb.p());
            eb.d();
            C0797ug.d(this.e).a(new RunnableC0847vu(eb, 1), C0505mb.p());
            return true;
        }
    }

    public C0955yu(int i, int i2, Lt lt, Matrix matrix, boolean z, Rect rect, int i3, int i4, boolean z2) {
        this.a = i2;
        this.f = lt;
        this.b = matrix;
        this.c = z;
        this.d = rect;
        this.h = i3;
        this.g = i4;
        this.e = z2;
        this.l = new a(lt.d(), i2);
    }

    public final void a() {
        C0509mf.i("Edge is already closed.", !this.n);
    }

    public final Iu b(InterfaceC0573o7 interfaceC0573o7) {
        Pv.a();
        a();
        Iu iu = new Iu(this.f.d(), interfaceC0573o7, new I(26, this));
        try {
            Gu gu = iu.i;
            if (this.l.g(gu)) {
                C0797ug.d(this.l.e).a(new RunnableC0847vu(gu, 0), C0505mb.p());
            }
            this.k = iu;
            d();
            return iu;
        } catch (Eb.a e) {
            try {
                throw ((AssertionError) AssertionError.class.getDeclaredConstructor(String.class, Throwable.class).newInstance("Surface is somehow already closed", e));
            } catch (Exception unused) {
                throw new AssertionError("Surface is somehow already closed");
            }
        } catch (RuntimeException e2) {
            iu.c();
            throw e2;
        }
    }

    public final void c() {
        boolean z;
        Pv.a();
        a();
        a aVar = this.l;
        aVar.getClass();
        Pv.a();
        if (aVar.o == null) {
            synchronized (aVar.a) {
                z = aVar.c;
            }
            if (!z) {
                return;
            }
        }
        this.l.a();
        Bu bu = this.i;
        if (bu != null) {
            bu.a();
            this.i = null;
        }
        this.j = false;
        this.l = new a(this.f.d(), this.a);
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void d() {
        Iu.e eVar;
        Executor executor;
        Pv.a();
        Iu iu = this.k;
        if (iu != null) {
            C0498m4 c0498m4 = new C0498m4(this.d, this.h, this.g, this.c, this.b);
            synchronized (iu.a) {
                iu.j = c0498m4;
                eVar = iu.k;
                executor = iu.l;
            }
            if (eVar == null || executor == null) {
                return;
            }
            executor.execute(new RunnableC0459l1(eVar, 23, c0498m4));
        }
    }

    public final void e(final int i, final int i2) {
        Runnable runnable = new Runnable() { // from class: wu
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                C0955yu c0955yu = this.b;
                int i3 = c0955yu.h;
                int i4 = i;
                boolean z2 = true;
                if (i3 != i4) {
                    c0955yu.h = i4;
                    z = true;
                } else {
                    z = false;
                }
                int i5 = c0955yu.g;
                int i6 = i2;
                if (i5 != i6) {
                    c0955yu.g = i6;
                } else {
                    z2 = z;
                }
                if (z2) {
                    c0955yu.d();
                }
            }
        };
        if (Pv.b()) {
            runnable.run();
        } else {
            C0509mf.i("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(runnable));
        }
    }
}
