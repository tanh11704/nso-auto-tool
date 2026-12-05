package com.mascotcapsule.micro3d.v3;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Light {
    private int mAmbIntensity;
    private int mDirIntensity;
    private Vector3D mDirVector;

    public Light() {
        this.mDirVector = new Vector3D(0, 0, 4096);
        this.mDirIntensity = 4096;
        this.mAmbIntensity = 0;
    }

    public final int getAmbIntensity() {
        return this.mAmbIntensity;
    }

    public final int getAmbientIntensity() {
        return this.mAmbIntensity;
    }

    public final int getDirIntensity() {
        return this.mDirIntensity;
    }

    public Vector3D getDirection() {
        return this.mDirVector;
    }

    public final Vector3D getParallelLightDirection() {
        return this.mDirVector;
    }

    public final int getParallelLightIntensity() {
        return this.mDirIntensity;
    }

    public void set(Light light) {
        this.mDirVector.set(light.mDirVector);
        this.mDirIntensity = light.mDirIntensity;
        this.mAmbIntensity = light.mAmbIntensity;
    }

    public final void setAmbIntensity(int i) {
        this.mAmbIntensity = i;
    }

    public final void setAmbientIntensity(int i) {
        this.mAmbIntensity = i;
    }

    public final void setDirIntensity(int i) {
        this.mDirIntensity = i;
    }

    public final void setDirection(Vector3D vector3D) {
        vector3D.getClass();
        this.mDirVector = vector3D;
    }

    public final void setParallelLightDirection(Vector3D vector3D) {
        vector3D.getClass();
        this.mDirVector = vector3D;
    }

    public final void setParallelLightIntensity(int i) {
        this.mDirIntensity = i;
    }

    public Light(Vector3D vector3D, int i, int i2) {
        vector3D.getClass();
        this.mDirVector = vector3D;
        this.mDirIntensity = i;
        this.mAmbIntensity = i2;
    }

    public Light(Light light) {
        this.mDirVector = new Vector3D(light.mDirVector);
        this.mDirIntensity = light.mDirIntensity;
        this.mAmbIntensity = light.mAmbIntensity;
    }
}
