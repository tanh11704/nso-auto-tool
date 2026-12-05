package com.vodafone.v10.graphics.j3d;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Effect3D extends com.mascotcapsule.micro3d.v3.Effect3D {
    public Effect3D() {
    }

    public void setLight(Light light) {
        setLight((com.mascotcapsule.micro3d.v3.Light) light);
    }

    public void setSphereMap(Texture texture) {
        setSphereMap((com.mascotcapsule.micro3d.v3.Texture) texture);
    }

    public Effect3D(Light light, int i, boolean z, Texture texture) {
        super(light, i, z, texture);
    }
}
