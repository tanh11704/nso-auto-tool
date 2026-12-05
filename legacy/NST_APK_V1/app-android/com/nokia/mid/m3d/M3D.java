package com.nokia.mid.m3d;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class M3D {
    private int faceCount;
    private double far;
    private Graphics gc;
    private int height;
    private double near;
    private Image platformImage;
    private Texture texture;
    private int vertCount;
    private int width;
    private double[] zbuffer;
    private double[] matrix = new double[16];
    private double[] stack = new double[16];
    private double[] tempm = new double[16];
    private double[] tempr = new double[16];
    private double[] tempt = new double[16];
    private double[] temps = new double[16];
    private double[] rotm = new double[16];
    private double[] projm = new double[16];
    private boolean boundTexture = false;
    private double[] verts = new double[256];
    private double[] UVs = new double[256];
    private double[] faces = new double[384];
    private double[] faceUVs = new double[384];
    private int[] debugColors = new int[384];
    private int debugColor = 16711680;
    private int color = -16777216;
    private int clearcolor = -1;

    private void addFace(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15) {
        double[] dArr = this.faces;
        int i = this.faceCount;
        dArr[i * 3] = d;
        dArr[(i * 3) + 1] = d2;
        dArr[(i * 3) + 2] = d3;
        double[] dArr2 = this.faceUVs;
        dArr2[i * 2] = d10;
        dArr2[(i * 2) + 1] = d11;
        int i2 = i + 1;
        this.faceCount = i2;
        dArr[i2 * 3] = d4;
        dArr[(i2 * 3) + 1] = d5;
        dArr[(i2 * 3) + 2] = d6;
        dArr2[i2 * 2] = d12;
        dArr2[(i2 * 2) + 1] = d13;
        int i3 = i + 2;
        this.faceCount = i3;
        dArr[i3 * 3] = d7;
        dArr[(i3 * 3) + 1] = d8;
        dArr[(i3 * 3) + 2] = d9;
        dArr2[i3 * 2] = d14;
        dArr2[(i3 * 2) + 1] = d15;
        this.faceCount = i + 3;
    }

    private void addFace1(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15) {
        double d16 = d3 - d6;
        double d17 = this.near;
        double d18 = d3 - d9;
        addFace(d, d2, d3, ((d3 - d17) * ((d4 - d) / d16)) + d, ((d3 - d17) * ((d5 - d2) / d16)) + d2, d17, ((d3 - d17) * ((d7 - d) / d18)) + d, ((d3 - d17) * ((d8 - d2) / d18)) + d2, d17, d10, d11, d12, d13, d14, d15);
    }

    private void addFace2(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15) {
        double d16 = d3 - d9;
        double d17 = this.near;
        double d18 = ((d3 - d17) * ((d7 - d) / d16)) + d;
        double d19 = ((d3 - d17) * ((d8 - d2) / d16)) + d2;
        double d20 = d6 - d9;
        double d21 = ((d6 - d17) * ((d7 - d4) / d20)) + d4;
        double d22 = ((d6 - d17) * ((d8 - d5) / d20)) + d5;
        addFace(d, d2, d3, d4, d5, d6, d21, d22, d17, d10, d11, d12, d13, d14, d15);
        addFace(d, d2, d3, d21, d22, d17, d18, d19, d17, d10, d11, d12, d13, d14, d15);
    }

    private void addFaces(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15) {
        this.debugColor = this.color;
        double d16 = this.near;
        if (d3 <= d16 && d6 <= d16 && d9 <= d16) {
            addFace(d, d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, d12, d13, d14, d15);
            return;
        }
        if (d3 > d16 && d6 <= d16 && d9 <= d16) {
            addFace2(d4, d5, d6, d7, d8, d9, d, d2, d3, d12, d13, d14, d15, d10, d11);
            return;
        }
        if (d3 <= d16 && d6 > d16 && d9 <= d16) {
            addFace2(d, d2, d3, d7, d8, d9, d4, d5, d6, d10, d11, d14, d15, d12, d13);
            return;
        }
        if (d3 <= d16 && d6 <= d16 && d9 > d16) {
            addFace2(d, d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, d12, d13, d14, d15);
            return;
        }
        if (d3 > d16 && d6 > d16 && d9 <= d16) {
            addFace1(d7, d8, d9, d, d2, d3, d4, d5, d6, d14, d15, d10, d11, d12, d13);
            return;
        }
        if (d3 > d16 && d6 <= d16 && d9 > d16) {
            addFace1(d4, d5, d6, d, d2, d3, d7, d8, d9, d12, d13, d10, d11, d14, d15);
        } else {
            if (d3 > d16 || d6 <= d16 || d9 <= d16) {
                return;
            }
            addFace1(d, d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, d12, d13, d14, d15);
        }
    }

    private void applyMatrix(double[] dArr) {
        for (int i = 0; i < this.vertCount; i += 3) {
            double[] dArr2 = this.verts;
            double d = dArr2[i];
            int i2 = i + 1;
            double d2 = dArr2[i2];
            int i3 = i + 2;
            double d3 = dArr2[i3];
            dArr2[i] = (dArr[12] * 1.0d) + (dArr[8] * d3) + (dArr[4] * d2) + (dArr[0] * d);
            dArr2[i2] = (dArr[13] * 1.0d) + (dArr[9] * d3) + (dArr[5] * d2) + (dArr[1] * d);
            dArr2[i3] = (dArr[14] * 1.0d) + (d3 * dArr[10]) + (d2 * dArr[6]) + (d * dArr[2]);
        }
    }

    private void clone(double[] dArr, double[] dArr2) {
        System.arraycopy(dArr2, 0, dArr, 0, 16);
    }

    public static M3D createInstance() {
        return new M3D();
    }

    private void fillTriangle(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        int i;
        int iMin = (int) Math.min(Math.max(d, Math.max(d4, d7)), this.width - 1);
        int iMin2 = (int) Math.min(Math.max(d2, Math.max(d5, d8)), this.height - 1);
        int iMax = (int) Math.max(Math.min(d, Math.min(d4, d7)), 0.0d);
        int iMax2 = (int) Math.max(Math.min(d2, Math.min(d5, d8)), 0.0d);
        int i2 = iMax;
        while (i2 <= iMin) {
            int i3 = iMax2;
            while (i3 <= iMin2) {
                int i4 = iMin2;
                int i5 = iMax2;
                double d10 = i2;
                int i6 = iMin;
                double d11 = i3;
                Double.isNaN(d11);
                int i7 = i2;
                Double.isNaN(d10);
                double d12 = ((d7 - d4) * (-(d11 - d5))) - ((d10 - d4) * (-(d8 - d5)));
                Double.isNaN(d11);
                Double.isNaN(d10);
                double d13 = ((d - d7) * (-(d11 - d8))) - ((d10 - d7) * (-(d2 - d8)));
                Double.isNaN(d11);
                Double.isNaN(d10);
                double d14 = ((d4 - d) * (-(d11 - d2))) - ((d10 - d) * (-(d5 - d2)));
                if (d12 >= 0.0d && d13 >= 0.0d && d14 >= 0.0d) {
                    double d15 = ((d14 * d9) + ((d13 * d6) + (d12 * d3))) / ((d12 + d13) + d14);
                    double[] dArr = this.zbuffer;
                    int i8 = this.width;
                    if (d15 >= dArr[(i3 * i8) + i7]) {
                        dArr[(i8 * i3) + i7] = d15;
                        if (this.boundTexture) {
                            i = i7;
                            this.gc.setColorAlpha(this.texture.map(i, i3));
                        } else {
                            i = i7;
                        }
                        this.gc.drawLine(i, i3, i, i3);
                    }
                    i3++;
                    i2 = i;
                    iMax2 = i5;
                    iMin = i6;
                    iMin2 = i4;
                }
                i = i7;
                i3++;
                i2 = i;
                iMax2 = i5;
                iMin = i6;
                iMin2 = i4;
            }
            i2++;
            iMin2 = iMin2;
        }
    }

    private void identity(double[] dArr) {
        dArr[0] = 1.0d;
        dArr[1] = 0.0d;
        dArr[2] = 0.0d;
        dArr[3] = 0.0d;
        dArr[4] = 0.0d;
        dArr[5] = 1.0d;
        dArr[6] = 0.0d;
        dArr[7] = 0.0d;
        dArr[8] = 0.0d;
        dArr[9] = 0.0d;
        dArr[10] = 1.0d;
        dArr[11] = 0.0d;
        dArr[12] = 0.0d;
        dArr[13] = 0.0d;
        dArr[14] = 0.0d;
        dArr[15] = 1.0d;
    }

    private void invert(double[] dArr) {
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = dArr[2];
        double d4 = dArr[3];
        double d5 = dArr[4];
        double d6 = dArr[5];
        double d7 = dArr[6];
        double d8 = dArr[7];
        double d9 = dArr[8];
        double d10 = dArr[9];
        double d11 = dArr[10];
        double d12 = dArr[11];
        double d13 = dArr[12];
        double d14 = dArr[13];
        double d15 = dArr[14];
        double d16 = dArr[15];
        double d17 = (d * d6) - (d2 * d5);
        double d18 = (d * d7) - (d3 * d5);
        double d19 = (d * d8) - (d4 * d5);
        double d20 = (d2 * d7) - (d3 * d6);
        double d21 = (d2 * d8) - (d4 * d6);
        double d22 = (d3 * d8) - (d4 * d7);
        double d23 = (d9 * d14) - (d10 * d13);
        double d24 = (d9 * d15) - (d11 * d13);
        double d25 = (d9 * d16) - (d12 * d13);
        double d26 = (d10 * d15) - (d11 * d14);
        double d27 = (d10 * d16) - (d12 * d14);
        double d28 = (d11 * d16) - (d12 * d15);
        double d29 = (d22 * d23) + (((d20 * d25) + ((d19 * d26) + ((d17 * d28) - (d18 * d27)))) - (d21 * d24));
        if (d29 == 0.0d) {
            return;
        }
        double d30 = 1.0d / d29;
        dArr[0] = ((d8 * d26) + ((d6 * d28) - (d7 * d27))) * d30;
        dArr[1] = (((d3 * d27) - (d2 * d28)) - (d4 * d26)) * d30;
        dArr[2] = ((d16 * d20) + ((d14 * d22) - (d15 * d21))) * d30;
        dArr[3] = (((d11 * d21) - (d10 * d22)) - (d12 * d20)) * d30;
        dArr[4] = (((d7 * d25) - (d5 * d28)) - (d8 * d24)) * d30;
        dArr[5] = ((d4 * d24) + ((d28 * d) - (d3 * d25))) * d30;
        dArr[6] = (((d15 * d19) - (d13 * d22)) - (d16 * d18)) * d30;
        dArr[7] = ((d12 * d18) + ((d22 * d9) - (d11 * d19))) * d30;
        dArr[8] = ((d8 * d23) + ((d5 * d27) - (d6 * d25))) * d30;
        dArr[9] = (((d25 * d2) - (d27 * d)) - (d4 * d23)) * d30;
        dArr[10] = ((d16 * d17) + ((d13 * d21) - (d14 * d19))) * d30;
        dArr[11] = (((d19 * d10) - (d21 * d9)) - (d12 * d17)) * d30;
        dArr[12] = (((d6 * d24) - (d5 * d26)) - (d7 * d23)) * d30;
        dArr[13] = ((d3 * d23) + ((d * d26) - (d2 * d24))) * d30;
        dArr[14] = (((d14 * d18) - (d13 * d20)) - (d15 * d17)) * d30;
        dArr[15] = ((d11 * d17) + ((d9 * d20) - (d10 * d18))) * d30;
    }

    private void matmul(double[] dArr, double[] dArr2) {
        double[] dArr3 = this.tempm;
        double d = dArr[0] * dArr2[0];
        double d2 = dArr[1];
        double d3 = dArr2[4];
        double d4 = dArr[2];
        double d5 = dArr2[8];
        double d6 = dArr[3];
        double d7 = dArr2[12];
        double d8 = d6 * d7;
        dArr3[0] = d8 + (d4 * d5) + (d2 * d3) + d;
        double d9 = dArr[0];
        double d10 = dArr2[1] * d9;
        double d11 = dArr2[5];
        double d12 = dArr2[9];
        double d13 = dArr2[13];
        double d14 = d6 * d13;
        dArr3[1] = d14 + (d4 * d12) + (d2 * d11) + d10;
        double d15 = dArr2[2] * d9;
        double d16 = dArr[1];
        double d17 = dArr2[6];
        double d18 = (d16 * d17) + d15;
        double d19 = dArr2[10];
        double d20 = dArr2[14];
        dArr3[2] = (d6 * d20) + (d4 * d19) + d18;
        double d21 = d9 * dArr2[3];
        double d22 = dArr2[7];
        double d23 = (d16 * d22) + d21;
        double d24 = dArr[2];
        double d25 = dArr2[11];
        double d26 = dArr2[15];
        dArr3[3] = (d6 * d26) + (d24 * d25) + d23;
        double d27 = dArr[4];
        double d28 = dArr2[0];
        double d29 = dArr[5];
        double d30 = (d3 * d29) + (d27 * d28);
        double d31 = dArr[6];
        double d32 = (d31 * d5) + d30;
        double d33 = dArr[7];
        dArr3[4] = (d33 * d7) + d32;
        double d34 = dArr[4];
        double d35 = dArr2[1];
        double d36 = d29 * d11;
        dArr3[5] = (d33 * d13) + (d31 * d12) + d36 + (d34 * d35);
        double d37 = dArr2[2];
        double d38 = dArr[5];
        double d39 = d31 * d19;
        dArr3[6] = (d33 * d20) + d39 + (d17 * d38) + (d34 * d37);
        double d40 = dArr2[3];
        double d41 = dArr[6] * d25;
        double d42 = d33 * d26;
        dArr3[7] = d42 + d41 + (d38 * d22) + (d34 * d40);
        double d43 = dArr[8] * d28;
        double d44 = dArr[9];
        double d45 = dArr2[4];
        double d46 = dArr[10];
        double d47 = dArr[11];
        dArr3[8] = (d47 * d7) + (d5 * d46) + (d44 * d45) + d43;
        double d48 = dArr[8];
        double d49 = dArr2[5];
        double d50 = d12 * d46;
        double d51 = d47 * d13;
        dArr3[9] = d51 + d50 + (d44 * d49) + (d48 * d35);
        double d52 = dArr[9];
        double d53 = dArr2[6];
        double d54 = d46 * d19;
        dArr3[10] = (d47 * d20) + d54 + (d52 * d53) + (d48 * d37);
        double d55 = dArr2[7];
        double d56 = d47 * d26;
        dArr3[11] = d56 + (dArr[10] * d25) + (d52 * d55) + (d48 * d40);
        double d57 = dArr[12] * d28;
        double d58 = dArr[13];
        double d59 = (d45 * d58) + d57;
        double d60 = dArr[14];
        double d61 = (dArr2[8] * d60) + d59;
        double d62 = dArr[15];
        dArr3[12] = (d7 * d62) + d61;
        double d63 = dArr[12];
        double d64 = dArr2[9] * d60;
        double d65 = d13 * d62;
        dArr3[13] = d65 + d64 + (d58 * d49) + (d35 * d63);
        double d66 = dArr[13];
        double d67 = d20 * d62;
        dArr3[14] = d67 + (d60 * dArr2[10]) + (d53 * d66) + (d37 * d63);
        double d68 = d62 * d26;
        dArr3[15] = d68 + (dArr[14] * dArr2[11]) + (d66 * d55) + (d63 * d40);
        clone(dArr, dArr3);
    }

    private void projection(double[] dArr, double d, double d2, double d3, double d4) {
        double d5 = d4 - d3;
        double d6 = (-(d4 + d3)) / d5;
        double d7 = (-((d4 * 2.0d) * d3)) / d5;
        double d8 = d3 * 2.0d;
        dArr[0] = d8 / d;
        dArr[1] = 0.0d;
        dArr[2] = 0.0d;
        dArr[3] = 0.0d;
        dArr[4] = 0.0d;
        dArr[5] = d8 / d2;
        dArr[6] = 0.0d;
        dArr[7] = 0.0d;
        dArr[8] = 0.0d;
        dArr[9] = 0.0d;
        dArr[10] = d6;
        dArr[11] = -1.0d;
        dArr[12] = 0.0d;
        dArr[13] = 0.0d;
        dArr[14] = d7;
        dArr[15] = 0.0d;
    }

    public void bindTexture(int i, Texture texture) {
        this.texture = texture;
        this.boundTexture = true;
    }

    public void blit(Graphics graphics, int i, int i2, int i3, int i4) {
        graphics.drawImage(this.platformImage, i, i2, 20);
    }

    public void clear(int i) {
        this.gc.setColor(this.clearcolor);
        this.gc.fillRect(0, 0, this.width, this.height);
        this.gc.setColor(this.color);
        identity(this.matrix);
        identity(this.stack);
        int i2 = 0;
        while (true) {
            double[] dArr = this.zbuffer;
            if (i2 >= dArr.length) {
                this.boundTexture = false;
                return;
            } else {
                dArr[i2] = -128.0d;
                i2++;
            }
        }
    }

    public void clearColor4ub(byte b, byte b2, byte b3, byte b4) {
        this.clearcolor = ((b & 255) << 16) | (-16777216) | ((b2 & 255) << 8) | (b3 & 255);
    }

    public void color4ub(byte b, byte b2, byte b3, byte b4) {
        this.color = ((b & 255) << 16) | (-16777216) | ((b2 & 255) << 8) | (b3 & 255);
    }

    public void drawArrays(int i, int i2, int i3) {
        this.gc.setColor(this.color);
        applyMatrix(this.matrix);
        double[] dArr = this.verts;
        double d = (dArr[1] * this.projm[5]) / (-dArr[2]);
        int i4 = this.height;
        double d2 = i4 / 2;
        Double.isNaN(d2);
        Double.isNaN(d2);
        int i5 = (int) ((d * d2) + d2);
        this.gc.fillRect(0, i5, this.width, i4 - i5);
    }

    public void drawElementsub(int i, int i2, byte[] bArr) {
        double d;
        double d2;
        double d3;
        M3D m3d = this;
        double d4 = m3d.width / 2;
        double d5 = m3d.height / 2;
        m3d.gc.setColor(m3d.color);
        m3d.applyMatrix(m3d.matrix);
        m3d.faceCount = 0;
        int i3 = 0;
        while (i3 < bArr.length) {
            double[] dArr = m3d.verts;
            int i4 = bArr[i3];
            double d6 = dArr[i4 * 3];
            double d7 = dArr[(i4 * 3) + 1];
            double d8 = dArr[(i4 * 3) + 2];
            int i5 = bArr[i3 + 1];
            double d9 = dArr[i5 * 3];
            double d10 = dArr[(i5 * 3) + 1];
            double d11 = dArr[(i5 * 3) + 2];
            byte b = bArr[i3 + 2];
            double d12 = dArr[b * 3];
            double d13 = dArr[(b * 3) + 1];
            double d14 = dArr[(b * 3) + 2];
            double d15 = m3d.near;
            if (d8 <= d15 || d11 <= d15 || d14 <= d15) {
                double[] dArr2 = m3d.UVs;
                addFaces(d6, d7, d8, d9, d10, d11, d12, d13, d14, dArr2[i4 * 2], dArr2[(i4 * 2) + 1], dArr2[i5 * 2], dArr2[(i5 * 2) + 1], dArr2[b * 2], dArr2[(b * 2) + 1]);
            }
            i3 += 3;
            m3d = this;
            d5 = d5;
            d4 = d4;
        }
        double d16 = d5;
        double d17 = d4;
        M3D m3d2 = this;
        for (int i6 = 0; i6 < m3d2.faceCount; i6++) {
            double[] dArr3 = m3d2.faces;
            int i7 = i6 * 3;
            double d18 = dArr3[i7];
            int i8 = i7 + 1;
            double d19 = dArr3[i8];
            double d20 = dArr3[i7 + 2];
            double[] dArr4 = m3d2.projm;
            double d21 = (dArr4[8] * d20) + (dArr4[4] * d19) + (dArr4[0] * d18) + dArr4[12];
            double d22 = (dArr4[9] * d20) + (dArr4[5] * d19) + (dArr4[1] * d18) + dArr4[13];
            double d23 = dArr4[2];
            double d24 = dArr4[6];
            double d25 = dArr4[10];
            double d26 = dArr4[14];
            double d27 = (d20 * dArr4[11]) + (d19 * dArr4[7]) + (d18 * dArr4[3]) + dArr4[15];
            if (d27 != 1.0d) {
                dArr3[i7] = d21 / d27;
                dArr3[i8] = d22 / d27;
            }
        }
        int i9 = 0;
        while (i9 < m3d2.faceCount) {
            double[] dArr5 = m3d2.faces;
            int i10 = i9 * 3;
            double d28 = dArr5[i10];
            double d29 = dArr5[i10 + 1];
            double d30 = dArr5[i10 + 2];
            double d31 = dArr5[i10 + 3];
            double d32 = dArr5[i10 + 4];
            double d33 = dArr5[i10 + 5];
            double d34 = dArr5[i10 + 6];
            double d35 = dArr5[i10 + 7];
            double d36 = dArr5[i10 + 8];
            double[] dArr6 = m3d2.faceUVs;
            int i11 = i9 * 2;
            int i12 = i9;
            double d37 = dArr6[i11];
            double d38 = dArr6[i11 + 1];
            double d39 = dArr6[i11 + 2];
            double d40 = dArr6[i11 + 3];
            double d41 = dArr6[i11 + 4];
            double d42 = dArr6[i11 + 5];
            Double.isNaN(d17);
            Double.isNaN(d17);
            double d43 = (d28 * d17) + d17;
            Double.isNaN(d17);
            Double.isNaN(d17);
            double d44 = (d31 * d17) + d17;
            Double.isNaN(d17);
            Double.isNaN(d17);
            double d45 = (d34 * d17) + d17;
            Double.isNaN(d16);
            Double.isNaN(d16);
            double d46 = (d29 * d16) + d16;
            Double.isNaN(d16);
            Double.isNaN(d16);
            double d47 = (d32 * d16) + d16;
            Double.isNaN(d16);
            Double.isNaN(d16);
            double d48 = (d35 * d16) + d16;
            if (m3d2.boundTexture) {
                d = d47;
                m3d2.texture.setUVs((int) d37, (int) d38, (int) d39, (int) d40, (int) d41, (int) d42);
                d3 = d44;
                d2 = d48;
                m3d2.texture.mapto((int) d43, (int) d46, (int) d3, (int) d, (int) d45, (int) d2);
            } else {
                d = d47;
                d2 = d48;
                d3 = d44;
            }
            fillTriangle(d43, d46, d30, d3, d, d33, d45, d2, d36);
            i9 = i12 + 3;
            m3d2 = this;
        }
    }

    public void frustumxi(int i, int i2, int i3, int i4, int i5, int i6) {
        double d = i2;
        Double.isNaN(d);
        double d2 = i;
        Double.isNaN(d2);
        double d3 = i3;
        Double.isNaN(d3);
        double d4 = i4;
        Double.isNaN(d4);
        double d5 = i5;
        Double.isNaN(d5);
        double d6 = d5 / 65536.0d;
        double d7 = i6;
        Double.isNaN(d7);
        double d8 = d7 / 65536.0d;
        this.near = -d6;
        this.far = -d8;
        projection(this.projm, (d / 65536.0d) - (d2 / 65536.0d), (d3 / 65536.0d) - (d4 / 65536.0d), d6, d8);
    }

    public void loadIdentity() {
        identity(this.matrix);
    }

    public void popMatrix() {
        clone(this.matrix, this.stack);
    }

    public void pushMatrix() {
        clone(this.stack, this.matrix);
    }

    public void rotatexi(int i, int i2, int i3, int i4) {
        double d = i;
        Double.isNaN(d);
        double d2 = (d / 65536.0d) * 0.0174533d;
        if (i2 != 0) {
            double[] dArr = this.tempr;
            dArr[0] = 1.0d;
            dArr[1] = 0.0d;
            dArr[2] = 0.0d;
            dArr[3] = 0.0d;
            dArr[4] = 0.0d;
            dArr[5] = Math.cos(d2);
            this.tempr[6] = Math.sin(d2);
            double[] dArr2 = this.tempr;
            dArr2[7] = 0.0d;
            dArr2[8] = 0.0d;
            dArr2[9] = -Math.sin(d2);
            this.tempr[10] = Math.cos(d2);
            double[] dArr3 = this.tempr;
            dArr3[11] = 0.0d;
            dArr3[12] = 0.0d;
            dArr3[13] = 0.0d;
            dArr3[14] = 0.0d;
            dArr3[15] = 1.0d;
            clone(this.rotm, dArr3);
        }
        if (i3 != 0) {
            this.tempr[0] = Math.cos(d2);
            double[] dArr4 = this.tempr;
            dArr4[1] = 0.0d;
            dArr4[2] = -Math.sin(d2);
            double[] dArr5 = this.tempr;
            dArr5[3] = 0.0d;
            dArr5[4] = 0.0d;
            dArr5[5] = 1.0d;
            dArr5[6] = 0.0d;
            dArr5[7] = 0.0d;
            dArr5[8] = Math.sin(d2);
            double[] dArr6 = this.tempr;
            dArr6[9] = 0.0d;
            dArr6[10] = Math.cos(d2);
            double[] dArr7 = this.tempr;
            dArr7[11] = 0.0d;
            dArr7[12] = 0.0d;
            dArr7[13] = 0.0d;
            dArr7[14] = 0.0d;
            dArr7[15] = 1.0d;
            clone(this.rotm, dArr7);
        }
        if (i4 != 0) {
            this.tempr[0] = Math.cos(d2);
            this.tempr[1] = Math.sin(d2);
            double[] dArr8 = this.tempr;
            dArr8[2] = 0.0d;
            dArr8[3] = 0.0d;
            dArr8[4] = -Math.sin(d2);
            this.tempr[5] = Math.cos(d2);
            double[] dArr9 = this.tempr;
            dArr9[6] = 0.0d;
            dArr9[7] = 0.0d;
            dArr9[8] = 0.0d;
            dArr9[9] = 0.0d;
            dArr9[10] = 1.0d;
            dArr9[11] = 0.0d;
            dArr9[12] = 0.0d;
            dArr9[13] = 0.0d;
            dArr9[14] = 0.0d;
            dArr9[15] = 1.0d;
            clone(this.rotm, dArr9);
        }
        matmul(this.rotm, this.matrix);
        clone(this.matrix, this.rotm);
    }

    public void scalexi(int i, int i2, int i3) {
        double d = i;
        Double.isNaN(d);
        double d2 = i2;
        Double.isNaN(d2);
        double d3 = i3;
        Double.isNaN(d3);
        double[] dArr = this.temps;
        dArr[0] = d / 65536.0d;
        dArr[1] = 0.0d;
        dArr[2] = 0.0d;
        dArr[3] = 0.0d;
        dArr[4] = 0.0d;
        dArr[5] = d2 / 65536.0d;
        dArr[6] = 0.0d;
        dArr[7] = 0.0d;
        dArr[8] = 0.0d;
        dArr[9] = 0.0d;
        dArr[10] = d3 / 65536.0d;
        dArr[11] = 0.0d;
        dArr[12] = 0.0d;
        dArr[13] = 0.0d;
        dArr[14] = 0.0d;
        dArr[15] = 1.0d;
        matmul(dArr, this.matrix);
        clone(this.matrix, this.temps);
    }

    public void setupBuffers(int i, int i2, int i3) {
        this.width = i2;
        this.height = i3;
        Image imageCreateImage = Image.createImage(i2, i3);
        this.platformImage = imageCreateImage;
        this.gc = imageCreateImage.getGraphics();
        this.zbuffer = new double[this.width * this.height];
        clear(0);
    }

    public void texCoordPointerub(int i, int i2, byte[] bArr) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            this.UVs[i3] = bArr[i3];
        }
    }

    public void translatexi(int i, int i2, int i3) {
        double d = i;
        Double.isNaN(d);
        double d2 = i2;
        Double.isNaN(d2);
        double d3 = i3;
        Double.isNaN(d3);
        double[] dArr = this.tempt;
        dArr[0] = 1.0d;
        dArr[1] = 0.0d;
        dArr[2] = 0.0d;
        dArr[3] = 0.0d;
        dArr[4] = 0.0d;
        dArr[5] = 1.0d;
        dArr[6] = 0.0d;
        dArr[7] = 0.0d;
        dArr[8] = 0.0d;
        dArr[9] = 0.0d;
        dArr[10] = 1.0d;
        dArr[11] = 0.0d;
        dArr[12] = d / 65536.0d;
        dArr[13] = d2 / 65536.0d;
        dArr[14] = d3 / 65536.0d;
        dArr[15] = 1.0d;
        matmul(dArr, this.matrix);
        clone(this.matrix, this.tempt);
    }

    public void vertexPointerub(int i, int i2, byte[] bArr) {
        for (int i3 = 0; i3 < bArr.length; i3 += 3) {
            double[] dArr = this.verts;
            dArr[i3] = bArr[i3];
            int i4 = i3 + 1;
            dArr[i4] = bArr[i4];
            int i5 = i3 + 2;
            dArr[i5] = bArr[i5];
        }
        this.vertCount = bArr.length;
    }

    public void removeBuffers() {
    }

    public void cullFace(int i) {
    }

    public void disable(int i) {
    }

    public void disableClientState(int i) {
    }

    public void enable(int i) {
    }

    public void enableClientState(int i) {
    }

    public void matrixMode(int i) {
    }

    public void viewport(int i, int i2, int i3, int i4) {
    }
}
