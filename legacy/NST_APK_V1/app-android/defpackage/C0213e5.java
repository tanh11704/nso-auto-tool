package defpackage;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;

/* JADX INFO: renamed from: e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Bundle.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0213e5 {
    public static final void a(Bundle bundle, String str, Size size) {
        Bi.e("bundle", bundle);
        Bi.e("key", str);
        bundle.putSize(str, size);
    }

    public static final void b(Bundle bundle, String str, SizeF sizeF) {
        Bi.e("bundle", bundle);
        Bi.e("key", str);
        bundle.putSizeF(str, sizeF);
    }
}
