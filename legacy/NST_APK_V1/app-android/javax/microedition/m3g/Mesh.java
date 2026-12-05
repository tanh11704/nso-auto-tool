package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Mesh extends Node {
    private static Appearance tempAppearance;
    private static Appearance[] tempAppearanceArray;
    private static IndexBuffer tempTriangles;
    private static IndexBuffer[] tempTrianglesArray;
    private Appearance[] appearances;
    private IndexBuffer[] triangles;
    private VertexBuffer vertices;

    public Mesh(long j) {
        super(j);
        updateReferences();
    }

    private static native long _ctor(long j, long j2, long[] jArr, long[] jArr2);

    private static native long _getAppearance(long j, int i);

    private static native long _getIndexBuffer(long j, int i);

    private static native int _getSubmeshCount(long j);

    private static native long _getVertexBuffer(long j);

    private static native void _setAppearance(long j, int i, long j2);

    public static long createHandle(VertexBuffer vertexBuffer, IndexBuffer[] indexBufferArr, Appearance[] appearanceArr) {
        tempTrianglesArray = indexBufferArr;
        tempAppearanceArray = appearanceArr;
        verifyParams(vertexBuffer, indexBufferArr, appearanceArr);
        long[] jArr = new long[indexBufferArr.length];
        long[] jArr2 = appearanceArr != null ? new long[appearanceArr.length] : null;
        for (int i = 0; i < indexBufferArr.length; i++) {
            jArr[i] = indexBufferArr[i].handle;
            if (appearanceArr != null) {
                Appearance appearance = appearanceArr[i];
                jArr2[i] = appearance != null ? appearance.handle : 0L;
            }
        }
        long j_ctor = _ctor(Interface.getHandle(), vertexBuffer.handle, jArr, jArr2);
        tempTrianglesArray = null;
        tempAppearanceArray = null;
        return j_ctor;
    }

    public static void verifyParams(VertexBuffer vertexBuffer, IndexBuffer[] indexBufferArr, Appearance[] appearanceArr) {
        if (vertexBuffer == null || indexBufferArr == null) {
            throw null;
        }
        if (indexBufferArr.length == 0 || (appearanceArr != null && appearanceArr.length < indexBufferArr.length)) {
            throw new IllegalArgumentException();
        }
        for (IndexBuffer indexBuffer : indexBufferArr) {
            indexBuffer.getClass();
        }
    }

    public Appearance getAppearance(int i) {
        return this.appearances[i];
    }

    public IndexBuffer getIndexBuffer(int i) {
        return this.triangles[i];
    }

    public int getSubmeshCount() {
        return _getSubmeshCount(this.handle);
    }

    public VertexBuffer getVertexBuffer() {
        return this.vertices;
    }

    public void setAppearance(int i, Appearance appearance) {
        _setAppearance(this.handle, i, appearance != null ? appearance.handle : 0L);
        this.appearances[i] = appearance;
    }

    public void updateReferences() {
        IndexBuffer[] indexBufferArr = new IndexBuffer[_getSubmeshCount(this.handle)];
        this.triangles = indexBufferArr;
        this.appearances = new Appearance[indexBufferArr.length];
        this.vertices = (VertexBuffer) Object3D.getInstance(_getVertexBuffer(this.handle));
        int i = 0;
        while (true) {
            IndexBuffer[] indexBufferArr2 = this.triangles;
            if (i >= indexBufferArr2.length) {
                return;
            }
            indexBufferArr2[i] = (IndexBuffer) Object3D.getInstance(_getIndexBuffer(this.handle, i));
            this.appearances[i] = (Appearance) Object3D.getInstance(_getAppearance(this.handle, i));
            i++;
        }
    }

    public Mesh(VertexBuffer vertexBuffer, IndexBuffer[] indexBufferArr, Appearance[] appearanceArr) {
        super(createHandle(vertexBuffer, indexBufferArr, appearanceArr));
        updateReferences();
    }

    public Mesh(VertexBuffer vertexBuffer, IndexBuffer indexBuffer, Appearance appearance) {
        super(createHandle(vertexBuffer, indexBuffer, appearance));
        updateReferences();
    }

    public static void verifyParams(VertexBuffer vertexBuffer, IndexBuffer indexBuffer) {
        if (vertexBuffer == null || indexBuffer == null) {
            throw null;
        }
    }

    public static long createHandle(VertexBuffer vertexBuffer, IndexBuffer indexBuffer, Appearance appearance) {
        tempTriangles = indexBuffer;
        tempAppearance = appearance;
        verifyParams(vertexBuffer, indexBuffer);
        long j_ctor = _ctor(Interface.getHandle(), vertexBuffer.handle, new long[]{indexBuffer.handle}, appearance != null ? new long[]{appearance.handle} : null);
        tempTriangles = null;
        tempAppearance = null;
        return j_ctor;
    }
}
