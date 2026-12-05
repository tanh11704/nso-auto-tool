package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: jr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RippleDrawableCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0413jr extends Drawable implements As, Sv {
    public a b;

    public C0413jr(C0845vs c0845vs) {
        this(new a(new C0551nl(c0845vs)));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        a aVar = this.b;
        if (aVar.b) {
            aVar.a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        this.b.a.getClass();
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.b = new a(this.b);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.b.a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.b.a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zB = C0449kr.b(iArr);
        a aVar = this.b;
        if (aVar.b == zB) {
            return zOnStateChange;
        }
        aVar.b = zB;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.a.setColorFilter(colorFilter);
    }

    @Override // defpackage.As
    public final void setShapeAppearanceModel(C0845vs c0845vs) {
        this.b.a.setShapeAppearanceModel(c0845vs);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.Sv
    public final void setTint(int i) {
        this.b.a.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.Sv
    public final void setTintList(ColorStateList colorStateList) {
        this.b.a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.Sv
    public final void setTintMode(PorterDuff.Mode mode) {
        this.b.a.setTintMode(mode);
    }

    public C0413jr(a aVar) {
        this.b = aVar;
    }

    /* JADX INFO: renamed from: jr$a */
    /* JADX INFO: compiled from: RippleDrawableCompat.java */
    public static final class a extends Drawable.ConstantState {
        public final C0551nl a;
        public boolean b;

        public a(C0551nl c0551nl) {
            this.a = c0551nl;
            this.b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new C0413jr(new a(this));
        }

        public a(a aVar) {
            this.a = (C0551nl) aVar.a.b.newDrawable();
            this.b = aVar.b;
        }
    }
}
