package defpackage;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* JADX INFO: compiled from: CircularRevealWidget.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface U8 {

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class a implements TypeEvaluator<d> {
        public static final a b = new a();
        public final d a = new d();

        @Override // android.animation.TypeEvaluator
        public final d evaluate(float f, d dVar, d dVar2) {
            d dVar3 = dVar;
            d dVar4 = dVar2;
            float f2 = dVar3.a;
            float f3 = 1.0f - f;
            float f4 = (dVar4.a * f) + (f2 * f3);
            float f5 = dVar3.b;
            float f6 = (dVar4.b * f) + (f5 * f3);
            float f7 = dVar3.c;
            float f8 = (f * dVar4.c) + (f3 * f7);
            d dVar5 = this.a;
            dVar5.a = f4;
            dVar5.b = f6;
            dVar5.c = f8;
            return dVar5;
        }
    }

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class b extends Property<U8, d> {
        public static final b a = new b();

        public b() {
            super(d.class, "circularReveal");
        }

        @Override // android.util.Property
        public final d get(U8 u8) {
            return u8.getRevealInfo();
        }

        @Override // android.util.Property
        public final void set(U8 u8, d dVar) {
            u8.setRevealInfo(dVar);
        }
    }

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class c extends Property<U8, Integer> {
        public static final c a = new c();

        public c() {
            super(Integer.class, "circularRevealScrimColor");
        }

        @Override // android.util.Property
        public final Integer get(U8 u8) {
            return Integer.valueOf(u8.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public final void set(U8 u8, Integer num) {
            u8.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class d {
        public float a;
        public float b;
        public float c;

        public d() {
        }

        public d(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    d getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(d dVar);
}
