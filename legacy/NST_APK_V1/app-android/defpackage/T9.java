package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: ConcurrencyHelpers.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class T9 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
