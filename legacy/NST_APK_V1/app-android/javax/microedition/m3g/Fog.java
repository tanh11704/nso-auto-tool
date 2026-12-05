package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Fog extends Object3D {
    public static final int EXPONENTIAL = 80;
    public static final int LINEAR = 81;

    public Fog() {
        super(_ctor(Interface.getHandle()));
    }

    private static native long _ctor(long j);

    private static native int _getColor(long j);

    private static native float _getDensity(long j);

    private static native float _getDistance(long j, int i);

    private static native int _getMode(long j);

    private static native void _setColor(long j, int i);

    private static native void _setDensity(long j, float f);

    private static native void _setLinear(long j, float f, float f2);

    private static native void _setMode(long j, int i);

    public int getColor() {
        return _getColor(this.handle);
    }

    public float getDensity() {
        return _getDensity(this.handle);
    }

    public float getFarDistance() {
        return _getDistance(this.handle, 1);
    }

    public int getMode() {
        return _getMode(this.handle);
    }

    public float getNearDistance() {
        return _getDistance(this.handle, 0);
    }

    public void setColor(int i) {
        _setColor(this.handle, i);
    }

    public void setDensity(float f) {
        _setDensity(this.handle, f);
    }

    public void setLinear(float f, float f2) {
        _setLinear(this.handle, f, f2);
    }

    public void setMode(int i) {
        _setMode(this.handle, i);
    }

    public Fog(long j) {
        super(j);
    }
}
