package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ky, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0456ky {
    public static final Method a;
    public static final boolean b;

    static {
        int i = Build.VERSION.SDK_INT;
        b = i >= 27;
        if (i >= 18) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                a = declaredMethod;
                if (declaredMethod.isAccessible()) {
                    return;
                }
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
        }
    }

    public static boolean a(View view) {
        return Fx.k(view) == 1;
    }
}
