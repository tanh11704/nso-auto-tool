package defpackage;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: renamed from: py, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewUtilsApi29.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0636py extends C0600oy {
    @Override // defpackage.C0564ny, defpackage.C0509mf
    public final void C(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.C0492ly, defpackage.C0509mf
    public final void E(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // defpackage.C0600oy, defpackage.C0509mf
    public final void F(int i, View view) {
        view.setTransitionVisibility(i);
    }

    @Override // defpackage.C0528my, defpackage.C0509mf
    public final void G(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // defpackage.C0528my, defpackage.C0509mf
    public final void H(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    @Override // defpackage.C0492ly, defpackage.C0509mf
    public final float t(View view) {
        return view.getTransitionAlpha();
    }
}
