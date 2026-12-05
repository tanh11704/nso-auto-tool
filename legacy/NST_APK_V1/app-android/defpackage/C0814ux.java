package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: ux, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VectorEnabledTintResources.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0814ux extends C0092ar {
    public static boolean c = false;
    public final WeakReference<Context> b;

    public C0814ux(Context context, Resources resources) {
        super(resources);
        this.b = new WeakReference<>(context);
    }

    public static boolean b() {
        return c && Build.VERSION.SDK_INT <= 20;
    }

    @Override // android.content.res.Resources
    public final Drawable getDrawable(int i) {
        Context context = this.b.get();
        if (context == null) {
            return a(i);
        }
        Xq xqD = Xq.d();
        synchronized (xqD) {
            try {
                Drawable drawableK = xqD.k(context, i);
                if (drawableK == null) {
                    drawableK = a(i);
                }
                if (drawableK == null) {
                    return null;
                }
                return xqD.n(context, i, false, drawableK);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
