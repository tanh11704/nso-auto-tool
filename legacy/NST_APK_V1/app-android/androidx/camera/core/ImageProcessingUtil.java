package androidx.camera.core;

import android.graphics.Bitmap;
import android.view.Surface;
import defpackage.C0509mf;
import defpackage.C0622pk;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ImageProcessingUtil {
    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static c a(e eVar, byte[] bArr) {
        C0509mf.d(eVar.f() == 256);
        bArr.getClass();
        Surface surfaceA = eVar.a();
        surfaceA.getClass();
        if (nativeWriteJpegToSurface(bArr, surfaceA) != 0) {
            C0622pk.b("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        c cVarE = eVar.e();
        if (cVarE == null) {
            C0622pk.b("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return cVarE;
    }

    public static void b(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void c(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static void d(byte[] bArr, Surface surface) {
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            C0622pk.b("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        }
    }

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, boolean z);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
