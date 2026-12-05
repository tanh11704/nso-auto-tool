package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TintResources.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Vv extends C0092ar {
    public final WeakReference<Context> b;

    public Vv(Context context, Resources resources) {
        super(resources);
        this.b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public final Drawable getDrawable(int i) {
        Drawable drawableA = a(i);
        Context context = this.b.get();
        if (drawableA != null && context != null) {
            Xq.d().o(context, i, drawableA);
        }
        return drawableA;
    }
}
