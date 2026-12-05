package defpackage;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: ImmediateSurface.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Uh extends Eb {
    public final Surface m;

    public Uh(Surface surface, Size size, int i) {
        super(size, i);
        this.m = surface;
    }

    @Override // defpackage.Eb
    public final Xj<Surface> f() {
        return C0797ug.c(this.m);
    }

    public Uh(Surface surface) {
        this.m = surface;
    }
}
