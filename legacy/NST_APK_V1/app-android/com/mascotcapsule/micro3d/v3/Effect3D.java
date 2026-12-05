package com.mascotcapsule.micro3d.v3;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Effect3D {
    public static final int NORMAL_SHADING = 0;
    public static final int TOON_SHADING = 1;
    boolean isLighting;
    boolean isReflection;
    boolean isToonShading;
    boolean isTransparency;
    Light light;
    int mShading;
    Texture mTexture;
    int mToonHigh;
    int mToonLow;
    int mToonThreshold;

    public Effect3D() {
        this.mShading = 0;
        this.isTransparency = true;
    }

    public final Light getLight() {
        return this.light;
    }

    public final int getShading() {
        return this.mShading;
    }

    public final int getShadingType() {
        return this.mShading;
    }

    public final Texture getSphereMap() {
        return this.mTexture;
    }

    public final Texture getSphereTexture() {
        return this.mTexture;
    }

    public final int getThreshold() {
        return this.mToonThreshold;
    }

    public final int getThresholdHigh() {
        return this.mToonHigh;
    }

    public final int getThresholdLow() {
        return this.mToonLow;
    }

    public final int getToonHigh() {
        return this.mToonHigh;
    }

    public final int getToonLow() {
        return this.mToonLow;
    }

    public final int getToonThreshold() {
        return this.mToonThreshold;
    }

    public final boolean isSemiTransparentEnabled() {
        return this.isTransparency;
    }

    public final boolean isTransparency() {
        return this.isTransparency;
    }

    public void set(Effect3D effect3D) {
        this.mShading = effect3D.mShading;
        this.mTexture = effect3D.mTexture;
        this.mToonHigh = effect3D.mToonHigh;
        this.mToonLow = effect3D.mToonLow;
        this.mToonThreshold = effect3D.mToonThreshold;
        this.isTransparency = effect3D.isTransparency;
        this.isLighting = effect3D.isLighting;
        this.isReflection = effect3D.isReflection;
        this.isToonShading = effect3D.isToonShading;
        Light light = effect3D.light;
        if (light == null) {
            this.light = null;
            return;
        }
        Light light2 = this.light;
        if (light2 == null) {
            this.light = new Light(light);
        } else {
            light2.set(light);
        }
    }

    public final void setLight(Light light) {
        this.light = light;
        this.isLighting = light != null;
    }

    public final void setSemiTransparentEnabled(boolean z) {
        this.isTransparency = z;
    }

    public final void setShading(int i) {
        setShadingType(i);
    }

    public final void setShadingType(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException();
        }
        this.mShading = i;
    }

    public final void setSphereMap(Texture texture) {
        setSphereTexture(texture);
    }

    public final void setSphereTexture(Texture texture) {
        if (texture != null && !texture.isSphere) {
            throw new IllegalArgumentException();
        }
        this.mTexture = texture;
    }

    public final void setThreshold(int i, int i2, int i3) {
        setToonParams(i, i2, i3);
    }

    public final void setToonParams(int i, int i2, int i3) {
        if (i < 0 || i > 255) {
            throw new IllegalArgumentException();
        }
        if (i2 < 0 || i2 > 255) {
            throw new IllegalArgumentException();
        }
        if (i3 < 0 || i3 > 255) {
            throw new IllegalArgumentException();
        }
        this.mToonThreshold = i;
        this.mToonHigh = i2;
        this.mToonLow = i3;
    }

    public final void setTransparency(boolean z) {
        this.isTransparency = z;
    }

    public Effect3D(Light light, int i, boolean z, Texture texture) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException();
        }
        if (texture != null && !texture.isSphere) {
            throw new IllegalArgumentException();
        }
        setLight(light);
        this.mShading = i;
        this.isTransparency = z;
        this.mTexture = texture;
    }

    public Effect3D(Effect3D effect3D) {
        Light light = effect3D.light;
        this.light = light == null ? null : new Light(light);
        this.mShading = effect3D.mShading;
        this.mTexture = effect3D.mTexture;
        this.mToonHigh = effect3D.mToonHigh;
        this.mToonLow = effect3D.mToonLow;
        this.mToonThreshold = effect3D.mToonThreshold;
        this.isTransparency = effect3D.isTransparency;
        this.isLighting = effect3D.isLighting;
        this.isReflection = effect3D.isReflection;
        this.isToonShading = effect3D.isToonShading;
    }
}
