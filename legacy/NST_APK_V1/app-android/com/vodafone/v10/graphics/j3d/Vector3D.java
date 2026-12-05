package com.vodafone.v10.graphics.j3d;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Vector3D extends com.mascotcapsule.micro3d.v3.Vector3D {
    public Vector3D() {
    }

    public int innerProduct(Vector3D vector3D) {
        return innerProduct((com.mascotcapsule.micro3d.v3.Vector3D) vector3D);
    }

    public void outerProduct(Vector3D vector3D) {
        outerProduct((com.mascotcapsule.micro3d.v3.Vector3D) vector3D);
    }

    public Vector3D(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    public static int innerProduct(Vector3D vector3D, Vector3D vector3D2) {
        if (vector3D == null || vector3D2 == null) {
            throw null;
        }
        return vector3D.innerProduct(vector3D2);
    }

    public static Vector3D outerProduct(Vector3D vector3D, Vector3D vector3D2) {
        if (vector3D == null || vector3D2 == null) {
            throw null;
        }
        Vector3D vector3D3 = new Vector3D();
        int i = vector3D.y;
        int i2 = vector3D2.z;
        int i3 = vector3D.z;
        vector3D3.x = (i * i2) - (vector3D2.y * i3);
        int i4 = vector3D2.x;
        int i5 = vector3D.x;
        vector3D3.y = (i3 * i4) - (i2 * i5);
        vector3D3.z = (i5 * vector3D2.y) - (vector3D.y * i4);
        return vector3D3;
    }
}
