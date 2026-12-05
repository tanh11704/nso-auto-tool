package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: renamed from: vs, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ShapeAppearanceModel.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0845vs {
    public static final C0987zq m = new C0987zq(0.5f);
    public final C0548ni a;
    public final C0548ni b;
    public final C0548ni c;
    public final C0548ni d;
    public final La e;
    public final La f;
    public final La g;
    public final La h;
    public final Wc i;
    public final Wc j;
    public final Wc k;
    public final Wc l;

    public C0845vs(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
    }

    public static a a(Context context, int i, int i2, La la) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(C0628pq.w);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            La laC = c(typedArrayObtainStyledAttributes, 5, la);
            La laC2 = c(typedArrayObtainStyledAttributes, 8, laC);
            La laC3 = c(typedArrayObtainStyledAttributes, 9, laC);
            La laC4 = c(typedArrayObtainStyledAttributes, 7, laC);
            La laC5 = c(typedArrayObtainStyledAttributes, 6, laC);
            a aVar = new a();
            C0548ni c0548niM = C0509mf.m(i4);
            aVar.a = c0548niM;
            float fA = a.a(c0548niM);
            if (fA != -1.0f) {
                aVar.e = new C0457l(fA);
            }
            aVar.e = laC2;
            C0548ni c0548niM2 = C0509mf.m(i5);
            aVar.b = c0548niM2;
            float fA2 = a.a(c0548niM2);
            if (fA2 != -1.0f) {
                aVar.f = new C0457l(fA2);
            }
            aVar.f = laC3;
            C0548ni c0548niM3 = C0509mf.m(i6);
            aVar.c = c0548niM3;
            float fA3 = a.a(c0548niM3);
            if (fA3 != -1.0f) {
                aVar.g = new C0457l(fA3);
            }
            aVar.g = laC4;
            C0548ni c0548niM4 = C0509mf.m(i7);
            aVar.d = c0548niM4;
            float fA4 = a.a(c0548niM4);
            if (fA4 != -1.0f) {
                aVar.h = new C0457l(fA4);
            }
            aVar.h = laC5;
            return aVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static a b(Context context, AttributeSet attributeSet, int i, int i2) {
        C0457l c0457l = new C0457l(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0628pq.q, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, c0457l);
    }

    public static La c(TypedArray typedArray, int i, La la) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return la;
        }
        int i2 = typedValuePeekValue.type;
        if (i2 == 5) {
            return new C0457l(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i2 == 6 ? new C0987zq(typedValuePeekValue.getFraction(1.0f, 1.0f)) : la;
    }

    public final boolean d(RectF rectF) {
        boolean z = this.l.getClass().equals(Wc.class) && this.j.getClass().equals(Wc.class) && this.i.getClass().equals(Wc.class) && this.k.getClass().equals(Wc.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof C0736sr) && (this.a instanceof C0736sr) && (this.c instanceof C0736sr) && (this.d instanceof C0736sr));
    }

    /* JADX INFO: renamed from: vs$a */
    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public static final class a {
        public C0548ni a;
        public C0548ni b;
        public C0548ni c;
        public C0548ni d;
        public La e;
        public La f;
        public La g;
        public La h;
        public final Wc i;
        public final Wc j;
        public final Wc k;
        public final Wc l;

        public a() {
            this.a = new C0736sr();
            this.b = new C0736sr();
            this.c = new C0736sr();
            this.d = new C0736sr();
            this.e = new C0457l(0.0f);
            this.f = new C0457l(0.0f);
            this.g = new C0457l(0.0f);
            this.h = new C0457l(0.0f);
            this.i = new Wc();
            this.j = new Wc();
            this.k = new Wc();
            this.l = new Wc();
        }

        public static float a(C0548ni c0548ni) {
            if (c0548ni instanceof C0736sr) {
                return ((C0736sr) c0548ni).p;
            }
            if (c0548ni instanceof C0219eb) {
                return ((C0219eb) c0548ni).p;
            }
            return -1.0f;
        }

        public a(C0845vs c0845vs) {
            this.a = new C0736sr();
            this.b = new C0736sr();
            this.c = new C0736sr();
            this.d = new C0736sr();
            this.e = new C0457l(0.0f);
            this.f = new C0457l(0.0f);
            this.g = new C0457l(0.0f);
            this.h = new C0457l(0.0f);
            this.i = new Wc();
            this.j = new Wc();
            this.k = new Wc();
            this.l = new Wc();
            this.a = c0845vs.a;
            this.b = c0845vs.b;
            this.c = c0845vs.c;
            this.d = c0845vs.d;
            this.e = c0845vs.e;
            this.f = c0845vs.f;
            this.g = c0845vs.g;
            this.h = c0845vs.h;
            this.i = c0845vs.i;
            this.j = c0845vs.j;
            this.k = c0845vs.k;
            this.l = c0845vs.l;
        }
    }

    public C0845vs() {
        this.a = new C0736sr();
        this.b = new C0736sr();
        this.c = new C0736sr();
        this.d = new C0736sr();
        this.e = new C0457l(0.0f);
        this.f = new C0457l(0.0f);
        this.g = new C0457l(0.0f);
        this.h = new C0457l(0.0f);
        this.i = new Wc();
        this.j = new Wc();
        this.k = new Wc();
        this.l = new Wc();
    }
}
