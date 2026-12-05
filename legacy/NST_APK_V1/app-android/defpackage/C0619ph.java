package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: ph, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageAnalysisConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0619ph implements InterfaceC0527mx<C0583oh>, Lh, Iv {
    public static final S3 F = W9.a.a(C0583oh.a.class, "camerax.core.imageAnalysis.backpressureStrategy");
    public static final S3 G = W9.a.a(Integer.TYPE, "camerax.core.imageAnalysis.imageQueueDepth");
    public static final S3 H = W9.a.a(Oh.class, "camerax.core.imageAnalysis.imageReaderProxyProvider");
    public static final S3 I = W9.a.a(C0583oh.d.class, "camerax.core.imageAnalysis.outputImageFormat");
    public static final S3 J = W9.a.a(Boolean.class, "camerax.core.imageAnalysis.onePixelShiftEnabled");
    public static final S3 K = W9.a.a(Boolean.class, "camerax.core.imageAnalysis.outputImageRotationEnabled");
    public final Zn E;

    public C0619ph(Zn zn) {
        this.E = zn;
    }

    @Override // defpackage.Lh
    public final /* synthetic */ ArrayList A() {
        return Kh.b(this);
    }

    @Override // defpackage.Lh
    public final Uq B() {
        int i = Kh.a;
        return (Uq) q(Lh.n, null);
    }

    @Override // defpackage.W9
    public final /* synthetic */ boolean C(W9.a aVar) {
        return V0.a(this, aVar);
    }

    @Override // defpackage.Lh
    public final Size D() {
        int i = Kh.a;
        return C0946yl.j(q(Lh.l, null));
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
    public final /* synthetic */ void G(J1 j1) {
        V0.c(this, j1);
    }

    @Override // defpackage.Lh
    public final Size H() {
        int i = Kh.a;
        return C0946yl.j(q(Lh.k, null));
    }

    @Override // defpackage.W9
    public final /* synthetic */ W9.b I(W9.a aVar) {
        return V0.e(this, aVar);
    }

    @Override // defpackage.Lh
    public final /* synthetic */ int J() {
        return Kh.a(this);
    }

    @Override // defpackage.W9
    public final /* synthetic */ Object a(W9.a aVar, W9.b bVar) {
        return V0.j(this, aVar, bVar);
    }

    @Override // defpackage.Lh
    public final /* synthetic */ int b() {
        return Kh.d(this);
    }

    @Override // defpackage.Lh
    public final Size c() {
        int i = Kh.a;
        return C0946yl.j(q(Lh.j, null));
    }

    @Override // defpackage.InterfaceC0527mx
    public final /* synthetic */ InterfaceC0563nx.b d() {
        return Wn.a(this);
    }

    @Override // defpackage.W9
    public final /* synthetic */ Set e(W9.a aVar) {
        return V0.f(this, aVar);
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
    public final /* synthetic */ Object j(W9.a aVar) {
        return V0.h(this, aVar);
    }

    @Override // defpackage.InterfaceC0527mx
    public final W7 k() {
        return (W7) q(InterfaceC0527mx.u, null);
    }

    @Override // defpackage.InterfaceC0561nv
    public final /* synthetic */ String l() {
        return Wn.e(this);
    }

    @Override // defpackage.Lh
    public final boolean m() {
        int i = Kh.a;
        return V0.a(this, Lh.f);
    }

    @Override // defpackage.Lh
    public final List n() {
        int i = Kh.a;
        return (List) q(Lh.m, null);
    }

    @Override // defpackage.Lh
    public final int o() {
        int i = Kh.a;
        return ((Integer) j(Lh.f)).intValue();
    }

    @Override // defpackage.Lh
    public final Uq p() {
        int i = Kh.a;
        return (Uq) j(Lh.n);
    }

    @Override // defpackage.W9
    public final /* synthetic */ Object q(W9.a aVar, Object obj) {
        return V0.i(this, aVar, obj);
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
        return 35;
    }

    @Override // defpackage.Lh
    public final /* synthetic */ int u() {
        return Kh.c(this);
    }

    @Override // defpackage.InterfaceC0527mx
    public final /* synthetic */ int v() {
        return Wn.c(this);
    }

    @Override // defpackage.W9
    public final /* synthetic */ Set w() {
        return V0.g(this);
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
