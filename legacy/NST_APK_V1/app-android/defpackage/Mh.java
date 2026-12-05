package defpackage;

import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.c;
import androidx.camera.core.d;
import androidx.camera.core.e;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImagePipeline.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Mh {
    public final C0726sh a;
    public final W7 b;
    public final C0110b8 c;
    public final Qs d;
    public final Gp e;
    public final Q3 f;

    public Mh(C0726sh c0726sh, Size size, AbstractC0251f7 abstractC0251f7, boolean z) {
        InterfaceC0863wa y7;
        Nh nh;
        Pv.a();
        this.a = c0726sh;
        W7.b bVarK = c0726sh.K();
        if (bVarK == null) {
            throw new IllegalStateException("Implementation is missing option unpacker for " + Wn.d(c0726sh, c0726sh.toString()));
        }
        W7.a aVar = new W7.a();
        bVarK.a(c0726sh, aVar);
        this.b = aVar.d();
        final C0110b8 c0110b8 = new C0110b8();
        this.c = c0110b8;
        final Qs qs = new Qs();
        this.d = qs;
        Executor executor = (Executor) ((Zn) c0726sh.r()).q(Gi.p, C0505mb.z());
        executor.getClass();
        if (abstractC0251f7 != null) {
            C0509mf.d(false);
            throw null;
        }
        Gp gp = new Gp(executor);
        this.e = gp;
        int iT = c0726sh.t();
        Integer num = (Integer) ((Zn) c0726sh.r()).q(C0726sh.I, null);
        Q3 q3 = new Q3(size, iT, num != null ? num.intValue() : 256, z, (Oh) ((Zn) c0726sh.r()).q(C0726sh.J, null), new Uc(), new Uc());
        this.f = q3;
        C0509mf.i("CaptureNode does not support recreation yet.", c0110b8.e == null && c0110b8.c == null);
        c0110b8.e = q3;
        Size size2 = q3.c;
        boolean z2 = !q3.f;
        Oh oh = q3.g;
        int i = q3.d;
        if (z2 && oh == null) {
            d dVar = new d(size2.getWidth(), size2.getHeight(), i, 4);
            q3.a = dVar.b;
            y7 = new Y7(0, c0110b8);
            nh = dVar;
        } else {
            final C0303gn c0303gn = new C0303gn(oh != null ? oh.a() : new C0495m1(ImageReader.newInstance(size2.getWidth(), size2.getHeight(), i, 4)));
            y7 = new InterfaceC0863wa() { // from class: Z7
                @Override // defpackage.InterfaceC0863wa
                public final void accept(Object obj) {
                    Hp hp = (Hp) obj;
                    c0110b8.c(hp);
                    C0303gn c0303gn2 = c0303gn;
                    C0509mf.i("Pending request should be null", c0303gn2.b == null);
                    c0303gn2.b = hp;
                }
            };
            nh = c0303gn;
        }
        Surface surfaceA = nh.a();
        surfaceA.getClass();
        C0509mf.i("The surface is already set.", q3.b == null);
        q3.b = new Uh(surfaceA, q3.c, i);
        c0110b8.c = new e(nh);
        nh.h(new S2(8, c0110b8), C0505mb.E());
        q3.h.a = y7;
        final int i2 = 0;
        q3.i.a = new InterfaceC0863wa() { // from class: a8
            @Override // defpackage.InterfaceC0863wa
            public final void accept(Object obj) {
                switch (i2) {
                    case 0:
                        ((C0110b8) c0110b8).d((C0798uh) obj);
                        break;
                    default:
                        c cVar = (c) obj;
                        Qs qs2 = (Qs) c0110b8;
                        qs2.getClass();
                        Pv.a();
                        C0509mf.i(null, qs2.a != null);
                        Object obj2 = cVar.i().b().a.get(qs2.a.f);
                        obj2.getClass();
                        C0509mf.i(null, ((Integer) obj2).intValue() == ((Integer) qs2.a.g.get(0)).intValue());
                        qs2.b.a.accept(new C0177d4(qs2.a, cVar));
                        qs2.a = null;
                        break;
                }
            }
        };
        R3 r3 = new R3(new Uc(), new Uc(), i, q3.e);
        c0110b8.d = r3;
        final int i3 = 1;
        r3.a.a = new InterfaceC0863wa() { // from class: a8
            @Override // defpackage.InterfaceC0863wa
            public final void accept(Object obj) {
                switch (i3) {
                    case 0:
                        ((C0110b8) qs).d((C0798uh) obj);
                        break;
                    default:
                        c cVar = (c) obj;
                        Qs qs2 = (Qs) qs;
                        qs2.getClass();
                        Pv.a();
                        C0509mf.i(null, qs2.a != null);
                        Object obj2 = cVar.i().b().a.get(qs2.a.f);
                        obj2.getClass();
                        C0509mf.i(null, ((Integer) obj2).intValue() == ((Integer) qs2.a.g.get(0)).intValue());
                        qs2.b.a.accept(new C0177d4(qs2.a, cVar));
                        qs2.a = null;
                        break;
                }
            }
        };
        r3.b.a = new Y7(3, qs);
        C0141c4 c0141c4 = new C0141c4(new Uc(), r3.c, r3.d);
        qs.b = c0141c4;
        gp.b = c0141c4;
        c0141c4.a.a = new Y7(2, gp);
        gp.c = new Fp();
        gp.d = new C0511mh();
        gp.g = new Si();
        gp.e = new E4();
        gp.f = new Ti();
        gp.h = new Vi();
        if (c0141c4.b != 35) {
            return;
        }
        gp.i = new C0509mf();
    }
}
