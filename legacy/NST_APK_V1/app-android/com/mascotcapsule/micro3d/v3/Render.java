package com.mascotcapsule.micro3d.v3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.util.Log;
import com.arthenica.mobileffmpeg.Config;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class Render {
    private static final FloatBuffer BG_VBO = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asFloatBuffer().put(new float[]{-1.0f, -1.0f, 0.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f});
    private static final int[] EMPTY_ARRAY = new int[0];
    private static Render instance;
    private boolean backCopied;
    private EGLConfig eglConfig;
    private EGLContext eglContext;
    private EGLDisplay eglDisplay;
    private EGLSurface eglWindowSurface;
    private int flushStep;
    private Graphics graphics;
    private int height;
    private Bitmap mBitmapBuffer;
    private int textureIdx;
    private Texture[] textures;
    private int width;
    private final int[] bgTextureId = {-1};
    private final float[] MVP_TMP = new float[16];
    private final Rect gClip = new Rect();
    private final Rect clip = new Rect();
    private final boolean skipSprites = Boolean.getBoolean("micro3d.v3.skipSprites");
    private final LinkedList<RenderNode> stack = new LinkedList<>();
    private final boolean postCopy2D = !Boolean.getBoolean("micro3d.v3.render.no-mix2D3D");
    private final boolean preCopy2D = !Boolean.getBoolean("micro3d.v3.render.background.ignore");

    private static void applyBlending(int i) {
        if (i == 2) {
            GLES20.glEnable(3042);
            GLES20.glBlendColor(0.5f, 0.5f, 0.5f, 1.0f);
            GLES20.glBlendEquation(32774);
            GLES20.glBlendFunc(32769, 32769);
            return;
        }
        if (i == 4) {
            GLES20.glEnable(3042);
            GLES20.glBlendEquation(32774);
            GLES20.glBlendFunc(1, 1);
        } else {
            if (i != 6) {
                GLES20.glDisable(3042);
                return;
            }
            GLES20.glEnable(3042);
            GLES20.glBlendEquation(32779);
            GLES20.glBlendFuncSeparate(1, 1, 0, 1);
        }
    }

    public static void checkGlError(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        String strGluErrorString = GLU.gluErrorString(iGlGetError);
        Log.e("micro3d", str + ": glError " + strGluErrorString);
        throw new RuntimeException(str + ": glError " + strGluErrorString);
    }

    private void copy2d(boolean z) {
        if (GLES20.glIsTexture(this.bgTextureId[0])) {
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, this.bgTextureId[0]);
        } else {
            GLES20.glGenTextures(1, this.bgTextureId, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, this.bgTextureId[0]);
            boolean z2 = Boolean.getBoolean("micro3d.v3.background.filter");
            GLES20.glTexParameteri(3553, 10241, z2 ? 9729 : 9728);
            GLES20.glTexParameteri(3553, 10240, z2 ? 9729 : 9728);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
        }
        GLUtils.texImage2D(3553, 0, this.mBitmapBuffer, 0);
        checkGlError("texImage2D");
        Program.Simple simple = Program.simple;
        simple.use();
        FloatBuffer floatBuffer = BG_VBO;
        floatBuffer.rewind();
        GLES20.glVertexAttribPointer(simple.aPosition, 2, 5126, false, 16, (Buffer) floatBuffer);
        GLES20.glEnableVertexAttribArray(simple.aPosition);
        floatBuffer.position(2);
        GLES20.glVertexAttribPointer(simple.aTexture, 2, 5126, false, 16, (Buffer) floatBuffer);
        GLES20.glEnableVertexAttribArray(simple.aTexture);
        GLES20.glUniform1i(simple.uTextureUnit, 1);
        if (z) {
            GLES20.glDisable(3042);
        } else {
            GLES20.glEnable(3042);
            GLES20.glBlendEquation(32774);
            GLES20.glBlendFunc(770, 771);
        }
        GLES20.glDisable(2929);
        GLES20.glDepthMask(false);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(simple.aPosition);
        GLES20.glDisableVertexAttribArray(simple.aTexture);
        checkGlError("copy2d");
        if (!z) {
            this.mBitmapBuffer.setHasAlpha(false);
            return;
        }
        if (this.postCopy2D) {
            this.mBitmapBuffer.setHasAlpha(true);
            this.graphics.getCanvas().drawColor(0, PorterDuff.Mode.SRC);
        }
        this.backCopied = true;
    }

    private float[] getMvMatrix(FigureLayout figureLayout) {
        AffineTrans affineTrans = figureLayout.affine;
        return new float[]{affineTrans.m00 * 2.4414062E-4f, affineTrans.m10 * 2.4414062E-4f, affineTrans.m20 * 2.4414062E-4f, 0.0f, affineTrans.m01 * 2.4414062E-4f, affineTrans.m11 * 2.4414062E-4f, affineTrans.m21 * 2.4414062E-4f, 0.0f, affineTrans.m02 * 2.4414062E-4f, affineTrans.m12 * 2.4414062E-4f, affineTrans.m22 * 2.4414062E-4f, 0.0f, affineTrans.m03, affineTrans.m13, affineTrans.m23, 1.0f};
    }

    private float[] getProjectionMatrix(FigureLayout figureLayout, int i, int i2) {
        float[] fArr = new float[16];
        int i3 = figureLayout.settingIndex;
        if (i3 == -1879048192) {
            Utils.parallelScale(fArr, i, i2, figureLayout, this.width, this.height);
        } else if (i3 == -1862270976) {
            Utils.parallelWH(fArr, i, i2, figureLayout, this.width, this.height);
        } else if (i3 == -1845493760) {
            Utils.perspectiveFov(fArr, i, i2, figureLayout, this.width, this.height);
        } else if (i3 == -1828716544) {
            Utils.perspectiveWH(fArr, i, i2, figureLayout, this.width, this.height);
        }
        return fArr;
    }

    public static synchronized Render getRender() {
        try {
            if (instance == null) {
                instance = new Render();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    private void init() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.eglDisplay = eGLDisplayEglGetDisplay;
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGLDisplay eGLDisplay = this.eglDisplay;
        egl10.eglChooseConfig(eGLDisplay, new int[]{12352, 4, 12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, -1, 12344}, eGLConfigArr, 1, new int[1]);
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.eglConfig = eGLConfig;
        this.eglContext = egl10.eglCreateContext(this.eglDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
    }

    private void renderMesh(float[] fArr, float[] fArr2, int i, boolean z, Effect3D effect3D, FloatBuffer floatBuffer, FloatBuffer floatBuffer2, int i2) {
        Program.Color color = Program.color;
        color.use();
        GLES20.glUniform1i(color.uIsPrimitive, 1);
        if (!effect3D.isLighting || effect3D.mTexture == null || (i & 2) == 0) {
            GLES20.glUniform2f(color.uSphereSize, -1.0f, -1.0f);
        } else {
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, effect3D.mTexture.getId());
            GLES20.glUniform1i(color.uSphereUnit, 2);
            int i3 = color.uSphereSize;
            Texture texture = effect3D.mTexture;
            GLES20.glUniform2f(i3, 64.0f / texture.width, 64.0f / texture.height);
        }
        if (floatBuffer2 == null || (i & 1) == 0) {
            color.setLight(null);
        } else {
            color.setLight(effect3D.isLighting ? effect3D.light : null);
        }
        color.setToonShading(effect3D);
        color.bindMatrices(fArr, fArr2);
        floatBuffer.rewind();
        GLES20.glVertexAttribPointer(color.aPosition, 3, 5126, false, 12, (Buffer) floatBuffer);
        GLES20.glEnableVertexAttribArray(color.aPosition);
        if (floatBuffer2 != null) {
            floatBuffer2.rewind();
            GLES20.glVertexAttribPointer(color.aNormal, 3, 5126, false, 12, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(color.aNormal);
        } else {
            GLES20.glDisableVertexAttribArray(color.aNormal);
        }
        color.setColor(i2);
        GLES20.glDisable(2884);
        applyBlending(z ? (i & 96) >> 4 : 0);
        GLES20.glDrawArrays(4, 0, floatBuffer.capacity() / 3);
        GLES20.glDisableVertexAttribArray(color.aPosition);
        GLES20.glDisableVertexAttribArray(color.aNormal);
        checkGlError("glDrawArrays");
    }

    private void renderModel(Model model, Texture[] textureArr, Effect3D effect3D) {
        int i;
        int i2;
        if (textureArr == null || textureArr.length == 0) {
            return;
        }
        Program.Tex tex = Program.tex;
        tex.enableTexUnit();
        int[][][] iArr = model.subMeshesLengthsT;
        int length = iArr.length;
        if (this.flushStep == 1) {
            if (effect3D.isTransparency) {
                length = 1;
            }
            GLES20.glDisable(3042);
            i2 = 0;
            i = 0;
        } else {
            i = 0;
            for (int[] iArr2 : iArr[0]) {
                for (int i3 : iArr2) {
                    i += i3;
                }
            }
            i2 = 1;
        }
        while (i2 < length) {
            int[][] iArr3 = iArr[i2];
            if (this.flushStep == 2) {
                applyBlending(i2 << 1);
            }
            int i4 = 0;
            while (i4 < iArr3.length) {
                int[] iArr4 = iArr3[i4];
                tex.setTex(i4 >= textureArr.length ? null : textureArr[i4]);
                int i5 = iArr4[0];
                if (i5 > 0) {
                    GLES20.glEnable(2884);
                    GLES20.glDrawArrays(4, i, i5);
                    i += i5;
                }
                int i6 = iArr4[1];
                if (i6 > 0) {
                    GLES20.glDisable(2884);
                    GLES20.glDrawArrays(4, i, i6);
                    i += i6;
                }
                i4++;
            }
            i2++;
        }
        checkGlError("glDrawArrays");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0253  */
    /* JADX WARN: Code duplicated, block: B:50:0x0271  */
    /* JADX WARN: Code duplicated, block: B:52:0x0275  */
    /* JADX WARN: Code duplicated, block: B:54:0x0286 A[LOOP:1: B:53:0x0284->B:54:0x0286, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x030b  */
    /* JADX WARN: Code duplicated, block: B:58:0x030f  */
    /* JADX WARN: Code duplicated, block: B:60:0x031e A[LOOP:2: B:59:0x031c->B:60:0x031e, LOOP_END] */
    public void renderPrimitives(Texture texture, int i, int i2, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, Effect3D effect3D, FigureLayout figureLayout) {
        FloatBuffer floatBuffer;
        FloatBuffer floatBufferAsFloatBuffer;
        FloatBuffer floatBuffer2;
        ByteBuffer byteBufferOrder;
        int i3;
        ByteBuffer byteBufferOrder2;
        int i4;
        float[] projectionMatrix = getProjectionMatrix(figureLayout, 0, 0);
        float[] mvMatrix = getMvMatrix(figureLayout);
        int i5 = i & 96;
        boolean z = (effect3D.isTransparency || (i & 8) != 0) && i5 != 0;
        if (z) {
            if (this.flushStep == 1) {
                return;
            }
        } else if (this.flushStep == 2) {
            return;
        }
        GLES20.glEnable(2929);
        GLES20.glDepthFunc(513);
        GLES20.glDepthMask(this.flushStep == 1);
        int i6 = 117440512 & i;
        if (i6 == 16777216) {
            int i7 = i2 * 3;
            int i8 = i2 * 12;
            FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(i8).order(ByteOrder.nativeOrder()).asFloatBuffer();
            for (int i9 = 0; i9 < i7; i9++) {
                floatBufferAsFloatBuffer2.put(iArr[i9]);
            }
            Program.Color color = Program.color;
            color.use();
            color.setLight(null);
            float[] fArr = this.MVP_TMP;
            Matrix.multiplyMM(fArr, 0, projectionMatrix, 0, mvMatrix, 0);
            color.bindMatrices(fArr, mvMatrix);
            if ((i & 1024) != 0) {
                color.setColor(iArr4[0]);
            } else {
                ByteBuffer byteBufferOrder3 = ByteBuffer.allocateDirect(i8).order(ByteOrder.nativeOrder());
                for (int i10 = 0; i10 < i2; i10++) {
                    int i11 = iArr4[i10];
                    byteBufferOrder3.put((byte) ((i11 >> 16) & Config.RETURN_CODE_CANCEL));
                    byteBufferOrder3.put((byte) ((i11 >> 8) & Config.RETURN_CODE_CANCEL));
                    byteBufferOrder3.put((byte) (i11 & Config.RETURN_CODE_CANCEL));
                }
                byteBufferOrder3.rewind();
                GLES20.glVertexAttribPointer(color.aColorData, 3, 5121, false, 3, (Buffer) byteBufferOrder3);
                GLES20.glEnableVertexAttribArray(color.aColorData);
                color.disableUniformColor();
            }
            floatBufferAsFloatBuffer2.rewind();
            GLES20.glVertexAttribPointer(color.aPosition, 3, 5126, false, 12, (Buffer) floatBufferAsFloatBuffer2);
            GLES20.glEnableVertexAttribArray(color.aPosition);
            applyBlending(z ? i5 >> 4 : 0);
            GLES20.glDrawArrays(0, 0, i2);
            GLES20.glDisableVertexAttribArray(color.aPosition);
            GLES20.glDisableVertexAttribArray(color.aColorData);
            checkGlError("glDrawArrays");
            return;
        }
        if (i6 == 33554432) {
            int i12 = i2 * 6;
            int i13 = i2 * 2;
            int i14 = i2 * 24;
            FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(i14).order(ByteOrder.nativeOrder()).asFloatBuffer();
            for (int i15 = 0; i15 < i12; i15++) {
                floatBufferAsFloatBuffer3.put(iArr[i15]);
            }
            Program.Color color2 = Program.color;
            color2.use();
            color2.setLight(null);
            float[] fArr2 = this.MVP_TMP;
            Matrix.multiplyMM(fArr2, 0, projectionMatrix, 0, mvMatrix, 0);
            color2.bindMatrices(fArr2, mvMatrix);
            if ((i & 1024) != 0) {
                color2.setColor(iArr4[0]);
            } else {
                ByteBuffer byteBufferOrder4 = ByteBuffer.allocateDirect(i14).order(ByteOrder.nativeOrder());
                for (int i16 = 0; i16 < i2; i16++) {
                    int i17 = iArr4[i16];
                    byte b = (byte) ((i17 >> 16) & Config.RETURN_CODE_CANCEL);
                    byte b2 = (byte) ((i17 >> 8) & Config.RETURN_CODE_CANCEL);
                    byte b3 = (byte) (i17 & Config.RETURN_CODE_CANCEL);
                    byteBufferOrder4.put(b).put(b2).put(b3);
                    byteBufferOrder4.put(b).put(b2).put(b3);
                }
                byteBufferOrder4.rewind();
                GLES20.glVertexAttribPointer(color2.aColorData, 3, 5121, false, 3, (Buffer) byteBufferOrder4);
                GLES20.glEnableVertexAttribArray(color2.aColorData);
                color2.disableUniformColor();
            }
            floatBufferAsFloatBuffer3.rewind();
            GLES20.glVertexAttribPointer(color2.aPosition, 3, 5126, false, 12, (Buffer) floatBufferAsFloatBuffer3);
            GLES20.glEnableVertexAttribArray(color2.aPosition);
            applyBlending(z ? i5 >> 4 : 0);
            GLES20.glDrawArrays(1, 0, i13);
            GLES20.glDisableVertexAttribArray(color2.aPosition);
            GLES20.glDisableVertexAttribArray(color2.aColorData);
            checkGlError("glDrawArrays");
            return;
        }
        if (i6 == 50331648) {
            GLES20.glDisable(2884);
            int i18 = i2 * 3;
            int i19 = i2 * 9;
            int i20 = i2 * 36;
            FloatBuffer floatBufferAsFloatBuffer4 = ByteBuffer.allocateDirect(i20).order(ByteOrder.nativeOrder()).asFloatBuffer();
            for (int i21 = 0; i21 < i19; i21++) {
                floatBufferAsFloatBuffer4.put(iArr[i21]);
            }
            floatBufferAsFloatBuffer4.rewind();
            int i22 = i & 768;
            if (i22 == 512) {
                FloatBuffer floatBufferAsFloatBuffer5 = ByteBuffer.allocateDirect(i20).order(ByteOrder.nativeOrder()).asFloatBuffer();
                int i23 = 0;
                while (i23 < i18) {
                    float f = iArr2[i23];
                    int i24 = i23 + 2;
                    float f2 = iArr2[i23 + 1];
                    i23 += 3;
                    float f3 = iArr2[i24];
                    floatBufferAsFloatBuffer5.put(f).put(f2).put(f3);
                    floatBufferAsFloatBuffer5.put(f).put(f2).put(f3);
                    floatBufferAsFloatBuffer5.put(f).put(f2).put(f3);
                }
                floatBuffer = floatBufferAsFloatBuffer5;
            } else if (i22 != 768) {
                floatBuffer = null;
            } else {
                FloatBuffer floatBufferAsFloatBuffer6 = ByteBuffer.allocateDirect(i20).order(ByteOrder.nativeOrder()).asFloatBuffer();
                for (int i25 = 0; i25 < i19; i25++) {
                    floatBufferAsFloatBuffer6.put(iArr2[i25]);
                }
                floatBuffer = floatBufferAsFloatBuffer6;
            }
            if ((i & 1024) != 0) {
                float[] fArr3 = this.MVP_TMP;
                Matrix.multiplyMM(fArr3, 0, projectionMatrix, 0, mvMatrix, 0);
                renderMesh(fArr3, mvMatrix, i, z, effect3D, floatBufferAsFloatBuffer4, floatBuffer, iArr4[0]);
                return;
            }
            if ((i & 12288) != 0) {
                int i26 = i2 * 6;
                ByteBuffer byteBufferOrder5 = ByteBuffer.allocateDirect(i26).order(ByteOrder.nativeOrder());
                for (int i27 = 0; i27 < i26; i27++) {
                    byteBufferOrder5.put((byte) iArr3[i27]);
                }
                byteBufferOrder5.rewind();
                float[] fArr4 = this.MVP_TMP;
                Matrix.multiplyMM(fArr4, 0, projectionMatrix, 0, mvMatrix, 0);
                renderMesh(texture, fArr4, mvMatrix, i, z, effect3D, floatBufferAsFloatBuffer4, floatBuffer, byteBufferOrder5);
                return;
            }
            if ((i & 2048) != 0) {
                ByteBuffer byteBufferOrder6 = ByteBuffer.allocateDirect(i19).order(ByteOrder.nativeOrder());
                for (int i28 = 0; i28 < i2; i28++) {
                    int i29 = iArr4[i28];
                    byte b4 = (byte) ((i29 >> 16) & Config.RETURN_CODE_CANCEL);
                    byte b5 = (byte) ((i29 >> 8) & Config.RETURN_CODE_CANCEL);
                    byte b6 = (byte) (i29 & Config.RETURN_CODE_CANCEL);
                    byteBufferOrder6.put(b4).put(b5).put(b6);
                    byteBufferOrder6.put(b4).put(b5).put(b6);
                    byteBufferOrder6.put(b4).put(b5).put(b6);
                }
                byteBufferOrder6.rewind();
                float[] fArr5 = this.MVP_TMP;
                Matrix.multiplyMM(fArr5, 0, projectionMatrix, 0, mvMatrix, 0);
                renderMesh(fArr5, mvMatrix, i, z, effect3D, floatBufferAsFloatBuffer4, floatBuffer, byteBufferOrder6);
                return;
            }
            return;
        }
        if (i6 != 67108864) {
            if (i6 != 83886080) {
                return;
            }
            renderSprites(texture, i, i2, iArr, iArr3, figureLayout, projectionMatrix, mvMatrix, i5, z);
            return;
        }
        int i30 = i2 * 72;
        FloatBuffer floatBufferAsFloatBuffer7 = ByteBuffer.allocateDirect(i30).order(ByteOrder.nativeOrder()).asFloatBuffer();
        for (int i31 = 0; i31 < i2; i31++) {
            int i32 = i31 * 12;
            int i33 = i32 + 1;
            int i34 = i32 + 2;
            floatBufferAsFloatBuffer7.put(iArr[i32]).put(iArr[i33]).put(iArr[i34]);
            floatBufferAsFloatBuffer7.put(iArr[i32 + 3]).put(iArr[i32 + 4]).put(iArr[i32 + 5]);
            floatBufferAsFloatBuffer7.put(iArr[i32 + 6]).put(iArr[i32 + 7]).put(iArr[i32 + 8]);
            floatBufferAsFloatBuffer7.put(iArr[i32 + 9]).put(iArr[i32 + 10]).put(iArr[i32 + 11]);
            floatBufferAsFloatBuffer7.put(iArr[i32]).put(iArr[i33]).put(iArr[i34]);
            floatBufferAsFloatBuffer7.put(iArr[i32 + 6]).put(iArr[i32 + 7]).put(iArr[i32 + 8]);
        }
        floatBufferAsFloatBuffer7.rewind();
        int i35 = i & 768;
        if (i35 != 512) {
            if (i35 != 768) {
                floatBuffer2 = null;
            } else {
                floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(i30).order(ByteOrder.nativeOrder()).asFloatBuffer();
                for (int i36 = 0; i36 < i2; i36++) {
                    int i37 = i36 * 12;
                    int i38 = i37 + 1;
                    int i39 = i37 + 2;
                    floatBufferAsFloatBuffer.put(iArr2[i37]).put(iArr2[i38]).put(iArr2[i39]);
                    floatBufferAsFloatBuffer.put(iArr2[i37 + 3]).put(iArr2[i37 + 4]).put(iArr2[i37 + 5]);
                    floatBufferAsFloatBuffer.put(iArr2[i37 + 6]).put(iArr2[i37 + 7]).put(iArr2[i37 + 8]);
                    floatBufferAsFloatBuffer.put(iArr2[i37 + 9]).put(iArr2[i37 + 10]).put(iArr2[i37 + 11]);
                    floatBufferAsFloatBuffer.put(iArr2[i37]).put(iArr2[i38]).put(iArr2[i39]);
                    floatBufferAsFloatBuffer.put(iArr2[i37 + 6]).put(iArr2[i37 + 7]).put(iArr2[i37 + 8]);
                }
            }
            if ((i & 1024) != 0) {
                Matrix.multiplyMM(this.MVP_TMP, 0, projectionMatrix, 0, mvMatrix, 0);
                renderMesh(this.MVP_TMP, mvMatrix, i, z, effect3D, floatBufferAsFloatBuffer7, floatBuffer2, iArr4[0]);
                return;
            }
            if ((i & 12288) != 0) {
                byteBufferOrder2 = ByteBuffer.allocateDirect(i2 * 12).order(ByteOrder.nativeOrder());
                for (i4 = 0; i4 < i2; i4++) {
                    int i40 = i4 * 8;
                    int i41 = i40 + 1;
                    byteBufferOrder2.put((byte) iArr3[i40]).put((byte) iArr3[i41]);
                    byteBufferOrder2.put((byte) iArr3[i40 + 2]).put((byte) iArr3[i40 + 3]);
                    byteBufferOrder2.put((byte) iArr3[i40 + 4]).put((byte) iArr3[i40 + 5]);
                    byteBufferOrder2.put((byte) iArr3[i40 + 6]).put((byte) iArr3[i40 + 7]);
                    byteBufferOrder2.put((byte) iArr3[i40]).put((byte) iArr3[i41]);
                    byteBufferOrder2.put((byte) iArr3[i40 + 4]).put((byte) iArr3[i40 + 5]);
                }
                byteBufferOrder2.rewind();
                float[] fArr6 = this.MVP_TMP;
                Matrix.multiplyMM(fArr6, 0, projectionMatrix, 0, mvMatrix, 0);
                renderMesh(texture, fArr6, mvMatrix, i, z, effect3D, floatBufferAsFloatBuffer7, floatBuffer2, byteBufferOrder2);
                return;
            }
            if ((i & 2048) != 0) {
                byteBufferOrder = ByteBuffer.allocateDirect(i30).order(ByteOrder.nativeOrder());
                for (i3 = 0; i3 < i2; i3++) {
                    int i42 = iArr4[i3];
                    byte b7 = (byte) ((i42 >> 16) & Config.RETURN_CODE_CANCEL);
                    byte b8 = (byte) ((i42 >> 8) & Config.RETURN_CODE_CANCEL);
                    byte b9 = (byte) (i42 & Config.RETURN_CODE_CANCEL);
                    byteBufferOrder.put(b7).put(b8).put(b9);
                    byteBufferOrder.put(b7).put(b8).put(b9);
                    byteBufferOrder.put(b7).put(b8).put(b9);
                    byteBufferOrder.put(b7).put(b8).put(b9);
                    byteBufferOrder.put(b7).put(b8).put(b9);
                    byteBufferOrder.put(b7).put(b8).put(b9);
                }
                byteBufferOrder.rewind();
                float[] fArr7 = this.MVP_TMP;
                Matrix.multiplyMM(fArr7, 0, projectionMatrix, 0, mvMatrix, 0);
                renderMesh(fArr7, mvMatrix, i, z, effect3D, floatBufferAsFloatBuffer7, floatBuffer2, byteBufferOrder);
            }
        }
        floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(i30).order(ByteOrder.nativeOrder()).asFloatBuffer();
        int i43 = i2 * 3;
        int i44 = 0;
        while (i44 < i43) {
            float f4 = iArr2[i44];
            int i45 = i44 + 2;
            float f5 = iArr2[i44 + 1];
            i44 += 3;
            float f6 = iArr2[i45];
            floatBufferAsFloatBuffer.put(f4).put(f5).put(f6);
            floatBufferAsFloatBuffer.put(f4).put(f5).put(f6);
            floatBufferAsFloatBuffer.put(f4).put(f5).put(f6);
            floatBufferAsFloatBuffer.put(f4).put(f5).put(f6);
            floatBufferAsFloatBuffer.put(f4).put(f5).put(f6);
            floatBufferAsFloatBuffer.put(f4).put(f5).put(f6);
        }
        floatBuffer2 = floatBufferAsFloatBuffer;
        if ((i & 1024) != 0) {
            Matrix.multiplyMM(this.MVP_TMP, 0, projectionMatrix, 0, mvMatrix, 0);
            renderMesh(this.MVP_TMP, mvMatrix, i, z, effect3D, floatBufferAsFloatBuffer7, floatBuffer2, iArr4[0]);
            return;
        }
        if ((i & 12288) != 0) {
            byteBufferOrder2 = ByteBuffer.allocateDirect(i2 * 12).order(ByteOrder.nativeOrder());
            while (i4 < i2) {
                int i46 = i4 * 8;
                int i47 = i46 + 1;
                byteBufferOrder2.put((byte) iArr3[i46]).put((byte) iArr3[i47]);
                byteBufferOrder2.put((byte) iArr3[i46 + 2]).put((byte) iArr3[i46 + 3]);
                byteBufferOrder2.put((byte) iArr3[i46 + 4]).put((byte) iArr3[i46 + 5]);
                byteBufferOrder2.put((byte) iArr3[i46 + 6]).put((byte) iArr3[i46 + 7]);
                byteBufferOrder2.put((byte) iArr3[i46]).put((byte) iArr3[i47]);
                byteBufferOrder2.put((byte) iArr3[i46 + 4]).put((byte) iArr3[i46 + 5]);
            }
            byteBufferOrder2.rewind();
            float[] fArr8 = this.MVP_TMP;
            Matrix.multiplyMM(fArr8, 0, projectionMatrix, 0, mvMatrix, 0);
            renderMesh(texture, fArr8, mvMatrix, i, z, effect3D, floatBufferAsFloatBuffer7, floatBuffer2, byteBufferOrder2);
            return;
        }
        if ((i & 2048) != 0) {
            byteBufferOrder = ByteBuffer.allocateDirect(i30).order(ByteOrder.nativeOrder());
            while (i3 < i2) {
                int i48 = iArr4[i3];
                byte b10 = (byte) ((i48 >> 16) & Config.RETURN_CODE_CANCEL);
                byte b11 = (byte) ((i48 >> 8) & Config.RETURN_CODE_CANCEL);
                byte b12 = (byte) (i48 & Config.RETURN_CODE_CANCEL);
                byteBufferOrder.put(b10).put(b11).put(b12);
                byteBufferOrder.put(b10).put(b11).put(b12);
                byteBufferOrder.put(b10).put(b11).put(b12);
                byteBufferOrder.put(b10).put(b11).put(b12);
                byteBufferOrder.put(b10).put(b11).put(b12);
                byteBufferOrder.put(b10).put(b11).put(b12);
            }
            byteBufferOrder.rewind();
            float[] fArr9 = this.MVP_TMP;
            Matrix.multiplyMM(fArr9, 0, projectionMatrix, 0, mvMatrix, 0);
            renderMesh(fArr9, mvMatrix, i, z, effect3D, floatBufferAsFloatBuffer7, floatBuffer2, byteBufferOrder);
        }
    }

    private void renderSprites(Texture texture, int i, int i2, int[] iArr, int[] iArr2, FigureLayout figureLayout, float[] fArr, float[] fArr2, int i3, boolean z) {
        int i4;
        float[] fArr3;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        Render render = this;
        int i5 = i2;
        if (render.skipSprites) {
            return;
        }
        int i6 = i & 12288;
        if (i6 == 4096) {
            i4 = 1;
        } else {
            if (i6 != 8192 && i6 != 12288) {
                throw new IllegalArgumentException("Point sprite params is 0");
            }
            i4 = i5;
        }
        Program.Sprite sprite = Program.sprite;
        sprite.use();
        float[] fArr4 = new float[16];
        Matrix.multiplyMM(fArr4, 0, fArr, 0, fArr2, 0);
        float[] fArr5 = new float[8];
        float[] fArr6 = new float[24];
        int i7 = i5 * 6;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(i5 * 96).order(ByteOrder.nativeOrder()).asFloatBuffer();
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i5 * 12).order(ByteOrder.nativeOrder());
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < i5) {
            fArr5[4] = iArr[i9];
            int i11 = i9 + 2;
            fArr5[5] = iArr[i9 + 1];
            i9 += 3;
            fArr5[6] = iArr[i11];
            fArr5[7] = 1.0f;
            ByteBuffer byteBuffer = byteBufferOrder;
            FloatBuffer floatBuffer = floatBufferAsFloatBuffer;
            int i12 = i7;
            float[] fArr7 = fArr6;
            float[] fArr8 = fArr5;
            Matrix.multiplyMV(fArr5, 0, fArr4, 0, fArr5, 4);
            if (i4 != 1) {
                i10 = i8 * 8;
            }
            float f6 = iArr2[i10];
            float f7 = iArr2[i10 + 1];
            int i13 = iArr2[i10 + 2];
            int i14 = iArr2[i10 + 7];
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 == 2) {
                        fArr3 = fArr8;
                        if (figureLayout.settingIndex <= -1862270976) {
                            f = 0.5f;
                            f2 = f6 * fArr[0] * 0.5f;
                            f3 = fArr[5];
                        } else {
                            float f8 = figureLayout.near;
                            float f9 = ((f6 * fArr[0]) / f8) * 0.5f;
                            float f10 = fArr3[3];
                            f2 = f9 * f10;
                            f4 = ((f7 * fArr[5]) / f8) * 0.5f * f10;
                        }
                    } else {
                        if (i14 != 3) {
                            throw new IllegalArgumentException();
                        }
                        float f11 = f6 / render.width;
                        fArr3 = fArr8;
                        float f12 = fArr3[3];
                        f2 = f11 * f12;
                        f4 = (f7 / render.height) * f12;
                    }
                    Utils.getSpriteVertex(fArr7, fArr3, i13, f2, f4);
                    floatBuffer.put(fArr7);
                    byte b = (byte) iArr2[i10 + 3];
                    byte b2 = (byte) iArr2[i10 + 4];
                    byte b3 = (byte) (iArr2[i10 + 5] - 1);
                    byte b4 = (byte) (iArr2[i10 + 6] - 1);
                    byteBuffer.put(b).put(b4);
                    byteBuffer.put(b).put(b2);
                    byteBuffer.put(b3).put(b4);
                    byteBuffer.put(b3).put(b4);
                    byteBuffer.put(b).put(b2);
                    byteBuffer.put(b3).put(b2);
                    i8++;
                    i5 = i2;
                    floatBufferAsFloatBuffer = floatBuffer;
                    fArr6 = fArr7;
                    byteBufferOrder = byteBuffer;
                    fArr5 = fArr3;
                    i7 = i12;
                    render = this;
                } else {
                    fArr3 = fArr8;
                    if (figureLayout.settingIndex <= -1862270976) {
                        f2 = f6 / render.width;
                        f4 = f7 / render.height;
                    } else {
                        float f13 = f6 / render.width;
                        int i15 = figureLayout.near;
                        f2 = f13 * i15;
                        f5 = f7 / render.height;
                        f = i15;
                        f4 = f5 * f;
                    }
                }
                Utils.getSpriteVertex(fArr7, fArr3, i13, f2, f4);
                floatBuffer.put(fArr7);
                byte b5 = (byte) iArr2[i10 + 3];
                byte b6 = (byte) iArr2[i10 + 4];
                byte b7 = (byte) (iArr2[i10 + 5] - 1);
                byte b8 = (byte) (iArr2[i10 + 6] - 1);
                byteBuffer.put(b5).put(b8);
                byteBuffer.put(b5).put(b6);
                byteBuffer.put(b7).put(b8);
                byteBuffer.put(b7).put(b8);
                byteBuffer.put(b5).put(b6);
                byteBuffer.put(b7).put(b6);
                i8++;
                i5 = i2;
                floatBufferAsFloatBuffer = floatBuffer;
                fArr6 = fArr7;
                byteBufferOrder = byteBuffer;
                fArr5 = fArr3;
                i7 = i12;
                render = this;
            } else {
                fArr3 = fArr8;
                f = 0.5f;
                f2 = f6 * fArr[0] * 0.5f;
                f3 = fArr[5];
            }
            f5 = f7 * f3;
            f4 = f5 * f;
            Utils.getSpriteVertex(fArr7, fArr3, i13, f2, f4);
            floatBuffer.put(fArr7);
            byte b9 = (byte) iArr2[i10 + 3];
            byte b10 = (byte) iArr2[i10 + 4];
            byte b11 = (byte) (iArr2[i10 + 5] - 1);
            byte b12 = (byte) (iArr2[i10 + 6] - 1);
            byteBuffer.put(b9).put(b12);
            byteBuffer.put(b9).put(b10);
            byteBuffer.put(b11).put(b12);
            byteBuffer.put(b11).put(b12);
            byteBuffer.put(b9).put(b10);
            byteBuffer.put(b11).put(b10);
            i8++;
            i5 = i2;
            floatBufferAsFloatBuffer = floatBuffer;
            fArr6 = fArr7;
            byteBufferOrder = byteBuffer;
            fArr5 = fArr3;
            i7 = i12;
            render = this;
        }
        ByteBuffer byteBuffer2 = byteBufferOrder;
        FloatBuffer floatBuffer2 = floatBufferAsFloatBuffer;
        int i16 = i7;
        floatBuffer2.rewind();
        GLES20.glVertexAttribPointer(sprite.aPosition, 4, 5126, false, 16, (Buffer) floatBuffer2);
        GLES20.glEnableVertexAttribArray(sprite.aPosition);
        byteBuffer2.rewind();
        GLES20.glVertexAttribPointer(sprite.aColorData, 2, 5121, false, 2, (Buffer) byteBuffer2);
        GLES20.glEnableVertexAttribArray(sprite.aColorData);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, texture.getId());
        GLES20.glUniform1i(sprite.uTexUnit, 0);
        GLES20.glUniform2f(sprite.uTexSize, texture.width, texture.height);
        GLES20.glUniform3fv(sprite.uColorKey, 1, texture.getColorKey());
        applyBlending(z ? i3 >> 4 : 0);
        GLES20.glUniform1i(sprite.uIsTransparency, 16 & i);
        GLES20.glDrawArrays(4, 0, i16);
        GLES20.glDisableVertexAttribArray(sprite.aPosition);
        GLES20.glDisableVertexAttribArray(sprite.aColorData);
        checkGlError("drawPointSprites");
    }

    private int sizeOf(int i) {
        if (i == 16777216) {
            return 1;
        }
        if (i == 33554432) {
            return 2;
        }
        if (i == 50331648) {
            return 3;
        }
        if (i != 67108864) {
            return i != 83886080 ? 0 : 1;
        }
        return 4;
    }

    private void updateClip() {
        bindEglContext();
        Rect rect = this.clip;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        if (i == 0 && i2 == 0 && i3 == this.width && i4 == this.height) {
            GLES20.glDisable(3089);
        } else {
            GLES20.glEnable(3089);
            GLES20.glScissor(i, i2, i3 - i, i4 - i2);
        }
        releaseEglContext();
    }

    public synchronized void bind(Graphics graphics) {
        try {
            this.graphics = graphics;
            Canvas canvas = graphics.getCanvas();
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            if (this.eglContext == null) {
                init();
            }
            this.mBitmapBuffer = graphics.getBitmap();
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            if (this.width != width || this.height != height) {
                if (this.eglWindowSurface != null) {
                    releaseEglContext();
                    egl10.eglDestroySurface(this.eglDisplay, this.eglWindowSurface);
                }
                EGLSurface eGLSurfaceEglCreatePbufferSurface = egl10.eglCreatePbufferSurface(this.eglDisplay, this.eglConfig, new int[]{12375, width, 12374, height, 12344});
                this.eglWindowSurface = eGLSurfaceEglCreatePbufferSurface;
                egl10.eglMakeCurrent(this.eglDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, this.eglContext);
                GLES20.glViewport(0, 0, width, height);
                Program.create();
                this.width = width;
                this.height = height;
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                GLES20.glClear(16384);
            }
            EGLDisplay eGLDisplay = this.eglDisplay;
            EGLSurface eGLSurface = this.eglWindowSurface;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.eglContext);
            Rect rect = this.clip;
            canvas.getClipBounds(rect);
            int i = rect.left;
            int i2 = rect.top;
            int i3 = rect.right;
            int i4 = rect.bottom;
            this.gClip.set(i, i2, i3, i4);
            if (i == 0 && i2 == 0 && i3 == this.width && i4 == this.height) {
                GLES20.glDisable(3089);
            } else {
                GLES20.glEnable(3089);
                GLES20.glScissor(i, i2, i3 - i, i4 - i2);
            }
            GLES20.glClear(256);
            this.backCopied = false;
            EGLDisplay eGLDisplay2 = this.eglDisplay;
            EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, EGL10.EGL_NO_CONTEXT);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void bindEglContext() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = this.eglWindowSurface;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.eglContext);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    public void drawCmd(Texture[] textureArr, int i, int i2, FigureLayout figureLayout, Effect3D effect3D, int[] iArr) {
        final int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        final int[] iArr5;
        int i3;
        int[] iArr6;
        int i4;
        int i5;
        int i6 = 0;
        if (-33554431 != iArr[0]) {
            throw new IllegalArgumentException("Unsupported command list version: " + iArr[0]);
        }
        if (textureArr != null) {
            this.textures = (Texture[]) textureArr.clone();
        }
        FigureLayout figureLayout2 = new FigureLayout(figureLayout);
        Effect3D effect3D2 = new Effect3D(effect3D);
        int i7 = 1;
        int i8 = 1;
        while (i8 < iArr.length) {
            int i9 = i8 + 1;
            final int i10 = iArr[i8];
            switch ((-16777216) & i10) {
                case Graphics3D.COMMAND_END /* -2147483648 */:
                    return;
                case Graphics3D.COMMAND_NOP /* -2130706432 */:
                    i9 += i10 & 16777215;
                    break;
                case Graphics3D.COMMAND_FLUSH /* -2113929216 */:
                    flush();
                    break;
                case Graphics3D.COMMAND_ATTRIBUTE /* -2097152000 */:
                    effect3D2.setTransparency((i10 & 8) != 0);
                    effect3D2.isLighting = (i10 & 1) != 0;
                    effect3D2.isReflection = (i10 & 2) != 0;
                    effect3D2.isToonShading = (i10 & 4) != 0;
                    break;
                case Graphics3D.COMMAND_CLIP /* -2080374784 */:
                    Rect rect = this.clip;
                    int i11 = iArr[i9];
                    int i12 = iArr[i8 + 2];
                    int i13 = i8 + 4;
                    int i14 = iArr[i8 + 3];
                    i8 += 5;
                    rect.intersect(i11, i12, i14, iArr[i13]);
                    updateClip();
                    continue;
                    i7 = 1;
                    i6 = 0;
                    break;
                case Graphics3D.COMMAND_CENTER /* -2063597568 */:
                    int i15 = i8 + 2;
                    i8 += 3;
                    figureLayout2.setCenter(iArr[i9], iArr[i15]);
                    continue;
                    i7 = 1;
                    i6 = 0;
                    break;
                case Graphics3D.COMMAND_TEXTURE_INDEX /* -2046820352 */:
                    int i16 = i10 & 16777215;
                    if (i16 > 0 && i16 < 16) {
                        this.textureIdx = i16;
                    }
                    break;
                case Graphics3D.COMMAND_AFFINE_INDEX /* -2030043136 */:
                    figureLayout2.selectAffineTrans(i10 & 16777215);
                    break;
                case Graphics3D.COMMAND_PARALLEL_SCALE /* -1879048192 */:
                    int i17 = i8 + 2;
                    i8 += 3;
                    figureLayout2.setScale(iArr[i9], iArr[i17]);
                    continue;
                    i7 = 1;
                    i6 = 0;
                    break;
                case Graphics3D.COMMAND_PARALLEL_SIZE /* -1862270976 */:
                    int i18 = i8 + 2;
                    i8 += 3;
                    figureLayout2.setParallelSize(iArr[i9], iArr[i18]);
                    continue;
                    i7 = 1;
                    i6 = 0;
                    break;
                case Graphics3D.COMMAND_PERSPECTIVE_FOV /* -1845493760 */:
                    int i19 = iArr[i9];
                    int i20 = i8 + 3;
                    int i21 = iArr[i8 + 2];
                    i8 += 4;
                    figureLayout2.setPerspective(i19, i21, iArr[i20]);
                    continue;
                    i7 = 1;
                    i6 = 0;
                    break;
                case Graphics3D.COMMAND_PERSPECTIVE_WH /* -1828716544 */:
                    int i22 = iArr[i9];
                    int i23 = iArr[i8 + 2];
                    int i24 = i8 + 4;
                    int i25 = iArr[i8 + 3];
                    i8 += 5;
                    figureLayout2.setPerspective(i22, i23, i25, iArr[i24]);
                    continue;
                    i7 = 1;
                    i6 = 0;
                    break;
                case Graphics3D.COMMAND_AMBIENT_LIGHT /* -1610612736 */:
                    Light light = effect3D2.getLight();
                    if (light == null) {
                        light = new Light();
                        effect3D2.setLight(light);
                    }
                    i8 += 2;
                    light.setAmbientIntensity(i9);
                    continue;
                    i7 = 1;
                    i6 = 0;
                    break;
                case Graphics3D.COMMAND_DIRECTION_LIGHT /* -1593835520 */:
                    Light light2 = effect3D2.getLight();
                    if (light2 == null) {
                        light2 = new Light();
                        effect3D2.setLight(light2);
                    }
                    int i26 = i8 + 4;
                    light2.getDirection().set(i9, i8 + 2, i8 + 3);
                    i8 += 5;
                    light2.setDirIntensity(i26);
                    continue;
                    i7 = 1;
                    i6 = 0;
                    break;
                case Graphics3D.COMMAND_THRESHOLD /* -1358954496 */:
                    int i27 = iArr[i9];
                    int i28 = i8 + 3;
                    int i29 = iArr[i8 + 2];
                    i8 += 4;
                    effect3D2.setThreshold(i27, i29, iArr[i28]);
                    continue;
                    i7 = 1;
                    i6 = 0;
                    break;
                default:
                    int i30 = 117440512 & i10;
                    if (i30 != 0) {
                        final int i31 = (i10 >> 16) & Config.RETURN_CODE_CANCEL;
                        int iSizeOf = sizeOf(i30);
                        int i32 = i31 * 3;
                        int i33 = i32 * iSizeOf;
                        final int[] iArr7 = new int[i33];
                        System.arraycopy(iArr, i9, iArr7, i6, i33);
                        int i34 = i9 + i33;
                        if (i30 == 50331648 || i30 == 67108864) {
                            int i35 = i10 & 768;
                            if (i35 == 512) {
                                iArr2 = new int[i32];
                                System.arraycopy(iArr, i34, iArr2, i6, i32);
                                i34 += i32;
                            } else if (i35 != 768) {
                                iArr3 = EMPTY_ARRAY;
                            } else {
                                iArr3 = new int[i33];
                                System.arraycopy(iArr, i34, iArr3, i6, i33);
                                i34 += i33;
                            }
                            if ((i10 & 1024) != 0) {
                                iArr4 = new int[i7];
                                iArr4[i6] = iArr[i34];
                                i34++;
                            } else if ((i10 & 2048) != 0) {
                                iArr4 = new int[i31];
                                System.arraycopy(iArr, i34, iArr4, i6, i31);
                                i34 += i31;
                            } else {
                                iArr4 = EMPTY_ARRAY;
                            }
                            iArr5 = iArr4;
                            i3 = i10 & 12288;
                            if (i3 != 0) {
                                if (i30 == 83886080) {
                                    i5 = i31 * 2 * iSizeOf;
                                } else if (i3 == 4096) {
                                    i5 = 8;
                                } else {
                                    if (i3 == 8192 && i3 != 12288) {
                                        throw new IllegalArgumentException("Point sprite params is 0");
                                    }
                                    i5 = i31 * 8;
                                }
                                int[] iArr8 = new int[i5];
                                System.arraycopy(iArr, i34, iArr8, i6, i5);
                                i4 = i34 + i5;
                                iArr6 = iArr8;
                            } else {
                                iArr6 = EMPTY_ARRAY;
                                i4 = i34;
                            }
                            synchronized (this) {
                                final Effect3D effect3D3 = new Effect3D(effect3D2);
                                final FigureLayout figureLayout3 = new FigureLayout(figureLayout2);
                                figureLayout3.centerX += i;
                                figureLayout3.centerY += i2;
                                final Texture texture = getTexture();
                                final int[] iArr9 = iArr6;
                                this.stack.add(new RenderNode() { // from class: com.mascotcapsule.micro3d.v3.Render.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Render.this.renderPrimitives(texture, i10, i31, iArr7, iArr2, iArr9, iArr5, effect3D3, figureLayout3);
                                    }
                                });
                                break;
                            }
                            i8 = i4;
                        } else {
                            iArr3 = EMPTY_ARRAY;
                        }
                        iArr2 = iArr3;
                        if ((i10 & 1024) != 0) {
                            iArr4 = new int[i7];
                            iArr4[i6] = iArr[i34];
                            i34++;
                        } else if ((i10 & 2048) != 0) {
                            iArr4 = new int[i31];
                            System.arraycopy(iArr, i34, iArr4, i6, i31);
                            i34 += i31;
                        } else {
                            iArr4 = EMPTY_ARRAY;
                        }
                        iArr5 = iArr4;
                        i3 = i10 & 12288;
                        if (i3 != 0) {
                            if (i30 == 83886080) {
                                i5 = i31 * 2 * iSizeOf;
                            } else if (i3 == 4096) {
                                if (i3 == 8192) {
                                }
                                i5 = i31 * 8;
                            } else {
                                i5 = 8;
                            }
                            int[] iArr10 = new int[i5];
                            System.arraycopy(iArr, i34, iArr10, i6, i5);
                            i4 = i34 + i5;
                            iArr6 = iArr10;
                        } else {
                            iArr6 = EMPTY_ARRAY;
                            i4 = i34;
                        }
                        synchronized (this) {
                            final Effect3D effect3D4 = new Effect3D(effect3D2);
                            final FigureLayout figureLayout4 = new FigureLayout(figureLayout2);
                            figureLayout4.centerX += i;
                            figureLayout4.centerY += i2;
                            final Texture texture2 = getTexture();
                            final int[] iArr11 = iArr6;
                            this.stack.add(new RenderNode() { // from class: com.mascotcapsule.micro3d.v3.Render.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Render.this.renderPrimitives(texture2, i10, i31, iArr7, iArr2, iArr11, iArr5, effect3D4, figureLayout4);
                                }
                            });
                            i8 = i4;
                        }
                    }
                    i7 = 1;
                    i6 = 0;
                    break;
            }
            i8 = i9;
            i7 = 1;
            i6 = 0;
        }
    }

    public synchronized void drawFigure(Figure figure, int i, int i2, FigureLayout figureLayout, Effect3D effect3D) {
        bindEglContext();
        if (!this.backCopied && this.preCopy2D) {
            copy2d(true);
        }
        try {
            this.flushStep = 1;
            int size = this.stack.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.stack.get(i3).run();
            }
            setTexture(figure.getTexture());
            Model model = figure.data;
            FloatBuffer vertexData = figure.getVertexData();
            FloatBuffer normalsData = figure.getNormalsData();
            renderFigure(model, i, i2, figureLayout, this.textures, effect3D, vertexData, normalsData);
            this.flushStep = 2;
            int size2 = this.stack.size();
            for (int i4 = 0; i4 < size2; i4++) {
                RenderNode renderNode = this.stack.get(i4);
                renderNode.run();
                renderNode.recycle();
            }
            renderFigure(model, i, i2, figureLayout, this.textures, effect3D, vertexData, normalsData);
            GLES20.glDisable(3042);
            GLES20.glDepthMask(true);
            GLES20.glClear(256);
            this.stack.clear();
            releaseEglContext();
        } catch (Throwable th) {
            this.stack.clear();
            releaseEglContext();
            throw th;
        }
    }

    public synchronized void finalize() {
        try {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            EGLDisplay eGLDisplay = this.eglDisplay;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            EGLSurface eGLSurface2 = this.eglWindowSurface;
            if (eGLSurface2 != null) {
                egl10.eglDestroySurface(this.eglDisplay, eGLSurface2);
            }
            egl10.eglDestroyContext(this.eglDisplay, this.eglContext);
            egl10.eglTerminate(this.eglDisplay);
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    public synchronized void flush() {
        if (this.stack.isEmpty()) {
            return;
        }
        bindEglContext();
        try {
            if (!this.backCopied && this.preCopy2D) {
                copy2d(true);
            }
            this.flushStep = 1;
            Iterator<RenderNode> it = this.stack.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            this.flushStep = 2;
            for (RenderNode renderNode : this.stack) {
                renderNode.run();
                renderNode.recycle();
            }
            GLES20.glDisable(3042);
            GLES20.glDepthMask(true);
            GLES20.glClear(256);
            GLES20.glFlush();
            this.stack.clear();
            releaseEglContext();
        } catch (Throwable th) {
            this.stack.clear();
            releaseEglContext();
            throw th;
        }
    }

    public Texture getTexture() {
        int i;
        Texture[] textureArr = this.textures;
        if (textureArr != null && (i = this.textureIdx) < textureArr.length) {
            return textureArr[i];
        }
        return null;
    }

    public synchronized void postFigure(Figure figure, int i, int i2, FigureLayout figureLayout, Effect3D effect3D) {
        RenderNode.FigureNode figureNode;
        try {
            Texture[] textureArr = figure.textures;
            if (textureArr != null) {
                this.textures = (Texture[]) textureArr.clone();
            }
            if (figure.stack.empty()) {
                figureNode = new RenderNode.FigureNode(this, figure, i, i2, figureLayout, effect3D);
            } else {
                RenderNode.FigureNode figureNodePop = figure.stack.pop();
                figureNodePop.setData(this, i, i2, figureLayout, effect3D);
                figureNode = figureNodePop;
            }
            Texture[] textureArr2 = this.textures;
            figureNode.textures = textureArr2 == null ? null : (Texture[]) textureArr2.clone();
            this.stack.add(figureNode);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void postPrimitives(Texture texture, int i, int i2, FigureLayout figureLayout, Effect3D effect3D, final int i3, final int i4, final int[] iArr, final int[] iArr2, final int[] iArr3, final int[] iArr4) {
        final Effect3D effect3D2 = new Effect3D(effect3D);
        final FigureLayout figureLayout2 = new FigureLayout(figureLayout);
        figureLayout2.centerX += i;
        figureLayout2.centerY += i2;
        setTexture(texture);
        final Texture texture2 = getTexture();
        this.stack.add(new RenderNode() { // from class: com.mascotcapsule.micro3d.v3.Render.2
            @Override // java.lang.Runnable
            public void run() {
                Render.this.renderPrimitives(texture2, i3, i4, iArr, iArr2, iArr3, iArr4, effect3D2, figureLayout2);
            }
        });
    }

    public synchronized void release() {
        try {
            bindEglContext();
            this.stack.clear();
            if (this.postCopy2D) {
                copy2d(false);
            }
            Rect rect = this.gClip;
            Utils.glReadPixels(rect.left, rect.top, rect.width(), rect.height(), this.mBitmapBuffer);
            releaseEglContext();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void releaseEglContext() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
    }

    public void renderFigure(Model model, int i, int i2, FigureLayout figureLayout, Texture[] textureArr, Effect3D effect3D, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (effect3D.isTransparency || this.flushStep != 2) {
            if (model.hasPolyT || model.hasPolyC) {
                GLES20.glEnable(2929);
                GLES20.glDepthMask(this.flushStep == 1);
                float[] mvMatrix = getMvMatrix(figureLayout);
                float[] projectionMatrix = getProjectionMatrix(figureLayout, i, i2);
                float[] fArr = this.MVP_TMP;
                Matrix.multiplyMM(fArr, 0, projectionMatrix, 0, mvMatrix, 0);
                int[] iArr = new int[3];
                GLES20.glGenBuffers(3, iArr, 0);
                floatBuffer.rewind();
                try {
                    GLES20.glBindBuffer(34962, iArr[0]);
                    GLES20.glBufferData(34962, floatBuffer.capacity() * 4, floatBuffer, 35040);
                    ByteBuffer byteBuffer = model.texCoordArray;
                    byteBuffer.rewind();
                    GLES20.glBindBuffer(34962, iArr[1]);
                    GLES20.glBufferData(34962, byteBuffer.capacity(), byteBuffer, 35040);
                    if (floatBuffer2 != null) {
                        floatBuffer2.rewind();
                        GLES20.glBindBuffer(34962, iArr[2]);
                        GLES20.glBufferData(34962, floatBuffer2.capacity() * 4, floatBuffer2, 35040);
                    }
                    if (model.hasPolyT) {
                        Program.Tex tex = Program.tex;
                        tex.use();
                        tex.setToonShading(effect3D);
                        GLES20.glBindBuffer(34962, iArr[0]);
                        GLES20.glEnableVertexAttribArray(tex.aPosition);
                        GLES20.glVertexAttribPointer(tex.aPosition, 3, 5126, false, 12, 0);
                        GLES20.glBindBuffer(34962, iArr[1]);
                        GLES20.glEnableVertexAttribArray(tex.aColorData);
                        GLES20.glVertexAttribPointer(tex.aColorData, 2, 5121, false, 5, 0);
                        GLES20.glEnableVertexAttribArray(tex.aMaterial);
                        GLES20.glVertexAttribPointer(tex.aMaterial, 3, 5121, false, 5, 2);
                        if (floatBuffer2 != null) {
                            GLES20.glBindBuffer(34962, iArr[2]);
                            GLES20.glEnableVertexAttribArray(tex.aNormal);
                            GLES20.glVertexAttribPointer(tex.aNormal, 3, 5126, false, 12, 0);
                        } else {
                            GLES20.glDisableVertexAttribArray(tex.aNormal);
                        }
                        GLES20.glUniform1i(tex.uIsPrimitive, 0);
                        tex.bindMatrices(fArr, mvMatrix);
                        tex.setLight(effect3D.isLighting ? effect3D.light : null);
                        if (!effect3D.isLighting || effect3D.mTexture == null) {
                            GLES20.glUniform2f(tex.uSphereSize, -1.0f, -1.0f);
                        } else {
                            GLES20.glActiveTexture(33986);
                            GLES20.glBindTexture(3553, effect3D.mTexture.getId());
                            GLES20.glUniform1i(tex.uSphereUnit, 2);
                            int i3 = tex.uSphereSize;
                            Texture texture = effect3D.mTexture;
                            GLES20.glUniform2f(i3, 64.0f / texture.width, 64.0f / texture.height);
                        }
                        renderModel(model, textureArr, effect3D);
                        GLES20.glDisableVertexAttribArray(tex.aPosition);
                        GLES20.glDisableVertexAttribArray(tex.aColorData);
                        GLES20.glDisableVertexAttribArray(tex.aMaterial);
                        GLES20.glDisableVertexAttribArray(tex.aNormal);
                        GLES20.glBindBuffer(34962, 0);
                    }
                    if (model.hasPolyC) {
                        Program.Color color = Program.color;
                        color.use();
                        GLES20.glUniform1i(color.uIsPrimitive, 0);
                        GLES20.glBindBuffer(34962, iArr[0]);
                        GLES20.glEnableVertexAttribArray(color.aPosition);
                        GLES20.glVertexAttribPointer(color.aPosition, 3, 5126, false, 12, 0);
                        GLES20.glBindBuffer(34962, iArr[1]);
                        GLES20.glVertexAttribPointer(color.aColorData, 3, 5121, false, 5, 0);
                        GLES20.glEnableVertexAttribArray(color.aColorData);
                        GLES20.glEnableVertexAttribArray(color.aMaterial);
                        GLES20.glVertexAttribPointer(color.aMaterial, 2, 5121, false, 5, 3);
                        if (floatBuffer2 != null) {
                            GLES20.glBindBuffer(34962, iArr[2]);
                            GLES20.glVertexAttribPointer(color.aNormal, 3, 5126, false, 12, 0);
                            GLES20.glEnableVertexAttribArray(color.aNormal);
                        } else {
                            GLES20.glDisableVertexAttribArray(color.aNormal);
                        }
                        color.bindMatrices(fArr, mvMatrix);
                        color.disableUniformColor();
                        color.setLight(effect3D.isLighting ? effect3D.light : null);
                        if (!effect3D.isLighting || effect3D.mTexture == null) {
                            GLES20.glUniform2f(color.uSphereSize, -1.0f, -1.0f);
                        } else {
                            GLES20.glActiveTexture(33986);
                            GLES20.glBindTexture(3553, effect3D.mTexture.getId());
                            GLES20.glUniform1i(color.uSphereUnit, 2);
                            int i4 = color.uSphereSize;
                            Texture texture2 = effect3D.mTexture;
                            GLES20.glUniform2f(i4, 64.0f / texture2.width, 64.0f / texture2.height);
                        }
                        color.setToonShading(effect3D);
                        renderModel(model, effect3D.isTransparency);
                        GLES20.glDisableVertexAttribArray(color.aPosition);
                        GLES20.glDisableVertexAttribArray(color.aColorData);
                        GLES20.glDisableVertexAttribArray(color.aMaterial);
                        GLES20.glDisableVertexAttribArray(color.aNormal);
                    }
                } finally {
                    GLES20.glBindBuffer(34962, 0);
                    GLES20.glDeleteBuffers(3, iArr, 0);
                }
            }
        }
    }

    public void reset() {
        this.stack.clear();
    }

    public void setTexture(Texture texture) {
        this.textures = new Texture[]{texture};
        this.textureIdx = 0;
    }

    private void renderModel(Model model, boolean z) {
        int i;
        int[][] iArr = model.subMeshesLengthsC;
        int length = iArr.length;
        int i2 = model.numVerticesPolyT;
        if (this.flushStep == 1) {
            if (z) {
                length = 1;
            }
            GLES20.glDisable(3042);
            i = 0;
        } else {
            int i3 = 0;
            for (int i4 : iArr[0]) {
                i3 += i4;
            }
            i2 += i3;
            i = 1;
        }
        while (i < length) {
            int[] iArr2 = iArr[i];
            if (this.flushStep == 2) {
                applyBlending(i << 1);
            }
            int i5 = iArr2[0];
            if (i5 > 0) {
                GLES20.glEnable(2884);
                GLES20.glDrawArrays(4, i2, i5);
                i2 += i5;
            }
            int i6 = iArr2[1];
            if (i6 > 0) {
                GLES20.glDisable(2884);
                GLES20.glDrawArrays(4, i2, i6);
                i2 += i6;
            }
            i++;
        }
        checkGlError("glDrawArrays");
    }

    private void renderMesh(float[] fArr, float[] fArr2, int i, boolean z, Effect3D effect3D, FloatBuffer floatBuffer, FloatBuffer floatBuffer2, ByteBuffer byteBuffer) {
        Program.Color color = Program.color;
        color.use();
        GLES20.glUniform1i(color.uIsPrimitive, 1);
        if (effect3D.isLighting && effect3D.mTexture != null && (i & 2) != 0) {
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, effect3D.mTexture.getId());
            GLES20.glUniform1i(color.uSphereUnit, 2);
            int i2 = color.uSphereSize;
            Texture texture = effect3D.mTexture;
            GLES20.glUniform2f(i2, 64.0f / texture.width, 64.0f / texture.height);
        } else {
            GLES20.glUniform2f(color.uSphereSize, -1.0f, -1.0f);
        }
        if (floatBuffer2 != null && (i & 1) != 0) {
            color.setLight(effect3D.isLighting ? effect3D.light : null);
        } else {
            color.setLight(null);
        }
        color.bindMatrices(fArr, fArr2);
        color.setToonShading(effect3D);
        floatBuffer.rewind();
        GLES20.glVertexAttribPointer(color.aPosition, 3, 5126, false, 12, (Buffer) floatBuffer);
        GLES20.glEnableVertexAttribArray(color.aPosition);
        if (floatBuffer2 != null) {
            floatBuffer2.rewind();
            GLES20.glVertexAttribPointer(color.aNormal, 3, 5126, false, 12, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(color.aNormal);
        } else {
            GLES20.glDisableVertexAttribArray(color.aNormal);
        }
        byteBuffer.rewind();
        GLES20.glVertexAttribPointer(color.aColorData, 3, 5121, false, 3, (Buffer) byteBuffer);
        GLES20.glEnableVertexAttribArray(color.aColorData);
        color.disableUniformColor();
        GLES20.glDisable(2884);
        applyBlending(z ? (i & 96) >> 4 : 0);
        GLES20.glDrawArrays(4, 0, floatBuffer.capacity() / 3);
        GLES20.glDisableVertexAttribArray(color.aColorData);
        GLES20.glDisableVertexAttribArray(color.aPosition);
        GLES20.glDisableVertexAttribArray(color.aNormal);
        checkGlError("glDrawArrays");
    }

    private void renderMesh(Texture texture, float[] fArr, float[] fArr2, int i, boolean z, Effect3D effect3D, FloatBuffer floatBuffer, FloatBuffer floatBuffer2, ByteBuffer byteBuffer) {
        Program.Tex tex = Program.tex;
        tex.use();
        GLES20.glUniform1i(tex.uIsPrimitive, 1);
        if (effect3D.isLighting && effect3D.mTexture != null && (i & 2) != 0) {
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, effect3D.mTexture.getId());
            GLES20.glUniform1i(tex.uSphereUnit, 2);
            int i2 = tex.uSphereSize;
            Texture texture2 = effect3D.mTexture;
            GLES20.glUniform2f(i2, 64.0f / texture2.width, 64.0f / texture2.height);
        } else {
            GLES20.glUniform2f(tex.uSphereSize, -1.0f, -1.0f);
        }
        if (floatBuffer2 != null && (i & 1) != 0) {
            tex.setLight(effect3D.isLighting ? effect3D.light : null);
        } else {
            tex.setLight(null);
        }
        tex.setToonShading(effect3D);
        tex.bindMatrices(fArr, fArr2);
        floatBuffer.rewind();
        GLES20.glVertexAttribPointer(tex.aPosition, 3, 5126, false, 12, (Buffer) floatBuffer);
        GLES20.glEnableVertexAttribArray(tex.aPosition);
        if (floatBuffer2 != null) {
            floatBuffer2.rewind();
            GLES20.glVertexAttribPointer(tex.aNormal, 3, 5126, false, 12, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(tex.aNormal);
        } else {
            GLES20.glDisableVertexAttribArray(tex.aNormal);
        }
        byteBuffer.rewind();
        GLES20.glVertexAttribPointer(tex.aColorData, 2, 5121, false, 2, (Buffer) byteBuffer);
        GLES20.glEnableVertexAttribArray(tex.aColorData);
        tex.enableTexUnit();
        tex.setTex(texture);
        GLES20.glDisable(2884);
        applyBlending(z ? (i & 96) >> 4 : 0);
        tex.setTransparency(i & 16);
        GLES20.glDrawArrays(4, 0, floatBuffer.capacity() / 3);
        GLES20.glDisableVertexAttribArray(tex.aPosition);
        GLES20.glDisableVertexAttribArray(tex.aColorData);
        GLES20.glDisableVertexAttribArray(tex.aNormal);
        checkGlError("glDrawArrays");
    }
}
