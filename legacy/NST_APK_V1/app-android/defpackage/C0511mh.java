package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: mh, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Image2JpegBytes.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0511mh {

    /* JADX INFO: renamed from: mh$a */
    /* JADX INFO: compiled from: Image2JpegBytes.java */
    public static abstract class a {
        public abstract int a();

        public abstract AbstractC0518mo<c> b();
    }

    public static C0106b4 b(V3 v3) {
        AbstractC0518mo<c> abstractC0518mo = v3.a;
        c cVarC = abstractC0518mo.c();
        if (cVarC.getFormat() != 256) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + cVarC.getFormat());
        }
        ByteBuffer byteBufferC = cVarC.f()[0].c();
        byte[] bArr = new byte[byteBufferC.capacity()];
        byteBufferC.rewind();
        byteBufferC.get(bArr);
        Nd ndD = abstractC0518mo.d();
        ndD.getClass();
        return new C0106b4(bArr, ndD, 256, abstractC0518mo.h(), abstractC0518mo.b(), abstractC0518mo.f(), abstractC0518mo.g(), abstractC0518mo.a());
    }

    public static C0106b4 c(V3 v3) throws C0798uh {
        AbstractC0518mo<c> abstractC0518mo = v3.a;
        c cVarC = abstractC0518mo.c();
        Rect rectB = abstractC0518mo.b();
        try {
            byte[] bArrB = Ph.b(cVarC, rectB, v3.b, abstractC0518mo.f());
            try {
                Nd nd = new Nd(new Rd(new ByteArrayInputStream(bArrB)));
                Size size = new Size(rectB.width(), rectB.height());
                Rect rect = new Rect(0, 0, rectB.width(), rectB.height());
                int iF = abstractC0518mo.f();
                Matrix matrixG = abstractC0518mo.g();
                RectF rectF = C0777tw.a;
                Matrix matrix = new Matrix(matrixG);
                matrix.postTranslate(-rectB.left, -rectB.top);
                return new C0106b4(bArrB, nd, 256, size, rect, iF, matrix, abstractC0518mo.a());
            } catch (IOException e) {
                throw new C0798uh("Failed to extract Exif from YUV-generated JPEG", e);
            }
        } catch (Ph.a e2) {
            throw new C0798uh("Failed to encode the image to JPEG.", e2);
        }
    }

    public final Object a(Object obj) throws Exception {
        C0106b4 c0106b4C;
        a aVar = (a) obj;
        try {
            int iE = aVar.b().e();
            if (iE == 35) {
                c0106b4C = c((V3) aVar);
            } else {
                if (iE != 256) {
                    throw new IllegalArgumentException("Unexpected format: " + iE);
                }
                c0106b4C = b((V3) aVar);
            }
            aVar.b().c().close();
            return c0106b4C;
        } catch (Throwable th) {
            aVar.b().c().close();
            throw th;
        }
    }
}
