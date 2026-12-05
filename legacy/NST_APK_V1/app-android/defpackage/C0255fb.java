package defpackage;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: fb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CutoutDrawable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0255fb extends C0551nl {
    public static final /* synthetic */ int z = 0;
    public a y;

    /* JADX INFO: renamed from: fb$b */
    /* JADX INFO: compiled from: CutoutDrawable.java */
    public static class b extends C0255fb {
        public Paint A;
        public int B;

        public b(a aVar) {
            super(aVar);
        }

        @Override // defpackage.C0551nl, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            Drawable.Callback callback = getCallback();
            if (callback instanceof View) {
                View view = (View) callback;
                if (view.getLayerType() != 2) {
                    view.setLayerType(2, null);
                }
            } else if (Build.VERSION.SDK_INT >= 21) {
                this.B = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
            } else {
                this.B = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
            }
            super.draw(canvas);
            if (getCallback() instanceof View) {
                return;
            }
            canvas.restoreToCount(this.B);
        }

        @Override // defpackage.C0551nl
        public final void g(Canvas canvas) {
            super.g(canvas);
            RectF rectF = this.y.v;
            if (this.A == null) {
                Paint paint = new Paint(1);
                this.A = paint;
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                this.A.setColor(-1);
                this.A.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            canvas.drawRect(rectF, this.A);
        }
    }

    /* JADX INFO: renamed from: fb$c */
    /* JADX INFO: compiled from: CutoutDrawable.java */
    @TargetApi(18)
    public static class c extends C0255fb {
        public c(a aVar) {
            super(aVar);
        }

        @Override // defpackage.C0551nl
        public final void g(Canvas canvas) {
            if (this.y.v.isEmpty()) {
                super.g(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.y.v);
            } else {
                canvas.clipRect(this.y.v, Region.Op.DIFFERENCE);
            }
            super.g(canvas);
            canvas.restore();
        }
    }

    public C0255fb(a aVar) {
        super(aVar);
        this.y = aVar;
    }

    @Override // defpackage.C0551nl, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.y = new a(this.y);
        return this;
    }

    public final void r(float f, float f2, float f3, float f4) {
        RectF rectF = this.y.v;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: fb$a */
    /* JADX INFO: compiled from: CutoutDrawable.java */
    public static final class a extends C0551nl.b {
        public final RectF v;

        public a(C0845vs c0845vs, RectF rectF) {
            super(c0845vs);
            this.v = rectF;
        }

        @Override // defpackage.C0551nl.b, android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            Drawable cVar = Build.VERSION.SDK_INT >= 18 ? new c(this) : new b(this);
            cVar.invalidateSelf();
            return cVar;
        }

        public a(a aVar) {
            super(aVar);
            this.v = aVar.v;
        }
    }
}
