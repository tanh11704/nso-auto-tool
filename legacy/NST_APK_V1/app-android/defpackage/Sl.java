package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: MeteringRepeatingSession.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Sl {
    public Uh a;
    public C0414js b;
    public final b c;
    public final Size d;
    public final c e;

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    public class a implements InterfaceC0725sg<Void> {
        public final /* synthetic */ Surface b;
        public final /* synthetic */ SurfaceTexture c;

        public a(Surface surface, SurfaceTexture surfaceTexture) {
            this.b = surface;
            this.c = surfaceTexture;
        }

        @Override // defpackage.InterfaceC0725sg
        public final void a(Throwable th) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
        }

        @Override // defpackage.InterfaceC0725sg
        public final void onSuccess(Void r1) {
            this.b.release();
            this.c.release();
        }
    }

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    public static class b implements InterfaceC0527mx<AbstractC0455kx> {
        public final Hm E;

        public b() {
            Hm hmL = Hm.L();
            hmL.O(InterfaceC0527mx.v, new C0392j6());
            this.E = hmL;
        }

        @Override // defpackage.W9
        public final boolean C(W9.a aVar) {
            return ((Zn) r()).C(aVar);
        }

        @Override // defpackage.InterfaceC0561nv
        public final /* synthetic */ String E(String str) {
            return Wn.d(this, str);
        }

        @Override // defpackage.InterfaceC0527mx
        public final /* synthetic */ boolean F() {
            return Wn.g(this);
        }

        @Override // defpackage.W9
        public final void G(J1 j1) {
            this.E.G(j1);
        }

        @Override // defpackage.W9
        public final W9.b I(W9.a aVar) {
            return ((Zn) r()).I(aVar);
        }

        @Override // defpackage.W9
        public final Object a(W9.a aVar, W9.b bVar) {
            return ((Zn) r()).a(aVar, bVar);
        }

        @Override // defpackage.InterfaceC0527mx
        public final InterfaceC0563nx.b d() {
            return InterfaceC0563nx.b.METERING_REPEATING;
        }

        @Override // defpackage.W9
        public final Set e(W9.a aVar) {
            return ((Zn) r()).e(aVar);
        }

        @Override // defpackage.InterfaceC0527mx
        public final C0932y7 f() {
            return (C0932y7) q(InterfaceC0527mx.y, null);
        }

        @Override // defpackage.InterfaceC0527mx
        public final /* synthetic */ boolean g() {
            return Wn.f(this);
        }

        @Override // defpackage.InterfaceC0599ox
        public final AbstractC0455kx.a h() {
            return (AbstractC0455kx.a) q(InterfaceC0599ox.D, null);
        }

        @Override // defpackage.Fh
        public final /* synthetic */ Nc i() {
            return V0.d(this);
        }

        @Override // defpackage.W9
        public final Object j(W9.a aVar) {
            return ((Zn) r()).j(aVar);
        }

        @Override // defpackage.InterfaceC0527mx
        public final W7 k() {
            return (W7) q(InterfaceC0527mx.u, null);
        }

        @Override // defpackage.InterfaceC0561nv
        public final /* synthetic */ String l() {
            return Wn.e(this);
        }

        @Override // defpackage.W9
        public final Object q(W9.a aVar, Object obj) {
            return ((Zn) r()).q(aVar, obj);
        }

        @Override // defpackage.InterfaceC0771tq
        public final W9 r() {
            return this.E;
        }

        @Override // defpackage.InterfaceC0527mx
        public final Range s() {
            return U.j(q(InterfaceC0527mx.z, null));
        }

        @Override // defpackage.Fh
        public final int t() {
            return ((Integer) j(Fh.d)).intValue();
        }

        @Override // defpackage.InterfaceC0527mx
        public final /* synthetic */ int v() {
            return Wn.c(this);
        }

        @Override // defpackage.W9
        public final Set w() {
            return ((Zn) r()).w();
        }

        @Override // defpackage.InterfaceC0527mx
        public final C0414js x() {
            return (C0414js) q(InterfaceC0527mx.t, null);
        }

        @Override // defpackage.InterfaceC0527mx
        public final /* synthetic */ int y() {
            return Wn.b(this);
        }

        @Override // defpackage.InterfaceC0527mx
        public final C0414js.d z() {
            return (C0414js.d) q(InterfaceC0527mx.v, null);
        }
    }

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    public interface c {
    }

    public Sl(K6 k6, C0829vc c0829vc, S2 s2) {
        Size size;
        C0703ru c0703ru = new C0703ru();
        this.c = new b();
        this.e = s2;
        Size[] sizeArrB = k6.b().b(34);
        if (sizeArrB == null) {
            C0622pk.b("MeteringRepeating", "Can not get output size list.");
            size = new Size(0, 0);
        } else {
            if (c0703ru.a != null && "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL)) {
                ArrayList arrayList = new ArrayList();
                for (Size size2 : sizeArrB) {
                    if (C0703ru.c.compare(size2, C0703ru.b) >= 0) {
                        arrayList.add(size2);
                    }
                }
                sizeArrB = (Size[]) arrayList.toArray(new Size[0]);
            }
            List listAsList = Arrays.asList(sizeArrB);
            Collections.sort(listAsList, new Comparator() { // from class: Rl
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Size size3 = (Size) obj;
                    Size size4 = (Size) obj2;
                    return Long.signum((((long) size3.getWidth()) * ((long) size3.getHeight())) - (((long) size4.getWidth()) * ((long) size4.getHeight())));
                }
            });
            Size sizeD = c0829vc.d();
            long jMin = Math.min(((long) sizeD.getWidth()) * ((long) sizeD.getHeight()), 307200L);
            int length = sizeArrB.length;
            Size size3 = null;
            int i = 0;
            while (i < length) {
                Size size4 = sizeArrB[i];
                long width = ((long) size4.getWidth()) * ((long) size4.getHeight());
                if (width == jMin) {
                    size = size4;
                } else if (width <= jMin) {
                    i++;
                    size3 = size4;
                } else if (size3 != null) {
                    size = size3;
                }
            }
            size = (Size) listAsList.get(0);
        }
        this.d = size;
        V0.u(size);
        C0622pk.a("MeteringRepeating");
        this.b = a();
    }

    public final C0414js a() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.d.getWidth(), this.d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        C0414js.b bVarD = C0414js.b.d(this.c, this.d);
        bVarD.b.c = 1;
        Uh uh = new Uh(surface);
        this.a = uh;
        Xj xjD = C0797ug.d(uh.e);
        a aVar = new a(surface, surfaceTexture);
        xjD.a(new C0797ug.b(xjD, aVar), C0505mb.p());
        bVarD.b(this.a, Nc.d);
        bVarD.e.add(new C0414js.c() { // from class: Ql
            @Override // defpackage.C0414js.c
            public final void a() {
                Sl sl = this.a;
                sl.b = sl.a();
                Sl.c cVar = sl.e;
                if (cVar != null) {
                    O5 o5 = (O5) ((S2) cVar).c;
                    o5.getClass();
                    try {
                        if (((Boolean) C0607p5.a(new R2(4, o5)).c.get()).booleanValue()) {
                            Sl sl2 = o5.r;
                            o5.c.execute(new M5(o5, O5.u(sl2), sl2.b, sl2.c, 0));
                        }
                    } catch (InterruptedException | ExecutionException e) {
                        throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e);
                    }
                }
            }
        });
        return bVarD.c();
    }
}
