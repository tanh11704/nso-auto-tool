package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: renamed from: xs, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0917xs {
    public final C0989zs[] a = new C0989zs[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final C0989zs g = new C0989zs();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public final boolean l = true;

    /* JADX INFO: renamed from: xs$a */
    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    public static class a {
        public static final C0917xs a = new C0917xs();
    }

    /* JADX INFO: renamed from: xs$b */
    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    public interface b {
    }

    public C0917xs() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new C0989zs();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    public final void a(C0845vs c0845vs, float f, RectF rectF, b bVar, Path path) {
        int i;
        Matrix[] matrixArr;
        float[] fArr;
        Matrix[] matrixArr2;
        C0989zs[] c0989zsArr;
        Wc wc;
        La la;
        C0548ni c0548ni;
        path.rewind();
        Path path2 = this.e;
        path2.rewind();
        Path path3 = this.f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i2 = 0;
        while (true) {
            matrixArr = this.c;
            fArr = this.h;
            matrixArr2 = this.b;
            c0989zsArr = this.a;
            if (i2 >= 4) {
                break;
            }
            if (i2 == 1) {
                la = c0845vs.g;
            } else if (i2 != 2) {
                la = i2 != 3 ? c0845vs.f : c0845vs.e;
            } else {
                la = c0845vs.h;
            }
            if (i2 == 1) {
                c0548ni = c0845vs.c;
            } else if (i2 != 2) {
                c0548ni = i2 != 3 ? c0845vs.b : c0845vs.a;
            } else {
                c0548ni = c0845vs.d;
            }
            C0989zs c0989zs = c0989zsArr[i2];
            c0548ni.getClass();
            c0548ni.r(c0989zs, f, la.a(rectF));
            int i3 = i2 + 1;
            float f2 = (i3 % 4) * 90;
            matrixArr2[i2].reset();
            PointF pointF = this.d;
            if (i2 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i2 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i2 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f2);
            C0989zs c0989zs2 = c0989zsArr[i2];
            fArr[0] = c0989zs2.c;
            fArr[1] = c0989zs2.d;
            matrixArr2[i2].mapPoints(fArr);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr[0], fArr[1]);
            matrixArr[i2].preRotate(f2);
            i2 = i3;
        }
        int i4 = 0;
        for (i = 4; i4 < i; i = 4) {
            C0989zs c0989zs3 = c0989zsArr[i4];
            fArr[0] = c0989zs3.a;
            fArr[1] = c0989zs3.b;
            matrixArr2[i4].mapPoints(fArr);
            if (i4 == 0) {
                path.moveTo(fArr[0], fArr[1]);
            } else {
                path.lineTo(fArr[0], fArr[1]);
            }
            c0989zsArr[i4].c(matrixArr2[i4], path);
            if (bVar != null) {
                C0989zs c0989zs4 = c0989zsArr[i4];
                Matrix matrix = matrixArr2[i4];
                C0551nl c0551nl = C0551nl.this;
                BitSet bitSet = c0551nl.e;
                c0989zs4.getClass();
                bitSet.set(i4, false);
                c0989zs4.b(c0989zs4.f);
                c0551nl.c[i4] = new C0953ys(new ArrayList(c0989zs4.h), new Matrix(matrix));
            }
            int i5 = i4 + 1;
            int i6 = i5 % 4;
            C0989zs c0989zs5 = c0989zsArr[i4];
            fArr[0] = c0989zs5.c;
            fArr[1] = c0989zs5.d;
            matrixArr2[i4].mapPoints(fArr);
            C0989zs c0989zs6 = c0989zsArr[i6];
            float f3 = c0989zs6.a;
            float[] fArr2 = this.i;
            fArr2[0] = f3;
            fArr2[1] = c0989zs6.b;
            matrixArr2[i6].mapPoints(fArr2);
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            C0989zs c0989zs7 = c0989zsArr[i4];
            fArr[0] = c0989zs7.c;
            fArr[1] = c0989zs7.d;
            matrixArr2[i4].mapPoints(fArr);
            float fAbs = (i4 == 1 || i4 == 3) ? Math.abs(rectF.centerX() - fArr[0]) : Math.abs(rectF.centerY() - fArr[1]);
            C0989zs[] c0989zsArr2 = c0989zsArr;
            C0989zs c0989zs8 = this.g;
            c0989zs8.e(0.0f, 270.0f, 0.0f);
            if (i4 == 1) {
                wc = c0845vs.k;
            } else if (i4 != 2) {
                wc = i4 != 3 ? c0845vs.j : c0845vs.i;
            } else {
                wc = c0845vs.l;
            }
            wc.a(fMax, fAbs, f, c0989zs8);
            Path path4 = this.j;
            path4.reset();
            c0989zs8.c(matrixArr[i4], path4);
            if (this.l && Build.VERSION.SDK_INT >= 19 && (b(path4, i4) || b(path4, i6))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = c0989zs8.a;
                fArr[1] = c0989zs8.b;
                matrixArr[i4].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                c0989zs8.c(matrixArr[i4], path2);
            } else {
                c0989zs8.c(matrixArr[i4], path);
            }
            if (bVar != null) {
                Matrix matrix2 = matrixArr[i4];
                C0551nl c0551nl2 = C0551nl.this;
                c0551nl2.e.set(i4 + 4, false);
                c0989zs8.b(c0989zs8.f);
                c0551nl2.d[i4] = new C0953ys(new ArrayList(c0989zs8.h), new Matrix(matrix2));
            }
            i4 = i5;
            c0989zsArr = c0989zsArr2;
        }
        path.close();
        path2.close();
        if (Build.VERSION.SDK_INT < 19 || path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i) {
        Path path2 = this.k;
        path2.reset();
        this.a[i].c(this.b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
