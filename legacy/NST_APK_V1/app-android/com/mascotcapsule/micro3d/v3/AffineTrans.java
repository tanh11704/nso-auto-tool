package com.mascotcapsule.micro3d.v3;

import defpackage.P5;
import defpackage.V0;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AffineTrans {
    public int m00;
    public int m01;
    public int m02;
    public int m03;
    public int m10;
    public int m11;
    public int m12;
    public int m13;
    public int m20;
    public int m21;
    public int m22;
    public int m23;

    public AffineTrans(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.m00 = i;
        this.m01 = i2;
        this.m02 = i3;
        this.m03 = i4;
        this.m10 = i5;
        this.m11 = i6;
        this.m12 = i7;
        this.m13 = i8;
        this.m20 = i9;
        this.m21 = i10;
        this.m22 = i11;
        this.m23 = i12;
    }

    private void mulA2(AffineTrans affineTrans, AffineTrans affineTrans2) {
        int i = affineTrans.m00;
        int i2 = affineTrans.m01;
        int i3 = affineTrans.m02;
        int i4 = affineTrans.m10;
        int i5 = affineTrans.m11;
        int i6 = affineTrans.m12;
        int i7 = affineTrans.m20;
        int i8 = affineTrans.m21;
        int i9 = affineTrans.m22;
        int i10 = affineTrans2.m00;
        int i11 = affineTrans2.m01;
        int i12 = affineTrans2.m02;
        int i13 = affineTrans2.m03;
        int i14 = affineTrans2.m10;
        int i15 = affineTrans2.m11;
        int i16 = affineTrans2.m12;
        int i17 = affineTrans2.m13;
        int i18 = affineTrans2.m20;
        int i19 = affineTrans2.m21;
        int i20 = affineTrans2.m22;
        int i21 = affineTrans2.m23;
        this.m00 = V0.m(i3, i18, (i2 * i14) + (i * i10), 2048) >> 12;
        this.m01 = V0.m(i3, i19, (i2 * i15) + (i * i11), 2048) >> 12;
        this.m02 = V0.m(i3, i20, (i2 * i16) + (i * i12), 2048) >> 12;
        this.m03 = (V0.m(i3, i21, (i2 * i17) + (i * i13), 2048) >> 12) + affineTrans.m03;
        this.m10 = V0.m(i6, i18, (i5 * i14) + (i4 * i10), 2048) >> 12;
        this.m11 = V0.m(i6, i19, (i5 * i15) + (i4 * i11), 2048) >> 12;
        this.m12 = V0.m(i6, i20, (i5 * i16) + (i4 * i12), 2048) >> 12;
        this.m13 = (V0.m(i6, i21, (i5 * i17) + (i4 * i13), 2048) >> 12) + affineTrans.m13;
        this.m20 = V0.m(i9, i18, (i8 * i14) + (i7 * i10), 2048) >> 12;
        this.m21 = V0.m(i9, i19, (i15 * i8) + (i7 * i11), 2048) >> 12;
        this.m22 = V0.m(i9, i20, (i8 * i16) + (i7 * i12), 2048) >> 12;
        this.m23 = (V0.m(i9, i21, (i8 * i17) + (i7 * i13), 2048) >> 12) + affineTrans.m23;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AffineTrans)) {
            return false;
        }
        AffineTrans affineTrans = (AffineTrans) obj;
        return this.m00 == affineTrans.m00 && this.m01 == affineTrans.m01 && this.m02 == affineTrans.m02 && this.m03 == affineTrans.m03 && this.m10 == affineTrans.m10 && this.m11 == affineTrans.m11 && this.m12 == affineTrans.m12 && this.m13 == affineTrans.m13 && this.m20 == affineTrans.m20 && this.m21 == affineTrans.m21 && this.m22 == affineTrans.m22 && this.m23 == affineTrans.m23;
    }

    public final void get(int[] iArr) {
        get(iArr, 0);
    }

    public final void lookAt(Vector3D vector3D, Vector3D vector3D2, Vector3D vector3D3) {
        if (vector3D == null || vector3D2 == null || vector3D3 == null) {
            throw null;
        }
        int i = -vector3D.x;
        int i2 = -vector3D.y;
        int i3 = -vector3D.z;
        Vector3D vector3DOuterProduct = Vector3D.outerProduct(vector3D2, vector3D3);
        vector3DOuterProduct.unit();
        int i4 = vector3DOuterProduct.x;
        this.m00 = i4;
        int i5 = vector3DOuterProduct.y;
        this.m01 = i5;
        int i6 = vector3DOuterProduct.z;
        this.m02 = i6;
        this.m03 = V0.m(i3, i6, (i5 * i2) + (i4 * i), 2048) >> 12;
        Vector3D vector3DOuterProduct2 = Vector3D.outerProduct(vector3D2, vector3DOuterProduct);
        vector3DOuterProduct2.unit();
        int i7 = vector3DOuterProduct2.x;
        this.m10 = i7;
        int i8 = vector3DOuterProduct2.y;
        this.m11 = i8;
        int i9 = vector3DOuterProduct2.z;
        this.m12 = i9;
        this.m13 = V0.m(i3, i9, (i8 * i2) + (i7 * i), 2048) >> 12;
        vector3DOuterProduct2.set(vector3D2);
        vector3DOuterProduct2.unit();
        int i10 = vector3DOuterProduct2.x;
        this.m20 = i10;
        int i11 = vector3DOuterProduct2.y;
        this.m21 = i11;
        int i12 = vector3DOuterProduct2.z;
        this.m22 = i12;
        this.m23 = V0.m(i3, i12, (i2 * i11) + (i * i10), 2048) >> 12;
    }

    public final void mul(AffineTrans affineTrans) {
        affineTrans.getClass();
        mulA2(this, affineTrans);
    }

    public final void multiply(AffineTrans affineTrans) {
        mulA2(this, affineTrans);
    }

    public final void rotationV(Vector3D vector3D, int i) {
        setRotation(vector3D, i);
    }

    public final void rotationX(int i) {
        int iCos = Util3D.cos(i);
        int iSin = Util3D.sin(i);
        this.m00 = 4096;
        this.m01 = 0;
        this.m02 = 0;
        this.m10 = 0;
        this.m11 = iCos;
        this.m12 = -iSin;
        this.m20 = 0;
        this.m21 = iSin;
        this.m22 = iCos;
    }

    public final void rotationY(int i) {
        int iCos = Util3D.cos(i);
        int iSin = Util3D.sin(i);
        this.m00 = iCos;
        this.m01 = 0;
        this.m02 = iSin;
        this.m10 = 0;
        this.m11 = 4096;
        this.m12 = 0;
        this.m20 = -iSin;
        this.m21 = 0;
        this.m22 = iCos;
    }

    public final void rotationZ(int i) {
        int iCos = Util3D.cos(i);
        int iSin = Util3D.sin(i);
        this.m00 = iCos;
        this.m01 = -iSin;
        this.m02 = 0;
        this.m10 = iSin;
        this.m11 = iCos;
        this.m12 = 0;
        this.m20 = 0;
        this.m21 = 0;
        this.m22 = 4096;
    }

    public final void set(int[] iArr, int i) {
        iArr.getClass();
        if (i < 0 || iArr.length - i < 12) {
            throw new IllegalArgumentException();
        }
        this.m00 = iArr[i];
        this.m01 = iArr[i + 1];
        this.m02 = iArr[i + 2];
        this.m03 = iArr[i + 3];
        this.m10 = iArr[i + 4];
        this.m11 = iArr[i + 5];
        this.m12 = iArr[i + 6];
        this.m13 = iArr[i + 7];
        this.m20 = iArr[i + 8];
        this.m21 = iArr[i + 9];
        this.m22 = iArr[i + 10];
        this.m23 = iArr[i + 11];
    }

    public final void setIdentity() {
        this.m00 = 4096;
        this.m01 = 0;
        this.m02 = 0;
        this.m03 = 0;
        this.m10 = 0;
        this.m11 = 4096;
        this.m12 = 0;
        this.m13 = 0;
        this.m20 = 0;
        this.m21 = 0;
        this.m22 = 4096;
        this.m23 = 0;
    }

    public final void setRotation(Vector3D vector3D, int i) {
        vector3D.getClass();
        int i2 = vector3D.x;
        int i3 = vector3D.y;
        int i4 = vector3D.z;
        int iCos = Util3D.cos(i);
        int iSin = Util3D.sin(i);
        int i5 = ((i2 * iSin) + 2048) >> 12;
        int i6 = ((i3 * iSin) + 2048) >> 12;
        int i7 = ((iSin * i4) + 2048) >> 12;
        int i8 = 4096 - iCos;
        int i9 = (((((i2 * i3) + 2048) >> 12) * i8) + 2048) >> 12;
        int i10 = (((((i3 * i4) + 2048) >> 12) * i8) + 2048) >> 12;
        int i11 = (((((i2 * i4) + 2048) >> 12) * i8) + 2048) >> 12;
        this.m00 = ((((((i2 * i2) + 2048) >> 12) * i8) + 2048) >> 12) + iCos;
        this.m01 = i9 - i7;
        this.m02 = i11 + i6;
        this.m10 = i7 + i9;
        this.m11 = ((((((i3 * i3) + 2048) >> 12) * i8) + 2048) >> 12) + iCos;
        this.m20 = i11 - i6;
        this.m12 = i10 - i5;
        this.m21 = i5 + i10;
        this.m22 = iCos + ((((((i4 * i4) + 2048) >> 12) * i8) + 2048) >> 12);
    }

    public final void setRotationX(int i) {
        rotationX(i);
    }

    public final void setRotationY(int i) {
        rotationY(i);
    }

    public final void setRotationZ(int i) {
        rotationZ(i);
    }

    public final void setViewTrans(Vector3D vector3D, Vector3D vector3D2, Vector3D vector3D3) {
        lookAt(vector3D, vector3D2, vector3D3);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{");
        sb.append(this.m00);
        sb.append(", ");
        sb.append(this.m01);
        sb.append(", ");
        sb.append(this.m02);
        sb.append(", ");
        sb.append(this.m03);
        sb.append(", ");
        sb.append(this.m10);
        sb.append(", ");
        sb.append(this.m11);
        sb.append(", ");
        sb.append(this.m12);
        sb.append(", ");
        sb.append(this.m13);
        sb.append(", ");
        sb.append(this.m20);
        sb.append(", ");
        sb.append(this.m21);
        sb.append(", ");
        sb.append(this.m22);
        sb.append(", ");
        return P5.m(sb, this.m23, "}");
    }

    public final Vector3D transPoint(Vector3D vector3D) {
        return transform(vector3D);
    }

    public final Vector3D transform(Vector3D vector3D) {
        vector3D.getClass();
        int i = vector3D.x;
        int i2 = this.m00 * i;
        int i3 = vector3D.y;
        int i4 = (this.m01 * i3) + i2;
        int i5 = vector3D.z;
        return new Vector3D((V0.m(i5, this.m02, i4, 2048) >> 12) + this.m03, (V0.m(i5, this.m12, (this.m11 * i3) + (this.m10 * i), 2048) >> 12) + this.m13, (V0.m(i5, this.m22, (i3 * this.m21) + (i * this.m20), 2048) >> 12) + this.m23);
    }

    public final void get(int[] iArr, int i) {
        iArr.getClass();
        if (i < 0 || iArr.length - i < 12) {
            throw new IllegalArgumentException();
        }
        iArr[i] = this.m00;
        iArr[i + 1] = this.m01;
        iArr[i + 2] = this.m02;
        iArr[i + 3] = this.m03;
        iArr[i + 4] = this.m10;
        iArr[i + 5] = this.m11;
        iArr[i + 6] = this.m12;
        iArr[i + 7] = this.m13;
        iArr[i + 8] = this.m20;
        iArr[i + 9] = this.m21;
        iArr[i + 10] = this.m22;
        iArr[i + 11] = this.m23;
    }

    public final void multiply(AffineTrans affineTrans, AffineTrans affineTrans2) {
        mulA2(affineTrans, affineTrans2);
    }

    public final void mul(AffineTrans affineTrans, AffineTrans affineTrans2) {
        if (affineTrans != null && affineTrans2 != null) {
            mulA2(affineTrans, affineTrans2);
            return;
        }
        throw null;
    }

    public AffineTrans() {
    }

    public AffineTrans(AffineTrans affineTrans) {
        set(affineTrans);
    }

    public final void set(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.m00 = i;
        this.m01 = i2;
        this.m02 = i3;
        this.m03 = i4;
        this.m10 = i5;
        this.m11 = i6;
        this.m12 = i7;
        this.m13 = i8;
        this.m20 = i9;
        this.m21 = i10;
        this.m22 = i11;
        this.m23 = i12;
    }

    public AffineTrans(int[][] iArr) {
        set(iArr);
    }

    public AffineTrans(int[] iArr) {
        set(iArr);
    }

    public AffineTrans(int[] iArr, int i) {
        set(iArr, i);
    }

    public final void set(AffineTrans affineTrans) {
        affineTrans.getClass();
        this.m00 = affineTrans.m00;
        this.m01 = affineTrans.m01;
        this.m02 = affineTrans.m02;
        this.m03 = affineTrans.m03;
        this.m10 = affineTrans.m10;
        this.m11 = affineTrans.m11;
        this.m12 = affineTrans.m12;
        this.m13 = affineTrans.m13;
        this.m20 = affineTrans.m20;
        this.m21 = affineTrans.m21;
        this.m22 = affineTrans.m22;
        this.m23 = affineTrans.m23;
    }

    public final void set(int[][] iArr) {
        iArr.getClass();
        if (iArr.length >= 3) {
            int[] iArr2 = iArr[0];
            if (iArr2.length >= 4) {
                int[] iArr3 = iArr[1];
                if (iArr3.length >= 4) {
                    int[] iArr4 = iArr[2];
                    if (iArr4.length >= 4) {
                        this.m00 = iArr2[0];
                        this.m01 = iArr2[1];
                        this.m02 = iArr2[2];
                        this.m03 = iArr2[3];
                        this.m10 = iArr3[0];
                        this.m11 = iArr3[1];
                        this.m12 = iArr3[2];
                        this.m13 = iArr3[3];
                        this.m20 = iArr4[0];
                        this.m21 = iArr4[1];
                        this.m22 = iArr4[2];
                        this.m23 = iArr4[3];
                        return;
                    }
                }
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public final void set(int[] iArr) {
        set(iArr, 0);
    }
}
