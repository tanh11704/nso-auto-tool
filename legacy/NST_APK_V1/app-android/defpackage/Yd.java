package defpackage;

/* JADX INFO: compiled from: ExposureControl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Yd {
    public boolean b = false;
    public final Zd a = new Zd();

    public Yd(F5 f5) {
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        if (z) {
            return;
        }
        Zd zd = this.a;
        synchronized (zd.a) {
            zd.b = 0;
        }
    }
}
