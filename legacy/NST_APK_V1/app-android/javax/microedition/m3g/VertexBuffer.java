package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class VertexBuffer extends Object3D {
    private VertexArray colors;
    private VertexArray normals;
    private VertexArray positions;
    private VertexArray[] texCoords;

    public VertexBuffer() {
        super(_ctor(Interface.getHandle()));
    }

    private static native long _ctor(long j);

    private static native long _getArray(long j, int i, float[] fArr);

    private static native int _getDefaultColor(long j);

    private static native int _getVertexCount(long j);

    private static native void _setColors(long j, long j2);

    private static native void _setDefaultColor(long j, int i);

    private static native void _setNormals(long j, long j2);

    private static native void _setTexCoords(long j, int i, long j2, float f, float[] fArr);

    private static native void _setVertices(long j, long j2, float f, float[] fArr);

    public VertexArray getColors() {
        return this.colors;
    }

    public int getDefaultColor() {
        return _getDefaultColor(this.handle);
    }

    public VertexArray getNormals() {
        return this.normals;
    }

    public VertexArray getPositions(float[] fArr) {
        _getArray(this.handle, 0, fArr);
        return this.positions;
    }

    public VertexArray getTexCoords(int i, float[] fArr) {
        if (i < 0 || i >= Defs.NUM_TEXTURE_UNITS) {
            throw new IndexOutOfBoundsException();
        }
        _getArray(this.handle, i + 3, fArr);
        VertexArray[] vertexArrayArr = this.texCoords;
        if (vertexArrayArr != null) {
            return vertexArrayArr[i];
        }
        return null;
    }

    public int getVertexCount() {
        return _getVertexCount(this.handle);
    }

    public void setColors(VertexArray vertexArray) {
        _setColors(this.handle, vertexArray != null ? vertexArray.handle : 0L);
        this.colors = vertexArray;
    }

    public void setDefaultColor(int i) {
        _setDefaultColor(this.handle, i);
    }

    public void setNormals(VertexArray vertexArray) {
        _setNormals(this.handle, vertexArray != null ? vertexArray.handle : 0L);
        this.normals = vertexArray;
    }

    public void setPositions(VertexArray vertexArray, float f, float[] fArr) {
        _setVertices(this.handle, vertexArray != null ? vertexArray.handle : 0L, f, fArr);
        this.positions = vertexArray;
    }

    public void setTexCoords(int i, VertexArray vertexArray, float f, float[] fArr) {
        _setTexCoords(this.handle, i, vertexArray != null ? vertexArray.handle : 0L, f, fArr);
        if (this.texCoords == null) {
            this.texCoords = new VertexArray[Defs.NUM_TEXTURE_UNITS];
        }
        this.texCoords[i] = vertexArray;
    }

    public VertexBuffer(long j) {
        super(j);
        this.positions = (VertexArray) Object3D.getInstance(_getArray(j, 0, null));
        this.normals = (VertexArray) Object3D.getInstance(_getArray(j, 1, null));
        this.colors = (VertexArray) Object3D.getInstance(_getArray(j, 2, null));
        this.texCoords = new VertexArray[Defs.NUM_TEXTURE_UNITS];
        for (int i = 0; i < Defs.NUM_TEXTURE_UNITS; i++) {
            this.texCoords[i] = (VertexArray) Object3D.getInstance(_getArray(j, i + 3, null));
        }
    }
}
