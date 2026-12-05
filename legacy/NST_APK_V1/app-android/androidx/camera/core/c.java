package androidx.camera.core;

import android.annotation.SuppressLint;
import android.media.Image;
import defpackage.Eh;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ImageProxy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface c extends AutoCloseable {

    /* JADX INFO: compiled from: ImageProxy.java */
    public interface a {
        int a();

        int b();

        ByteBuffer c();
    }

    int b();

    int c();

    @SuppressLint({"ArrayReturn"})
    a[] f();

    int getFormat();

    Eh i();

    Image s();
}
