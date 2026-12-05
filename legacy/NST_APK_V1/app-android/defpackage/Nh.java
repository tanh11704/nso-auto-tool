package defpackage;

import android.view.Surface;
import androidx.camera.core.c;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageReaderProxy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Nh {

    /* JADX INFO: compiled from: ImageReaderProxy.java */
    public interface a {
        void f(Nh nh);
    }

    Surface a();

    int b();

    int c();

    void close();

    c e();

    int f();

    void g();

    void h(a aVar, Executor executor);

    int i();

    c j();
}
