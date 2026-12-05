package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Material extends Object3D {
    public static final int AMBIENT = 1024;
    public static final int DIFFUSE = 2048;
    public static final int EMISSIVE = 4096;
    public static final int SPECULAR = 8192;

    public Material() {
        super(_ctor(Interface.getHandle()));
    }

    private static native long _ctor(long j);

    private static native int _getColor(long j, int i);

    private static native float _getShininess(long j);

    private static native boolean _isVertexColorTrackingEnabled(long j);

    private static native void _setColor(long j, int i, int i2);

    private static native void _setShininess(long j, float f);

    private static native void _setVertexColorTrackingEnable(long j, boolean z);

    public int getColor(int i) {
        return _getColor(this.handle, i);
    }

    public float getShininess() {
        return _getShininess(this.handle);
    }

    public boolean isVertexColorTrackingEnabled() {
        return _isVertexColorTrackingEnabled(this.handle);
    }

    public void setColor(int i, int i2) {
        _setColor(this.handle, i, i2);
    }

    public void setShininess(float f) {
        _setShininess(this.handle, f);
    }

    public void setVertexColorTrackingEnable(boolean z) {
        _setVertexColorTrackingEnable(this.handle, z);
    }

    public Material(long j) {
        super(j);
    }
}
