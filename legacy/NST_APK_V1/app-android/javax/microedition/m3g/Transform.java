package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Transform {
    byte[] matrix;

    public Transform() {
        this.matrix = new byte[72];
        if (!Platform.uiThreadAvailable()) {
            throw new Error("UI thread not initialized");
        }
        setIdentity();
    }

    private static native void _getMatrix(byte[] bArr, float[] fArr);

    private static native void _invert(byte[] bArr);

    private static native void _mul(byte[] bArr, byte[] bArr2, byte[] bArr3);

    private static native void _rotate(byte[] bArr, float f, float f2, float f3, float f4);

    private static native void _rotateQuat(byte[] bArr, float f, float f2, float f3, float f4);

    private static native void _scale(byte[] bArr, float f, float f2, float f3);

    private static native void _setIdentity(byte[] bArr);

    private static native void _setMatrix(byte[] bArr, float[] fArr);

    private static native void _transformArray(byte[] bArr, long j, float[] fArr, boolean z);

    private static native void _transformTable(byte[] bArr, float[] fArr);

    private static native void _translate(byte[] bArr, float f, float f2, float f3);

    private static native void _transpose(byte[] bArr);

    public void get(float[] fArr) {
        _getMatrix(this.matrix, fArr);
    }

    public void invert() {
        _invert(this.matrix);
    }

    public void postMultiply(Transform transform) {
        byte[] bArr = this.matrix;
        _mul(bArr, bArr, transform.matrix);
    }

    public void postRotate(float f, float f2, float f3, float f4) {
        _rotate(this.matrix, f, f2, f3, f4);
    }

    public void postRotateQuat(float f, float f2, float f3, float f4) {
        _rotateQuat(this.matrix, f, f2, f3, f4);
    }

    public void postScale(float f, float f2, float f3) {
        _scale(this.matrix, f, f2, f3);
    }

    public void postTranslate(float f, float f2, float f3) {
        _translate(this.matrix, f, f2, f3);
    }

    public void set(Transform transform) {
        byte[] bArr = transform.matrix;
        byte[] bArr2 = this.matrix;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
    }

    public void setIdentity() {
        _setIdentity(this.matrix);
    }

    public void transform(float[] fArr) {
        if (fArr.length % 4 != 0) {
            throw new IllegalArgumentException();
        }
        if (fArr.length != 0) {
            _transformTable(this.matrix, fArr);
        }
    }

    public void transpose() {
        _transpose(this.matrix);
    }

    public void set(float[] fArr) {
        _setMatrix(this.matrix, fArr);
    }

    public void transform(VertexArray vertexArray, float[] fArr, boolean z) {
        if (vertexArray != null && fArr != null) {
            _transformArray(this.matrix, vertexArray.handle, fArr, z);
            return;
        }
        throw null;
    }

    public Transform(Transform transform) {
        this.matrix = new byte[72];
        if (Platform.uiThreadAvailable()) {
            set(transform);
            return;
        }
        throw new Error("UI thread not initialized");
    }
}
