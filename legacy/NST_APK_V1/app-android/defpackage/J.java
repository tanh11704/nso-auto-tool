package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: AccessibilityClickableSpanCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class J extends ClickableSpan {
    public final int a;
    public final C0494m0 b;
    public final int c;

    public J(int i, C0494m0 c0494m0, int i2) {
        this.a = i;
        this.b = c0494m0;
        this.c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.a);
        int i = Build.VERSION.SDK_INT;
        C0494m0 c0494m0 = this.b;
        if (i >= 16) {
            c0494m0.a.performAction(this.c, bundle);
        } else {
            c0494m0.getClass();
        }
    }
}
