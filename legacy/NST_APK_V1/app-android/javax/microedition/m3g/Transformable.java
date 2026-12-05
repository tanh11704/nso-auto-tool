package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Transformable extends Object3D {
    public Transformable(long j) {
        super(j);
    }

    private static native void _getComposite(long j, byte[] bArr);

    private static native void _getOrientation(long j, float[] fArr);

    private static native void _getScale(long j, float[] fArr);

    private static native void _getTransform(long j, byte[] bArr);

    private static native void _getTranslation(long j, float[] fArr);

    private static native void _preRotate(long j, float f, float f2, float f3, float f4);

    private static native void _setOrientation(long j, float f, float f2, float f3, float f4, boolean z);

    private static native void _setScale(long j, float f, float f2, float f3, boolean z);

    private static native void _setTransform(long j, byte[] bArr);

    private static native void _setTranslation(long j, float f, float f2, float f3, boolean z);

    public void getCompositeTransform(Transform transform) {
        _getComposite(this.handle, transform.matrix);
    }

    public void getOrientation(float[] fArr) {
        _getOrientation(this.handle, fArr);
    }

    public void getScale(float[] fArr) {
        _getScale(this.handle, fArr);
    }

    public void getTransform(Transform transform) {
        _getTransform(this.handle, transform.matrix);
    }

    public void getTranslation(float[] fArr) {
        _getTranslation(this.handle, fArr);
    }

    public void postRotate(float f, float f2, float f3, float f4) {
        _setOrientation(this.handle, f, f2, f3, f4, false);
    }

    public void preRotate(float f, float f2, float f3, float f4) {
        _preRotate(this.handle, f, f2, f3, f4);
    }

    public void scale(float f, float f2, float f3) {
        _setScale(this.handle, f, f2, f3, false);
    }

    public void setOrientation(float f, float f2, float f3, float f4) {
        _setOrientation(this.handle, f, f2, f3, f4, true);
    }

    public void setScale(float f, float f2, float f3) {
        _setScale(this.handle, f, f2, f3, true);
    }

    public void setTransform(Transform transform) {
        _setTransform(this.handle, transform != null ? transform.matrix : null);
    }

    public void setTranslation(float f, float f2, float f3) {
        _setTranslation(this.handle, f, f2, f3, true);
    }

    public void translate(float f, float f2, float f3) {
        _setTranslation(this.handle, f, f2, f3, false);
    }
}
