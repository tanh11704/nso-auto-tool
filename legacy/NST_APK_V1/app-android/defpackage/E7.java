package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.io.IOException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class E7 implements InterfaceC0863wa {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ E7(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.InterfaceC0863wa
    public final void accept(Object obj) throws IOException {
        switch (this.a) {
            case 0:
                ((Surface) this.b).release();
                ((SurfaceTexture) this.c).release();
                break;
            default:
                Cb cb = (Cb) this.b;
                cb.getClass();
                Au au = (Au) this.c;
                au.close();
                Surface surface = (Surface) cb.h.remove(au);
                if (surface != null) {
                    Xn xn = cb.a;
                    xn.d(true);
                    xn.c();
                    xn.r(surface, true);
                }
                break;
        }
    }
}
