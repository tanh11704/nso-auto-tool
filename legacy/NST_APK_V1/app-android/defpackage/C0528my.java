package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: renamed from: my, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewUtilsApi21.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0528my extends C0492ly {
    public static boolean n = true;
    public static boolean o = true;

    @Override // defpackage.C0509mf
    @SuppressLint({"NewApi"})
    public void G(View view, Matrix matrix) {
        if (n) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                n = false;
            }
        }
    }

    @Override // defpackage.C0509mf
    @SuppressLint({"NewApi"})
    public void H(View view, Matrix matrix) {
        if (o) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                o = false;
            }
        }
    }
}
