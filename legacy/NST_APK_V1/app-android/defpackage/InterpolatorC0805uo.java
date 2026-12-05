package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: uo, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PathInterpolatorCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class InterpolatorC0805uo implements Interpolator {
    public float[] a;
    public float[] b;

    public InterpolatorC0805uo(Context context, AttributeSet attributeSet, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayE = Nw.e(context.getResources(), context.getTheme(), attributeSet, C0567o1.l);
        if (Nw.d(xmlResourceParser, "pathData")) {
            String strC = Nw.c(typedArrayE, xmlResourceParser, "pathData", 4);
            Path pathD = C0841vo.d(strC);
            if (pathD == null) {
                throw new InflateException(P5.l("The path is null, which is created from ", strC));
            }
            a(pathD);
        } else {
            if (!Nw.d(xmlResourceParser, "controlX1")) {
                throw new InflateException("pathInterpolator requires the controlX1 attribute");
            }
            if (!Nw.d(xmlResourceParser, "controlY1")) {
                throw new InflateException("pathInterpolator requires the controlY1 attribute");
            }
            float f = !Nw.d(xmlResourceParser, "controlX1") ? 0.0f : typedArrayE.getFloat(0, 0.0f);
            float f2 = !Nw.d(xmlResourceParser, "controlY1") ? 0.0f : typedArrayE.getFloat(1, 0.0f);
            boolean zD = Nw.d(xmlResourceParser, "controlX2");
            if (zD != Nw.d(xmlResourceParser, "controlY2")) {
                throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
            }
            if (zD) {
                float f3 = !Nw.d(xmlResourceParser, "controlX2") ? 0.0f : typedArrayE.getFloat(2, 0.0f);
                float f4 = !Nw.d(xmlResourceParser, "controlY2") ? 0.0f : typedArrayE.getFloat(3, 0.0f);
                Path path = new Path();
                path.moveTo(0.0f, 0.0f);
                path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
                a(path);
            } else {
                Path path2 = new Path();
                path2.moveTo(0.0f, 0.0f);
                path2.quadTo(f, f2, 1.0f, 1.0f);
                a(path2);
            }
        }
        typedArrayE.recycle();
    }

    public final void a(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int iMin = Math.min(3000, ((int) (length / 0.002f)) + 1);
        if (iMin <= 0) {
            throw new IllegalArgumentException("The Path has a invalid length " + length);
        }
        this.a = new float[iMin];
        this.b = new float[iMin];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < iMin; i2++) {
            pathMeasure.getPosTan((i2 * length) / (iMin - 1), fArr, null);
            this.a[i2] = fArr[0];
            this.b[i2] = fArr[1];
        }
        if (Math.abs(this.a[0]) <= 1.0E-5d && Math.abs(this.b[0]) <= 1.0E-5d) {
            int i3 = iMin - 1;
            if (Math.abs(this.a[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.b[i3] - 1.0f) <= 1.0E-5d) {
                float f = 0.0f;
                int i4 = 0;
                while (i < iMin) {
                    float[] fArr2 = this.a;
                    int i5 = i4 + 1;
                    float f2 = fArr2[i4];
                    if (f2 < f) {
                        throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f2);
                    }
                    fArr2[i] = f2;
                    i++;
                    f = f2;
                    i4 = i5;
                }
                if (pathMeasure.nextContour()) {
                    throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                }
                return;
            }
        }
        StringBuilder sb = new StringBuilder("The Path must start at (0,0) and end at (1,1) start: ");
        sb.append(this.a[0]);
        sb.append(",");
        sb.append(this.b[0]);
        sb.append(" end:");
        int i6 = iMin - 1;
        sb.append(this.a[i6]);
        sb.append(",");
        sb.append(this.b[i6]);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int length = this.a.length - 1;
        int i = 0;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.a[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.a;
        float f2 = fArr[length];
        float f3 = fArr[i];
        float f4 = f2 - f3;
        if (f4 == 0.0f) {
            return this.b[i];
        }
        float f5 = (f - f3) / f4;
        float[] fArr2 = this.b;
        float f6 = fArr2[i];
        return V0.l(fArr2[length], f6, f5, f6);
    }
}
