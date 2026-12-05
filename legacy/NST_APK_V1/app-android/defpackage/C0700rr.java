package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.view.Gravity;

/* JADX INFO: renamed from: rr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RoundedBitmapDrawableFactory.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0700rr extends AbstractC0665qr {
    public C0700rr(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // defpackage.AbstractC0665qr
    public final void a(int i, int i2, int i3, Rect rect, Rect rect2) {
        if (Build.VERSION.SDK_INT >= 17) {
            C0941yg.a.b(i, i2, i3, rect, rect2, 0);
        } else {
            Gravity.apply(i, i2, i3, rect, rect2);
        }
    }
}
