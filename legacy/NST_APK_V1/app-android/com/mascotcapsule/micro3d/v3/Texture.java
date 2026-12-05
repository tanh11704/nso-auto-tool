package com.mascotcapsule.micro3d.v3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.arthenica.mobileffmpeg.Config;
import defpackage.Yt;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import javax.microedition.shell.AppClassLoader;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Texture {
    private static final int BMP_FILE_HEADER_SIZE = 14;
    private static final int BMP_VERSION_3 = 40;
    private static final int BMP_VERSION_CORE = 12;
    private static int sLastId;
    private final FloatBuffer colorKey;
    int height;
    private Bitmap image;
    boolean isSphere;
    private int mTexId;
    int width;

    public Texture(byte[] bArr, boolean z) {
        this.colorKey = ByteBuffer.allocateDirect(12).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTexId = -2;
        bArr.getClass();
        this.isSphere = !z;
        prepare(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        this.image = bitmapDecodeByteArray;
        if (bitmapDecodeByteArray == null) {
            fix(bArr);
            this.image = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        Bitmap bitmap = this.image;
        if (bitmap == null) {
            throw new RuntimeException("Image data error");
        }
        this.width = bitmap.getWidth();
        this.height = this.image.getHeight();
    }

    private boolean containsColor(byte[] bArr, int i, int i2, byte b, byte b2, byte b3) {
        for (int i3 = i; i3 < i + i2; i3 += 4) {
            int i4 = i3 + 1;
            if (bArr[i3] == b) {
                int i5 = i3 + 2;
                if (bArr[i4] == b2 && bArr[i5] == b3) {
                    return true;
                }
            }
        }
        return false;
    }

    private void fix(byte[] bArr) {
        int i = (bArr[14] & 255) | ((bArr[15] & 255) << 8) | ((bArr[16] & 255) << 16) | ((bArr[17] & 255) << 24);
        int i2 = i + 1038;
        if ((((bArr[12] & 255) << 16) | (bArr[10] & 255) | ((bArr[11] & 255) << 8) | (bArr[13] << 24)) != i2) {
            bArr[10] = (byte) (i2 & Config.RETURN_CODE_CANCEL);
            bArr[11] = (byte) ((i2 >> 8) & Config.RETURN_CODE_CANCEL);
            bArr[12] = (byte) ((i2 >> 16) & Config.RETURN_CODE_CANCEL);
            bArr[13] = (byte) ((i2 >> 24) & Config.RETURN_CODE_CANCEL);
        }
    }

    private static byte[] getData(String str) throws IOException {
        str.getClass();
        byte[] resourceAsBytes = AppClassLoader.getResourceAsBytes(str);
        if (resourceAsBytes != null) {
            return resourceAsBytes;
        }
        throw new IOException();
    }

    private static synchronized int loadTexture(Bitmap bitmap) {
        int[] iArr;
        int i;
        iArr = new int[1];
        synchronized (Texture.class) {
            while (true) {
                try {
                    i = iArr[0];
                    if (i > sLastId) {
                        break;
                    }
                    GLES20.glGenTextures(1, iArr, 0);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (i == 0) {
            Render.checkGlError("glGenTextures");
            return 0;
        }
        if (bitmap == null) {
            GLES20.glDeleteTextures(1, iArr, 0);
            return 0;
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iArr[0]);
        boolean z = Boolean.getBoolean("micro3d.v3.texture.filter");
        GLES20.glTexParameteri(3553, 10241, z ? 9729 : 9728);
        GLES20.glTexParameteri(3553, 10240, z ? 9729 : 9728);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glBindTexture(3553, 0);
        int i2 = iArr[0];
        sLastId = i2;
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0132 A[PHI: r2 r8
      0x0132: PHI (r2v23 int) = (r2v11 int), (r2v26 int) binds: [B:44:0x0111, B:54:0x012c] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r8v12 int) = (r8v10 int), (r8v13 int) binds: [B:44:0x0111, B:54:0x012c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0148  */
    /* JADX WARN: Code duplicated, block: B:83:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0129 A[SYNTHETIC] */
    private void prepare(byte[] bArr) {
        int i;
        int i2;
        int i3;
        if (bArr[0] != 66 || bArr[1] != 77) {
            throw new RuntimeException("Not a BMP!");
        }
        int i4 = (bArr[14] & 255) | ((bArr[15] & 255) << 8) | ((bArr[16] & 255) << 16) | ((bArr[17] & 255) << 24);
        if (i4 < 12 || i4 > 40) {
            throw new RuntimeException(Yt.c(i4, "Unsupported BMP version = "));
        }
        int i5 = 256;
        if (i4 == 12) {
            i = bArr[24] | (bArr[25] << 8);
        } else {
            i = bArr[28] | (bArr[29] << 8);
            int i6 = (bArr[46] & Config.RETURN_CODE_CANCEL) | ((bArr[47] & Config.RETURN_CODE_CANCEL) << 8) | ((bArr[48] & Config.RETURN_CODE_CANCEL) << 16) | ((bArr[49] & Config.RETURN_CODE_CANCEL) << 24);
            i5 = i6 != 0 ? i6 : 256;
            int i7 = ((bArr[53] & Config.RETURN_CODE_CANCEL) << 24) | (bArr[50] & Config.RETURN_CODE_CANCEL) | ((bArr[51] & Config.RETURN_CODE_CANCEL) << 8) | ((bArr[52] & Config.RETURN_CODE_CANCEL) << 16);
            if (i7 > 0 && i7 < i5) {
                i5 = i7;
            }
        }
        if (i != 8) {
            throw new RuntimeException(Yt.c(i, "Unsupported BMP format: bpp = "));
        }
        int i8 = i4 + 14;
        int i9 = i4 + 15;
        int i10 = bArr[i8] & 255;
        int i11 = i4 + 16;
        int i12 = bArr[i9] & 255;
        int i13 = bArr[i11] & 255;
        int i14 = i4 + 18;
        int i15 = i5 - 1;
        int[] iArr = new int[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            iArr[i16] = (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16);
            i14 += 4;
        }
        Arrays.sort(iArr);
        int i17 = (i12 << 8) | i10 | (i13 << 16);
        int i18 = i17;
        int i19 = 0;
        int i20 = 1;
        while (Arrays.binarySearch(iArr, i18) >= 0) {
            if (i19 == 0) {
                i19++;
                if (i10 + i20 <= 255) {
                    i18 = i17 + i20;
                } else {
                    i2 = 1;
                    i19++;
                    if (i10 - i20 >= 0) {
                        i18 = i17 - i20;
                    } else {
                        i19 += i2;
                        if (i12 + i20 <= 255) {
                            i3 = i20 << 8;
                            i18 = i3 + i17;
                        } else {
                            i19 += i2;
                            if (i12 - i20 >= 0) {
                                i18 = i17 - (i20 << 8);
                            } else {
                                i19 += i2;
                                if (i13 + i20 <= 255) {
                                    i3 = i20 << 16;
                                    i18 = i3 + i17;
                                } else {
                                    if (i13 + i20 <= 255) {
                                        i18 = (i20 << 16) + i17;
                                    }
                                    i20++;
                                    i19 = 0;
                                }
                            }
                        }
                    }
                }
            } else if (i19 == 1) {
                i2 = 1;
                i19++;
                if (i10 - i20 >= 0) {
                    i18 = i17 - i20;
                } else {
                    i19 += i2;
                    if (i12 + i20 <= 255) {
                        i3 = i20 << 8;
                        i18 = i3 + i17;
                    } else {
                        i19 += i2;
                        if (i12 - i20 >= 0) {
                            i18 = i17 - (i20 << 8);
                        } else {
                            i19 += i2;
                            if (i13 + i20 <= 255) {
                                i3 = i20 << 16;
                                i18 = i3 + i17;
                            } else {
                                if (i13 + i20 <= 255) {
                                    i18 = (i20 << 16) + i17;
                                }
                                i20++;
                                i19 = 0;
                            }
                        }
                    }
                }
            } else if (i19 == 2) {
                i2 = 1;
                i19 += i2;
                if (i12 + i20 <= 255) {
                    i3 = i20 << 8;
                    i18 = i3 + i17;
                } else {
                    i19 += i2;
                    if (i12 - i20 >= 0) {
                        i18 = i17 - (i20 << 8);
                    } else {
                        i19 += i2;
                        if (i13 + i20 <= 255) {
                            i3 = i20 << 16;
                            i18 = i3 + i17;
                        } else {
                            if (i13 + i20 <= 255) {
                                i18 = (i20 << 16) + i17;
                            }
                            i20++;
                            i19 = 0;
                        }
                    }
                }
            } else if (i19 == 3) {
                i2 = 1;
                i19 += i2;
                if (i12 - i20 >= 0) {
                    i18 = i17 - (i20 << 8);
                } else {
                    i19 += i2;
                    if (i13 + i20 <= 255) {
                        i3 = i20 << 16;
                        i18 = i3 + i17;
                    } else {
                        if (i13 + i20 <= 255) {
                            i18 = (i20 << 16) + i17;
                        }
                        i20++;
                        i19 = 0;
                    }
                }
            } else if (i19 == 4) {
                i2 = 1;
                i19 += i2;
                if (i13 + i20 <= 255) {
                    i3 = i20 << 16;
                    i18 = i3 + i17;
                } else {
                    if (i13 + i20 <= 255) {
                        i18 = (i20 << 16) + i17;
                    }
                    i20++;
                    i19 = 0;
                }
            } else if (i19 == 5) {
                if (i13 + i20 <= 255) {
                    i18 = (i20 << 16) + i17;
                }
                i20++;
                i19 = 0;
            }
        }
        bArr[i8] = (byte) i18;
        int i21 = i18 >> 8;
        bArr[i9] = (byte) i21;
        int i22 = i18 >> 16;
        bArr[i11] = (byte) i22;
        this.colorKey.put((i22 & Config.RETURN_CODE_CANCEL) / 255.0f).put((i21 & Config.RETURN_CODE_CANCEL) / 255.0f).put((i18 & Config.RETURN_CODE_CANCEL) / 255.0f);
    }

    public void finalize() throws Throwable {
        try {
            dispose();
        } finally {
            super.finalize();
        }
    }

    public FloatBuffer getColorKey() {
        this.colorKey.rewind();
        return this.colorKey;
    }

    public int getId() {
        int i = this.mTexId;
        if (i == -1) {
            throw new IllegalStateException("Already disposed!!!");
        }
        if (GLES20.glIsTexture(i)) {
            return this.mTexId;
        }
        int iLoadTexture = loadTexture(this.image);
        this.mTexId = iLoadTexture;
        return iLoadTexture;
    }

    public Texture(String str, boolean z) {
        this(getData(str), z);
    }

    public final void dispose() {
    }
}
