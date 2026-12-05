package defpackage;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import com.arthenica.mobileffmpeg.Config;
import java.util.BitSet;

/* JADX INFO: renamed from: nl, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaterialShapeDrawable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0551nl extends Drawable implements Sv, As {
    public static final Paint x;
    public b b;
    public final C0989zs.f[] c;
    public final C0989zs.f[] d;
    public final BitSet e;
    public boolean f;
    public final Matrix g;
    public final Path h;
    public final Path i;
    public final RectF j;
    public final RectF k;
    public final Region l;
    public final Region m;
    public C0845vs n;
    public final Paint o;
    public final Paint p;
    public final C0773ts q;
    public final a r;
    public final C0917xs s;
    public PorterDuffColorFilter t;
    public PorterDuffColorFilter u;
    public final RectF v;
    public final boolean w;

    /* JADX INFO: renamed from: nl$a */
    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    public class a implements C0917xs.b {
        public a() {
        }
    }

    static {
        Paint paint = new Paint(1);
        x = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public C0551nl() {
        this(new C0845vs());
    }

    public final void b(RectF rectF, Path path) {
        b bVar = this.b;
        this.s.a(bVar.a, bVar.j, rectF, this.r, path);
        if (this.b.i != 1.0f) {
            Matrix matrix = this.g;
            matrix.reset();
            float f = this.b.i;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.v, true);
    }

    public final PorterDuffColorFilter c(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        int color;
        int iD;
        if (colorStateList == null || mode == null) {
            return (!z || (iD = d((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(iD, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = d(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    public final int d(int i) {
        b bVar = this.b;
        float f = bVar.n + bVar.o + bVar.m;
        C0150cd c0150cd = bVar.b;
        return c0150cd != null ? c0150cd.a(i, f) : i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        Paint paint = this.o;
        paint.setColorFilter(this.t);
        int alpha = paint.getAlpha();
        int i2 = this.b.l;
        paint.setAlpha(((i2 + (i2 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.p;
        paint2.setColorFilter(this.u);
        paint2.setStrokeWidth(this.b.k);
        int alpha2 = paint2.getAlpha();
        int i3 = this.b.l;
        paint2.setAlpha(((i3 + (i3 >>> 7)) * alpha2) >>> 8);
        boolean z = this.f;
        Path path = this.h;
        if (z) {
            float f = -(i() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            C0845vs c0845vs = this.b.a;
            c0845vs.getClass();
            C0845vs.a aVar = new C0845vs.a(c0845vs);
            La r0 = c0845vs.e;
            if (!(r0 instanceof C0987zq)) {
                r0 = new R0(f, r0);
            }
            aVar.e = r0;
            La r1 = c0845vs.f;
            if (!(r1 instanceof C0987zq)) {
                r1 = new R0(f, r1);
            }
            aVar.f = r1;
            La r2 = c0845vs.h;
            if (!(r2 instanceof C0987zq)) {
                r2 = new R0(f, r2);
            }
            aVar.h = r2;
            La r3 = c0845vs.g;
            if (!(r3 instanceof C0987zq)) {
                r3 = new R0(f, r3);
            }
            aVar.g = r3;
            C0845vs c0845vs2 = new C0845vs(aVar);
            this.n = c0845vs2;
            float f2 = this.b.j;
            RectF rectF = this.k;
            rectF.set(h());
            float strokeWidth = i() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.s.a(c0845vs2, f2, rectF, null, this.i);
            b(h(), path);
            this.f = false;
        }
        b bVar = this.b;
        int i4 = bVar.p;
        if (i4 != 1 && bVar.q > 0 && (i4 == 2 || (i = Build.VERSION.SDK_INT) < 21 || (!bVar.a.d(h()) && !path.isConvex() && i < 29))) {
            canvas.save();
            b bVar2 = this.b;
            double d = bVar2.r;
            double dSin = Math.sin(Math.toRadians(bVar2.s));
            Double.isNaN(d);
            int i5 = (int) (dSin * d);
            b bVar3 = this.b;
            double d2 = bVar3.r;
            double dCos = Math.cos(Math.toRadians(bVar3.s));
            Double.isNaN(d2);
            int i6 = (int) (dCos * d2);
            int i7 = Build.VERSION.SDK_INT;
            boolean z2 = this.w;
            if (i7 < 21 && z2) {
                Rect clipBounds = canvas.getClipBounds();
                int i8 = -this.b.q;
                clipBounds.inset(i8, i8);
                clipBounds.offset(i5, i6);
                canvas.clipRect(clipBounds, Region.Op.REPLACE);
            }
            canvas.translate(i5, i6);
            if (z2) {
                RectF rectF2 = this.v;
                int iWidth = (int) (rectF2.width() - getBounds().width());
                int iHeight = (int) (rectF2.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(V0.m(this.b.q, 2, (int) rectF2.width(), iWidth), V0.m(this.b.q, 2, (int) rectF2.height(), iHeight), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f3 = (getBounds().left - this.b.q) - iWidth;
                float f4 = (getBounds().top - this.b.q) - iHeight;
                canvas2.translate(-f3, -f4);
                e(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f3, f4, (Paint) null);
                bitmapCreateBitmap.recycle();
                canvas.restore();
            } else {
                e(canvas);
                canvas.restore();
            }
        }
        b bVar4 = this.b;
        Paint.Style style = bVar4.u;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            f(canvas, paint, path, bVar4.a, h());
        }
        if (i()) {
            g(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas) {
        if (this.e.cardinality() > 0) {
            Log.w("nl", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.b.r;
        Path path = this.h;
        C0773ts c0773ts = this.q;
        if (i != 0) {
            canvas.drawPath(path, c0773ts.a);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            C0989zs.f fVar = this.c[i2];
            int i3 = this.b.q;
            Matrix matrix = C0989zs.f.b;
            fVar.a(matrix, c0773ts, i3, canvas);
            this.d[i2].a(matrix, c0773ts, this.b.q, canvas);
        }
        if (this.w) {
            b bVar = this.b;
            double d = bVar.r;
            double dSin = Math.sin(Math.toRadians(bVar.s));
            Double.isNaN(d);
            int i4 = (int) (dSin * d);
            b bVar2 = this.b;
            double d2 = bVar2.r;
            double dCos = Math.cos(Math.toRadians(bVar2.s));
            Double.isNaN(d2);
            int i5 = (int) (dCos * d2);
            canvas.translate(-i4, -i5);
            canvas.drawPath(path, x);
            canvas.translate(i4, i5);
        }
    }

    public final void f(Canvas canvas, Paint paint, Path path, C0845vs c0845vs, RectF rectF) {
        if (!c0845vs.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = c0845vs.f.a(rectF) * this.b.j;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void g(Canvas canvas) {
        Paint paint = this.p;
        Path path = this.i;
        C0845vs c0845vs = this.n;
        RectF rectF = this.k;
        rectF.set(h());
        float strokeWidth = i() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        f(canvas, paint, path, c0845vs, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.b.l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        b bVar = this.b;
        if (bVar.p == 2) {
            return;
        }
        if (bVar.a.d(h())) {
            outline.setRoundRect(getBounds(), this.b.a.e.a(h()) * this.b.j);
        } else {
            RectF rectFH = h();
            Path path = this.h;
            b(rectFH, path);
            Gc.b(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.b.h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.l;
        region.set(bounds);
        RectF rectFH = h();
        Path path = this.h;
        b(rectFH, path);
        Region region2 = this.m;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final RectF h() {
        RectF rectF = this.j;
        rectF.set(getBounds());
        return rectF;
    }

    public final boolean i() {
        Paint.Style style = this.b.u;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.p.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.b.f) != null && colorStateList.isStateful()) || (((colorStateList2 = this.b.e) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.b.d) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.b.c) != null && colorStateList4.isStateful())));
    }

    public final void j(Context context) {
        this.b.b = new C0150cd(context);
        q();
    }

    public final void k(float f) {
        b bVar = this.b;
        if (bVar.n != f) {
            bVar.n = f;
            q();
        }
    }

    public final void l(ColorStateList colorStateList) {
        b bVar = this.b;
        if (bVar.c != colorStateList) {
            bVar.c = colorStateList;
            onStateChange(getState());
        }
    }

    public final void m() {
        this.q.a(-12303292);
        this.b.t = false;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.b = new b(this.b);
        return this;
    }

    public final void n(int i) {
        b bVar = this.b;
        if (bVar.s != i) {
            bVar.s = i;
            super.invalidateSelf();
        }
    }

    public final boolean o(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.b.c == null || color2 == (colorForState2 = this.b.c.getColorForState(iArr, (color2 = (paint2 = this.o).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.b.d == null || color == (colorForState = this.b.d.getColorForState(iArr, (color = (paint = this.p).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.C0920xv.b
    public boolean onStateChange(int[] iArr) {
        boolean z = o(iArr) || p();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final boolean p() {
        PorterDuffColorFilter porterDuffColorFilter = this.t;
        PorterDuffColorFilter porterDuffColorFilter2 = this.u;
        b bVar = this.b;
        this.t = c(bVar.f, bVar.g, this.o, true);
        b bVar2 = this.b;
        this.u = c(bVar2.e, bVar2.g, this.p, false);
        b bVar3 = this.b;
        if (bVar3.t) {
            this.q.a(bVar3.f.getColorForState(getState(), 0));
        }
        return (C0876wn.a(porterDuffColorFilter, this.t) && C0876wn.a(porterDuffColorFilter2, this.u)) ? false : true;
    }

    public final void q() {
        b bVar = this.b;
        float f = bVar.n + bVar.o;
        bVar.q = (int) Math.ceil(0.75f * f);
        this.b.r = (int) Math.ceil(f * 0.25f);
        p();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        b bVar = this.b;
        if (bVar.l != i) {
            bVar.l = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.getClass();
        super.invalidateSelf();
    }

    @Override // defpackage.As
    public final void setShapeAppearanceModel(C0845vs c0845vs) {
        this.b.a = c0845vs;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, defpackage.Sv
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, defpackage.Sv
    public void setTintList(ColorStateList colorStateList) {
        this.b.f = colorStateList;
        p();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, defpackage.Sv
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.b;
        if (bVar.g != mode) {
            bVar.g = mode;
            p();
            super.invalidateSelf();
        }
    }

    public C0551nl(Context context, AttributeSet attributeSet, int i, int i2) {
        this(new C0845vs(C0845vs.b(context, attributeSet, i, i2)));
    }

    public C0551nl(C0845vs c0845vs) {
        this(new b(c0845vs));
    }

    public C0551nl(b bVar) {
        C0917xs c0917xs;
        this.c = new C0989zs.f[4];
        this.d = new C0989zs.f[4];
        this.e = new BitSet(8);
        this.g = new Matrix();
        this.h = new Path();
        this.i = new Path();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new Region();
        this.m = new Region();
        Paint paint = new Paint(1);
        this.o = paint;
        Paint paint2 = new Paint(1);
        this.p = paint2;
        this.q = new C0773ts();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            c0917xs = C0917xs.a.a;
        } else {
            c0917xs = new C0917xs();
        }
        this.s = c0917xs;
        this.v = new RectF();
        this.w = true;
        this.b = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        p();
        o(getState());
        this.r = new a();
    }

    /* JADX INFO: renamed from: nl$b */
    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    public static class b extends Drawable.ConstantState {
        public C0845vs a;
        public C0150cd b;
        public ColorStateList c;
        public ColorStateList d;
        public final ColorStateList e;
        public ColorStateList f;
        public PorterDuff.Mode g;
        public Rect h;
        public final float i;
        public float j;
        public float k;
        public int l;
        public float m;
        public float n;
        public final float o;
        public final int p;
        public int q;
        public int r;
        public int s;
        public boolean t;
        public final Paint.Style u;

        public b(C0845vs c0845vs) {
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = PorterDuff.Mode.SRC_IN;
            this.h = null;
            this.i = 1.0f;
            this.j = 1.0f;
            this.l = Config.RETURN_CODE_CANCEL;
            this.m = 0.0f;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = false;
            this.u = Paint.Style.FILL_AND_STROKE;
            this.a = c0845vs;
            this.b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C0551nl c0551nl = new C0551nl(this);
            c0551nl.f = true;
            return c0551nl;
        }

        public b(b bVar) {
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = PorterDuff.Mode.SRC_IN;
            this.h = null;
            this.i = 1.0f;
            this.j = 1.0f;
            this.l = Config.RETURN_CODE_CANCEL;
            this.m = 0.0f;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = false;
            this.u = Paint.Style.FILL_AND_STROKE;
            this.a = bVar.a;
            this.b = bVar.b;
            this.k = bVar.k;
            this.c = bVar.c;
            this.d = bVar.d;
            this.g = bVar.g;
            this.f = bVar.f;
            this.l = bVar.l;
            this.i = bVar.i;
            this.r = bVar.r;
            this.p = bVar.p;
            this.t = bVar.t;
            this.j = bVar.j;
            this.m = bVar.m;
            this.n = bVar.n;
            this.o = bVar.o;
            this.q = bVar.q;
            this.s = bVar.s;
            this.e = bVar.e;
            this.u = bVar.u;
            if (bVar.h != null) {
                this.h = new Rect(bVar.h);
            }
        }
    }
}
