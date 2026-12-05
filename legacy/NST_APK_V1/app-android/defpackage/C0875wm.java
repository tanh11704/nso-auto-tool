package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Path;
import android.os.Build;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: wm, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MotionUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0875wm {
    public static float a(int i, String[] strArr) {
        float f = Float.parseFloat(strArr[i]);
        if (f >= 0.0f && f <= 1.0f) {
            return f;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f);
    }

    public static boolean b(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static int c(Context context, int i, int i2) {
        TypedValue typedValueA = Sk.a(context, i);
        return (typedValueA == null || typedValueA.type != 16) ? i2 : typedValueA.data;
    }

    public static TimeInterpolator d(Context context, int i, Interpolator interpolator) {
        TimeInterpolator timeInterpolatorC;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!b(strValueOf, "cubic-bezier") && !b(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (b(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length != 4) {
                throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
            }
            float fA = a(0, strArrSplit);
            float fA2 = a(1, strArrSplit);
            float fA3 = a(2, strArrSplit);
            float fA4 = a(3, strArrSplit);
            if (Build.VERSION.SDK_INT >= 21) {
                timeInterpolatorC = C0769to.b(fA, fA2, fA3, fA4);
            } else {
                Path path = new Path();
                path.moveTo(0.0f, 0.0f);
                path.cubicTo(fA, fA2, fA3, fA4, 1.0f, 1.0f);
                timeInterpolatorC = new InterpolatorC0733so(path);
            }
        } else {
            if (!b(strValueOf, "path")) {
                throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
            }
            Path pathD = C0841vo.d(strValueOf.substring(5, strValueOf.length() - 1));
            timeInterpolatorC = Build.VERSION.SDK_INT >= 21 ? C0769to.c(pathD) : new InterpolatorC0733so(pathD);
        }
        return timeInterpolatorC;
    }
}
