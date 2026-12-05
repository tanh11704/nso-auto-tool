package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatImageHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0388j2 {
    public final ImageView a;
    public Uv b;
    public Uv c;
    public int d = 0;

    public C0388j2(ImageView imageView) {
        this.a = imageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        ColorStateList supportImageTintList;
        PorterDuff.Mode supportImageTintMode;
        ImageView imageView = this.a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            Fc.b(drawable);
        }
        if (drawable != null) {
            int i = Build.VERSION.SDK_INT;
            if (i <= 21 && i == 21) {
                if (this.c == null) {
                    this.c = new Uv();
                }
                Uv uv = this.c;
                uv.a = null;
                uv.d = false;
                uv.b = null;
                uv.c = false;
                if (i >= 21) {
                    supportImageTintList = Qh.a(imageView);
                } else {
                    supportImageTintList = imageView instanceof InterfaceC0134bw ? ((InterfaceC0134bw) imageView).getSupportImageTintList() : null;
                }
                if (supportImageTintList != null) {
                    uv.d = true;
                    uv.a = supportImageTintList;
                }
                if (i >= 21) {
                    supportImageTintMode = Qh.b(imageView);
                } else {
                    supportImageTintMode = imageView instanceof InterfaceC0134bw ? ((InterfaceC0134bw) imageView).getSupportImageTintMode() : null;
                }
                if (supportImageTintMode != null) {
                    uv.c = true;
                    uv.b = supportImageTintMode;
                }
                if (uv.d || uv.c) {
                    C0210e2.e(drawable, uv, imageView.getDrawableState());
                    return;
                }
            }
            Uv uv2 = this.b;
            if (uv2 != null) {
                C0210e2.e(drawable, uv2, imageView.getDrawableState());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(AttributeSet attributeSet, int i) {
        Drawable drawable;
        Drawable drawable2;
        int resourceId;
        ImageView imageView = this.a;
        Context context = imageView.getContext();
        int[] iArr = C0664qq.f;
        Wv wvE = Wv.e(context, attributeSet, iArr, i, 0);
        Fx.F(imageView, imageView.getContext(), iArr, attributeSet, wvE.b, i);
        try {
            Drawable drawable3 = imageView.getDrawable();
            TypedArray typedArray = wvE.b;
            if (drawable3 == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable3 = C0548ni.s(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable3);
            }
            if (drawable3 != null) {
                Fc.b(drawable3);
            }
            if (typedArray.hasValue(2)) {
                ColorStateList colorStateListA = wvE.a(2);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 21) {
                    Qh.c(imageView, colorStateListA);
                    if (i2 == 21 && (drawable2 = imageView.getDrawable()) != null && Qh.a(imageView) != null) {
                        if (drawable2.isStateful()) {
                            drawable2.setState(imageView.getDrawableState());
                        }
                        imageView.setImageDrawable(drawable2);
                    }
                } else if (imageView instanceof InterfaceC0134bw) {
                    ((InterfaceC0134bw) imageView).setSupportImageTintList(colorStateListA);
                }
            }
            if (typedArray.hasValue(3)) {
                PorterDuff.Mode modeD = Fc.d(typedArray.getInt(3, -1), null);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 21) {
                    Qh.d(imageView, modeD);
                    if (i3 == 21 && (drawable = imageView.getDrawable()) != null && Qh.a(imageView) != null) {
                        if (drawable.isStateful()) {
                            drawable.setState(imageView.getDrawableState());
                        }
                        imageView.setImageDrawable(drawable);
                    }
                } else if (imageView instanceof InterfaceC0134bw) {
                    ((InterfaceC0134bw) imageView).setSupportImageTintMode(modeD);
                }
            }
        } finally {
            wvE.f();
        }
    }

    public final void c(int i) {
        ImageView imageView = this.a;
        if (i != 0) {
            Drawable drawableS = C0548ni.s(imageView.getContext(), i);
            if (drawableS != null) {
                Fc.b(drawableS);
            }
            imageView.setImageDrawable(drawableS);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }
}
