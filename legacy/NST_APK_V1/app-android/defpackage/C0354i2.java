package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;

/* JADX INFO: renamed from: i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatImageButton.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0354i2 extends ImageButton implements Xv, InterfaceC0134bw {
    public final M1 b;
    public final C0388j2 c;
    public boolean d;

    public C0354i2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969156);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        M1 m1 = this.b;
        if (m1 != null) {
            m1.a();
        }
        C0388j2 c0388j2 = this.c;
        if (c0388j2 != null) {
            c0388j2.a();
        }
    }

    @Override // defpackage.Xv
    public ColorStateList getSupportBackgroundTintList() {
        M1 m1 = this.b;
        if (m1 != null) {
            return m1.b();
        }
        return null;
    }

    @Override // defpackage.Xv
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        M1 m1 = this.b;
        if (m1 != null) {
            return m1.c();
        }
        return null;
    }

    @Override // defpackage.InterfaceC0134bw
    public ColorStateList getSupportImageTintList() {
        Uv uv;
        C0388j2 c0388j2 = this.c;
        if (c0388j2 == null || (uv = c0388j2.b) == null) {
            return null;
        }
        return uv.a;
    }

    @Override // defpackage.InterfaceC0134bw
    public PorterDuff.Mode getSupportImageTintMode() {
        Uv uv;
        C0388j2 c0388j2 = this.c;
        if (c0388j2 == null || (uv = c0388j2.b) == null) {
            return null;
        }
        return uv.b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return (Build.VERSION.SDK_INT < 21 || !U.t(this.c.a.getBackground())) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        M1 m1 = this.b;
        if (m1 != null) {
            m1.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        M1 m1 = this.b;
        if (m1 != null) {
            m1.f(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0388j2 c0388j2 = this.c;
        if (c0388j2 != null) {
            c0388j2.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0388j2 c0388j2 = this.c;
        if (c0388j2 != null && drawable != null && !this.d) {
            c0388j2.d = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c0388j2 != null) {
            c0388j2.a();
            if (this.d) {
                return;
            }
            ImageView imageView = c0388j2.a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c0388j2.d);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.d = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.c.c(i);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0388j2 c0388j2 = this.c;
        if (c0388j2 != null) {
            c0388j2.a();
        }
    }

    @Override // defpackage.Xv
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        M1 m1 = this.b;
        if (m1 != null) {
            m1.h(colorStateList);
        }
    }

    @Override // defpackage.Xv
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        M1 m1 = this.b;
        if (m1 != null) {
            m1.i(mode);
        }
    }

    @Override // defpackage.InterfaceC0134bw
    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0388j2 c0388j2 = this.c;
        if (c0388j2 != null) {
            if (c0388j2.b == null) {
                c0388j2.b = new Uv();
            }
            Uv uv = c0388j2.b;
            uv.a = colorStateList;
            uv.d = true;
            c0388j2.a();
        }
    }

    @Override // defpackage.InterfaceC0134bw
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0388j2 c0388j2 = this.c;
        if (c0388j2 != null) {
            if (c0388j2.b == null) {
                c0388j2.b = new Uv();
            }
            Uv uv = c0388j2.b;
            uv.b = mode;
            uv.c = true;
            c0388j2.a();
        }
    }

    public C0354i2(Context context, AttributeSet attributeSet, int i) {
        super(Tv.a(context), attributeSet, i);
        this.d = false;
        Gv.a(getContext(), this);
        M1 m1 = new M1(this);
        this.b = m1;
        m1.d(attributeSet, i);
        C0388j2 c0388j2 = new C0388j2(this);
        this.c = c0388j2;
        c0388j2.b(attributeSet, i);
    }
}
