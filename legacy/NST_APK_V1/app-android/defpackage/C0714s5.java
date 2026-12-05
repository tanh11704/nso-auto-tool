package defpackage;

import android.graphics.Color;

/* JADX INFO: renamed from: s5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CamColor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0714s5 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public C0714s5(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public static C0714s5 a(int i) {
        C0707ry c0707ry = C0707ry.k;
        float fC = C0505mb.C(Color.red(i));
        float fC2 = C0505mb.C(Color.green(i));
        float fC3 = C0505mb.C(Color.blue(i));
        float[][] fArr = C0505mb.g;
        float[] fArr2 = fArr[0];
        float f = (fArr2[2] * fC3) + (fArr2[1] * fC2) + (fArr2[0] * fC);
        float[] fArr3 = fArr[1];
        float f2 = (fArr3[2] * fC3) + (fArr3[1] * fC2) + (fArr3[0] * fC);
        float[] fArr4 = fArr[2];
        float[] fArr5 = {f, f2, (fC3 * fArr4[2]) + (fC2 * fArr4[1]) + (fC * fArr4[0])};
        float[][] fArr6 = C0505mb.d;
        float f3 = fArr5[0];
        float[] fArr7 = fArr6[0];
        float f4 = fArr7[0] * f3;
        float f5 = fArr5[1];
        float f6 = (fArr7[1] * f5) + f4;
        float f7 = fArr5[2];
        float f8 = (fArr7[2] * f7) + f6;
        float[] fArr8 = fArr6[1];
        float f9 = (fArr8[2] * f7) + (fArr8[1] * f5) + (fArr8[0] * f3);
        float[] fArr9 = fArr6[2];
        float f10 = (f7 * fArr9[2]) + (f5 * fArr9[1]) + (f3 * fArr9[0]);
        float[] fArr10 = c0707ry.g;
        float f11 = fArr10[0] * f8;
        float f12 = fArr10[1] * f9;
        float f13 = fArr10[2] * f10;
        float fAbs = Math.abs(f11);
        float f14 = c0707ry.h;
        double d = fAbs * f14;
        Double.isNaN(d);
        float fPow = (float) Math.pow(d / 100.0d, 0.42d);
        double dAbs = Math.abs(f12) * f14;
        Double.isNaN(dAbs);
        float fPow2 = (float) Math.pow(dAbs / 100.0d, 0.42d);
        double dAbs2 = Math.abs(f13) * f14;
        Double.isNaN(dAbs2);
        float fPow3 = (float) Math.pow(dAbs2 / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f11) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f12) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f13) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d2 = fSignum;
        Double.isNaN(d2);
        double d3 = fSignum2;
        Double.isNaN(d3);
        double d4 = fSignum3;
        Double.isNaN(d4);
        float f15 = ((float) (((d3 * (-12.0d)) + (d2 * 11.0d)) + d4)) / 11.0f;
        double d5 = fSignum + fSignum2;
        Double.isNaN(d4);
        Double.isNaN(d5);
        float f16 = ((float) (d5 - (d4 * 2.0d))) / 9.0f;
        float f17 = fSignum2 * 20.0f;
        float f18 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f17)) / 20.0f;
        float f19 = (((fSignum * 40.0f) + f17) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f16, f15)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f20 = fAtan2;
        float f21 = (3.1415927f * f20) / 180.0f;
        float f22 = f19 * c0707ry.b;
        float f23 = c0707ry.a;
        float f24 = c0707ry.d;
        float fPow4 = ((float) Math.pow(f22 / f23, c0707ry.j * f24)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f25 = f23 + 4.0f;
        double d6 = ((double) f20) < 20.14d ? 360.0f + f20 : f20;
        Double.isNaN(d6);
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, c0707ry.f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((d6 * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c0707ry.e) * c0707ry.c) * ((float) Math.sqrt((f16 * f16) + (f15 * f15)))) / (f18 + 0.305f), 0.9d));
        double d7 = fPow4;
        Double.isNaN(d7);
        float fSqrt = fPow5 * ((float) Math.sqrt(d7 / 100.0d));
        float f26 = c0707ry.i * fSqrt;
        Math.sqrt((fPow5 * f24) / f25);
        float f27 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f26 * 0.0228f) + 1.0f)) * 43.85965f;
        double d8 = f21;
        return new C0714s5(f20, fSqrt, fPow4, f27, fLog * ((float) Math.cos(d8)), fLog * ((float) Math.sin(d8)));
    }

    public static C0714s5 b(float f, float f2, float f3) {
        C0707ry c0707ry = C0707ry.k;
        float f4 = c0707ry.d;
        double d = f;
        Double.isNaN(d);
        double d2 = d / 100.0d;
        Math.sqrt(d2);
        float f5 = c0707ry.a + 4.0f;
        float f6 = c0707ry.i * f2;
        Math.sqrt(((f2 / ((float) Math.sqrt(d2))) * c0707ry.d) / f5);
        float f7 = (1.7f * f) / ((0.007f * f) + 1.0f);
        double d3 = f6;
        Double.isNaN(d3);
        float fLog = ((float) Math.log((d3 * 0.0228d) + 1.0d)) * 43.85965f;
        double d4 = (3.1415927f * f3) / 180.0f;
        return new C0714s5(f3, f2, f, f7, fLog * ((float) Math.cos(d4)), fLog * ((float) Math.sin(d4)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    public final int c(C0707ry c0707ry) {
        float fSqrt;
        float f = this.b;
        double d = f;
        float f2 = this.c;
        if (d != 0.0d) {
            double d2 = f2;
            if (d2 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                Double.isNaN(d2);
                fSqrt = f / ((float) Math.sqrt(d2 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        double d3 = fSqrt;
        double dPow = Math.pow(1.64d - Math.pow(0.29d, c0707ry.f), 0.73d);
        Double.isNaN(d3);
        float fPow = (float) Math.pow(d3 / dPow, 1.1111111111111112d);
        double d4 = (this.a * 3.1415927f) / 180.0f;
        Double.isNaN(d4);
        float fCos = ((float) (Math.cos(2.0d + d4) + 3.8d)) * 0.25f;
        double d5 = f2;
        Double.isNaN(d5);
        double d6 = c0707ry.d;
        Double.isNaN(d6);
        double d7 = 1.0d / d6;
        double d8 = c0707ry.j;
        Double.isNaN(d8);
        float fPow2 = c0707ry.a * ((float) Math.pow(d5 / 100.0d, d7 / d8));
        float f3 = fCos * 3846.1538f * c0707ry.e * c0707ry.c;
        float f4 = fPow2 / c0707ry.b;
        float fSin = (float) Math.sin(d4);
        float fCos2 = (float) Math.cos(d4);
        float f5 = (((0.305f + f4) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f3 * 23.0f)));
        float f6 = fCos2 * f5;
        float f7 = f5 * fSin;
        float f8 = f4 * 460.0f;
        float f9 = ((288.0f * f7) + ((451.0f * f6) + f8)) / 1403.0f;
        float f10 = ((f8 - (891.0f * f6)) - (261.0f * f7)) / 1403.0f;
        float f11 = ((f8 - (f6 * 220.0f)) - (f7 * 6300.0f)) / 1403.0f;
        double dAbs = Math.abs(f9);
        Double.isNaN(dAbs);
        double dAbs2 = Math.abs(f9);
        Double.isNaN(dAbs2);
        float fMax = (float) Math.max(0.0d, (dAbs * 27.13d) / (400.0d - dAbs2));
        float fSignum = Math.signum(f9);
        float f12 = 100.0f / c0707ry.h;
        float fPow3 = fSignum * f12 * ((float) Math.pow(fMax, 2.380952380952381d));
        double dAbs3 = Math.abs(f10);
        Double.isNaN(dAbs3);
        double dAbs4 = Math.abs(f10);
        Double.isNaN(dAbs4);
        float fSignum2 = Math.signum(f10) * f12 * ((float) Math.pow((float) Math.max(0.0d, (dAbs3 * 27.13d) / (400.0d - dAbs4)), 2.380952380952381d));
        double dAbs5 = Math.abs(f11);
        Double.isNaN(dAbs5);
        double dAbs6 = Math.abs(f11);
        Double.isNaN(dAbs6);
        float fSignum3 = Math.signum(f11) * f12 * ((float) Math.pow((float) Math.max(0.0d, (dAbs5 * 27.13d) / (400.0d - dAbs6)), 2.380952380952381d));
        float[] fArr = c0707ry.g;
        float f13 = fPow3 / fArr[0];
        float f14 = fSignum2 / fArr[1];
        float f15 = fSignum3 / fArr[2];
        float[][] fArr2 = C0505mb.e;
        float[] fArr3 = fArr2[0];
        float f16 = (fArr3[2] * f15) + (fArr3[1] * f14) + (fArr3[0] * f13);
        float[] fArr4 = fArr2[1];
        float f17 = (fArr4[2] * f15) + (fArr4[1] * f14) + (fArr4[0] * f13);
        float[] fArr5 = fArr2[2];
        return C0826v9.a(f16, f17, (f15 * fArr5[2]) + (f14 * fArr5[1]) + (f13 * fArr5[0]));
    }
}
