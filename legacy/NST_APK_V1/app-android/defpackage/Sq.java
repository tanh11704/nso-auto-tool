package defpackage;

/* JADX INFO: compiled from: RequestWithCallback.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Sq implements InterfaceC0417jv {
    public final AbstractC0525mv a;
    public final AbstractC0525mv.a b;
    public C0607p5.a<Void> e;
    public C0607p5.a<Void> f;
    public Xj<Void> h;
    public boolean g = false;
    public final C0607p5.d c = C0607p5.a(new S2(20, this));
    public final C0607p5.d d = C0607p5.a(new R2(18, this));

    public Sq(AbstractC0525mv abstractC0525mv, AbstractC0525mv.a aVar) {
        this.a = abstractC0525mv;
        this.b = aVar;
    }

    public final void a() {
        C0509mf.i("The callback can only complete once.", !this.d.c.isDone());
        this.f.a(null);
    }
}
