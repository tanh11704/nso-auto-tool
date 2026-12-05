package com.mascotcapsule.micro3d.v3;

import android.util.SparseIntArray;
import defpackage.V0;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class Action {
    final Bone[] boneActions;
    SparseIntArray dynamic;
    final int keyframes;
    final float[] matrices;

    public static final class Animation {
        private final int[] keys;
        final float[][] values;

        public Animation(int i) {
            this.keys = new int[i];
            this.values = (float[][]) Array.newInstance((Class<?>) Float.TYPE, i, 3);
        }

        public void get(float f, float[] fArr) {
            int[] iArr = this.keys;
            int length = iArr.length;
            int i = length - 1;
            if (f >= iArr[i]) {
                float[] fArr2 = this.values[i];
                fArr[0] = fArr2[0];
                fArr[1] = fArr2[1];
                fArr[2] = fArr2[2];
                return;
            }
            for (int i2 = length - 2; i2 >= 0; i2--) {
                int[] iArr2 = this.keys;
                int i3 = iArr2[i2];
                float f2 = i3;
                if (f2 <= f) {
                    float[][] fArr3 = this.values;
                    float[] fArr4 = fArr3[i2];
                    float f3 = fArr4[0];
                    float f4 = fArr4[1];
                    float f5 = fArr4[2];
                    if (f2 == f) {
                        fArr[0] = f3;
                        fArr[1] = f4;
                        fArr[2] = f5;
                        return;
                    }
                    int i4 = i2 + 1;
                    int i5 = iArr2[i4];
                    float[] fArr5 = fArr3[i4];
                    float f6 = (f - f2) / (i5 - i3);
                    fArr[0] = V0.l(fArr5[0], f3, f6, f3);
                    fArr[1] = V0.l(fArr5[1], f4, f6, f4);
                    fArr[2] = V0.l(fArr5[2], f5, f6, f5);
                    return;
                }
            }
        }

        public void set(int i, int i2, float f, float f2, float f3) {
            this.keys[i] = i2;
            float[] fArr = this.values[i];
            fArr[0] = f;
            fArr[1] = f2;
            fArr[2] = f3;
        }
    }

    public static final class Bone {
        private int frame = -1;
        final float[] matrix;
        private final int mtxOffset;
        RollAnim roll;
        Animation rotate;
        Animation scale;
        Animation translate;
        private final int type;

        public Bone(int i, int i2, float[] fArr) {
            this.type = i;
            this.mtxOffset = i2;
            this.matrix = fArr;
        }

        private void roll(float[] fArr, float f) {
            if (f == 0.0f) {
                return;
            }
            double d = f;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            int i = this.mtxOffset;
            float f2 = fArr[i];
            float f3 = fArr[i + 4];
            float f4 = fArr[i + 8];
            float f5 = fArr[i + 1];
            float f6 = fArr[i + 5];
            float f7 = fArr[i + 9];
            fArr[i] = (f5 * fSin) + (f2 * fCos);
            fArr[i + 4] = (f6 * fSin) + (f3 * fCos);
            fArr[i + 8] = (f7 * fSin) + (f4 * fCos);
            fArr[i + 1] = (f5 * fCos) - (f2 * fSin);
            fArr[i + 5] = (f6 * fCos) - (f3 * fSin);
            fArr[i + 9] = (f7 * fCos) - (f4 * fSin);
        }

        private void rotate(float[] fArr, float f, float f2, float f3) {
            if (f == 0.0f && f2 == 0.0f) {
                if (f3 < 0.0f) {
                    int i = this.mtxOffset;
                    fArr[i + 5] = -1.0f;
                    fArr[i + 10] = -1.0f;
                    return;
                }
                return;
            }
            float fSqrt = 1.0f / ((float) Math.sqrt((f3 * f3) + ((f2 * f2) + (f * f))));
            float f4 = f * fSqrt;
            float f5 = f3 * fSqrt;
            float f6 = -(f2 * fSqrt);
            float fSqrt2 = 1.0f / ((float) Math.sqrt((f4 * f4) + (f6 * f6)));
            float f7 = f6 * fSqrt2;
            float f8 = f4 * fSqrt2;
            float fSqrt3 = (float) Math.sqrt(1.0f - (f5 * f5));
            if (1.0f == f7 && 0.0f == f8) {
                int i2 = this.mtxOffset;
                fArr[i2 + 5] = f5;
                fArr[i2 + 6] = -fSqrt3;
                fArr[i2 + 9] = fSqrt3;
                fArr[i2 + 10] = f5;
                return;
            }
            if (0.0f == f7 && 1.0f == f8) {
                int i3 = this.mtxOffset;
                fArr[i3] = f5;
                fArr[i3 + 2] = fSqrt3;
                fArr[i3 + 8] = -fSqrt3;
                fArr[i3 + 10] = f5;
                return;
            }
            float f9 = 1.0f - f5;
            float f10 = f7 * fSqrt3;
            float f11 = fSqrt3 * f8;
            int i4 = this.mtxOffset;
            fArr[i4] = (f7 * f7 * f9) + f5;
            float f12 = f7 * f8 * f9;
            fArr[i4 + 1] = f12;
            fArr[i4 + 2] = f11;
            fArr[i4 + 4] = f12;
            fArr[i4 + 5] = (f8 * f8 * f9) + f5;
            fArr[i4 + 6] = -f10;
            fArr[i4 + 8] = -f11;
            fArr[i4 + 9] = f10;
            fArr[i4 + 10] = f5;
        }

        public void setFrame(int i) {
            if (this.frame == i) {
                return;
            }
            this.frame = i;
            float f = i / 65536.0f;
            float[] fArr = this.matrix;
            int i2 = this.type;
            if (i2 == 2) {
                System.arraycopy(Utils.IDENTITY_AFFINE, 0, fArr, this.mtxOffset, 12);
                float[] fArr2 = new float[3];
                this.translate.get(f, fArr2);
                int i3 = this.mtxOffset;
                fArr[i3 + 3] = fArr2[0];
                fArr[i3 + 7] = fArr2[1];
                fArr[i3 + 11] = fArr2[2];
                this.rotate.get(f, fArr2);
                rotate(fArr, fArr2[0], fArr2[1], fArr2[2]);
                roll(fArr, this.roll.get(f));
                this.scale.get(f, fArr2);
                float f2 = fArr2[0];
                float f3 = fArr2[1];
                float f4 = fArr2[2];
                int i4 = this.mtxOffset;
                fArr[i4] = fArr[i4] * f2;
                int i5 = i4 + 1;
                fArr[i5] = fArr[i5] * f3;
                int i6 = i4 + 2;
                fArr[i6] = fArr[i6] * f4;
                int i7 = i4 + 4;
                fArr[i7] = fArr[i7] * f2;
                int i8 = i4 + 5;
                fArr[i8] = fArr[i8] * f3;
                int i9 = i4 + 6;
                fArr[i9] = fArr[i9] * f4;
                int i10 = i4 + 8;
                fArr[i10] = fArr[i10] * f2;
                int i11 = i4 + 9;
                fArr[i11] = fArr[i11] * f3;
                int i12 = i4 + 10;
                fArr[i12] = fArr[i12] * f4;
                return;
            }
            if (i2 == 3) {
                System.arraycopy(Utils.IDENTITY_AFFINE, 0, fArr, this.mtxOffset, 12);
                float[] fArr3 = (float[]) this.translate.values[0].clone();
                int i13 = this.mtxOffset;
                fArr[i13 + 3] = fArr3[0];
                fArr[i13 + 7] = fArr3[1];
                fArr[i13 + 11] = fArr3[2];
                this.rotate.get(f, fArr3);
                rotate(fArr, fArr3[0], fArr3[1], fArr3[2]);
                roll(fArr, this.roll.values[0]);
                return;
            }
            if (i2 == 4) {
                System.arraycopy(Utils.IDENTITY_AFFINE, 0, fArr, this.mtxOffset, 12);
                float[] fArr4 = new float[3];
                this.rotate.get(f, fArr4);
                rotate(fArr, fArr4[0], fArr4[1], fArr4[2]);
                roll(fArr, this.roll.get(f));
                return;
            }
            if (i2 == 5) {
                System.arraycopy(Utils.IDENTITY_AFFINE, 0, fArr, this.mtxOffset, 12);
                float[] fArr5 = new float[3];
                this.rotate.get(f, fArr5);
                rotate(fArr, fArr5[0], fArr5[1], fArr5[2]);
                return;
            }
            if (i2 != 6) {
                return;
            }
            System.arraycopy(Utils.IDENTITY_AFFINE, 0, fArr, this.mtxOffset, 12);
            float[] fArr6 = new float[3];
            this.translate.get(f, fArr6);
            int i14 = this.mtxOffset;
            fArr[i14 + 3] = fArr6[0];
            fArr[i14 + 7] = fArr6[1];
            fArr[i14 + 11] = fArr6[2];
            this.rotate.get(f, fArr6);
            rotate(fArr, fArr6[0], fArr6[1], fArr6[2]);
            roll(fArr, this.roll.get(f));
        }
    }

    public static final class RollAnim {
        private final int[] keys;
        final float[] values;

        public RollAnim(int i) {
            this.keys = new int[i];
            this.values = new float[i];
        }

        public float get(float f) {
            int[] iArr = this.keys;
            int length = iArr.length;
            int i = length - 1;
            if (f >= iArr[i]) {
                return this.values[i];
            }
            for (int i2 = length - 2; i2 >= 0; i2--) {
                int[] iArr2 = this.keys;
                int i3 = iArr2[i2];
                float f2 = i3;
                if (f2 <= f) {
                    float[] fArr = this.values;
                    float f3 = fArr[i2];
                    if (f2 == f) {
                        return f3;
                    }
                    int i4 = i2 + 1;
                    return V0.l(f, f2, (fArr[i4] - f3) / (iArr2[i4] - i3), f3);
                }
            }
            return 0.0f;
        }

        public void set(int i, int i2, float f) {
            this.keys[i] = i2;
            this.values[i] = f;
        }
    }

    public Action(int i, int i2) {
        this.keyframes = i;
        this.boneActions = new Bone[i2];
        this.matrices = new float[i2 * 12];
    }
}
