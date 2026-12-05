package defpackage;

import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.media.AudioAttributes;
import android.os.Parcelable;
import android.util.Range;
import android.util.Size;
import android.util.SizeF;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class U {
    public static /* bridge */ /* synthetic */ AnimatedVectorDrawable e(Object obj) {
        return (AnimatedVectorDrawable) obj;
    }

    public static /* bridge */ /* synthetic */ AudioAttributes i(Parcelable parcelable) {
        return (AudioAttributes) parcelable;
    }

    public static /* bridge */ /* synthetic */ Range j(Object obj) {
        return (Range) obj;
    }

    public static /* bridge */ /* synthetic */ boolean t(Drawable drawable) {
        return drawable instanceof RippleDrawable;
    }

    public static /* bridge */ /* synthetic */ boolean v(Object obj) {
        return obj instanceof Size;
    }

    public static /* bridge */ /* synthetic */ boolean y(Object obj) {
        return obj instanceof SizeF;
    }
}
