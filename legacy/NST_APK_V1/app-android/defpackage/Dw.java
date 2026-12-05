package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: TransitionUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Dw {
    public static final boolean a;
    public static final boolean b;
    public static final boolean c;

    static {
        int i = Build.VERSION.SDK_INT;
        a = i >= 19;
        b = i >= 18;
        c = i >= 28;
    }
}
