package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Camera extends Node {
    public static final int GENERIC = 48;
    public static final int PARALLEL = 49;
    public static final int PERSPECTIVE = 50;

    public Camera() {
        super(_ctor(Interface.getHandle()));
    }

    private static native long _ctor(long j);

    private static native int _getProjectionAsParams(long j, float[] fArr);

    private static native int _getProjectionAsTransform(long j, byte[] bArr);

    private static native void _setGeneric(long j, byte[] bArr);

    private static native void _setParallel(long j, float f, float f2, float f3, float f4);

    private static native void _setPerspective(long j, float f, float f2, float f3, float f4);

    public int getProjection(Transform transform) {
        return _getProjectionAsTransform(this.handle, transform != null ? transform.matrix : null);
    }

    public void setGeneric(Transform transform) {
        _setGeneric(this.handle, transform.matrix);
    }

    public void setParallel(float f, float f2, float f3, float f4) {
        _setParallel(this.handle, f, f2, f3, f4);
    }

    public void setPerspective(float f, float f2, float f3, float f4) {
        _setPerspective(this.handle, f, f2, f3, f4);
    }

    public Camera(long j) {
        super(j);
    }

    public int getProjection(float[] fArr) {
        return _getProjectionAsParams(this.handle, fArr);
    }
}
