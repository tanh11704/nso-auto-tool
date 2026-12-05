package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import com.arthenica.mobileffmpeg.Config;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: DrawableAlphaProperty.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Cc extends Property<Drawable, Integer> {
    public static final Cc b = new Cc();
    public final WeakHashMap<Drawable, Integer> a;

    public Cc() {
        super(Integer.class, "drawableAlphaCompat");
        this.a = new WeakHashMap<>();
    }

    @Override // android.util.Property
    public final Integer get(Drawable drawable) {
        Drawable drawable2 = drawable;
        if (Build.VERSION.SDK_INT >= 19) {
            return Integer.valueOf(drawable2.getAlpha());
        }
        WeakHashMap<Drawable, Integer> weakHashMap = this.a;
        return weakHashMap.containsKey(drawable2) ? weakHashMap.get(drawable2) : Integer.valueOf(Config.RETURN_CODE_CANCEL);
    }

    @Override // android.util.Property
    public final void set(Drawable drawable, Integer num) {
        Drawable drawable2 = drawable;
        Integer num2 = num;
        if (Build.VERSION.SDK_INT < 19) {
            this.a.put(drawable2, num2);
        }
        drawable2.setAlpha(num2.intValue());
    }
}
