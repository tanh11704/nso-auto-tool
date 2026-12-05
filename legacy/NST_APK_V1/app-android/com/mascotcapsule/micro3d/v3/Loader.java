package com.mascotcapsule.micro3d.v3;

import android.util.Log;
import android.util.SparseIntArray;
import defpackage.V0;
import defpackage.Yt;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class Loader {
    private static final int[] POOL_NORMALS = {0, 0, 64, 0, 0, -64, 0, 0};
    private static final int[] SIZES = {8, 10, 13, 16};
    private int cache;
    private int cached;
    private final byte[] mBytes;
    private int pos;

    private Loader(byte[] bArr) {
        this.mBytes = bArr;
    }

    private int available() {
        return this.mBytes.length - this.pos;
    }

    private void clearCache() {
        this.cache = 0;
        this.cached = 0;
    }

    public static Model loadMbacData(byte[] bArr) throws IOException {
        int uByte;
        int uByte2;
        int uByte3;
        int uByte4;
        int uShort;
        int uShort2;
        int uShort3;
        int uShort4;
        int uShort5;
        int i;
        int i2;
        int i3;
        int i4;
        Loader loader = new Loader(bArr);
        if (loader.readUByte() != 77 || loader.readUByte() != 66) {
            throw new RuntimeException("Not a MBAC file");
        }
        int uByte5 = loader.readUByte();
        if (loader.readUByte() != 0 || uByte5 < 2 || uByte5 > 5) {
            throw new RuntimeException(Yt.c(uByte5, "Unsupported MBAC version: "));
        }
        if (uByte5 > 3) {
            uByte = loader.readUByte();
            uByte2 = loader.readUByte();
            uByte3 = loader.readUByte();
            uByte4 = loader.readUByte();
        } else {
            uByte = 1;
            uByte2 = 0;
            uByte3 = 1;
            uByte4 = 1;
        }
        if (uByte4 != 1) {
            throw new RuntimeException(Yt.c(uByte4, "Unexpected bone format: "));
        }
        int uShort6 = loader.readUShort();
        int uShort7 = loader.readUShort();
        int uShort8 = loader.readUShort();
        int uShort9 = loader.readUShort();
        if (uByte3 < 3) {
            uShort2 = 0;
            uShort3 = 1;
            uShort5 = 0;
            uShort4 = 1;
            uShort = 0;
        } else {
            uShort = loader.readUShort();
            uShort2 = loader.readUShort();
            uShort3 = loader.readUShort();
            uShort4 = loader.readUShort();
            uShort5 = loader.readUShort();
        }
        if (uShort6 > 21845 || uShort3 > 16 || uShort4 > 33 || uShort5 > 256) {
            throw new RuntimeException(String.format("MBAC format error:\nnumVertices=%d numTextures=%d numPatterns=%d numColors=%d\n", Integer.valueOf(uShort6), Integer.valueOf(uShort3), Integer.valueOf(uShort4), Integer.valueOf(uShort5)));
        }
        int i5 = uShort;
        Model model = new Model(uShort6, uShort9, uShort4, uShort3, uShort7, uShort8, i5, uShort2);
        char c = 0;
        int[][][] iArr = (int[][][]) Array.newInstance((Class<?>) Integer.TYPE, uShort4, uShort3 + 1, 2);
        if (uByte5 == 5) {
            int i6 = 0;
            while (i6 < uShort4) {
                int[][] iArr2 = iArr[i6];
                iArr2[c][c] = loader.readUShort();
                iArr2[c][1] = loader.readUShort();
                int i7 = 1;
                while (i7 <= uShort3) {
                    iArr2[i7][c] = loader.readUShort();
                    iArr2[i7][1] = loader.readUShort();
                    i7++;
                    c = 0;
                }
                i6++;
                c = 0;
            }
            i = i5;
            i2 = uShort7;
            i3 = 2;
            i4 = 1;
        } else {
            i = i5;
            int[] iArr3 = {i2, uShort8};
            i3 = 2;
            i4 = 1;
            iArr[0] = new int[][]{new int[]{i, uShort2}, iArr3};
        }
        if (uByte == i4) {
            i2 = uShort7;
            loader.readVerticesV1(model.originalVertices);
        } else {
            if (uByte != i3) {
                throw new RuntimeException(Yt.c(uByte, "Unexpected vertexFormat: "));
            }
            loader.readVerticesV2(model.originalVertices);
        }
        loader.clearCache();
        model.originalVertices.rewind();
        if (uByte2 != 0) {
            int i8 = uShort6 * 3;
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(uShort6 * 12).order(ByteOrder.nativeOrder()).asFloatBuffer();
            if (uByte2 == 1) {
                try {
                    loader.readNormalsV1(floatBufferAsFloatBuffer);
                } catch (IOException e) {
                    e.printStackTrace();
                    throw new RuntimeException("Normals loading error", e);
                }
            } else {
                if (uByte2 != 2) {
                    throw new RuntimeException(Yt.c(uByte2, "Unsupported normalFormat: "));
                }
                try {
                    loader.readNormalsV2(floatBufferAsFloatBuffer);
                } catch (IOException e2) {
                    e2.printStackTrace();
                    throw new RuntimeException("Normals loading error", e2);
                }
            }
            floatBufferAsFloatBuffer.rewind();
            model.originalNormals = floatBufferAsFloatBuffer;
            FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect((i8 + 3) * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            model.normals = floatBufferAsFloatBuffer2;
            floatBufferAsFloatBuffer2.put(i8 + 2, 1.0f);
        }
        loader.clearCache();
        if (model.hasPolyC) {
            loader.readPolyC(model, uShort6, uShort5, i);
        }
        if (model.hasPolyT) {
            if (uByte3 == 1) {
                loader.readPolyV1(model, uShort6, i2);
            } else if (uByte3 == 2) {
                loader.readPolyV2(model, uShort6, i2);
            } else {
                if (uByte3 != 3) {
                    throw new RuntimeException(Yt.c(uByte3, "Unexpected polygonFormat: "));
                }
                loader.readPolyV3(model, uShort6, i2);
            }
        }
        loader.clearCache();
        Model.Polygon[] polygonArr = model.polygonsC;
        Model.Polygon[] polygonArr2 = model.polygonsT;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < uShort4) {
            int[][] iArr4 = iArr[i9];
            int[] iArr5 = iArr4[0];
            int i12 = i10;
            int i13 = iArr5[0];
            int i14 = i9 == 0 ? 0 : 1 << i9;
            int i15 = i11;
            int i16 = 0;
            while (i16 < i13) {
                polygonArr[i12].pattern = i14;
                i16++;
                i12++;
                i13 = i13;
                iArr = iArr;
            }
            int[][][] iArr6 = iArr;
            int i17 = i14;
            int i18 = iArr5[1];
            int i19 = 0;
            while (i19 < i18) {
                polygonArr[i].pattern = i17;
                i19++;
                i++;
            }
            i11 = i15;
            int i20 = 0;
            while (i20 < uShort3) {
                int i21 = i20 + 1;
                int[] iArr7 = iArr4[i21];
                int i22 = iArr7[0];
                Model.Polygon[] polygonArr3 = polygonArr;
                int i23 = 0;
                while (i23 < i22) {
                    int i24 = i11 + 1;
                    Model.Polygon polygon = polygonArr2[i11];
                    polygon.pattern = i17;
                    polygon.face = i20;
                    i23++;
                    i11 = i24;
                }
                int i25 = iArr7[1];
                int i26 = 0;
                while (i26 < i25) {
                    int i27 = i2 + 1;
                    Model.Polygon polygon2 = polygonArr2[i2];
                    polygon2.pattern = i17;
                    polygon2.face = i20;
                    i26++;
                    i2 = i27;
                }
                i20 = i21;
                polygonArr = polygonArr3;
            }
            i9++;
            i10 = i12;
            iArr = iArr6;
        }
        int bones = loader.readBones(uShort9, model);
        if (bones != uShort6) {
            throw new RuntimeException("Bones vertices = " + bones + ", but all vertices = " + uShort6);
        }
        int iAvailable = loader.available();
        if (uByte5 >= 4) {
            iAvailable -= 20;
        }
        if (iAvailable > 0) {
            Log.e("micro3d", "Uninterpreted bytes in MBAC (" + iAvailable + ", v=" + uByte5);
        }
        return model;
    }

    public static Action[] loadMtraData(byte[] bArr) throws EOFException {
        Loader loader = new Loader(bArr);
        if (loader.readUByte() != 77 || loader.readUByte() != 84) {
            throw new RuntimeException("Not a MTRA file");
        }
        int uByte = loader.readUByte();
        if (loader.readUByte() != 0 || uByte < 2 || uByte > 5) {
            throw new RuntimeException(Yt.c(uByte, "Unsupported version: "));
        }
        int uShort = loader.readUShort();
        int uShort2 = loader.readUShort();
        Action[] actionArr = new Action[uShort];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = loader.readUShort();
        }
        if (iArr[7] != 0) {
            Log.w("micro3d", "ActTableData: transTypeCounts[7] = " + iArr[7]);
        }
        loader.readInt();
        for (int i2 = 0; i2 < uShort; i2++) {
            Action action = new Action(loader.readUShort(), uShort2);
            actionArr[i2] = action;
            for (int i3 = 0; i3 < uShort2; i3++) {
                action.boneActions[i3] = loader.readBoneAction(action, i3 * 12);
            }
            if (uByte >= 5) {
                int uShort3 = loader.readUShort();
                SparseIntArray sparseIntArray = new SparseIntArray(uShort3);
                actionArr[i2].dynamic = sparseIntArray;
                for (int i4 = 0; i4 < uShort3; i4++) {
                    sparseIntArray.put(loader.readUShort(), loader.readInt());
                }
            }
        }
        int iAvailable = loader.available();
        if (uByte >= 4) {
            iAvailable -= 20;
        }
        if (iAvailable > 0) {
            Log.e("micro3d", "ActTableData: uninterpreted bytes in MTRA");
        }
        return actionArr;
    }

    private int readBits(int i) {
        int i2 = 32 - i;
        return (readUBits(i) << i2) >> i2;
    }

    private Action.Bone readBoneAction(Action action, int i) throws EOFException {
        int uByte = readUByte();
        Action.Bone bone = new Action.Bone(uByte, i, action.matrices);
        int i2 = 0;
        switch (uByte) {
            case 0:
                float[] fArr = action.matrices;
                fArr[i] = readShort() * 2.4414062E-4f;
                fArr[i + 1] = readShort() * 2.4414062E-4f;
                fArr[i + 2] = readShort() * 2.4414062E-4f;
                fArr[i + 3] = readShort();
                fArr[i + 4] = readShort() * 2.4414062E-4f;
                fArr[i + 5] = readShort() * 2.4414062E-4f;
                fArr[i + 6] = readShort() * 2.4414062E-4f;
                fArr[i + 7] = readShort();
                fArr[i + 8] = readShort() * 2.4414062E-4f;
                fArr[i + 9] = readShort() * 2.4414062E-4f;
                fArr[i + 10] = readShort() * 2.4414062E-4f;
                fArr[i + 11] = readShort();
                return bone;
            case 1:
                System.arraycopy(Utils.IDENTITY_AFFINE, 0, action.matrices, i, 12);
                return bone;
            case 2:
                int uShort = readUShort();
                Action.Animation animation = new Action.Animation(uShort);
                for (int i3 = 0; i3 < uShort; i3++) {
                    animation.set(i3, readUShort(), readShort(), readShort(), readShort());
                }
                bone.translate = animation;
                int uShort2 = readUShort();
                Action.Animation animation2 = new Action.Animation(uShort2);
                for (int i4 = 0; i4 < uShort2; i4++) {
                    animation2.set(i4, readUShort(), readShort() * 2.4414062E-4f, readShort() * 2.4414062E-4f, readShort() * 2.4414062E-4f);
                }
                bone.scale = animation2;
                int uShort3 = readUShort();
                Action.Animation animation3 = new Action.Animation(uShort3);
                for (int i5 = 0; i5 < uShort3; i5++) {
                    animation3.set(i5, readUShort(), readShort(), readShort(), readShort());
                }
                bone.rotate = animation3;
                int uShort4 = readUShort();
                Action.RollAnim rollAnim = new Action.RollAnim(uShort4);
                while (i2 < uShort4) {
                    rollAnim.set(i2, readUShort(), readShort() * 0.0015339808f);
                    i2++;
                }
                bone.roll = rollAnim;
                return bone;
            case 3:
                Action.Animation animation4 = new Action.Animation(1);
                animation4.set(0, 0, readShort(), readShort(), readShort());
                bone.translate = animation4;
                int uShort5 = readUShort();
                Action.Animation animation5 = new Action.Animation(uShort5);
                for (int i6 = 0; i6 < uShort5; i6++) {
                    animation5.set(i6, readUShort(), readShort(), readShort(), readShort());
                }
                bone.rotate = animation5;
                float f = readShort() * 0.0015339808f;
                Action.RollAnim rollAnim2 = new Action.RollAnim(1);
                rollAnim2.set(0, 0, f);
                bone.roll = rollAnim2;
                return bone;
            case 4:
                int uShort6 = readUShort();
                Action.Animation animation6 = new Action.Animation(uShort6);
                for (int i7 = 0; i7 < uShort6; i7++) {
                    animation6.set(i7, readUShort(), readShort(), readShort(), readShort());
                }
                bone.rotate = animation6;
                int uShort7 = readUShort();
                Action.RollAnim rollAnim3 = new Action.RollAnim(uShort7);
                while (i2 < uShort7) {
                    rollAnim3.set(i2, readUShort(), readShort() * 0.0015339808f);
                    i2++;
                }
                bone.roll = rollAnim3;
                return bone;
            case 5:
                int uShort8 = readUShort();
                Action.Animation animation7 = new Action.Animation(uShort8);
                while (i2 < uShort8) {
                    animation7.set(i2, readUShort(), readShort(), readShort(), readShort());
                    i2++;
                }
                bone.rotate = animation7;
                return bone;
            case 6:
                int uShort9 = readUShort();
                Action.Animation animation8 = new Action.Animation(uShort9);
                for (int i8 = 0; i8 < uShort9; i8++) {
                    int i9 = i8;
                    animation8.set(i9, readUShort(), readShort(), readShort(), readShort());
                }
                bone.translate = animation8;
                int uShort10 = readUShort();
                Action.Animation animation9 = new Action.Animation(uShort10);
                for (int i10 = 0; i10 < uShort10; i10++) {
                    animation9.set(i10, readUShort(), readShort(), readShort(), readShort());
                }
                bone.rotate = animation9;
                int uShort11 = readUShort();
                Action.RollAnim rollAnim4 = new Action.RollAnim(uShort11);
                while (i2 < uShort11) {
                    rollAnim4.set(i2, readUShort(), readShort() * 0.0015339808f);
                    i2++;
                }
                bone.roll = rollAnim4;
                return bone;
            default:
                throw new RuntimeException(V0.p("Animation type ", uByte, " is not supported"));
        }
    }

    private int readBones(int i, Model model) throws EOFException {
        ByteBuffer byteBuffer = model.bones;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int uShort = readUShort();
            short s = readShort();
            if (s < -1) {
                throw new RuntimeException("Format error (negative parent). Please report this bug");
            }
            byteBuffer.putInt(uShort);
            byteBuffer.putInt(s);
            byteBuffer.putFloat(readShort() * 2.4414062E-4f);
            byteBuffer.putFloat(readShort() * 2.4414062E-4f);
            byteBuffer.putFloat(readShort() * 2.4414062E-4f);
            byteBuffer.putFloat(readShort());
            byteBuffer.putFloat(readShort() * 2.4414062E-4f);
            byteBuffer.putFloat(readShort() * 2.4414062E-4f);
            byteBuffer.putFloat(readShort() * 2.4414062E-4f);
            byteBuffer.putFloat(readShort());
            byteBuffer.putFloat(readShort() * 2.4414062E-4f);
            byteBuffer.putFloat(readShort() * 2.4414062E-4f);
            byteBuffer.putFloat(readShort() * 2.4414062E-4f);
            byteBuffer.putFloat(readShort());
            i2 += uShort;
        }
        byteBuffer.rewind();
        return i2;
    }

    private byte readByte() throws EOFException {
        int i = this.pos;
        byte[] bArr = this.mBytes;
        if (i >= bArr.length) {
            throw new EOFException();
        }
        this.pos = i + 1;
        return bArr[i];
    }

    private int readInt() throws EOFException {
        int i = this.pos;
        int i2 = i + 3;
        byte[] bArr = this.mBytes;
        if (i2 >= bArr.length) {
            throw new EOFException();
        }
        int i3 = i + 1;
        this.pos = i3;
        int i4 = bArr[i] & 255;
        int i5 = i + 2;
        this.pos = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        int i7 = i + 3;
        this.pos = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 16);
        this.pos = i + 4;
        return (bArr[i7] << 24) | i8;
    }

    private void readNormalsV1(FloatBuffer floatBuffer) {
        while (floatBuffer.hasRemaining()) {
            floatBuffer.put(readShort());
        }
    }

    private void readNormalsV2(FloatBuffer floatBuffer) throws EOFException {
        int uBits;
        int i;
        int i2;
        int iCapacity = floatBuffer.capacity() / 3;
        for (int i3 = 0; i3 < iCapacity; i3++) {
            int uBits2 = readUBits(7);
            if (uBits2 == 64) {
                int uBits3 = readUBits(3);
                if (uBits3 > 5) {
                    throw new RuntimeException("Normal read error");
                }
                int[] iArr = POOL_NORMALS;
                i2 = iArr[uBits3];
                uBits = iArr[uBits3 + 1];
                i = iArr[uBits3 + 2];
            } else {
                int i4 = (uBits2 << 25) >> 25;
                uBits = (readUBits(7) << 25) >> 25;
                int uBits4 = readUBits(1);
                int i5 = (4096 - (i4 * i4)) - (uBits * uBits);
                int iRound = i5 > 0 ? (int) Math.round(Math.sqrt(i5)) : 0;
                if (uBits4 == 1) {
                    i2 = -iRound;
                    i = i4;
                } else {
                    i = i4;
                    i2 = iRound;
                }
            }
            floatBuffer.put(i);
            floatBuffer.put(uBits);
            floatBuffer.put(i2);
        }
    }

    private void readPolyC(Model model, int i, int i2, int i3) throws IOException {
        Loader loader = this;
        int i4 = i;
        int i5 = 2;
        int uByte = readUByte();
        int uByte2 = readUByte();
        int uByte3 = readUByte();
        int uByte4 = readUByte();
        int uByte5 = readUByte();
        if (uByte5 != 0) {
            Log.w("micro3d", "PolyC unknownByte = " + uByte5);
        }
        int i6 = i2 * 3;
        byte[] bArr = new byte[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            bArr[i7] = (byte) loader.readUBits(uByte3);
        }
        Model.Polygon[] polygonArr = model.polygonsC;
        int i8 = 0;
        while (i8 < i3) {
            int uBits = loader.readUBits(uByte) << 1;
            if ((uBits & 64521) != 0) {
                throw new RuntimeException(Yt.c(uBits, "Unexpected material: "));
            }
            int uBits2 = loader.readUBits(uByte2);
            int uBits3 = loader.readUBits(uByte2);
            int uBits4 = loader.readUBits(uByte2);
            if (uBits2 >= i4 || uBits3 >= i4 || uBits4 >= i4) {
                throw new IOException("Format error: indices greatest or equal num vertices");
            }
            int uBits5 = loader.readUBits(uByte4) * 3;
            byte b = bArr[uBits5];
            byte b2 = bArr[uBits5 + 1];
            byte b3 = bArr[uBits5 + i5];
            byte b4 = (byte) ((uBits & 32) >> 5);
            byte b5 = (byte) ((uBits & 64) >> 6);
            polygonArr[i8] = new Model.Polygon(uBits, new byte[]{b, b2, b3, b4, b5, b, b2, b3, b4, b5, b, b2, b3, b4, b5}, uBits2, uBits3, uBits4);
            i8++;
            bArr = bArr;
            i5 = 2;
        }
        byte[] bArr2 = bArr;
        int i9 = i3;
        while (i9 < polygonArr.length) {
            int uBits6 = loader.readUBits(uByte) << 1;
            if ((uBits6 & 64521) != 0) {
                throw new RuntimeException(Yt.c(uBits6, "Unexpected material: "));
            }
            int uBits7 = loader.readUBits(uByte2);
            int uBits8 = loader.readUBits(uByte2);
            int uBits9 = loader.readUBits(uByte2);
            int uBits10 = loader.readUBits(uByte2);
            if (uBits7 >= i4 || uBits8 >= i4 || uBits9 >= i4 || uBits10 >= i4) {
                throw new IOException("Format error: indices greatest or equal num vertices");
            }
            int uBits11 = loader.readUBits(uByte4) * 3;
            byte b6 = bArr2[uBits11];
            byte b7 = bArr2[uBits11 + 1];
            byte b8 = bArr2[uBits11 + 2];
            byte b9 = (byte) ((uBits6 & 32) >> 5);
            byte b10 = (byte) ((uBits6 & 64) >> 6);
            polygonArr[i9] = new Model.Polygon(uBits6, new byte[]{b6, b7, b8, b9, b10, b6, b7, b8, b9, b10, b6, b7, b8, b9, b10, b6, b7, b8, b9, b10, b6, b7, b8, b9, b10, b6, b7, b8, b9, b10}, uBits7, uBits8, uBits9, uBits9, uBits8, uBits10);
            i9++;
            loader = this;
            i4 = i;
            uByte = uByte;
        }
    }

    private void readPolyV1(Model model, int i, int i2) throws IOException {
        Model.Polygon[] polygonArr = model.polygonsT;
        int i3 = 0;
        while (true) {
            int i4 = i2;
            if (i3 >= i4) {
                int length = polygonArr.length;
                while (i4 < length) {
                    int uShort = readUShort();
                    if ((65528 & uShort) != 0 || (uShort & 1) == 0) {
                        throw new IOException(Yt.c(uShort, "Unexpected material: "));
                    }
                    int uShort2 = readUShort();
                    int uShort3 = readUShort();
                    int uShort4 = readUShort();
                    int uShort5 = readUShort();
                    if (uShort2 >= i || uShort3 >= i || uShort4 >= i || uShort5 >= i) {
                        throw new IOException("Format error: indices greatest or equal num vertices");
                    }
                    byte b = readByte();
                    byte b2 = readByte();
                    byte b3 = readByte();
                    byte b4 = readByte();
                    byte b5 = readByte();
                    byte b6 = readByte();
                    int i5 = ((uShort & 4) << 2) | ((uShort & 2) >> 1);
                    byte b7 = (byte) (i5 & 1);
                    polygonArr[i4] = new Model.Polygon(i5, new byte[]{b, b2, 1, 0, b7, b3, b4, 1, 0, b7, b5, b6, 1, 0, b7, b5, b6, 1, 0, b7, b3, b4, 1, 0, b7, readByte(), readByte(), 1, 0, b7}, uShort2, uShort3, uShort4, uShort4, uShort3, uShort5);
                    i4++;
                }
                return;
            }
            int uShort6 = readUShort();
            if ((uShort6 & 65529) != 0) {
                throw new IOException(Yt.c(uShort6, "Unexpected material: "));
            }
            int uShort7 = readUShort();
            int uShort8 = readUShort();
            int uShort9 = readUShort();
            if (uShort7 >= i || uShort8 >= i || uShort9 >= i) {
                throw new IOException("Format error: indices greatest or equal num vertices");
            }
            int i6 = ((uShort6 & 4) << 2) | ((uShort6 & 2) >> 1);
            byte b8 = (byte) (i6 & 1);
            polygonArr[i3] = new Model.Polygon(i6, new byte[]{readByte(), readByte(), 1, 0, b8, readByte(), readByte(), 1, 0, b8, readByte(), readByte(), 1, 0, b8}, uShort7, uShort8, uShort9);
            i3++;
        }
    }

    private void readPolyV2(Model model, int i, int i2) throws IOException {
        int i3 = 7;
        int uByte = readUByte();
        int uByte2 = readUByte();
        Model.Polygon[] polygonArr = model.polygonsT;
        int i4 = 0;
        while (true) {
            String str = "Format error: indices greatest or equal num vertices";
            String str2 = "Unexpected material: ";
            if (i4 >= i2) {
                int i5 = uByte;
                int i6 = uByte2;
                Model.Polygon[] polygonArr2 = polygonArr;
                int length = polygonArr2.length;
                int i7 = i2;
                while (i7 < length) {
                    int i8 = i5;
                    int uBits = readUBits(i8);
                    if ((uBits & 65416) != 0) {
                        throw new RuntimeException(Yt.c(uBits, str2));
                    }
                    int i9 = i6;
                    int uBits2 = readUBits(i9);
                    int uBits3 = readUBits(i9);
                    int uBits4 = readUBits(i9);
                    int uBits5 = readUBits(i9);
                    if (uBits2 >= i || uBits3 >= i || uBits4 >= i || uBits5 >= i) {
                        throw new RuntimeException(str);
                    }
                    byte uBits6 = (byte) readUBits(7);
                    int i10 = length;
                    byte uBits7 = (byte) readUBits(7);
                    i5 = i8;
                    byte uBits8 = (byte) readUBits(7);
                    byte uBits9 = (byte) readUBits(7);
                    byte uBits10 = (byte) readUBits(7);
                    String str3 = str2;
                    byte uBits11 = (byte) readUBits(7);
                    Model.Polygon[] polygonArr3 = polygonArr2;
                    byte b = (byte) (uBits & 1);
                    byte b2 = (byte) ((uBits & 32) >> 5);
                    int i11 = i7;
                    byte b3 = (byte) ((uBits & 64) >> 6);
                    polygonArr3[i11] = new Model.Polygon(uBits, new byte[]{uBits6, uBits7, b2, b3, b, uBits8, uBits9, b2, b3, b, uBits10, uBits11, b2, b3, b, uBits10, uBits11, b2, b3, b, uBits8, uBits9, b2, b3, b, (byte) readUBits(7), (byte) readUBits(7), b2, b3, b}, uBits2, uBits3, uBits4, uBits4, uBits3, uBits5);
                    i7 = i11 + 1;
                    length = i10;
                    str2 = str3;
                    str = str;
                    polygonArr2 = polygonArr3;
                    i6 = i9;
                }
                return;
            }
            int uBits12 = readUBits(uByte);
            if ((uBits12 & 65416) != 0) {
                throw new IOException(Yt.c(uBits12, "Unexpected material: "));
            }
            int uBits13 = readUBits(uByte2);
            int uBits14 = readUBits(uByte2);
            int uBits15 = readUBits(uByte2);
            if (uBits13 >= i || uBits14 >= i || uBits15 >= i) {
                throw new IOException("Format error: indices greatest or equal num vertices");
            }
            byte b4 = (byte) (uBits12 & 1);
            byte b5 = (byte) ((uBits12 & 32) >> 5);
            byte b6 = (byte) ((uBits12 & 64) >> 6);
            Model.Polygon[] polygonArr4 = polygonArr;
            polygonArr4[i4] = new Model.Polygon(uBits12, new byte[]{(byte) readUBits(i3), (byte) readUBits(i3), b5, b6, b4, (byte) readUBits(i3), (byte) readUBits(i3), b5, b6, b4, (byte) readUBits(i3), (byte) readUBits(i3), b5, b6, b4}, uBits13, uBits14, uBits15);
            i4++;
            polygonArr = polygonArr4;
            uByte2 = uByte2;
            uByte = uByte;
            i3 = 7;
        }
    }

    private void readPolyV3(Model model, int i, int i2) throws IOException {
        Loader loader = this;
        int uBits = loader.readUBits(8);
        int uBits2 = loader.readUBits(8);
        int uBits3 = loader.readUBits(8);
        int uBits4 = loader.readUBits(8);
        if (uBits4 != 0) {
            Log.w("micro3d", "PolyT v3: unknownByte = " + uBits4);
        }
        Model.Polygon[] polygonArr = model.polygonsT;
        int i3 = 0;
        while (true) {
            String str = "Format error: indices greatest or equal num vertices";
            String str2 = "Unexpected material: ";
            if (i3 >= i2) {
                Model.Polygon[] polygonArr2 = polygonArr;
                int i4 = uBits;
                int i5 = uBits2;
                int i6 = uBits3;
                int length = polygonArr2.length;
                int i7 = i2;
                while (i7 < length) {
                    int i8 = i4;
                    int uBits5 = readUBits(i8);
                    if ((uBits5 & 64520) != 0) {
                        throw new IOException(Yt.c(uBits5, str2));
                    }
                    int i9 = i5;
                    int uBits6 = readUBits(i9);
                    int uBits7 = readUBits(i9);
                    int uBits8 = readUBits(i9);
                    int uBits9 = readUBits(i9);
                    if (uBits6 >= i || uBits7 >= i || uBits8 >= i || uBits9 >= i) {
                        throw new IOException(str);
                    }
                    int i10 = i6;
                    byte uBits10 = (byte) readUBits(i10);
                    int i11 = length;
                    byte uBits11 = (byte) readUBits(i10);
                    i4 = i8;
                    byte uBits12 = (byte) readUBits(i10);
                    byte uBits13 = (byte) readUBits(i10);
                    byte uBits14 = (byte) readUBits(i10);
                    String str3 = str2;
                    byte uBits15 = (byte) readUBits(i10);
                    String str4 = str;
                    byte uBits16 = (byte) readUBits(i10);
                    Model.Polygon[] polygonArr3 = polygonArr2;
                    byte uBits17 = (byte) readUBits(i10);
                    byte b = (byte) (uBits5 & 1);
                    byte b2 = (byte) ((uBits5 & 32) >> 5);
                    int i12 = i7;
                    byte b3 = (byte) ((uBits5 & 64) >> 6);
                    polygonArr3[i12] = new Model.Polygon(uBits5, new byte[]{uBits10, uBits11, b2, b3, b, uBits12, uBits13, b2, b3, b, uBits14, uBits15, b2, b3, b, uBits14, uBits15, b2, b3, b, uBits12, uBits13, b2, b3, b, uBits16, uBits17, b2, b3, b}, uBits6, uBits7, uBits8, uBits8, uBits7, uBits9);
                    str2 = str3;
                    length = i11;
                    i5 = i9;
                    str = str4;
                    i6 = i10;
                    i7 = i12 + 1;
                    polygonArr2 = polygonArr3;
                }
                return;
            }
            int uBits18 = loader.readUBits(uBits);
            if ((uBits18 & 64520) != 0) {
                throw new IOException(Yt.c(uBits18, "Unexpected material: "));
            }
            int uBits19 = loader.readUBits(uBits2);
            int uBits20 = loader.readUBits(uBits2);
            int uBits21 = loader.readUBits(uBits2);
            if (uBits19 >= i || uBits20 >= i || uBits21 >= i) {
                throw new IOException("Format error: indices greatest or equal num vertices");
            }
            byte b4 = (byte) (uBits18 & 1);
            byte b5 = (byte) ((uBits18 & 32) >> 5);
            byte b6 = (byte) ((uBits18 & 64) >> 6);
            Model.Polygon[] polygonArr4 = polygonArr;
            polygonArr4[i3] = new Model.Polygon(uBits18, new byte[]{(byte) loader.readUBits(uBits3), (byte) loader.readUBits(uBits3), b5, b6, b4, (byte) loader.readUBits(uBits3), (byte) loader.readUBits(uBits3), b5, b6, b4, (byte) loader.readUBits(uBits3), (byte) loader.readUBits(uBits3), b5, b6, b4}, uBits19, uBits20, uBits21);
            i3++;
            loader = this;
            polygonArr = polygonArr4;
            uBits2 = uBits2;
            uBits = uBits;
            uBits3 = uBits3;
        }
    }

    private short readShort() throws EOFException {
        int i = this.pos;
        int i2 = i + 1;
        byte[] bArr = this.mBytes;
        if (i2 >= bArr.length) {
            throw new EOFException();
        }
        int i3 = i + 1;
        this.pos = i3;
        int i4 = bArr[i] & 255;
        this.pos = i + 2;
        return (short) ((bArr[i3] << 8) | i4);
    }

    private int readUBits(int i) throws EOFException {
        if (i > 25) {
            Log.e("micro3d", "readUBits(size=" + i + ')');
            throw new IllegalArgumentException(Yt.c(i, "Invalid bit size="));
        }
        while (true) {
            int i2 = this.cached;
            if (i <= i2) {
                int i3 = this.cache;
                int i4 = ((-1) ^ ((-1) << i)) & i3;
                this.cached = i2 - i;
                this.cache = i3 >>> i;
                return i4;
            }
            int i5 = this.cache;
            int uByte = readUByte();
            int i6 = this.cached;
            this.cache = i5 | (uByte << i6);
            this.cached = i6 + 8;
        }
    }

    private int readUByte() throws EOFException {
        int i = this.pos;
        byte[] bArr = this.mBytes;
        if (i >= bArr.length) {
            throw new EOFException();
        }
        this.pos = i + 1;
        return bArr[i] & 255;
    }

    private int readUShort() throws EOFException {
        int i = this.pos;
        int i2 = i + 1;
        byte[] bArr = this.mBytes;
        if (i2 >= bArr.length) {
            throw new EOFException();
        }
        int i3 = i + 1;
        this.pos = i3;
        int i4 = bArr[i] & 255;
        this.pos = i + 2;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    private void readVerticesV1(FloatBuffer floatBuffer) {
        while (floatBuffer.hasRemaining()) {
            floatBuffer.put(readShort());
        }
    }

    private void readVerticesV2(FloatBuffer floatBuffer) throws IOException {
        while (floatBuffer.hasRemaining()) {
            int uBits = readUBits(8);
            int i = SIZES[uBits >> 6];
            int i2 = (uBits & 63) + 1;
            if (i2 > floatBuffer.remaining()) {
                throw new IOException("Vertex data largest numVertices param");
            }
            for (int i3 = 0; i3 < i2; i3++) {
                floatBuffer.put(readBits(i));
                floatBuffer.put(readBits(i));
                floatBuffer.put(readBits(i));
            }
        }
    }
}
