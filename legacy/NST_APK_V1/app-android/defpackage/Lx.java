package defpackage;

import android.animation.LayoutTransition;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ViewGroupUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Lx {
    public static boolean a = true;

    public static Kx a(ViewGroup viewGroup) {
        Wx jx;
        if (Build.VERSION.SDK_INT >= 18) {
            return new C0646q8(viewGroup);
        }
        ViewGroup viewGroup2 = viewGroup;
        while (true) {
            jx = null;
            if (viewGroup2 == null) {
                viewGroup2 = null;
                break;
            }
            if (viewGroup2.getId() == 16908290 && (viewGroup2 instanceof ViewGroup)) {
                break;
            }
            if (viewGroup2.getParent() instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewGroup2.getParent();
            }
        }
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup2.getChildAt(i);
                if (childAt instanceof Wx.a) {
                    jx = ((Wx.a) childAt).e;
                }
            }
            jx = new Jx(viewGroup2.getContext(), viewGroup2, viewGroup);
        }
        return (Jx) jx;
    }

    public static void b(ViewGroup viewGroup, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            viewGroup.suppressLayout(z);
            return;
        }
        boolean z2 = false;
        if (i >= 18) {
            if (a) {
                try {
                    viewGroup.suppressLayout(z);
                    return;
                } catch (NoSuchMethodError unused) {
                    a = false;
                    return;
                }
            }
            return;
        }
        if (C0509mf.d == null) {
            Nx nx = new Nx();
            C0509mf.d = nx;
            nx.setAnimator(2, null);
            C0509mf.d.setAnimator(0, null);
            C0509mf.d.setAnimator(1, null);
            C0509mf.d.setAnimator(3, null);
            C0509mf.d.setAnimator(4, null);
        }
        if (z) {
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null) {
                if (layoutTransition.isRunning()) {
                    if (!C0509mf.h) {
                        try {
                            Method declaredMethod = LayoutTransition.class.getDeclaredMethod("cancel", null);
                            C0509mf.g = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException unused2) {
                        }
                        C0509mf.h = true;
                    }
                    Method method = C0509mf.g;
                    if (method != null) {
                        try {
                            method.invoke(layoutTransition, null);
                        } catch (IllegalAccessException | InvocationTargetException unused3) {
                        }
                    }
                }
                if (layoutTransition != C0509mf.d) {
                    viewGroup.setTag(2131296912, layoutTransition);
                }
            }
            viewGroup.setLayoutTransition(C0509mf.d);
            return;
        }
        viewGroup.setLayoutTransition(null);
        if (!C0509mf.f) {
            try {
                Field declaredField = ViewGroup.class.getDeclaredField("mLayoutSuppressed");
                C0509mf.e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused4) {
            }
            C0509mf.f = true;
        }
        Field field = C0509mf.e;
        if (field != null) {
            try {
                boolean z3 = field.getBoolean(viewGroup);
                if (z3) {
                    try {
                        C0509mf.e.setBoolean(viewGroup, false);
                    } catch (IllegalAccessException unused5) {
                    }
                }
                z2 = z3;
            } catch (IllegalAccessException unused6) {
            }
        }
        if (z2) {
            viewGroup.requestLayout();
        }
        LayoutTransition layoutTransition2 = (LayoutTransition) viewGroup.getTag(2131296912);
        if (layoutTransition2 != null) {
            viewGroup.setTag(2131296912, null);
            viewGroup.setLayoutTransition(layoutTransition2);
        }
    }
}
