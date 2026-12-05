package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: iy, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0384iy {
    public static final C0509mf a;
    public static final a b;

    /* JADX INFO: renamed from: iy$a */
    /* JADX INFO: compiled from: ViewUtils.java */
    public class a extends Property<View, Float> {
        public a() {
            super(Float.class, "translationAlpha");
        }

        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(C0384iy.a.t(view));
        }

        @Override // android.util.Property
        public final void set(View view, Float f) {
            float fFloatValue = f.floatValue();
            C0384iy.a.E(view, fFloatValue);
        }
    }

    /* JADX INFO: renamed from: iy$b */
    /* JADX INFO: compiled from: ViewUtils.java */
    public class b extends Property<View, Rect> {
        public b() {
            super(Rect.class, "clipBounds");
        }

        @Override // android.util.Property
        public final Rect get(View view) {
            View view2 = view;
            AtomicInteger atomicInteger = Fx.a;
            if (Build.VERSION.SDK_INT >= 18) {
                return Fx.f.a(view2);
            }
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, Rect rect) {
            View view2 = view;
            Rect rect2 = rect;
            AtomicInteger atomicInteger = Fx.a;
            if (Build.VERSION.SDK_INT >= 18) {
                Fx.f.c(view2, rect2);
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new C0636py();
        } else if (i >= 23) {
            a = new C0600oy();
        } else if (i >= 22) {
            a = new C0564ny();
        } else if (i >= 21) {
            a = new C0528my();
        } else if (i >= 19) {
            a = new C0492ly();
        } else {
            a = new C0509mf();
        }
        b = new a();
        new b();
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        a.C(view, i, i2, i3, i4);
    }
}
