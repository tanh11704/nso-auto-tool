package defpackage;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: renamed from: d5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Bundle.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0178d5 {
    public static final void a(Bundle bundle, String str, IBinder iBinder) {
        Bi.e("bundle", bundle);
        Bi.e("key", str);
        bundle.putBinder(str, iBinder);
    }
}
