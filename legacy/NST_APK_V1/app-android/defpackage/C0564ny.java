package defpackage;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: renamed from: ny, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewUtilsApi22.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0564ny extends C0528my {
    public static boolean p = true;

    @Override // defpackage.C0509mf
    @SuppressLint({"NewApi"})
    public void C(View view, int i, int i2, int i3, int i4) {
        if (p) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                p = false;
            }
        }
    }
}
