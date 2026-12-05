package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;

/* JADX INFO: renamed from: kr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RippleUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0449kr {
    public static final boolean a;
    public static final int[] b;
    public static final String c;

    /* JADX INFO: renamed from: kr$a */
    /* JADX INFO: compiled from: RippleUtils.java */
    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static Drawable b(Context context, int i) {
            ColorStateList colorStateListC;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            InsetDrawable insetDrawable = new InsetDrawable((Drawable) gradientDrawable, i, i, i, i);
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(0);
            TypedValue typedValueA = Sk.a(context, 2130968829);
            if (typedValueA != null) {
                int i2 = typedValueA.resourceId;
                colorStateListC = i2 != 0 ? Da.c(context, i2) : ColorStateList.valueOf(typedValueA.data);
            } else {
                colorStateListC = null;
            }
            if (colorStateListC != null) {
                colorStateListValueOf = colorStateListC;
            }
            return new RippleDrawable(colorStateListValueOf, null, insetDrawable);
        }
    }

    static {
        a = Build.VERSION.SDK_INT >= 21;
        b = new int[]{R.attr.state_enabled, R.attr.state_pressed};
        c = C0449kr.class.getSimpleName();
    }

    public static ColorStateList a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 22 && i <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(b, 0)) != 0) {
            Log.w(c, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    public static boolean b(int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i : iArr) {
            if (i == 16842910) {
                z = true;
            } else if (i == 16842908 || i == 16842919 || i == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }
}
