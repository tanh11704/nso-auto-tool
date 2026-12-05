package defpackage;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: SurfaceProcessorNode.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Du {
    public final Cu a;
    public final InterfaceC0573o7 b;
    public c c;

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public class a implements InterfaceC0725sg<Au> {
        public a() {
        }

        @Override // defpackage.InterfaceC0725sg
        public final void a(Throwable th) {
            C0622pk.h("SurfaceProcessorNode", "Downstream node failed to provide Surface.", th);
        }

        @Override // defpackage.InterfaceC0725sg
        public final void onSuccess(Au au) {
            Au au2 = au;
            au2.getClass();
            Du.this.a.d(au2);
        }
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static abstract class b {
        public abstract List<d> a();

        public abstract C0955yu b();
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static class c extends HashMap<d, C0955yu> {
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static abstract class d {
        public abstract Rect a();

        public abstract int b();

        public abstract boolean c();

        public abstract int d();

        public abstract Size e();

        public abstract int f();

        public abstract UUID g();
    }

    public Du(InterfaceC0573o7 interfaceC0573o7, Cb cb) {
        this.b = interfaceC0573o7;
        this.a = cb;
    }

    public final void a(C0955yu c0955yu, Map.Entry<d, C0955yu> entry) {
        final C0955yu value = entry.getValue();
        final Size sizeD = c0955yu.f.d();
        final int iB = entry.getKey().b();
        final Rect rectA = entry.getKey().a();
        final int iD = entry.getKey().d();
        final boolean zC = entry.getKey().c();
        final InterfaceC0573o7 interfaceC0573o7 = c0955yu.c ? this.b : null;
        value.getClass();
        Pv.a();
        value.a();
        C0509mf.i("Consumer can only be linked once.", !value.j);
        value.j = true;
        final C0955yu.a aVar = value.l;
        RunnableC0753t8 runnableC0753t8F = C0797ug.f(aVar.c(), new InterfaceC0784u3() { // from class: xu
            @Override // defpackage.InterfaceC0784u3
            public final Xj apply(Object obj) {
                C0955yu.a aVar2 = aVar;
                Size size = sizeD;
                Surface surface = (Surface) obj;
                C0955yu c0955yu2 = value;
                c0955yu2.getClass();
                surface.getClass();
                try {
                    aVar2.d();
                    Bu bu = new Bu(surface, iB, c0955yu2.f.d(), size, rectA, iD, zC, interfaceC0573o7);
                    bu.k.c.a(new V4(20, aVar2), C0505mb.p());
                    c0955yu2.i = bu;
                    return C0797ug.c(bu);
                } catch (Eb.a e) {
                    return new Th.a(e);
                }
            }
        }, C0505mb.E());
        runnableC0753t8F.a(new C0797ug.b(runnableC0753t8F, new a()), C0505mb.E());
    }

    public final void b() {
        this.a.a();
        C0505mb.E().execute(new V4(21, this));
    }
}
