package defpackage;

import android.animation.TypeEvaluator;
import com.arthenica.mobileffmpeg.Config;

/* JADX INFO: renamed from: g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArgbEvaluator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0283g3 implements TypeEvaluator {
    public static final C0283g3 a = new C0283g3();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        float f2 = ((iIntValue >> 24) & Config.RETURN_CODE_CANCEL) / 255.0f;
        float f3 = ((iIntValue >> 16) & Config.RETURN_CODE_CANCEL) / 255.0f;
        float f4 = ((iIntValue >> 8) & Config.RETURN_CODE_CANCEL) / 255.0f;
        float f5 = (iIntValue & Config.RETURN_CODE_CANCEL) / 255.0f;
        int iIntValue2 = ((Integer) obj2).intValue();
        float f6 = ((iIntValue2 >> 24) & Config.RETURN_CODE_CANCEL) / 255.0f;
        float f7 = ((iIntValue2 >> 16) & Config.RETURN_CODE_CANCEL) / 255.0f;
        float f8 = ((iIntValue2 >> 8) & Config.RETURN_CODE_CANCEL) / 255.0f;
        float f9 = (iIntValue2 & Config.RETURN_CODE_CANCEL) / 255.0f;
        float fPow = (float) Math.pow(f3, 2.2d);
        float fPow2 = (float) Math.pow(f4, 2.2d);
        float fPow3 = (float) Math.pow(f5, 2.2d);
        float fPow4 = (float) Math.pow(f7, 2.2d);
        float fPow5 = (float) Math.pow(f8, 2.2d);
        float fPow6 = (float) Math.pow(f9, 2.2d);
        float fL = V0.l(f6, f2, f, f2);
        float fL2 = V0.l(fPow4, fPow, f, fPow);
        float fL3 = V0.l(fPow5, fPow2, f, fPow2);
        float fL4 = V0.l(fPow6, fPow3, f, fPow3);
        float fPow7 = ((float) Math.pow(fL2, 0.45454545454545453d)) * 255.0f;
        float fPow8 = ((float) Math.pow(fL3, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(fL4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fL * 255.0f) << 24) | (Math.round(fPow8) << 8));
    }
}
