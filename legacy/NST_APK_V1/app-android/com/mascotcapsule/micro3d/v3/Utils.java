package com.mascotcapsule.micro3d.v3;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class Utils {
    static final float[] IDENTITY_AFFINE = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    static final float TO_FLOAT = 2.4414062E-4f;
    static final float TO_RADIANS = 0.0015339808f;

    static {
        System.loadLibrary("micro3d");
    }

    public static native void fillBuffer(FloatBuffer floatBuffer, FloatBuffer floatBuffer2, int[] iArr);

    public static void getSpriteVertex(float[] fArr, float[] fArr2, int i, float f, float f2) {
        double d = i * TO_RADIANS;
        float fSin = (float) Math.sin(d);
        float fCos = (float) Math.cos(d);
        float f3 = fArr2[0];
        float f4 = fArr2[1];
        float f5 = fArr2[2];
        float f6 = fArr2[3];
        float f7 = -f;
        float f8 = f7 * fCos;
        float f9 = -fSin;
        float f10 = f2 * f9;
        fArr[0] = f8 + f10 + f3;
        float f11 = f7 * fSin;
        float f12 = f2 * fCos;
        fArr[1] = f11 + f12 + f4;
        fArr[2] = f5;
        fArr[3] = f6;
        float f13 = -f2;
        float f14 = f9 * f13;
        float f15 = f8 + f14 + f3;
        float f16 = f13 * fCos;
        float f17 = f11 + f16 + f4;
        fArr[4] = f15;
        fArr[5] = f17;
        fArr[6] = f5;
        fArr[7] = f6;
        float f18 = fCos * f;
        float f19 = f10 + f18 + f3;
        float f20 = f * fSin;
        float f21 = f12 + f20 + f4;
        fArr[8] = f19;
        fArr[9] = f21;
        fArr[10] = f5;
        fArr[11] = f6;
        fArr[12] = f19;
        fArr[13] = f21;
        fArr[14] = f5;
        fArr[15] = f6;
        fArr[16] = f15;
        fArr[17] = f17;
        fArr[18] = f5;
        fArr[19] = f6;
        fArr[20] = f18 + f14 + f3;
        fArr[21] = f20 + f16 + f4;
        fArr[22] = f5;
        fArr[23] = f6;
    }

    public static native void glReadPixels(int i, int i2, int i3, int i4, Bitmap bitmap);

    public static void parallelScale(float[] fArr, int i, int i2, FigureLayout figureLayout, float f, float f2) {
        float f3 = (4096.0f / figureLayout.scaleX) * f;
        float f4 = 2.0f / ((4096.0f / figureLayout.scaleY) * f2);
        float f5 = (((figureLayout.centerX + i) * 2.0f) / f) - 1.0f;
        float f6 = (((figureLayout.centerY + i2) * 2.0f) / f2) - 1.0f;
        fArr[0] = 2.0f / f3;
        fArr[4] = 0.0f;
        fArr[8] = 0.0f;
        fArr[12] = f5;
        fArr[1] = 0.0f;
        fArr[5] = f4;
        fArr[9] = 0.0f;
        fArr[13] = f6;
        fArr[2] = 0.0f;
        fArr[6] = 0.0f;
        fArr[10] = 1.5258789E-5f;
        fArr[14] = 0.0f;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
    }

    public static void parallelWH(float[] fArr, int i, int i2, FigureLayout figureLayout, float f, float f2) {
        int i3 = figureLayout.parallelWidth;
        float f3 = i3 == 0 ? 1600.0f : i3;
        int i4 = figureLayout.parallelHeight;
        float f4 = i4 == 0 ? (f2 / f) * f3 : i4;
        float f5 = (((figureLayout.centerX + i) * 2.0f) / f) - 1.0f;
        float f6 = (((figureLayout.centerY + i2) * 2.0f) / f2) - 1.0f;
        fArr[0] = 2.0f / f3;
        fArr[4] = 0.0f;
        fArr[8] = 0.0f;
        fArr[12] = f5;
        fArr[1] = 0.0f;
        fArr[5] = 2.0f / f4;
        fArr[9] = 0.0f;
        fArr[13] = f6;
        fArr[2] = 0.0f;
        fArr[6] = 0.0f;
        fArr[10] = 1.5258789E-5f;
        fArr[14] = 0.0f;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
    }

    public static void perspectiveFov(float[] fArr, int i, int i2, FigureLayout figureLayout, float f, float f2) {
        float f3 = figureLayout.near;
        float f4 = figureLayout.far;
        float f5 = 1.0f / (f3 - f4);
        double d = figureLayout.angle * TO_FLOAT;
        Double.isNaN(d);
        float fTan = 1.0f / ((float) Math.tan(d * 3.141592653589793d));
        float f6 = (((figureLayout.centerX + i) * 2.0f) / f) - 1.0f;
        float f7 = (((figureLayout.centerY + i2) * 2.0f) / f2) - 1.0f;
        fArr[0] = fTan;
        fArr[4] = 0.0f;
        fArr[8] = f6;
        fArr[12] = 0.0f;
        fArr[1] = 0.0f;
        fArr[5] = (f / f2) * fTan;
        fArr[9] = f7;
        fArr[13] = 0.0f;
        fArr[2] = 0.0f;
        fArr[6] = 0.0f;
        fArr[10] = (-(f4 + f3)) * f5;
        fArr[14] = f4 * 2.0f * f3 * f5;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 1.0f;
        fArr[15] = 0.0f;
    }

    public static void perspectiveWH(float[] fArr, int i, int i2, FigureLayout figureLayout, float f, float f2) {
        float f3 = figureLayout.far;
        float f4 = figureLayout.near;
        int i3 = figureLayout.perspectiveWidth;
        float f5 = i3 == 0 ? f : i3 * TO_FLOAT;
        int i4 = figureLayout.perspectiveHeight;
        float f6 = 1.0f / (f4 - f3);
        float f7 = f4 * 2.0f;
        float f8 = f7 / f5;
        float f9 = f7 / (i4 == 0 ? f2 : i4 * TO_FLOAT);
        float f10 = (((figureLayout.centerX + i) * 2.0f) / f) - 1.0f;
        float f11 = (((figureLayout.centerY + i2) * 2.0f) / f2) - 1.0f;
        fArr[0] = f8;
        fArr[4] = 0.0f;
        fArr[8] = f10;
        fArr[12] = 0.0f;
        fArr[1] = 0.0f;
        fArr[5] = f9;
        fArr[9] = f11;
        fArr[13] = 0.0f;
        fArr[2] = 0.0f;
        fArr[6] = 0.0f;
        fArr[10] = (-(f4 + f3)) * f6;
        fArr[14] = f3 * 2.0f * f4 * f6;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 1.0f;
        fArr[15] = 0.0f;
    }

    public static native void transform(FloatBuffer floatBuffer, FloatBuffer floatBuffer2, FloatBuffer floatBuffer3, FloatBuffer floatBuffer4, ByteBuffer byteBuffer, float[] fArr);
}
