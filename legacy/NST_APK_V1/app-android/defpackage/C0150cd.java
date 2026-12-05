package defpackage;

import android.content.Context;
import android.graphics.Color;
import com.arthenica.mobileffmpeg.Config;

/* JADX INFO: renamed from: cd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ElevationOverlayProvider.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0150cd {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public C0150cd(Context context) {
        boolean zB = Sk.b(context, 2130969003, false);
        int iH = Vi.h(context, 2130969002, 0);
        int iH2 = Vi.h(context, 2130969001, 0);
        int iH3 = Vi.h(context, 2130968869, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zB;
        this.b = iH;
        this.c = iH2;
        this.d = iH3;
        this.e = f2;
    }

    public final int a(int i, float f2) {
        int i2;
        if (!this.a || C0826v9.d(i, Config.RETURN_CODE_CANCEL) != this.d) {
            return i;
        }
        float f3 = this.e;
        float fMin = (f3 <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iM = Vi.m(C0826v9.d(i, Config.RETURN_CODE_CANCEL), this.b, fMin);
        if (fMin > 0.0f && (i2 = this.c) != 0) {
            iM = C0826v9.b(C0826v9.d(i2, f), iM);
        }
        return C0826v9.d(iM, iAlpha);
    }
}
