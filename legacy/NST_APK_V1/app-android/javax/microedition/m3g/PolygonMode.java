package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class PolygonMode extends Object3D {
    public static final int CULL_BACK = 160;
    public static final int CULL_FRONT = 161;
    public static final int CULL_NONE = 162;
    public static final int SHADE_FLAT = 164;
    public static final int SHADE_SMOOTH = 165;
    public static final int WINDING_CCW = 168;
    public static final int WINDING_CW = 169;

    public PolygonMode() {
        super(_ctor(Interface.getHandle()));
    }

    private static native long _ctor(long j);

    private static native int _getCulling(long j);

    private static native int _getShading(long j);

    private static native int _getWinding(long j);

    private static native boolean _isLocalCameraLightingEnabled(long j);

    private static native boolean _isPerspectiveCorrectionEnabled(long j);

    private static native boolean _isTwoSidedLightingEnabled(long j);

    private static native void _setCulling(long j, int i);

    private static native void _setLocalCameraLightingEnable(long j, boolean z);

    private static native void _setPerspectiveCorrectionEnable(long j, boolean z);

    private static native void _setShading(long j, int i);

    private static native void _setTwoSidedLightingEnable(long j, boolean z);

    private static native void _setWinding(long j, int i);

    public int getCulling() {
        return _getCulling(this.handle);
    }

    public int getShading() {
        return _getShading(this.handle);
    }

    public int getWinding() {
        return _getWinding(this.handle);
    }

    public boolean isLocalCameraLightingEnabled() {
        return _isLocalCameraLightingEnabled(this.handle);
    }

    public boolean isPerspectiveCorrectionEnabled() {
        return _isPerspectiveCorrectionEnabled(this.handle);
    }

    public boolean isTwoSidedLightingEnabled() {
        return _isTwoSidedLightingEnabled(this.handle);
    }

    public void setCulling(int i) {
        _setCulling(this.handle, i);
    }

    public void setLocalCameraLightingEnable(boolean z) {
        _setLocalCameraLightingEnable(this.handle, z);
    }

    public void setPerspectiveCorrectionEnable(boolean z) {
        _setPerspectiveCorrectionEnable(this.handle, z);
    }

    public void setShading(int i) {
        _setShading(this.handle, i);
    }

    public void setTwoSidedLightingEnable(boolean z) {
        _setTwoSidedLightingEnable(this.handle, z);
    }

    public void setWinding(int i) {
        _setWinding(this.handle, i);
    }

    public PolygonMode(long j) {
        super(j);
    }
}
