package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Iu {
    public final Object a = new Object();
    public final Size b;
    public final InterfaceC0573o7 c;
    public final C0607p5.d d;
    public final C0607p5.a<Surface> e;
    public final C0607p5.d f;
    public final C0607p5.a<Void> g;
    public final C0607p5.a<Void> h;
    public final Gu i;
    public d j;
    public e k;
    public Executor l;

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public class a implements InterfaceC0725sg<Void> {
        public final /* synthetic */ InterfaceC0863wa b;
        public final /* synthetic */ Surface c;

        public a(InterfaceC0863wa interfaceC0863wa, Surface surface) {
            this.b = interfaceC0863wa;
            this.c = surface;
        }

        @Override // defpackage.InterfaceC0725sg
        public final void a(Throwable th) {
            C0509mf.i("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof b);
            this.b.accept(new C0462l4(1, this.c));
        }

        @Override // defpackage.InterfaceC0725sg
        public final void onSuccess(Void r3) {
            this.b.accept(new C0462l4(0, this.c));
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static final class b extends RuntimeException {
        public b(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static abstract class c {
        public abstract int a();

        public abstract Surface b();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static abstract class d {
        public abstract Rect a();

        public abstract int b();

        public abstract Matrix c();

        public abstract int d();

        public abstract boolean e();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public interface e {
        void a(d dVar);
    }

    static {
        Range<Integer> range = Lt.a;
    }

    public Iu(Size size, InterfaceC0573o7 interfaceC0573o7, I i) {
        this.b = size;
        this.c = interfaceC0573o7;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        final int i2 = 0;
        C0607p5.d dVarA = C0607p5.a(new C0607p5.c() { // from class: Eu
            @Override // defpackage.C0607p5.c
            public final Object e(C0607p5.a aVar) {
                switch (i2) {
                    case 0:
                        atomicReference.set(aVar);
                        return Yt.d(new StringBuilder(), str, "-cancellation");
                    default:
                        atomicReference.set(aVar);
                        return Yt.d(new StringBuilder(), str, "-Surface");
                }
            }
        });
        C0607p5.a<Void> aVar = (C0607p5.a) atomicReference.get();
        aVar.getClass();
        this.h = aVar;
        AtomicReference atomicReference2 = new AtomicReference(null);
        C0607p5.d dVarA2 = C0607p5.a(new J1(atomicReference2, 8, str));
        this.f = dVarA2;
        dVarA2.a(new C0797ug.b(dVarA2, new Fu(aVar, dVarA)), C0505mb.p());
        C0607p5.a aVar2 = (C0607p5.a) atomicReference2.get();
        aVar2.getClass();
        final AtomicReference atomicReference3 = new AtomicReference(null);
        final int i3 = 1;
        C0607p5.d dVarA3 = C0607p5.a(new C0607p5.c() { // from class: Eu
            @Override // defpackage.C0607p5.c
            public final Object e(C0607p5.a aVar3) {
                switch (i3) {
                    case 0:
                        atomicReference3.set(aVar3);
                        return Yt.d(new StringBuilder(), str, "-cancellation");
                    default:
                        atomicReference3.set(aVar3);
                        return Yt.d(new StringBuilder(), str, "-Surface");
                }
            }
        });
        this.d = dVarA3;
        C0607p5.a<Surface> aVar3 = (C0607p5.a) atomicReference3.get();
        aVar3.getClass();
        this.e = aVar3;
        Gu gu = new Gu(this, size);
        this.i = gu;
        Xj xjD = C0797ug.d(gu.e);
        dVarA3.a(new C0797ug.b(dVarA3, new Hu(xjD, aVar2, str)), C0505mb.p());
        xjD.a(new I(27, this), C0505mb.p());
        ExecutorC0470lc executorC0470lcP = C0505mb.p();
        AtomicReference atomicReference4 = new AtomicReference(null);
        C0607p5.d dVarA4 = C0607p5.a(new E2(this, atomicReference4));
        dVarA4.a(new C0797ug.b(dVarA4, new Ju(i)), executorC0470lcP);
        C0607p5.a<Void> aVar4 = (C0607p5.a) atomicReference4.get();
        aVar4.getClass();
        this.g = aVar4;
    }

    public final void a(Surface surface, Executor executor, InterfaceC0863wa<c> interfaceC0863wa) {
        if (!this.e.a(surface)) {
            C0607p5.d dVar = this.d;
            if (!dVar.isCancelled()) {
                C0509mf.i(null, dVar.c.isDone());
                try {
                    dVar.get();
                    executor.execute(new RunnableC0459l1(interfaceC0863wa, 24, surface));
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    executor.execute(new N2(interfaceC0863wa, 15, surface));
                    return;
                }
            }
        }
        a aVar = new a(interfaceC0863wa, surface);
        C0607p5.d dVar2 = this.f;
        dVar2.a(new C0797ug.b(dVar2, aVar), executor);
    }

    public final void b(Executor executor, e eVar) {
        d dVar;
        synchronized (this.a) {
            this.k = eVar;
            this.l = executor;
            dVar = this.j;
        }
        if (dVar != null) {
            executor.execute(new N2(eVar, 14, dVar));
        }
    }

    public final void c() {
        this.e.b(new Eb.b());
    }
}
