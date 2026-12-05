package defpackage;

import androidx.camera.core.b;
import androidx.camera.core.c;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SingleCloseImageProxy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Rs extends b {
    public final AtomicBoolean e;

    public Rs(c cVar) {
        super(cVar);
        this.e = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.b, java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.e.getAndSet(true)) {
            return;
        }
        super.close();
    }
}
