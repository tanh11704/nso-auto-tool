package defpackage;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Gu extends Eb {
    public final /* synthetic */ Iu m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gu(Iu iu, Size size) {
        super(size, 34);
        this.m = iu;
    }

    @Override // defpackage.Eb
    public final Xj<Surface> f() {
        return this.m.d;
    }
}
