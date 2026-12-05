package defpackage;

import android.media.Image;
import android.media.ImageWriter;
import android.view.Surface;

/* JADX INFO: compiled from: ImageWriterCompatApi23Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Rh {
    public static ImageWriter a(Surface surface) {
        return ImageWriter.newInstance(surface, 1);
    }

    public static void b(ImageWriter imageWriter, Image image) {
        imageWriter.queueInputImage(image);
    }
}
