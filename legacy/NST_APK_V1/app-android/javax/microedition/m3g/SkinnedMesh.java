package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SkinnedMesh extends Mesh {
    private static Appearance tempAppearance;
    private static Appearance[] tempAppearanceArray;
    private static IndexBuffer tempTriangles;
    private static IndexBuffer[] tempTrianglesArray;
    private Group skeleton;

    public SkinnedMesh(VertexBuffer vertexBuffer, IndexBuffer[] indexBufferArr, Appearance[] appearanceArr, Group group) {
        super(createHandle(vertexBuffer, indexBufferArr, appearanceArr, group));
        group.setParent(this);
        this.skeleton = group;
    }

    private static native void _addTransform(long j, long j2, int i, int i2, int i3);

    private static native long _ctor(long j, long j2, long[] jArr, long[] jArr2, long j3);

    private static native void _getBoneTransform(long j, long j2, byte[] bArr);

    private static native int _getBoneVertices(long j, long j2, int[] iArr, float[] fArr);

    private static native long _getSkeleton(long j);

    public static long createHandle(VertexBuffer vertexBuffer, IndexBuffer[] indexBufferArr, Appearance[] appearanceArr, Group group) {
        tempTrianglesArray = indexBufferArr;
        tempAppearanceArray = appearanceArr;
        Mesh.verifyParams(vertexBuffer, indexBufferArr, appearanceArr);
        group.getClass();
        if (group.getParent() != null || (group instanceof World)) {
            throw new IllegalArgumentException();
        }
        long[] jArr = new long[indexBufferArr.length];
        long[] jArr2 = new long[indexBufferArr.length];
        for (int i = 0; i < indexBufferArr.length; i++) {
            jArr[i] = indexBufferArr[i].handle;
            if (appearanceArr != null && i < appearanceArr.length) {
                Appearance appearance = appearanceArr[i];
                jArr2[i] = appearance != null ? appearance.handle : 0L;
            }
        }
        long j_ctor = _ctor(Interface.getHandle(), vertexBuffer.handle, jArr, jArr2, group.handle);
        tempTrianglesArray = indexBufferArr;
        tempAppearanceArray = appearanceArr;
        return j_ctor;
    }

    public void addTransform(Node node, int i, int i2, int i3) {
        _addTransform(this.handle, node != null ? node.handle : 0L, i, i2, i3);
    }

    public void getBoneTransform(Node node, Transform transform) {
        _getBoneTransform(this.handle, node.handle, transform.matrix);
    }

    public int getBoneVertices(Node node, int[] iArr, float[] fArr) {
        return _getBoneVertices(this.handle, node.handle, iArr, fArr);
    }

    public Group getSkeleton() {
        return this.skeleton;
    }

    public SkinnedMesh(VertexBuffer vertexBuffer, IndexBuffer indexBuffer, Appearance appearance, Group group) {
        super(createHandle(vertexBuffer, indexBuffer, appearance, group));
        group.setParent(this);
        this.skeleton = group;
    }

    public SkinnedMesh(long j) {
        super(j);
        this.skeleton = (Group) Object3D.getInstance(_getSkeleton(j));
    }

    public static long createHandle(VertexBuffer vertexBuffer, IndexBuffer indexBuffer, Appearance appearance, Group group) {
        tempTriangles = indexBuffer;
        tempAppearance = appearance;
        Mesh.verifyParams(vertexBuffer, indexBuffer);
        group.getClass();
        if (group.getParent() == null && !(group instanceof World)) {
            long j_ctor = _ctor(Interface.getHandle(), vertexBuffer.handle, new long[]{indexBuffer.handle}, new long[]{appearance != null ? appearance.handle : 0L}, group.handle);
            tempTriangles = null;
            tempAppearance = null;
            return j_ctor;
        }
        throw new IllegalArgumentException();
    }
}
