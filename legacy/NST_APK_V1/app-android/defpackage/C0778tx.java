package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.arthenica.mobileffmpeg.Config;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: tx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VectorDrawableCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0778tx extends AbstractC0742sx {
    public static final PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;
    public g c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean g;
    public final float[] h;
    public final Matrix i;
    public final Rect j;

    /* JADX INFO: renamed from: tx$a */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class a extends e {
        public a() {
        }

        public a(a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: renamed from: tx$d */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static abstract class d {
        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: renamed from: tx$g */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class g extends Drawable.ConstantState {
        public int a;
        public f b;
        public ColorStateList c;
        public PorterDuff.Mode d;
        public boolean e;
        public Bitmap f;
        public ColorStateList g;
        public PorterDuff.Mode h;
        public int i;
        public boolean j;
        public boolean k;
        public Paint l;

        public g(g gVar) {
            this.c = null;
            this.d = C0778tx.k;
            if (gVar != null) {
                this.a = gVar.a;
                f fVar = new f(gVar.b);
                this.b = fVar;
                if (gVar.b.e != null) {
                    fVar.e = new Paint(gVar.b.e);
                }
                if (gVar.b.d != null) {
                    this.b.d = new Paint(gVar.b.d);
                }
                this.c = gVar.c;
                this.d = gVar.d;
                this.e = gVar.e;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new C0778tx(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new C0778tx(this);
        }

        public g() {
            this.c = null;
            this.d = C0778tx.k;
            this.b = new f();
        }
    }

    public C0778tx() {
        this.g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.c = new g();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.b;
        if (drawable == null || Build.VERSION.SDK_INT < 21) {
            return false;
        }
        Dc.b.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.j;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.e;
        if (colorFilter == null) {
            colorFilter = this.d;
        }
        Matrix matrix = this.i;
        canvas.getMatrix(matrix);
        float[] fArr = this.h;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && Dc.b(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        g gVar = this.c;
        Bitmap bitmap = gVar.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != gVar.f.getHeight()) {
            gVar.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            gVar.k = true;
        }
        if (this.g) {
            g gVar2 = this.c;
            if (gVar2.k || gVar2.g != gVar2.c || gVar2.h != gVar2.d || gVar2.j != gVar2.e || gVar2.i != gVar2.b.getRootAlpha()) {
                g gVar3 = this.c;
                gVar3.f.eraseColor(0);
                Canvas canvas2 = new Canvas(gVar3.f);
                f fVar = gVar3.b;
                fVar.a(fVar.g, f.p, canvas2, iMin, iMin2);
                g gVar4 = this.c;
                gVar4.g = gVar4.c;
                gVar4.h = gVar4.d;
                gVar4.i = gVar4.b.getRootAlpha();
                gVar4.j = gVar4.e;
                gVar4.k = false;
            }
        } else {
            g gVar5 = this.c;
            gVar5.f.eraseColor(0);
            Canvas canvas3 = new Canvas(gVar5.f);
            f fVar2 = gVar5.b;
            fVar2.a(fVar2.g, f.p, canvas3, iMin, iMin2);
        }
        g gVar6 = this.c;
        if (gVar6.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (gVar6.l == null) {
                Paint paint2 = new Paint();
                gVar6.l = paint2;
                paint2.setFilterBitmap(true);
            }
            gVar6.l.setAlpha(gVar6.b.getRootAlpha());
            gVar6.l.setColorFilter(colorFilter);
            paint = gVar6.l;
        }
        canvas.drawBitmap(gVar6.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return this.c.b.getRootAlpha();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return Dc.a.a(drawable);
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return this.e;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return Dc.b.c(drawable);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.b != null && Build.VERSION.SDK_INT >= 24) {
            return new h(this.b.getConstantState());
        }
        this.c.a = getChangingConfigurations();
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.c.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.c.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return this.c.e;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return Dc.a.d(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            g gVar = this.c;
            if (gVar != null) {
                f fVar = gVar.b;
                if (fVar.n == null) {
                    fVar.n = Boolean.valueOf(fVar.g.a());
                }
                if (fVar.n.booleanValue() || ((colorStateList = this.c.c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f && super.mutate() == this) {
            this.c = new g(this.c);
            this.f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        g gVar = this.c;
        ColorStateList colorStateList = gVar.c;
        if (colorStateList == null || (mode = gVar.d) == null) {
            z = false;
        } else {
            this.d = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        f fVar = gVar.b;
        if (fVar.n == null) {
            fVar.n = Boolean.valueOf(fVar.g.a());
        }
        if (fVar.n.booleanValue()) {
            boolean zB = gVar.b.g.b(iArr);
            gVar.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.c.b.getRootAlpha() != i) {
            this.c.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.b;
        if (drawable != null) {
            Dc.c(drawable, z);
        } else {
            this.c.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, defpackage.Sv
    public final void setTint(int i) {
        Drawable drawable = this.b;
        if (drawable != null) {
            Dc.g(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, defpackage.Sv
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.b;
        if (drawable != null) {
            Dc.h(drawable, colorStateList);
            return;
        }
        g gVar = this.c;
        if (gVar.c != colorStateList) {
            gVar.c = colorStateList;
            this.d = a(colorStateList, gVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, defpackage.Sv
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.b;
        if (drawable != null) {
            Dc.i(drawable, mode);
            return;
        }
        g gVar = this.c;
        if (gVar.d != mode) {
            gVar.d = mode;
            this.d = a(gVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.b;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: tx$h */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class h extends Drawable.ConstantState {
        public final Drawable.ConstantState a;

        public h(Drawable.ConstantState constantState) {
            this.a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            C0778tx c0778tx = new C0778tx();
            c0778tx.b = C0910xl.d(this.a.newDrawable());
            return c0778tx;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            C0778tx c0778tx = new C0778tx();
            c0778tx.b = C0910xl.d(this.a.newDrawable(resources));
            return c0778tx;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C0778tx c0778tx = new C0778tx();
            c0778tx.b = C0910xl.d(this.a.newDrawable(resources, theme));
            return c0778tx;
        }
    }

    /* JADX INFO: renamed from: tx$e */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static abstract class e extends d {
        public C0841vo.a[] a;
        public String b;
        public int c;
        public final int d;

        public e() {
            this.a = null;
            this.c = 0;
        }

        public C0841vo.a[] getPathData() {
            return this.a;
        }

        public String getPathName() {
            return this.b;
        }

        public void setPathData(C0841vo.a[] aVarArr) {
            if (!C0841vo.a(this.a, aVarArr)) {
                this.a = C0841vo.e(aVarArr);
                return;
            }
            C0841vo.a[] aVarArr2 = this.a;
            for (int i = 0; i < aVarArr.length; i++) {
                aVarArr2[i].a = aVarArr[i].a;
                int i2 = 0;
                while (true) {
                    float[] fArr = aVarArr[i].b;
                    if (i2 < fArr.length) {
                        aVarArr2[i].b[i2] = fArr[i2];
                        i2++;
                    }
                }
            }
        }

        public e(e eVar) {
            this.a = null;
            this.c = 0;
            this.b = eVar.b;
            this.d = eVar.d;
            this.a = C0841vo.e(eVar.a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        f fVar;
        int i;
        Drawable drawable = this.b;
        if (drawable != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                Dc.b.d(drawable, resources, xmlPullParser, attributeSet, theme);
                return;
            } else {
                drawable.inflate(resources, xmlPullParser, attributeSet);
                return;
            }
        }
        g gVar = this.c;
        gVar.b = new f();
        TypedArray typedArrayE = Nw.e(resources, theme, attributeSet, C0567o1.a);
        g gVar2 = this.c;
        f fVar2 = gVar2.b;
        int i2 = !Nw.d(xmlPullParser, "tintMode") ? -1 : typedArrayE.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i2 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i2 != 5) {
            if (i2 != 9) {
                switch (i2) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        gVar2.d = mode;
        int i3 = 1;
        ColorStateList colorStateListA = null;
        if (Nw.d(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayE.getValue(1, typedValue);
            int i4 = typedValue.type;
            if (i4 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i4 >= 28 && i4 <= 31) {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = typedArrayE.getResources();
                int resourceId = typedArrayE.getResourceId(1, 0);
                ThreadLocal<TypedValue> threadLocal = C0790u9.a;
                try {
                    colorStateListA = C0790u9.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e2) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
                }
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            gVar2.c = colorStateList;
        }
        boolean z = gVar2.e;
        if (Nw.d(xmlPullParser, "autoMirrored")) {
            z = typedArrayE.getBoolean(5, z);
        }
        gVar2.e = z;
        float f2 = fVar2.j;
        if (Nw.d(xmlPullParser, "viewportWidth")) {
            f2 = typedArrayE.getFloat(7, f2);
        }
        fVar2.j = f2;
        float f3 = fVar2.k;
        if (Nw.d(xmlPullParser, "viewportHeight")) {
            f3 = typedArrayE.getFloat(8, f3);
        }
        fVar2.k = f3;
        if (fVar2.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f3 > 0.0f) {
            fVar2.h = typedArrayE.getDimension(3, fVar2.h);
            float dimension = typedArrayE.getDimension(2, fVar2.i);
            fVar2.i = dimension;
            if (fVar2.h <= 0.0f) {
                throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = fVar2.getAlpha();
                if (Nw.d(xmlPullParser, "alpha")) {
                    alpha = typedArrayE.getFloat(4, alpha);
                }
                fVar2.setAlpha(alpha);
                String string = typedArrayE.getString(0);
                if (string != null) {
                    fVar2.m = string;
                    fVar2.o.put(string, fVar2);
                }
                typedArrayE.recycle();
                gVar.a = getChangingConfigurations();
                gVar.k = true;
                g gVar3 = this.c;
                f fVar3 = gVar3.b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(fVar3.g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z2 = true;
                for (int i5 = 3; eventType != i3 && (xmlPullParser.getDepth() >= depth || eventType != i5); i5 = 3) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        c cVar = (c) arrayDeque.peek();
                        boolean zEquals = "path".equals(name);
                        i = depth;
                        C0497m3<String, Object> c0497m3 = fVar3.o;
                        if (zEquals) {
                            b bVar = new b();
                            TypedArray typedArrayE2 = Nw.e(resources, theme, attributeSet, C0567o1.c);
                            if (Nw.d(xmlPullParser, "pathData")) {
                                String string2 = typedArrayE2.getString(0);
                                if (string2 != null) {
                                    bVar.b = string2;
                                }
                                String string3 = typedArrayE2.getString(2);
                                if (string3 != null) {
                                    bVar.a = C0841vo.c(string3);
                                }
                                bVar.g = Nw.b(typedArrayE2, xmlPullParser, theme, "fillColor", 1);
                                float f4 = bVar.i;
                                if (Nw.d(xmlPullParser, "fillAlpha")) {
                                    f4 = typedArrayE2.getFloat(12, f4);
                                }
                                bVar.i = f4;
                                int i6 = !Nw.d(xmlPullParser, "strokeLineCap") ? -1 : typedArrayE2.getInt(8, -1);
                                Paint.Cap cap = bVar.m;
                                if (i6 != 0) {
                                    fVar = fVar3;
                                    if (i6 == 1) {
                                        cap = Paint.Cap.ROUND;
                                    } else if (i6 == 2) {
                                        cap = Paint.Cap.SQUARE;
                                    }
                                } else {
                                    fVar = fVar3;
                                    cap = Paint.Cap.BUTT;
                                }
                                bVar.m = cap;
                                int i7 = !Nw.d(xmlPullParser, "strokeLineJoin") ? -1 : typedArrayE2.getInt(9, -1);
                                Paint.Join join = bVar.n;
                                if (i7 == 0) {
                                    join = Paint.Join.MITER;
                                } else if (i7 == 1) {
                                    join = Paint.Join.ROUND;
                                } else if (i7 == 2) {
                                    join = Paint.Join.BEVEL;
                                }
                                bVar.n = join;
                                float f5 = bVar.o;
                                if (Nw.d(xmlPullParser, "strokeMiterLimit")) {
                                    f5 = typedArrayE2.getFloat(10, f5);
                                }
                                bVar.o = f5;
                                bVar.e = Nw.b(typedArrayE2, xmlPullParser, theme, "strokeColor", 3);
                                float f6 = bVar.h;
                                if (Nw.d(xmlPullParser, "strokeAlpha")) {
                                    f6 = typedArrayE2.getFloat(11, f6);
                                }
                                bVar.h = f6;
                                float f7 = bVar.f;
                                if (Nw.d(xmlPullParser, "strokeWidth")) {
                                    f7 = typedArrayE2.getFloat(4, f7);
                                }
                                bVar.f = f7;
                                float f8 = bVar.k;
                                if (Nw.d(xmlPullParser, "trimPathEnd")) {
                                    f8 = typedArrayE2.getFloat(6, f8);
                                }
                                bVar.k = f8;
                                float f9 = bVar.l;
                                if (Nw.d(xmlPullParser, "trimPathOffset")) {
                                    f9 = typedArrayE2.getFloat(7, f9);
                                }
                                bVar.l = f9;
                                float f10 = bVar.j;
                                if (Nw.d(xmlPullParser, "trimPathStart")) {
                                    f10 = typedArrayE2.getFloat(5, f10);
                                }
                                bVar.j = f10;
                                int i8 = bVar.c;
                                if (Nw.d(xmlPullParser, "fillType")) {
                                    i8 = typedArrayE2.getInt(13, i8);
                                }
                                bVar.c = i8;
                            } else {
                                fVar = fVar3;
                            }
                            typedArrayE2.recycle();
                            cVar.b.add(bVar);
                            if (bVar.getPathName() != null) {
                                c0497m3.put(bVar.getPathName(), bVar);
                            }
                            gVar3.a |= bVar.d;
                            z2 = false;
                        } else {
                            fVar = fVar3;
                            if ("clip-path".equals(name)) {
                                a aVar = new a();
                                if (Nw.d(xmlPullParser, "pathData")) {
                                    TypedArray typedArrayE3 = Nw.e(resources, theme, attributeSet, C0567o1.d);
                                    String string4 = typedArrayE3.getString(0);
                                    if (string4 != null) {
                                        aVar.b = string4;
                                    }
                                    String string5 = typedArrayE3.getString(1);
                                    if (string5 != null) {
                                        aVar.a = C0841vo.c(string5);
                                    }
                                    aVar.c = !Nw.d(xmlPullParser, "fillType") ? 0 : typedArrayE3.getInt(2, 0);
                                    typedArrayE3.recycle();
                                }
                                cVar.b.add(aVar);
                                if (aVar.getPathName() != null) {
                                    c0497m3.put(aVar.getPathName(), aVar);
                                }
                                gVar3.a = aVar.d | gVar3.a;
                            } else if ("group".equals(name)) {
                                c cVar2 = new c();
                                TypedArray typedArrayE4 = Nw.e(resources, theme, attributeSet, C0567o1.b);
                                float f11 = cVar2.c;
                                if (Nw.d(xmlPullParser, "rotation")) {
                                    f11 = typedArrayE4.getFloat(5, f11);
                                }
                                cVar2.c = f11;
                                cVar2.d = typedArrayE4.getFloat(1, cVar2.d);
                                cVar2.e = typedArrayE4.getFloat(2, cVar2.e);
                                float f12 = cVar2.f;
                                if (Nw.d(xmlPullParser, "scaleX")) {
                                    f12 = typedArrayE4.getFloat(3, f12);
                                }
                                cVar2.f = f12;
                                float f13 = cVar2.g;
                                if (Nw.d(xmlPullParser, "scaleY")) {
                                    f13 = typedArrayE4.getFloat(4, f13);
                                }
                                cVar2.g = f13;
                                float f14 = cVar2.h;
                                if (Nw.d(xmlPullParser, "translateX")) {
                                    f14 = typedArrayE4.getFloat(6, f14);
                                }
                                cVar2.h = f14;
                                float f15 = cVar2.i;
                                if (Nw.d(xmlPullParser, "translateY")) {
                                    f15 = typedArrayE4.getFloat(7, f15);
                                }
                                cVar2.i = f15;
                                String string6 = typedArrayE4.getString(0);
                                if (string6 != null) {
                                    cVar2.l = string6;
                                }
                                cVar2.c();
                                typedArrayE4.recycle();
                                cVar.b.add(cVar2);
                                arrayDeque.push(cVar2);
                                if (cVar2.getGroupName() != null) {
                                    c0497m3.put(cVar2.getGroupName(), cVar2);
                                }
                                gVar3.a = cVar2.k | gVar3.a;
                            }
                        }
                    } else {
                        fVar = fVar3;
                        i = depth;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    depth = i;
                    fVar3 = fVar;
                    i3 = 1;
                }
                if (!z2) {
                    this.d = a(gVar.c, gVar.d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public C0778tx(g gVar) {
        this.g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.c = gVar;
        this.d = a(gVar.c, gVar.d);
    }

    /* JADX INFO: renamed from: tx$b */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class b extends e {
        public J9 e;
        public float f;
        public J9 g;
        public float h;
        public float i;
        public float j;
        public float k;
        public float l;
        public Paint.Cap m;
        public Paint.Join n;
        public float o;

        public b() {
            this.f = 0.0f;
            this.h = 1.0f;
            this.i = 1.0f;
            this.j = 0.0f;
            this.k = 1.0f;
            this.l = 0.0f;
            this.m = Paint.Cap.BUTT;
            this.n = Paint.Join.MITER;
            this.o = 4.0f;
        }

        @Override // defpackage.C0778tx.d
        public final boolean a() {
            return this.g.b() || this.e.b();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001c  */
        @Override // defpackage.C0778tx.d
        public final boolean b(int[] iArr) {
            boolean z;
            J9 j9 = this.g;
            boolean z2 = false;
            if (j9.b()) {
                ColorStateList colorStateList = j9.b;
                int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
                if (colorForState != j9.c) {
                    j9.c = colorForState;
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            J9 j10 = this.e;
            if (j10.b()) {
                ColorStateList colorStateList2 = j10.b;
                int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                if (colorForState2 != j10.c) {
                    j10.c = colorForState2;
                    z2 = true;
                }
            }
            return z | z2;
        }

        public float getFillAlpha() {
            return this.i;
        }

        public int getFillColor() {
            return this.g.c;
        }

        public float getStrokeAlpha() {
            return this.h;
        }

        public int getStrokeColor() {
            return this.e.c;
        }

        public float getStrokeWidth() {
            return this.f;
        }

        public float getTrimPathEnd() {
            return this.k;
        }

        public float getTrimPathOffset() {
            return this.l;
        }

        public float getTrimPathStart() {
            return this.j;
        }

        public void setFillAlpha(float f) {
            this.i = f;
        }

        public void setFillColor(int i) {
            this.g.c = i;
        }

        public void setStrokeAlpha(float f) {
            this.h = f;
        }

        public void setStrokeColor(int i) {
            this.e.c = i;
        }

        public void setStrokeWidth(float f) {
            this.f = f;
        }

        public void setTrimPathEnd(float f) {
            this.k = f;
        }

        public void setTrimPathOffset(float f) {
            this.l = f;
        }

        public void setTrimPathStart(float f) {
            this.j = f;
        }

        public b(b bVar) {
            super(bVar);
            this.f = 0.0f;
            this.h = 1.0f;
            this.i = 1.0f;
            this.j = 0.0f;
            this.k = 1.0f;
            this.l = 0.0f;
            this.m = Paint.Cap.BUTT;
            this.n = Paint.Join.MITER;
            this.o = 4.0f;
            this.e = bVar.e;
            this.f = bVar.f;
            this.h = bVar.h;
            this.g = bVar.g;
            this.c = bVar.c;
            this.i = bVar.i;
            this.j = bVar.j;
            this.k = bVar.k;
            this.l = bVar.l;
            this.m = bVar.m;
            this.n = bVar.n;
            this.o = bVar.o;
        }
    }

    /* JADX INFO: renamed from: tx$c */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class c extends d {
        public final Matrix a;
        public final ArrayList<d> b;
        public float c;
        public float d;
        public float e;
        public float f;
        public float g;
        public float h;
        public float i;
        public final Matrix j;
        public final int k;
        public String l;

        public c() {
            this.a = new Matrix();
            this.b = new ArrayList<>();
            this.c = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = new Matrix();
            this.l = null;
        }

        @Override // defpackage.C0778tx.d
        public final boolean a() {
            int i = 0;
            while (true) {
                ArrayList<d> arrayList = this.b;
                if (i >= arrayList.size()) {
                    return false;
                }
                if (arrayList.get(i).a()) {
                    return true;
                }
                i++;
            }
        }

        @Override // defpackage.C0778tx.d
        public final boolean b(int[] iArr) {
            int i = 0;
            boolean zB = false;
            while (true) {
                ArrayList<d> arrayList = this.b;
                if (i >= arrayList.size()) {
                    return zB;
                }
                zB |= arrayList.get(i).b(iArr);
                i++;
            }
        }

        public final void c() {
            Matrix matrix = this.j;
            matrix.reset();
            matrix.postTranslate(-this.d, -this.e);
            matrix.postScale(this.f, this.g);
            matrix.postRotate(this.c, 0.0f, 0.0f);
            matrix.postTranslate(this.h + this.d, this.i + this.e);
        }

        public String getGroupName() {
            return this.l;
        }

        public Matrix getLocalMatrix() {
            return this.j;
        }

        public float getPivotX() {
            return this.d;
        }

        public float getPivotY() {
            return this.e;
        }

        public float getRotation() {
            return this.c;
        }

        public float getScaleX() {
            return this.f;
        }

        public float getScaleY() {
            return this.g;
        }

        public float getTranslateX() {
            return this.h;
        }

        public float getTranslateY() {
            return this.i;
        }

        public void setPivotX(float f) {
            if (f != this.d) {
                this.d = f;
                c();
            }
        }

        public void setPivotY(float f) {
            if (f != this.e) {
                this.e = f;
                c();
            }
        }

        public void setRotation(float f) {
            if (f != this.c) {
                this.c = f;
                c();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f) {
                this.f = f;
                c();
            }
        }

        public void setScaleY(float f) {
            if (f != this.g) {
                this.g = f;
                c();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.h) {
                this.h = f;
                c();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.i) {
                this.i = f;
                c();
            }
        }

        public c(c cVar, C0497m3<String, Object> c0497m3) {
            e aVar;
            this.a = new Matrix();
            this.b = new ArrayList<>();
            this.c = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            Matrix matrix = new Matrix();
            this.j = matrix;
            this.l = null;
            this.c = cVar.c;
            this.d = cVar.d;
            this.e = cVar.e;
            this.f = cVar.f;
            this.g = cVar.g;
            this.h = cVar.h;
            this.i = cVar.i;
            String str = cVar.l;
            this.l = str;
            this.k = cVar.k;
            if (str != null) {
                c0497m3.put(str, this);
            }
            matrix.set(cVar.j);
            ArrayList<d> arrayList = cVar.b;
            for (int i = 0; i < arrayList.size(); i++) {
                d dVar = arrayList.get(i);
                if (dVar instanceof c) {
                    this.b.add(new c((c) dVar, c0497m3));
                } else {
                    if (dVar instanceof b) {
                        aVar = new b((b) dVar);
                    } else if (dVar instanceof a) {
                        aVar = new a((a) dVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.b.add(aVar);
                    String str2 = aVar.b;
                    if (str2 != null) {
                        c0497m3.put(str2, aVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: tx$f */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class f {
        public static final Matrix p = new Matrix();
        public final Path a;
        public final Path b;
        public final Matrix c;
        public Paint d;
        public Paint e;
        public PathMeasure f;
        public final c g;
        public float h;
        public float i;
        public float j;
        public float k;
        public int l;
        public String m;
        public Boolean n;
        public final C0497m3<String, Object> o;

        public f() {
            this.c = new Matrix();
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = Config.RETURN_CODE_CANCEL;
            this.m = null;
            this.n = null;
            this.o = new C0497m3<>();
            this.g = new c();
            this.a = new Path();
            this.b = new Path();
        }

        /* JADX WARN: Code duplicated, block: B:48:0x0139  */
        /* JADX WARN: Code duplicated, block: B:52:0x0146  */
        /* JADX WARN: Code duplicated, block: B:54:0x014a  */
        /* JADX WARN: Code duplicated, block: B:57:0x015d  */
        /* JADX WARN: Code duplicated, block: B:58:0x016f  */
        /* JADX WARN: Code duplicated, block: B:61:0x0191  */
        /* JADX WARN: Code duplicated, block: B:62:0x0194  */
        /* JADX WARN: Code duplicated, block: B:69:0x01a7  */
        /* JADX WARN: Code duplicated, block: B:71:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:74:0x01be  */
        /* JADX WARN: Code duplicated, block: B:77:0x01c5  */
        /* JADX WARN: Code duplicated, block: B:80:0x01d1  */
        /* JADX WARN: Code duplicated, block: B:81:0x01e3  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r11v16 */
        public final void a(c cVar, Matrix matrix, Canvas canvas, int i, int i2) {
            Matrix matrix2;
            float f;
            float f2;
            J9 j9;
            boolean z;
            J9 j10;
            Paint paint;
            Paint.Join join;
            Paint.Cap cap;
            Shader shader;
            Paint paint2;
            Shader shader2;
            Path.FillType fillType;
            char c = 1;
            cVar.a.set(matrix);
            Matrix matrix3 = cVar.a;
            matrix3.preConcat(cVar.j);
            canvas.save();
            ?? r11 = 0;
            int i3 = 0;
            while (true) {
                ArrayList<d> arrayList = cVar.b;
                if (i3 >= arrayList.size()) {
                    canvas.restore();
                    return;
                }
                d dVar = arrayList.get(i3);
                if (dVar instanceof c) {
                    a((c) dVar, matrix3, canvas, i, i2);
                } else {
                    if (dVar instanceof e) {
                        e eVar = (e) dVar;
                        float f3 = i / this.j;
                        float f4 = i2 / this.k;
                        float fMin = Math.min(f3, f4);
                        Matrix matrix4 = this.c;
                        matrix4.set(matrix3);
                        matrix4.postScale(f3, f4);
                        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                        matrix3.mapVectors(fArr);
                        float fHypot = (float) Math.hypot(fArr[r11], fArr[c]);
                        matrix2 = matrix3;
                        float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                        float f5 = (fArr[r11] * fArr[3]) - (fArr[1] * fArr[2]);
                        float fMax = Math.max(fHypot, fHypot2);
                        float fAbs = fMax > 0.0f ? Math.abs(f5) / fMax : 0.0f;
                        if (fAbs != 0.0f) {
                            eVar.getClass();
                            Path path = this.a;
                            path.reset();
                            C0841vo.a[] aVarArr = eVar.a;
                            if (aVarArr != null) {
                                C0841vo.a.b(aVarArr, path);
                            }
                            Path path2 = this.b;
                            path2.reset();
                            if (eVar instanceof a) {
                                path2.setFillType(eVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                path2.addPath(path, matrix4);
                                canvas.clipPath(path2);
                            } else {
                                b bVar = (b) eVar;
                                float f6 = bVar.j;
                                if (f6 == 0.0f) {
                                    f = 1.0f;
                                    if (bVar.k != 1.0f) {
                                    }
                                    path2.addPath(path, matrix4);
                                    j9 = bVar.g;
                                    if (j9.a != null && j9.c == 0) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        if (this.e == null) {
                                            Paint paint3 = new Paint(1);
                                            this.e = paint3;
                                            paint3.setStyle(Paint.Style.FILL);
                                        }
                                        paint2 = this.e;
                                        shader2 = j9.a;
                                        if (shader2 != null) {
                                            shader2.setLocalMatrix(matrix4);
                                            paint2.setShader(shader2);
                                            paint2.setAlpha(Math.round(bVar.i * 255.0f));
                                        } else {
                                            paint2.setShader(null);
                                            paint2.setAlpha(Config.RETURN_CODE_CANCEL);
                                            int i4 = j9.c;
                                            float f7 = bVar.i;
                                            PorterDuff.Mode mode = C0778tx.k;
                                            paint2.setColor((i4 & 16777215) | (((int) (Color.alpha(i4) * f7)) << 24));
                                        }
                                        paint2.setColorFilter(null);
                                        if (bVar.c == 0) {
                                            fillType = Path.FillType.WINDING;
                                        } else {
                                            fillType = Path.FillType.EVEN_ODD;
                                        }
                                        path2.setFillType(fillType);
                                        canvas.drawPath(path2, paint2);
                                    }
                                    j10 = bVar.e;
                                    if (j10.a == null || j10.c != 0) {
                                        if (this.d == null) {
                                            Paint paint4 = new Paint(1);
                                            this.d = paint4;
                                            paint4.setStyle(Paint.Style.STROKE);
                                        }
                                        paint = this.d;
                                        join = bVar.n;
                                        if (join != null) {
                                            paint.setStrokeJoin(join);
                                        }
                                        cap = bVar.m;
                                        if (cap != null) {
                                            paint.setStrokeCap(cap);
                                        }
                                        paint.setStrokeMiter(bVar.o);
                                        shader = j10.a;
                                        if (shader != null) {
                                            shader.setLocalMatrix(matrix4);
                                            paint.setShader(shader);
                                            paint.setAlpha(Math.round(bVar.h * 255.0f));
                                        } else {
                                            paint.setShader(null);
                                            paint.setAlpha(Config.RETURN_CODE_CANCEL);
                                            int i5 = j10.c;
                                            float f8 = bVar.h;
                                            PorterDuff.Mode mode2 = C0778tx.k;
                                            paint.setColor((i5 & 16777215) | (((int) (Color.alpha(i5) * f8)) << 24));
                                        }
                                        paint.setColorFilter(null);
                                        paint.setStrokeWidth(bVar.f * fAbs * fMin);
                                        canvas.drawPath(path2, paint);
                                    }
                                } else {
                                    f = 1.0f;
                                }
                                float f9 = bVar.l;
                                float f10 = (f6 + f9) % f;
                                float f11 = (bVar.k + f9) % f;
                                if (this.f == null) {
                                    this.f = new PathMeasure();
                                }
                                this.f.setPath(path, r11);
                                float length = this.f.getLength();
                                float f12 = f10 * length;
                                float f13 = f11 * length;
                                path.reset();
                                if (f12 > f13) {
                                    this.f.getSegment(f12, length, path, true);
                                    f2 = 0.0f;
                                    this.f.getSegment(0.0f, f13, path, true);
                                } else {
                                    f2 = 0.0f;
                                    this.f.getSegment(f12, f13, path, true);
                                }
                                path.rLineTo(f2, f2);
                                path2.addPath(path, matrix4);
                                j9 = bVar.g;
                                if (j9.a != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    if (this.e == null) {
                                        Paint paint5 = new Paint(1);
                                        this.e = paint5;
                                        paint5.setStyle(Paint.Style.FILL);
                                    }
                                    paint2 = this.e;
                                    shader2 = j9.a;
                                    if (shader2 != null) {
                                        shader2.setLocalMatrix(matrix4);
                                        paint2.setShader(shader2);
                                        paint2.setAlpha(Math.round(bVar.i * 255.0f));
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(Config.RETURN_CODE_CANCEL);
                                        int i6 = j9.c;
                                        float f14 = bVar.i;
                                        PorterDuff.Mode mode3 = C0778tx.k;
                                        paint2.setColor((i6 & 16777215) | (((int) (Color.alpha(i6) * f14)) << 24));
                                    }
                                    paint2.setColorFilter(null);
                                    if (bVar.c == 0) {
                                        fillType = Path.FillType.WINDING;
                                    } else {
                                        fillType = Path.FillType.EVEN_ODD;
                                    }
                                    path2.setFillType(fillType);
                                    canvas.drawPath(path2, paint2);
                                }
                                j10 = bVar.e;
                                if (j10.a == null) {
                                    if (this.d == null) {
                                        Paint paint6 = new Paint(1);
                                        this.d = paint6;
                                        paint6.setStyle(Paint.Style.STROKE);
                                    }
                                    paint = this.d;
                                    join = bVar.n;
                                    if (join != null) {
                                        paint.setStrokeJoin(join);
                                    }
                                    cap = bVar.m;
                                    if (cap != null) {
                                        paint.setStrokeCap(cap);
                                    }
                                    paint.setStrokeMiter(bVar.o);
                                    shader = j10.a;
                                    if (shader != null) {
                                        shader.setLocalMatrix(matrix4);
                                        paint.setShader(shader);
                                        paint.setAlpha(Math.round(bVar.h * 255.0f));
                                    } else {
                                        paint.setShader(null);
                                        paint.setAlpha(Config.RETURN_CODE_CANCEL);
                                        int i7 = j10.c;
                                        float f15 = bVar.h;
                                        PorterDuff.Mode mode4 = C0778tx.k;
                                        paint.setColor((i7 & 16777215) | (((int) (Color.alpha(i7) * f15)) << 24));
                                    }
                                    paint.setColorFilter(null);
                                    paint.setStrokeWidth(bVar.f * fAbs * fMin);
                                    canvas.drawPath(path2, paint);
                                } else {
                                    if (this.d == null) {
                                        Paint paint7 = new Paint(1);
                                        this.d = paint7;
                                        paint7.setStyle(Paint.Style.STROKE);
                                    }
                                    paint = this.d;
                                    join = bVar.n;
                                    if (join != null) {
                                        paint.setStrokeJoin(join);
                                    }
                                    cap = bVar.m;
                                    if (cap != null) {
                                        paint.setStrokeCap(cap);
                                    }
                                    paint.setStrokeMiter(bVar.o);
                                    shader = j10.a;
                                    if (shader != null) {
                                        shader.setLocalMatrix(matrix4);
                                        paint.setShader(shader);
                                        paint.setAlpha(Math.round(bVar.h * 255.0f));
                                    } else {
                                        paint.setShader(null);
                                        paint.setAlpha(Config.RETURN_CODE_CANCEL);
                                        int i8 = j10.c;
                                        float f16 = bVar.h;
                                        PorterDuff.Mode mode5 = C0778tx.k;
                                        paint.setColor((i8 & 16777215) | (((int) (Color.alpha(i8) * f16)) << 24));
                                    }
                                    paint.setColorFilter(null);
                                    paint.setStrokeWidth(bVar.f * fAbs * fMin);
                                    canvas.drawPath(path2, paint);
                                }
                            }
                        }
                    }
                    i3++;
                    matrix3 = matrix2;
                    c = 1;
                    r11 = 0;
                }
                matrix2 = matrix3;
                i3++;
                matrix3 = matrix2;
                c = 1;
                r11 = 0;
            }
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.l;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.l = i;
        }

        public f(f fVar) {
            this.c = new Matrix();
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = Config.RETURN_CODE_CANCEL;
            this.m = null;
            this.n = null;
            C0497m3<String, Object> c0497m3 = new C0497m3<>();
            this.o = c0497m3;
            this.g = new c(fVar.g, c0497m3);
            this.a = new Path(fVar.a);
            this.b = new Path(fVar.b);
            this.h = fVar.h;
            this.i = fVar.i;
            this.j = fVar.j;
            this.k = fVar.k;
            this.l = fVar.l;
            this.m = fVar.m;
            String str = fVar.m;
            if (str != null) {
                c0497m3.put(str, this);
            }
            this.n = fVar.n;
        }
    }
}
