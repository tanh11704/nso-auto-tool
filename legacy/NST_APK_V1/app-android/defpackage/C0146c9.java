package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: renamed from: c9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0146c9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0146c9(C0182d9 c0182d9, int i) {
        this.a = i;
        this.b = c0182d9;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                C0182d9 c0182d9 = (C0182d9) this.b;
                c0182d9.getClass();
                c0182d9.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                C0182d9 c0182d10 = (C0182d9) this.b;
                c0182d10.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CheckableImageButton checkableImageButton = c0182d10.d;
                checkableImageButton.setScaleX(fFloatValue);
                checkableImageButton.setScaleY(fFloatValue);
                break;
            default:
                ((View) Oy.this.d.getParent()).invalidate();
                break;
        }
    }

    public /* synthetic */ C0146c9(InterfaceC0278fy interfaceC0278fy, View view) {
        this.a = 2;
        this.b = interfaceC0278fy;
    }
}
