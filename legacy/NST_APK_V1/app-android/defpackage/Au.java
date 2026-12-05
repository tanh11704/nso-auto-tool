package defpackage;

import android.util.Size;
import android.view.Surface;
import java.io.Closeable;

/* JADX INFO: compiled from: SurfaceOutput.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Au extends Closeable {

    /* JADX INFO: compiled from: SurfaceOutput.java */
    public static abstract class a {
        public abstract int a();

        public abstract Au b();
    }

    int getFormat();

    Size getSize();

    void k(float[] fArr, float[] fArr2);

    Surface w(Jg jg, E7 e7);
}
