package javax.microedition.lcdui.graphics;

import android.opengl.GLES20;
import android.opengl.GLU;
import android.util.Log;
import android.widget.Toast;
import defpackage.Be;
import defpackage.H3;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import javax.microedition.lcdui.ViewHandler;
import javax.microedition.util.ContextHolder;
import ru.playsoftware.j2meloader.config.c;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ShaderProgram {
    private static final String FRAGMENT = "shaders/simple.fsh";
    private static final String TAG = "javax.microedition.lcdui.graphics.ShaderProgram";
    private static final String VERTEX = "shaders/simple.vsh";
    public int aPosition;
    public int aTexCoord;
    public int uPixelDelta;
    public int uSetting;
    public int uTexelDelta;
    public int uTextureUnit;

    public ShaderProgram(c cVar) {
        if (cVar != null) {
            String str = cVar.d;
            String str2 = cVar.c;
            if (str != null && str2 != null) {
                if (createProgram(Be.g(cVar.b + str), Be.g(cVar.b + str2)) != -1) {
                    GLES20.glReleaseShaderCompiler();
                    return;
                }
                ViewHandler.postEvent(new H3(5));
            }
        }
        int iCreateProgram = createProgram(ContextHolder.getAssetAsString(VERTEX), ContextHolder.getAssetAsString(FRAGMENT));
        GLES20.glReleaseShaderCompiler();
        if (iCreateProgram == -1) {
            throw new RuntimeException("Init shader program error: see log for detail");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0() {
        Toast.makeText(ContextHolder.getActivity(), "Error loading shader - default shader is used!", 1).show();
    }

    private int loadShader(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        Log.e(TAG, "loadShader: " + strGlGetShaderInfoLog);
        GLES20.glDeleteShader(iGlCreateShader);
        return -1;
    }

    public int createProgram(String str, String str2) {
        int iLoadShader = loadShader(35633, str);
        int iLoadShader2 = loadShader(35632, str2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 0) {
            String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(iGlCreateProgram);
            Log.e(TAG, "createProgram: " + strGlGetProgramInfoLog);
        }
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            Log.e(TAG, "init program: glError " + strGluErrorString);
        }
        this.aPosition = GLES20.glGetAttribLocation(iGlCreateProgram, "a_position");
        this.aTexCoord = GLES20.glGetAttribLocation(iGlCreateProgram, "a_texcoord0");
        this.uTextureUnit = GLES20.glGetUniformLocation(iGlCreateProgram, "sampler0");
        this.uTexelDelta = GLES20.glGetUniformLocation(iGlCreateProgram, "u_texelDelta");
        this.uPixelDelta = GLES20.glGetUniformLocation(iGlCreateProgram, "u_pixelDelta");
        this.uSetting = GLES20.glGetUniformLocation(iGlCreateProgram, "u_setting");
        GLES20.glUseProgram(iGlCreateProgram);
        int iGlGetError2 = GLES20.glGetError();
        if (iGlGetError2 == 0) {
            return iGlCreateProgram;
        }
        String strGluErrorString2 = GLU.gluErrorString(iGlGetError2);
        Log.e(TAG, "init program: glError " + strGluErrorString2);
        GLES20.glDeleteShader(iLoadShader);
        GLES20.glDeleteShader(iLoadShader2);
        GLES20.glDeleteProgram(iGlCreateProgram);
        return -1;
    }

    public void loadVbo(FloatBuffer floatBuffer, float f, float f2) {
        floatBuffer.rewind();
        GLES20.glVertexAttribPointer(this.aPosition, 2, 5126, false, 16, (Buffer) floatBuffer);
        GLES20.glEnableVertexAttribArray(this.aPosition);
        floatBuffer.position(2);
        GLES20.glVertexAttribPointer(this.aTexCoord, 2, 5126, false, 16, (Buffer) floatBuffer);
        GLES20.glEnableVertexAttribArray(this.aTexCoord);
        GLES20.glUniform2f(this.uTexelDelta, 1.0f / f, 1.0f / f2);
    }
}
