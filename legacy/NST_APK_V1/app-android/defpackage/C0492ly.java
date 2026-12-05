package defpackage;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: renamed from: ly, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewUtilsApi19.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0492ly extends C0509mf {
    public static boolean m = true;

    @Override // defpackage.C0509mf
    @SuppressLint({"NewApi"})
    public void E(View view, float f) {
        if (m) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                m = false;
            }
        }
        view.setAlpha(f);
    }

    @Override // defpackage.C0509mf
    @SuppressLint({"NewApi"})
    public float t(View view) {
        if (m) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                m = false;
            }
        }
        return view.getAlpha();
    }

    @Override // defpackage.C0509mf
    public final void k(View view) {
    }

    @Override // defpackage.C0509mf
    public final void z(View view) {
    }
}
