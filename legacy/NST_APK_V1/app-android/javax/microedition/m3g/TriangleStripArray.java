package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class TriangleStripArray extends IndexBuffer {
    public TriangleStripArray(int i, int[] iArr) {
        super(_createImplicit(Interface.getHandle(), i, iArr));
    }

    private static native long _createExplicit(long j, int[] iArr, int[] iArr2);

    private static native long _createImplicit(long j, int i, int[] iArr);

    private static native int _getIndexCount(long j);

    private static native void _getIndices(long j, int[] iArr);

    @Override // javax.microedition.m3g.IndexBuffer
    public int getIndexCount() {
        return _getIndexCount(this.handle);
    }

    @Override // javax.microedition.m3g.IndexBuffer
    public void getIndices(int[] iArr) {
        if (iArr.length < _getIndexCount(this.handle)) {
            throw new IllegalArgumentException();
        }
        _getIndices(this.handle, iArr);
    }

    public TriangleStripArray(int[] iArr, int[] iArr2) {
        super(_createExplicit(Interface.getHandle(), iArr, iArr2));
    }

    public TriangleStripArray(long j) {
        super(j);
    }
}
