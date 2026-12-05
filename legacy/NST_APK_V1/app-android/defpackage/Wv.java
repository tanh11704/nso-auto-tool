package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: compiled from: TintTypedArray.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Wv {
    public final Context a;
    public final TypedArray b;
    public TypedValue c;

    public Wv(Context context, TypedArray typedArray) {
        this.a = context;
        this.b = typedArray;
    }

    public static Wv e(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new Wv(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public final ColorStateList a(int i) {
        int resourceId;
        ColorStateList colorStateListC;
        TypedArray typedArray = this.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListC = Da.c(this.a, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListC;
    }

    public final Drawable b(int i) {
        int resourceId;
        TypedArray typedArray = this.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : C0548ni.s(this.a, resourceId);
    }

    public final Drawable c(int i) {
        int resourceId;
        Drawable drawableG;
        if (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0) {
            return null;
        }
        C0210e2 c0210e2A = C0210e2.a();
        Context context = this.a;
        synchronized (c0210e2A) {
            drawableG = c0210e2A.a.g(context, resourceId, true);
        }
        return drawableG;
    }

    public final Typeface d(int i, int i2, C0855w2.a aVar) {
        int resourceId = this.b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        ThreadLocal<TypedValue> threadLocal = Yq.a;
        Context context = this.a;
        if (context.isRestricted()) {
            return null;
        }
        return Yq.d(context, resourceId, typedValue, i2, aVar, true, false);
    }

    public final void f() {
        this.b.recycle();
    }
}
