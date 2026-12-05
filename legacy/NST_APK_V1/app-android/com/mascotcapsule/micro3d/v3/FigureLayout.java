package com.mascotcapsule.micro3d.v3;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class FigureLayout {
    AffineTrans affine;
    private AffineTrans[] affineArray;
    int angle;
    int centerX;
    int centerY;
    int far;
    int near;
    int parallelHeight;
    int parallelWidth;
    int perspectiveHeight;
    int perspectiveWidth;
    int scaleX;
    int scaleY;
    int settingIndex;

    public FigureLayout() {
        this(null, 512, 512, 0, 0);
    }

    public AffineTrans getAffineTrans() {
        return this.affine;
    }

    public final int getCenterX() {
        return this.centerX;
    }

    public final int getCenterY() {
        return this.centerY;
    }

    public final int getParallelHeight() {
        return this.parallelHeight;
    }

    public final int getParallelWidth() {
        return this.parallelWidth;
    }

    public final int getScaleX() {
        return this.scaleX;
    }

    public final int getScaleY() {
        return this.scaleY;
    }

    public final void selectAffineTrans(int i) {
        AffineTrans[] affineTransArr = this.affineArray;
        if (affineTransArr == null || i < 0 || i >= affineTransArr.length) {
            throw new IllegalArgumentException();
        }
        this.affine = affineTransArr[i];
    }

    public void set(FigureLayout figureLayout) {
        this.settingIndex = figureLayout.settingIndex;
        this.scaleY = figureLayout.scaleY;
        this.scaleX = figureLayout.scaleX;
        this.perspectiveWidth = figureLayout.perspectiveWidth;
        this.perspectiveHeight = figureLayout.perspectiveHeight;
        this.parallelWidth = figureLayout.parallelWidth;
        this.parallelHeight = figureLayout.parallelHeight;
        this.near = figureLayout.near;
        this.far = figureLayout.far;
        this.centerY = figureLayout.centerY;
        this.centerX = figureLayout.centerX;
        this.angle = figureLayout.angle;
        this.affineArray = figureLayout.affineArray;
        this.affine.set(figureLayout.affine);
    }

    public final void setAffineTrans(AffineTrans[] affineTransArr) {
        if (affineTransArr == null || affineTransArr.length == 0) {
            throw null;
        }
        for (AffineTrans affineTrans : affineTransArr) {
            affineTrans.getClass();
        }
        this.affineArray = affineTransArr;
    }

    public final void setAffineTransArray(AffineTrans[] affineTransArr) {
        setAffineTrans(affineTransArr);
    }

    public final void setCenter(int i, int i2) {
        this.centerX = i;
        this.centerY = i2;
    }

    public final void setParallelSize(int i, int i2) {
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException();
        }
        this.parallelWidth = i;
        this.parallelHeight = i2;
        this.settingIndex = Graphics3D.COMMAND_PARALLEL_SIZE;
    }

    public final void setPerspective(int i, int i2, int i3) {
        if (i >= i2 || i < 1 || i2 > 32767 || i3 < 1 || i3 > 2047) {
            throw new IllegalArgumentException();
        }
        this.near = i;
        this.far = i2;
        this.angle = i3;
        this.settingIndex = Graphics3D.COMMAND_PERSPECTIVE_FOV;
    }

    public final void setScale(int i, int i2) {
        this.scaleX = i;
        this.scaleY = i2;
        this.settingIndex = Graphics3D.COMMAND_PARALLEL_SCALE;
    }

    public FigureLayout(AffineTrans affineTrans, int i, int i2, int i3, int i4) {
        setAffineTrans(affineTrans);
        this.centerX = i3;
        this.centerY = i4;
        setScale(i, i2);
    }

    public final void setAffineTrans(AffineTrans affineTrans) {
        if (affineTrans == null) {
            affineTrans = new AffineTrans(4096, 0, 0, 0, 0, 4096, 0, 0, 0, 0, 4096, 0);
        }
        if (this.affineArray == null) {
            this.affineArray = new AffineTrans[]{affineTrans};
        }
        this.affine = affineTrans;
    }

    public final void setPerspective(int i, int i2, int i3, int i4) {
        if (i < i2 && i >= 1 && i2 <= 32767 && i3 >= 0 && i4 >= 0) {
            this.near = i;
            this.far = i2;
            this.perspectiveWidth = i3;
            this.perspectiveHeight = i4;
            this.settingIndex = Graphics3D.COMMAND_PERSPECTIVE_WH;
            return;
        }
        throw new IllegalArgumentException();
    }

    public FigureLayout(FigureLayout figureLayout) {
        this.affine = new AffineTrans(figureLayout.affine);
        this.affineArray = figureLayout.affineArray;
        this.angle = figureLayout.angle;
        this.centerX = figureLayout.centerX;
        this.centerY = figureLayout.centerY;
        this.far = figureLayout.far;
        this.near = figureLayout.near;
        this.parallelHeight = figureLayout.parallelHeight;
        this.parallelWidth = figureLayout.parallelWidth;
        this.perspectiveHeight = figureLayout.perspectiveHeight;
        this.perspectiveWidth = figureLayout.perspectiveWidth;
        this.scaleX = figureLayout.scaleX;
        this.scaleY = figureLayout.scaleY;
        this.settingIndex = figureLayout.settingIndex;
    }
}
