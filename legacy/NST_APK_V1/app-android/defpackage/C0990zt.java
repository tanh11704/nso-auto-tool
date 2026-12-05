package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.StateSet;

/* JADX INFO: renamed from: zt, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StateListDrawableCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0990zt extends Ec {
    public a o;
    public boolean p;

    /* JADX INFO: renamed from: zt$a */
    /* JADX INFO: compiled from: StateListDrawableCompat.java */
    public static class a extends Ec.d {
        public int[][] H;

        public a(a aVar, C0990zt c0990zt, Resources resources) {
            super(aVar, c0990zt, resources);
            if (aVar != null) {
                this.H = aVar.H;
            } else {
                this.H = new int[this.g.length][];
            }
        }

        @Override // Ec.d
        public void e() {
            int[][] iArr = this.H;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.H[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.H = iArr2;
        }

        public final int f(int[] iArr) {
            int[][] iArr2 = this.H;
            int i = this.h;
            for (int i2 = 0; i2 < i; i2++) {
                if (StateSet.stateSetMatches(iArr2[i2], iArr)) {
                    return i2;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C0990zt(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C0990zt(this, resources);
        }
    }

    public C0990zt(a aVar, Resources resources) {
        e(new a(aVar, this, resources));
        onStateChange(getState());
    }

    @Override // defpackage.Ec, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // defpackage.Ec
    public void e(Ec.d dVar) {
        this.b = dVar;
        int i = this.h;
        if (i >= 0) {
            Drawable drawableD = dVar.d(i);
            this.d = drawableD;
            if (drawableD != null) {
                c(drawableD);
            }
        }
        this.e = null;
        if (dVar instanceof a) {
            this.o = (a) dVar;
        }
    }

    @Override // defpackage.Ec
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a b() {
        return new a(this.o, this, null);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // defpackage.Ec, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.p) {
            super.mutate();
            this.o.e();
            this.p = true;
        }
        return this;
    }

    @Override // defpackage.Ec, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iF = this.o.f(iArr);
        if (iF < 0) {
            iF = this.o.f(StateSet.WILD_CARD);
        }
        return d(iF) || zOnStateChange;
    }

    public C0990zt() {
    }
}
