package com.mascotcapsule.micro3d.v3;

import android.util.Log;
import android.util.SparseIntArray;
import defpackage.P5;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Stack;
import javax.microedition.shell.AppClassLoader;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Figure {
    int currentPattern;
    Model data;
    Texture[] textures;
    Stack<RenderNode.FigureNode> stack = new Stack<>();
    int selectedTex = -1;

    public Figure(byte[] bArr) {
        bArr.getClass();
        try {
            init(bArr);
        } catch (Exception e) {
            Log.e("micro3d", "Error loading data", e);
            throw new RuntimeException(e);
        }
    }

    private void applyBoneAction(Action action, int i) {
        Action.Bone[] boneArr = action.boneActions;
        if (boneArr.length == 0) {
            return;
        }
        synchronized (action.matrices) {
            try {
                for (Action.Bone bone : boneArr) {
                    bone.setFrame(i);
                }
                Model model = this.data;
                Utils.transform(model.originalVertices, model.vertices, model.originalNormals, model.normals, model.bones, action.matrices);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void applyPattern() {
        Model model = this.data;
        int[] iArr = model.indices;
        int iCapacity = (model.vertices.capacity() / 3) - 1;
        int i = 0;
        for (Model.Polygon polygon : this.data.polygonsT) {
            int[] iArr2 = polygon.indices;
            int length = iArr2.length;
            int i2 = polygon.pattern;
            if ((this.currentPattern & i2) == i2) {
                int i3 = 0;
                while (i3 < length) {
                    iArr[i] = iArr2[i3];
                    i3++;
                    i++;
                }
            } else {
                while (length > 0) {
                    iArr[i] = iCapacity;
                    length--;
                    i++;
                }
            }
        }
        for (Model.Polygon polygon2 : this.data.polygonsC) {
            int[] iArr3 = polygon2.indices;
            int length2 = iArr3.length;
            int i4 = polygon2.pattern;
            if ((this.currentPattern & i4) == i4) {
                int i5 = 0;
                while (i5 < length2) {
                    iArr[i] = iArr3[i5];
                    i5++;
                    i++;
                }
            } else {
                while (length2 > 0) {
                    iArr[i] = iCapacity;
                    length2--;
                    i++;
                }
            }
        }
    }

    private void fillTexCoordBuffer() {
        ByteBuffer byteBuffer = this.data.texCoordArray;
        byteBuffer.rewind();
        for (Model.Polygon polygon : this.data.polygonsT) {
            byteBuffer.put(polygon.texCoords);
            polygon.texCoords = null;
        }
        for (Model.Polygon polygon2 : this.data.polygonsC) {
            byteBuffer.put(polygon2.texCoords);
            polygon2.texCoords = null;
        }
        byteBuffer.rewind();
    }

    private synchronized void init(byte[] bArr) {
        Model modelLoadMbacData = Loader.loadMbacData(bArr);
        this.data = modelLoadMbacData;
        Utils.transform(modelLoadMbacData.originalVertices, modelLoadMbacData.vertices, modelLoadMbacData.originalNormals, modelLoadMbacData.normals, modelLoadMbacData.bones, null);
        sortPolygons();
        fillTexCoordBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$sortPolygons$0(Model.Polygon polygon, Model.Polygon polygon2) {
        int i;
        int i2 = polygon.blendMode;
        int i3 = polygon2.blendMode;
        int i4 = 1;
        if (i2 == i3) {
            i = 0;
        } else {
            i = i2 < i3 ? -1 : 1;
        }
        if (i != 0) {
            return i;
        }
        int i5 = polygon.face;
        int i6 = polygon2.face;
        if (i5 == i6) {
            i4 = 0;
        } else if (i5 < i6) {
            i4 = -1;
        }
        return i4 != 0 ? i4 : polygon.doubleFace - polygon2.doubleFace;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$sortPolygons$1(Model.Polygon polygon, Model.Polygon polygon2) {
        int i;
        int i2 = polygon.blendMode;
        int i3 = polygon2.blendMode;
        if (i2 == i3) {
            i = 0;
        } else {
            i = i2 < i3 ? -1 : 1;
        }
        return i != 0 ? i : polygon.doubleFace - polygon2.doubleFace;
    }

    private void sortPolygons() {
        Model.Polygon[] polygonArr = this.data.polygonsT;
        Arrays.sort(polygonArr, new Comparator() { // from class: com.mascotcapsule.micro3d.v3.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Figure.lambda$sortPolygons$0((Model.Polygon) obj, (Model.Polygon) obj2);
            }
        });
        Model model = this.data;
        int[][][] iArr = model.subMeshesLengthsT;
        int[] iArr2 = model.indices;
        int i = 0;
        for (Model.Polygon polygon : polygonArr) {
            int[] iArr3 = polygon.indices;
            int length = iArr3.length;
            int[] iArr4 = iArr[polygon.blendMode >> 1][polygon.face];
            int i2 = polygon.doubleFace;
            iArr4[i2] = iArr4[i2] + length;
            System.arraycopy(iArr3, 0, iArr2, i, length);
            i += length;
        }
        Model.Polygon[] polygonArr2 = this.data.polygonsC;
        Arrays.sort(polygonArr2, new Comparator() { // from class: com.mascotcapsule.micro3d.v3.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Figure.lambda$sortPolygons$1((Model.Polygon) obj, (Model.Polygon) obj2);
            }
        });
        int[][] iArr5 = this.data.subMeshesLengthsC;
        for (Model.Polygon polygon2 : polygonArr2) {
            int[] iArr6 = polygon2.indices;
            int length2 = iArr6.length;
            int[] iArr7 = iArr5[polygon2.blendMode >> 1];
            int i3 = polygon2.doubleFace;
            iArr7[i3] = iArr7[i3] + length2;
            System.arraycopy(iArr6, 0, iArr2, i, length2);
            i += length2;
        }
    }

    public final void dispose() {
        this.data = null;
    }

    public synchronized FloatBuffer getNormalsData() {
        try {
            Model model = this.data;
            if (model.originalNormals == null) {
                return null;
            }
            if (model.normalsArray == null) {
                model.normalsArray = ByteBuffer.allocateDirect(model.vertexArrayCapacity).order(ByteOrder.nativeOrder()).asFloatBuffer();
            }
            Model model2 = this.data;
            Utils.fillBuffer(model2.normalsArray, model2.normals, model2.indices);
            return this.data.normalsArray;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int getNumPattern() {
        return this.data.numPatterns;
    }

    public final int getNumTextures() {
        Texture[] textureArr = this.textures;
        if (textureArr == null) {
            return 0;
        }
        return textureArr.length;
    }

    public final Texture getTexture() {
        int i = this.selectedTex;
        if (i < 0) {
            return null;
        }
        return this.textures[i];
    }

    public synchronized FloatBuffer getVertexData() {
        try {
            Model model = this.data;
            if (model.vertexArray == null) {
                model.vertexArray = ByteBuffer.allocateDirect(model.vertexArrayCapacity).order(ByteOrder.nativeOrder()).asFloatBuffer();
            }
            Model model2 = this.data;
            Utils.fillBuffer(model2.vertexArray, model2.vertices, model2.indices);
        } catch (Throwable th) {
            throw th;
        }
        return this.data.vertexArray;
    }

    public final void selectTexture(int i) {
        if (i < 0 || i >= getNumTextures()) {
            throw new IllegalArgumentException();
        }
        this.selectedTex = i;
    }

    public final synchronized void setPattern(int i) {
        this.currentPattern = i;
        applyPattern();
    }

    public final synchronized void setPosture(ActionTable actionTable, int i, int i2) {
        try {
            if (actionTable == null) {
                throw new NullPointerException();
            }
            if (i < 0 || i >= actionTable.getNumActions()) {
                throw new IllegalArgumentException();
            }
            Action action = actionTable.actions[i];
            SparseIntArray sparseIntArray = action.dynamic;
            if (sparseIntArray != null) {
                int i3 = i2 < 0 ? 0 : i2 >> 16;
                for (int size = sparseIntArray.size() - 1; size >= 0; size--) {
                    if (sparseIntArray.keyAt(size) <= i3) {
                        this.currentPattern = sparseIntArray.valueAt(size);
                        applyPattern();
                        break;
                    }
                }
            }
            if (i2 < 0) {
                i2 = 0;
            }
            applyBoneAction(action, i2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void setTexture(Texture texture) {
        texture.getClass();
        if (texture.isSphere) {
            throw new IllegalArgumentException();
        }
        this.textures = new Texture[]{texture};
        this.selectedTex = 0;
    }

    public final void setTexture(Texture[] textureArr) {
        textureArr.getClass();
        if (textureArr.length != 0) {
            for (Texture texture : textureArr) {
                texture.getClass();
                if (texture.isSphere) {
                    throw new IllegalArgumentException();
                }
            }
            this.textures = textureArr;
            this.selectedTex = -1;
            return;
        }
        throw new IllegalArgumentException();
    }

    public Figure(String str) throws IOException {
        byte[] resourceAsBytes = AppClassLoader.getResourceAsBytes(str);
        if (resourceAsBytes != null) {
            try {
                init(resourceAsBytes);
                return;
            } catch (Exception e) {
                Log.e("micro3d", "Error loading data from [" + str + "]", e);
                throw new RuntimeException(e);
            }
        }
        throw new IOException(P5.l("Error reading resource: ", str));
    }
}
