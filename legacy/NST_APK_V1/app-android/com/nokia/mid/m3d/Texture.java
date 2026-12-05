package com.nokia.mid.m3d;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Texture {
    public int height;
    private int[] imagedata;
    public Image texture;
    public int width;
    private double[] uvm = new double[9];
    private double[] sourcem = new double[9];
    private double[] transm = new double[9];
    private double[] tempm = new double[9];
    private int[] colors = {-1, -16777216};

    public Texture(int i, int i2, Image image) {
        this.width = 0;
        this.height = 0;
        this.texture = image;
        this.width = image.getWidth();
        int height = this.texture.getHeight();
        this.height = height;
        int i3 = this.width;
        int[] iArr = new int[i3 * height];
        this.imagedata = iArr;
        this.texture.getRGB(iArr, 0, i3, 0, 0, i3, height);
    }

    private void clone(double[] dArr, double[] dArr2) {
        System.arraycopy(dArr2, 0, dArr, 0, 9);
    }

    private void inverse(double[] dArr) {
        double d = dArr[0];
        double d2 = dArr[4];
        double d3 = dArr[8];
        double d4 = dArr[7];
        double d5 = dArr[5];
        double d6 = dArr[1];
        double d7 = dArr[3];
        double d8 = dArr[6];
        double d9 = dArr[2];
        double d10 = (((d7 * d4) - (d2 * d8)) * d9) + ((((d2 * d3) - (d4 * d5)) * d) - (((d7 * d3) - (d5 * d8)) * d6));
        if (d10 == 0.0d) {
            return;
        }
        double d11 = 1.0d / d10;
        double[] dArr2 = this.tempm;
        dArr2[0] = ((d2 * d3) - (d4 * d5)) * d11;
        dArr2[1] = ((d9 * d4) - (d6 * d3)) * d11;
        double d12 = dArr[1];
        dArr2[2] = ((d12 * d5) - (d9 * d2)) * d11;
        dArr2[3] = ((d5 * d8) - (d7 * d3)) * d11;
        double d13 = dArr[0];
        double d14 = dArr[2];
        dArr2[4] = ((d3 * d13) - (d14 * d8)) * d11;
        double d15 = dArr[3];
        dArr2[5] = ((d14 * d15) - (d5 * d13)) * d11;
        double d16 = dArr[4];
        dArr2[6] = ((d15 * d4) - (d8 * d16)) * d11;
        dArr2[7] = ((dArr[6] * d12) - (d4 * d13)) * d11;
        dArr2[8] = ((d13 * d16) - (d15 * d12)) * d11;
        clone(dArr, dArr2);
    }

    private void matmul(double[] dArr, double[] dArr2) {
        double[] dArr3 = this.tempm;
        double d = dArr[0] * dArr2[0];
        double d2 = dArr[1];
        double d3 = dArr2[3];
        double d4 = dArr[2];
        double d5 = dArr2[6];
        dArr3[0] = (d4 * d5) + (d2 * d3) + d;
        double d6 = dArr[0];
        double d7 = dArr2[1] * d6;
        double d8 = dArr2[4];
        double d9 = dArr2[7];
        dArr3[1] = (d4 * d9) + (d2 * d8) + d7;
        double d10 = d6 * dArr2[2];
        double d11 = dArr[1];
        double d12 = dArr2[5];
        double d13 = dArr2[8];
        dArr3[2] = (d4 * d13) + (d11 * d12) + d10;
        double d14 = dArr[3];
        double d15 = dArr2[0];
        double d16 = dArr[4];
        double d17 = (d3 * d16) + (d14 * d15);
        double d18 = dArr[5];
        dArr3[3] = (d18 * d5) + d17;
        double d19 = dArr[3];
        double d20 = dArr2[1];
        double d21 = d16 * d8;
        dArr3[4] = (d18 * d9) + d21 + (d19 * d20);
        double d22 = dArr2[2];
        double d23 = d18 * d13;
        dArr3[5] = d23 + (dArr[4] * d12) + (d19 * d22);
        double d24 = dArr[6] * d15;
        double d25 = dArr[7];
        double d26 = (dArr2[3] * d25) + d24;
        double d27 = dArr[8];
        dArr3[6] = (d5 * d27) + d26;
        double d28 = dArr[6];
        double d29 = d9 * d27;
        dArr3[7] = d29 + (d25 * dArr2[4]) + (d20 * d28);
        double d30 = d27 * d13;
        dArr3[8] = d30 + (dArr[7] * dArr2[5]) + (d28 * d22);
        clone(dArr, dArr3);
    }

    public int map(int i, int i2) {
        double[] dArr = this.transm;
        double d = dArr[0];
        double d2 = i;
        Double.isNaN(d2);
        double d3 = dArr[1];
        double d4 = i2;
        Double.isNaN(d4);
        int i3 = (int) ((d3 * d4) + (d * d2) + dArr[2]);
        double d5 = dArr[3];
        Double.isNaN(d2);
        double d6 = d5 * d2;
        double d7 = dArr[4];
        Double.isNaN(d4);
        int i4 = (((int) ((d7 * d4) + d6 + dArr[5])) * this.width) + i3;
        if (i4 > 0) {
            int[] iArr = this.imagedata;
            if (i4 < iArr.length) {
                return this.colors[1 & iArr[i4]];
            }
        }
        return 0;
    }

    public void mapto(int i, int i2, int i3, int i4, int i5, int i6) {
        double[] dArr = this.sourcem;
        dArr[0] = i;
        dArr[1] = i3;
        dArr[2] = i5;
        dArr[3] = i2;
        dArr[4] = i4;
        dArr[5] = i6;
        dArr[6] = 1.0d;
        dArr[7] = 1.0d;
        dArr[8] = 1.0d;
        inverse(dArr);
        clone(this.transm, this.uvm);
        matmul(this.transm, this.sourcem);
        double[] dArr2 = this.transm;
        dArr2[6] = 0.0d;
        dArr2[7] = 0.0d;
        dArr2[8] = 1.0d;
    }

    public void setUVs(int i, int i2, int i3, int i4, int i5, int i6) {
        double[] dArr = this.uvm;
        int i7 = this.width;
        dArr[0] = ((i + 1) / 2) * i7;
        dArr[1] = ((i3 + 1) / 2) * i7;
        dArr[2] = ((i5 + 1) / 2) * i7;
        int i8 = this.height;
        dArr[3] = ((i2 + 1) / 2) * i8;
        dArr[4] = ((i4 + 1) / 2) * i8;
        dArr[5] = ((i6 + 1) / 2) * i8;
        dArr[6] = 1.0d;
        dArr[7] = 1.0d;
        dArr[8] = 1.0d;
    }
}
