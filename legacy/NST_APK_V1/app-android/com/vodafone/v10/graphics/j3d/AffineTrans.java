package com.vodafone.v10.graphics.j3d;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AffineTrans extends com.mascotcapsule.micro3d.v3.AffineTrans {
    public AffineTrans() {
    }

    public void multiply(AffineTrans affineTrans) {
        multiply((com.mascotcapsule.micro3d.v3.AffineTrans) affineTrans);
    }

    public void rotationV(Vector3D vector3D, int i) {
        setRotation(vector3D, i);
    }

    public void setViewTrans(Vector3D vector3D, Vector3D vector3D2, Vector3D vector3D3) {
        setViewTrans((com.mascotcapsule.micro3d.v3.Vector3D) vector3D, (com.mascotcapsule.micro3d.v3.Vector3D) vector3D2, (com.mascotcapsule.micro3d.v3.Vector3D) vector3D3);
    }

    public Vector3D transPoint(Vector3D vector3D) {
        vector3D.getClass();
        int i = vector3D.x;
        int i2 = this.m00 * i;
        int i3 = vector3D.y;
        int i4 = (this.m01 * i3) + i2;
        int i5 = vector3D.z;
        return new Vector3D((((this.m02 * i5) + i4) >> 12) + this.m03, (((this.m12 * i5) + ((this.m11 * i3) + (this.m10 * i))) >> 12) + this.m13, (((i5 * this.m22) + ((i3 * this.m21) + (i * this.m20))) >> 12) + this.m23);
    }

    public AffineTrans(int[][] iArr) {
        super(iArr);
    }

    public void multiply(AffineTrans affineTrans, AffineTrans affineTrans2) {
        multiply((com.mascotcapsule.micro3d.v3.AffineTrans) affineTrans, (com.mascotcapsule.micro3d.v3.AffineTrans) affineTrans2);
    }
}
