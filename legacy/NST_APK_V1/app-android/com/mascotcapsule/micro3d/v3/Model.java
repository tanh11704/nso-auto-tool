package com.mascotcapsule.micro3d.v3;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class Model {
    final ByteBuffer bones;
    final boolean hasPolyC;
    final boolean hasPolyT;
    final int[] indices;
    FloatBuffer normals;
    FloatBuffer normalsArray;
    final int numPatterns;
    final int numTextures;
    int numVerticesPolyT;
    FloatBuffer originalNormals;
    final FloatBuffer originalVertices;
    final Polygon[] polygonsC;
    final Polygon[] polygonsT;
    final int[][] subMeshesLengthsC;
    final int[][][] subMeshesLengthsT;
    final ByteBuffer texCoordArray;
    FloatBuffer vertexArray;
    final int vertexArrayCapacity;
    final FloatBuffer vertices;

    public static final class Polygon {
        static final int BLEND_ADD = 4;
        static final int BLEND_HALF = 2;
        static final int BLEND_SUB = 6;
        private static final int DOUBLE_FACE = 16;
        static final int LIGHTING = 32;
        static final int SPECULAR = 64;
        static final int TRANSPARENT = 1;
        final int blendMode;
        final int doubleFace;
        int face = -1;
        final int[] indices;
        int pattern;
        byte[] texCoords;

        public Polygon(int i, byte[] bArr, int... iArr) {
            this.indices = iArr;
            this.texCoords = bArr;
            this.doubleFace = (i & 16) >> 4;
            this.blendMode = i & 6;
        }
    }

    public Model(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.numPatterns = i3;
        this.numTextures = i4;
        Class cls = Integer.TYPE;
        this.subMeshesLengthsT = (int[][][]) Array.newInstance((Class<?>) cls, 4, i4, 2);
        this.subMeshesLengthsC = (int[][]) Array.newInstance((Class<?>) cls, 4, 2);
        this.numVerticesPolyT = (i6 * 6) + (i5 * 3);
        int i9 = ((i6 + i8) * 6) + ((i5 + i7) * 3);
        this.indices = new int[i9];
        this.vertexArrayCapacity = i9 * 12;
        int i10 = i7 + i8;
        this.polygonsC = new Polygon[i10];
        int i11 = i5 + i6;
        this.polygonsT = new Polygon[i11];
        this.hasPolyT = i11 > 0;
        this.hasPolyC = i10 > 0;
        ByteOrder byteOrderNativeOrder = ByteOrder.nativeOrder();
        this.texCoordArray = ByteBuffer.allocateDirect(i9 * 5).order(byteOrderNativeOrder);
        int i12 = i * 3;
        this.originalVertices = ByteBuffer.allocateDirect(i * 12).order(byteOrderNativeOrder).asFloatBuffer();
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect((i12 + 3) * 4).order(byteOrderNativeOrder).asFloatBuffer();
        this.vertices = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(i12 + 2, Float.POSITIVE_INFINITY);
        this.bones = ByteBuffer.allocateDirect(i2 * 56).order(byteOrderNativeOrder);
    }
}
