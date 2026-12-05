package defpackage;

import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import java.util.Comparator;

/* JADX INFO: renamed from: t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AspectRatioUtil.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0748t3 {
    public static final Rational a = new Rational(4, 3);
    public static final Rational b = new Rational(3, 4);
    public static final Rational c = new Rational(16, 9);
    public static final Rational d = new Rational(9, 16);

    /* JADX INFO: renamed from: t3$a */
    /* JADX INFO: compiled from: AspectRatioUtil.java */
    public static final class a implements Comparator<Rational> {
        public final RectF a;
        public final Rational b;

        public a(Rational rational, Rational rational2) {
            this.b = rational2 == null ? new Rational(4, 3) : rational2;
            this.a = b(rational);
        }

        public static float a(RectF rectF, RectF rectF2) {
            return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
        }

        public final RectF b(Rational rational) {
            if (rational.floatValue() == this.b.floatValue()) {
                return new RectF(0.0f, 0.0f, this.b.getNumerator(), this.b.getDenominator());
            }
            return rational.floatValue() > this.b.floatValue() ? new RectF(0.0f, 0.0f, this.b.getNumerator(), (rational.getDenominator() * this.b.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * this.b.getDenominator()) / rational.getDenominator(), this.b.getDenominator());
        }

        @Override // java.util.Comparator
        public final int compare(Rational rational, Rational rational2) {
            Rational rationalI = V.i(rational);
            Rational rationalI2 = V.i(rational2);
            boolean z = false;
            if (rationalI.equals(rationalI2)) {
                return 0;
            }
            RectF rectFB = b(rationalI);
            RectF rectFB2 = b(rationalI2);
            RectF rectF = this.a;
            boolean z2 = rectFB.width() >= rectF.width() && rectFB.height() >= rectF.height();
            if (rectFB2.width() >= rectF.width() && rectFB2.height() >= rectF.height()) {
                z = true;
            }
            if (z2 && z) {
                return (int) Math.signum((rectFB.height() * rectFB.width()) - (rectFB2.height() * rectFB2.width()));
            }
            if (z2) {
                return -1;
            }
            if (z) {
                return 1;
            }
            return -((int) Math.signum(a(rectFB, rectF) - a(rectFB2, rectF)));
        }
    }

    public static boolean a(Size size, Rational rational) {
        Size size2 = C0131bt.b;
        if (rational == null) {
            return false;
        }
        if (!rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            if (size.getHeight() * size.getWidth() < C0131bt.a(size2)) {
                return false;
            }
            int width = size.getWidth();
            int height = size.getHeight();
            Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
            int i = width % 16;
            if (i != 0 || height % 16 != 0) {
                if (i == 0) {
                    return b(height, width, rational);
                }
                if (height % 16 == 0) {
                    return b(width, height, rational2);
                }
                return false;
            }
            if (!b(Math.max(0, height - 16), width, rational) && !b(Math.max(0, width - 16), height, rational2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(int i, int i2, Rational rational) {
        C0509mf.d(i2 % 16 == 0);
        double numerator = rational.getNumerator() * i;
        double denominator = rational.getDenominator();
        Double.isNaN(numerator);
        Double.isNaN(denominator);
        double d2 = numerator / denominator;
        return d2 > ((double) Math.max(0, i2 + (-16))) && d2 < ((double) (i2 + 16));
    }
}
