package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import ru.playsoftware.j2meloader.BuildConfig;

/* JADX INFO: compiled from: ProcessingInput2Packet.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Fp {
    public final Object a(Object obj) throws C0798uh {
        Nd nd;
        Gp.b bVar = (Gp.b) obj;
        c cVarA = bVar.a();
        Hp hpB = bVar.b();
        if (cVarA.getFormat() == 256) {
            try {
                Nd.a aVar = Nd.b;
                ByteBuffer byteBufferC = cVarA.f()[0].c();
                byteBufferC.rewind();
                byte[] bArr = new byte[byteBufferC.capacity()];
                byteBufferC.get(bArr);
                nd = new Nd(new Rd(new ByteArrayInputStream(bArr)));
                cVarA.f()[0].c().rewind();
            } catch (IOException e) {
                throw new C0798uh("Failed to extract EXIF data.", e);
            }
        } else {
            nd = null;
        }
        if (((Ah) Xb.a.b(Ah.class)) != null) {
            S3 s3 = W7.i;
        } else if (cVarA.getFormat() == 256) {
            C0509mf.g("JPEG image must have exif.", nd);
            Size size = new Size(cVarA.c(), cVarA.b());
            int iB = hpB.b - nd.b();
            Size size2 = C0777tw.c(((iB % BuildConfig.GAME_SCREEN_HEIGHT) + BuildConfig.GAME_SCREEN_HEIGHT) % BuildConfig.GAME_SCREEN_HEIGHT) ? new Size(size.getHeight(), size.getWidth()) : size;
            Matrix matrixA = C0777tw.a(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, size2.getWidth(), size2.getHeight()), iB, false);
            RectF rectF = new RectF(hpB.a);
            matrixA.mapRect(rectF);
            rectF.sort();
            Rect rect = new Rect();
            rectF.round(rect);
            int iB2 = nd.b();
            Matrix matrix = new Matrix(hpB.d);
            matrix.postConcat(matrixA);
            InterfaceC0751t6 interfaceC0751t6 = ((C0787u6) cVarA.i()).a;
            cVarA.getFormat();
            return new C0106b4(cVarA, nd, cVarA.getFormat(), size2, rect, iB2, matrix, interfaceC0751t6);
        }
        return AbstractC0518mo.j(cVarA, nd, hpB.a, hpB.b, hpB.d, ((C0787u6) cVarA.i()).a);
    }
}
