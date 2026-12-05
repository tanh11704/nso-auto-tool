package com.vodafone.v10.graphics.j3d;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Light extends com.mascotcapsule.micro3d.v3.Light {
    public Light() {
    }

    public void setDirection(Vector3D vector3D) {
        setDirection((com.mascotcapsule.micro3d.v3.Vector3D) vector3D);
    }

    public Light(Vector3D vector3D, int i, int i2) {
        super(vector3D, i, i2);
    }

    @Override // com.mascotcapsule.micro3d.v3.Light
    public Vector3D getDirection() {
        return (Vector3D) super.getDirection();
    }
}
