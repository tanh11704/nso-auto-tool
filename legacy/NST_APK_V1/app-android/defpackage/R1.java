package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: AppCompatCompoundButtonHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class R1 {
    public final CompoundButton a;
    public ColorStateList b = null;
    public PorterDuff.Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public R1(CompoundButton compoundButton) {
        this.a = compoundButton;
    }

    public final void a() {
        CompoundButton compoundButton = this.a;
        Drawable drawableA = Q9.a(compoundButton);
        if (drawableA != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = Dc.j(drawableA).mutate();
                if (this.d) {
                    Dc.h(drawableMutate, this.b);
                }
                if (this.e) {
                    Dc.i(drawableMutate, this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = this.a;
        Context context = compoundButton.getContext();
        int[] iArr = C0664qq.m;
        Wv wvE = Wv.e(context, attributeSet, iArr, i, 0);
        TypedArray typedArray = wvE.b;
        Fx.F(compoundButton, compoundButton.getContext(), iArr, attributeSet, wvE.b, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(C0548ni.s(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(C0548ni.s(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(C0548ni.s(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                Q9.b(compoundButton, wvE.a(2));
            }
            if (typedArray.hasValue(3)) {
                PorterDuff.Mode modeD = Fc.d(typedArray.getInt(3, -1), null);
                if (Build.VERSION.SDK_INT >= 21) {
                    Q9.a.d(compoundButton, modeD);
                } else if (compoundButton instanceof Zv) {
                    ((Zv) compoundButton).setSupportButtonTintMode(modeD);
                }
            }
        } finally {
            wvE.f();
        }
    }
}
