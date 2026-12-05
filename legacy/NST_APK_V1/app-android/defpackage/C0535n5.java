package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.google.android.material.datepicker.c;

/* JADX INFO: renamed from: n5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarStyle.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0535n5 {
    public final C0499m5 a;
    public final C0499m5 b;
    public final C0499m5 c;
    public final C0499m5 d;
    public final C0499m5 e;
    public final C0499m5 f;
    public final C0499m5 g;
    public final Paint h;

    public C0535n5(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Sk.c(2130969340, context, c.class.getCanonicalName()).data, C0628pq.m);
        this.a = C0499m5.a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.g = C0499m5.a(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
        this.b = C0499m5.a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.c = C0499m5.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        ColorStateList colorStateListB = C0515ml.b(context, typedArrayObtainStyledAttributes, 6);
        this.d = C0499m5.a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.e = C0499m5.a(context, typedArrayObtainStyledAttributes.getResourceId(7, 0));
        this.f = C0499m5.a(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(colorStateListB.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
