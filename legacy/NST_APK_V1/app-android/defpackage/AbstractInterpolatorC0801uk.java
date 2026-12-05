package defpackage;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: uk, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LookupTableInterpolator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractInterpolatorC0801uk implements Interpolator {
    public final float[] a;
    public final float b;

    public AbstractInterpolatorC0801uk(float[] fArr) {
        this.a = fArr;
        this.b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.a;
        int iMin = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.b;
        float f3 = (f - (iMin * f2)) / f2;
        float f4 = fArr[iMin];
        return V0.l(fArr[iMin + 1], f4, f3, f4);
    }
}
