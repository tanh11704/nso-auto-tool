package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.widget.TextView;

/* JADX INFO: renamed from: m5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarItemStyle.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0499m5 {
    public final Rect a;
    public final ColorStateList b;
    public final ColorStateList c;
    public final ColorStateList d;
    public final int e;
    public final C0845vs f;

    public C0499m5(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, C0845vs c0845vs, Rect rect) {
        C0509mf.f(rect.left);
        C0509mf.f(rect.top);
        C0509mf.f(rect.right);
        C0509mf.f(rect.bottom);
        this.a = rect;
        this.b = colorStateList2;
        this.c = colorStateList;
        this.d = colorStateList3;
        this.e = i;
        this.f = c0845vs;
    }

    public static C0499m5 a(Context context, int i) {
        C0509mf.c("Cannot create a CalendarItemStyle with a styleResId of 0", i != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C0628pq.n);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListB = C0515ml.b(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListB2 = C0515ml.b(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListB3 = C0515ml.b(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        C0845vs c0845vs = new C0845vs(C0845vs.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new C0457l(0)));
        typedArrayObtainStyledAttributes.recycle();
        return new C0499m5(colorStateListB, colorStateListB2, colorStateListB3, dimensionPixelSize, c0845vs, rect);
    }

    public final void b(TextView textView) {
        C0551nl c0551nl = new C0551nl();
        C0551nl c0551nl2 = new C0551nl();
        C0845vs c0845vs = this.f;
        c0551nl.setShapeAppearanceModel(c0845vs);
        c0551nl2.setShapeAppearanceModel(c0845vs);
        c0551nl.l(this.c);
        c0551nl.b.k = this.e;
        c0551nl.invalidateSelf();
        C0551nl.b bVar = c0551nl.b;
        ColorStateList colorStateList = bVar.d;
        ColorStateList colorStateList2 = this.d;
        if (colorStateList != colorStateList2) {
            bVar.d = colorStateList2;
            c0551nl.onStateChange(c0551nl.getState());
        }
        ColorStateList colorStateList3 = this.b;
        textView.setTextColor(colorStateList3);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(colorStateList3.withAlpha(30), c0551nl, c0551nl2) : c0551nl;
        Rect rect = this.a;
        Fx.J(textView, new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
