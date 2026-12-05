package defpackage;

/* JADX INFO: renamed from: ak, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Loader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0079ak<D> {
    public int a;
    public a<D> b;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public boolean f = false;

    /* JADX INFO: renamed from: ak$a */
    /* JADX INFO: compiled from: Loader.java */
    public interface a<D> {
    }

    public C0079ak(ActivityC0868wf activityC0868wf) {
        activityC0868wf.getApplicationContext();
    }

    public final void a() {
        AbstractC0820v3 abstractC0820v3 = (AbstractC0820v3) this;
        if (abstractC0820v3.h != null) {
            if (!abstractC0820v3.c) {
                abstractC0820v3.f = true;
            }
            if (abstractC0820v3.i != null) {
                abstractC0820v3.h.getClass();
                abstractC0820v3.h = null;
                return;
            }
            abstractC0820v3.h.getClass();
            AbstractC0820v3<D>.a aVar = abstractC0820v3.h;
            aVar.e.set(true);
            if (aVar.c.cancel(false)) {
                abstractC0820v3.i = abstractC0820v3.h;
            }
            abstractC0820v3.h = null;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        C0548ni.h(this, sb);
        sb.append(" id=");
        return P5.m(sb, this.a, "}");
    }
}
