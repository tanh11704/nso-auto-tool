package defpackage;

/* JADX INFO: renamed from: tp, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PreviewStreamStateObserver.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0770tp implements InterfaceC0912xn.a<InterfaceC0573o7.a> {
    public final InterfaceC0537n7 a;
    public final Em<C0914xp.f> b;
    public C0914xp.f c;
    public final AbstractC0950yp d;
    public C0761tg e;
    public boolean f = false;

    public C0770tp(InterfaceC0537n7 interfaceC0537n7, Em<C0914xp.f> em, AbstractC0950yp abstractC0950yp) {
        this.a = interfaceC0537n7;
        this.b = em;
        this.d = abstractC0950yp;
        synchronized (this) {
            this.c = em.d();
        }
    }

    public final void a(C0914xp.f fVar) {
        synchronized (this) {
            try {
                if (this.c.equals(fVar)) {
                    return;
                }
                this.c = fVar;
                fVar.toString();
                C0622pk.a("StreamStateObserver");
                this.b.k(fVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
