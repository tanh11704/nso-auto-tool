package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Light extends Node {
    public static final int AMBIENT = 128;
    public static final int DIRECTIONAL = 129;
    public static final int OMNI = 130;
    public static final int SPOT = 131;

    public Light() {
        super(_ctor(Interface.getHandle()));
    }

    private static native long _ctor(long j);

    private static native float _getAttenuation(long j, int i);

    private static native int _getColor(long j);

    private static native float _getIntensity(long j);

    private static native int _getMode(long j);

    private static native float _getSpotAngle(long j);

    private static native float _getSpotExponent(long j);

    private static native void _setAttenuation(long j, float f, float f2, float f3);

    private static native void _setColor(long j, int i);

    private static native void _setIntensity(long j, float f);

    private static native void _setMode(long j, int i);

    private static native void _setSpotAngle(long j, float f);

    private static native void _setSpotExponent(long j, float f);

    public int getColor() {
        return _getColor(this.handle);
    }

    public float getConstantAttenuation() {
        return _getAttenuation(this.handle, 0);
    }

    public float getIntensity() {
        return _getIntensity(this.handle);
    }

    public float getLinearAttenuation() {
        return _getAttenuation(this.handle, 1);
    }

    public int getMode() {
        return _getMode(this.handle);
    }

    public float getQuadraticAttenuation() {
        return _getAttenuation(this.handle, 2);
    }

    public float getSpotAngle() {
        return _getSpotAngle(this.handle);
    }

    public float getSpotExponent() {
        return _getSpotExponent(this.handle);
    }

    public void setAttenuation(float f, float f2, float f3) {
        _setAttenuation(this.handle, f, f2, f3);
    }

    public void setColor(int i) {
        _setColor(this.handle, i);
    }

    public void setIntensity(float f) {
        _setIntensity(this.handle, f);
    }

    public void setMode(int i) {
        _setMode(this.handle, i);
    }

    public void setSpotAngle(float f) {
        _setSpotAngle(this.handle, f);
    }

    public void setSpotExponent(float f) {
        _setSpotExponent(this.handle, f);
    }

    public Light(long j) {
        super(j);
    }
}
