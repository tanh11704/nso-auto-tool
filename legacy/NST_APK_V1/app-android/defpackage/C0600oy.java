package defpackage;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: oy, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewUtilsApi23.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0600oy extends C0564ny {
    public static boolean q = true;

    @Override // defpackage.C0509mf
    @SuppressLint({"NewApi"})
    public void F(int i, View view) {
        if (Build.VERSION.SDK_INT == 28) {
            super.F(i, view);
        } else if (q) {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                q = false;
            }
        }
    }
}
