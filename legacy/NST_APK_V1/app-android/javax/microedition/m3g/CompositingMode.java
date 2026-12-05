package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class CompositingMode extends Object3D {
    public static final int ALPHA = 64;
    public static final int ALPHA_ADD = 65;
    public static final int MODULATE = 66;
    public static final int MODULATE_X2 = 67;
    public static final int REPLACE = 68;

    public CompositingMode() {
        super(_ctor(Interface.getHandle()));
    }

    private static native long _ctor(long j);

    private static native void _enableColorWrite(long j, boolean z);

    private static native void _enableDepthTest(long j, boolean z);

    private static native void _enableDepthWrite(long j, boolean z);

    private static native float _getAlphaThreshold(long j);

    private static native int _getBlending(long j);

    private static native float _getDepthOffsetFactor(long j);

    private static native float _getDepthOffsetUnits(long j);

    private static native boolean _isAlphaWriteEnabled(long j);

    private static native boolean _isColorWriteEnabled(long j);

    private static native boolean _isDepthTestEnabled(long j);

    private static native boolean _isDepthWriteEnabled(long j);

    private static native void _setAlphaThreshold(long j, float f);

    private static native void _setAlphaWriteEnable(long j, boolean z);

    private static native void _setBlending(long j, int i);

    private static native void _setDepthOffset(long j, float f, float f2);

    public float getAlphaThreshold() {
        return _getAlphaThreshold(this.handle);
    }

    public int getBlending() {
        return _getBlending(this.handle);
    }

    public float getDepthOffsetFactor() {
        return _getDepthOffsetFactor(this.handle);
    }

    public float getDepthOffsetUnits() {
        return _getDepthOffsetUnits(this.handle);
    }

    public boolean isAlphaWriteEnabled() {
        return _isAlphaWriteEnabled(this.handle);
    }

    public boolean isColorWriteEnabled() {
        return _isColorWriteEnabled(this.handle);
    }

    public boolean isDepthTestEnabled() {
        return _isDepthTestEnabled(this.handle);
    }

    public boolean isDepthWriteEnabled() {
        return _isDepthWriteEnabled(this.handle);
    }

    public void setAlphaThreshold(float f) {
        _setAlphaThreshold(this.handle, f);
    }

    public void setAlphaWriteEnable(boolean z) {
        _setAlphaWriteEnable(this.handle, z);
    }

    public void setBlending(int i) {
        _setBlending(this.handle, i);
    }

    public void setColorWriteEnable(boolean z) {
        _enableColorWrite(this.handle, z);
    }

    public void setDepthOffset(float f, float f2) {
        _setDepthOffset(this.handle, f, f2);
    }

    public void setDepthTestEnable(boolean z) {
        _enableDepthTest(this.handle, z);
    }

    public void setDepthWriteEnable(boolean z) {
        _enableDepthWrite(this.handle, z);
    }

    public CompositingMode(long j) {
        super(j);
    }
}
