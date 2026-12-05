package defpackage;

/* JADX INFO: renamed from: lw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TorchControl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0490lw {
    public final F5 a;
    public final Em<Integer> b = new Em<>(0);
    public final boolean c;
    public boolean d;
    public C0607p5.a<Void> e;
    public boolean f;

    public C0490lw(F5 f5, K6 k6) {
        this.a = f5;
        this.c = Fe.a(new S2(4, k6));
        f5.h(new C0894x5(1, this));
    }

    public final void a(C0607p5.a<Void> aVar, boolean z) {
        if (!this.c) {
            if (aVar != null) {
                aVar.b(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        boolean z2 = this.d;
        Em<Integer> em = this.b;
        if (!z2) {
            if (Pv.b()) {
                em.j(0);
            } else {
                em.k(0);
            }
            if (aVar != null) {
                aVar.b(new Q6("Camera is not active."));
                return;
            }
            return;
        }
        this.f = z;
        this.a.j(z);
        Integer numValueOf = Integer.valueOf(z ? 1 : 0);
        if (Pv.b()) {
            em.j(numValueOf);
        } else {
            em.k(numValueOf);
        }
        C0607p5.a<Void> aVar2 = this.e;
        if (aVar2 != null) {
            aVar2.b(new Q6("There is a new enableTorch being set"));
        }
        this.e = aVar;
    }
}
