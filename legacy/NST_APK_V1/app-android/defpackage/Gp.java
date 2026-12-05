package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageReader;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.c;
import androidx.camera.core.e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ProcessingNode.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Gp {
    public final Executor a;
    public a b;
    public Fp c;
    public C0511mh d;
    public E4 e;
    public Ti f;
    public Si g;
    public Vi h;
    public C0509mf i;

    /* JADX INFO: compiled from: ProcessingNode.java */
    public static abstract class a {
        public abstract Uc<b> a();

        public abstract int b();

        public abstract int c();
    }

    /* JADX INFO: compiled from: ProcessingNode.java */
    public static abstract class b {
        public abstract c a();

        public abstract Hp b();
    }

    public Gp(Executor executor) {
        if (Xb.a.b(C0837vk.class) != null) {
            this.a = new ExecutorC0272fs(executor);
        } else {
            this.a = executor;
        }
    }

    public final AbstractC0518mo<byte[]> a(AbstractC0518mo<byte[]> abstractC0518mo, int i) throws C0798uh {
        C0509mf.i(null, abstractC0518mo.e() == 256);
        this.g.getClass();
        Rect rectB = abstractC0518mo.b();
        byte[] bArrC = abstractC0518mo.c();
        try {
            Bitmap bitmapDecodeRegion = BitmapRegionDecoder.newInstance(bArrC, 0, bArrC.length, false).decodeRegion(rectB, new BitmapFactory.Options());
            Nd ndD = abstractC0518mo.d();
            ndD.getClass();
            Rect rect = new Rect(0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight());
            int iF = abstractC0518mo.f();
            Matrix matrixG = abstractC0518mo.g();
            RectF rectF = C0777tw.a;
            Matrix matrix = new Matrix(matrixG);
            matrix.postTranslate(-rectB.left, -rectB.top);
            C0106b4 c0106b4I = AbstractC0518mo.i(bitmapDecodeRegion, ndD, rect, iF, matrix, abstractC0518mo.a());
            E4 e4 = this.e;
            L3 l3 = new L3(c0106b4I, i);
            e4.getClass();
            AbstractC0518mo<Bitmap> abstractC0518moB = l3.b();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            abstractC0518moB.c().compress(Bitmap.CompressFormat.JPEG, l3.a(), byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Nd ndD2 = abstractC0518moB.d();
            ndD2.getClass();
            return new C0106b4(byteArray, ndD2, 256, abstractC0518moB.h(), abstractC0518moB.b(), abstractC0518moB.f(), abstractC0518moB.g(), abstractC0518moB.a());
        } catch (IOException e) {
            throw new C0798uh("Failed to decode JPEG.", e);
        }
    }

    public final c b(b bVar) {
        Hp hpB = bVar.b();
        AbstractC0518mo abstractC0518moJ = (AbstractC0518mo) this.c.a(bVar);
        if (abstractC0518moJ.e() == 35 && this.b.c() == 256) {
            AbstractC0518mo abstractC0518mo = (AbstractC0518mo) this.d.a(new V3(abstractC0518moJ, hpB.c));
            this.i.getClass();
            e eVar = new e(new C0495m1(ImageReader.newInstance(abstractC0518mo.h().getWidth(), abstractC0518mo.h().getHeight(), 256, 2)));
            c cVarA = ImageProcessingUtil.a(eVar, (byte[]) abstractC0518mo.c());
            eVar.d();
            cVarA.getClass();
            Nd ndD = abstractC0518mo.d();
            ndD.getClass();
            abstractC0518moJ = AbstractC0518mo.j(cVarA, ndD, abstractC0518mo.b(), abstractC0518mo.f(), abstractC0518mo.g(), abstractC0518mo.a());
        }
        this.h.getClass();
        c cVar = (c) abstractC0518moJ.c();
        C0630ps c0630ps = new C0630ps(cVar, abstractC0518moJ.h(), new W3(cVar.i().b(), cVar.i().getTimestamp(), abstractC0518moJ.f(), abstractC0518moJ.g()));
        c0630ps.o(abstractC0518moJ.b());
        return c0630ps;
    }

    public final void c(b bVar) throws C0798uh {
        boolean z = this.b.c() == 256;
        C0509mf.c("On-disk capture only support JPEG output format. Output format: " + this.b.c(), z);
        Hp hpB = bVar.b();
        AbstractC0518mo<byte[]> abstractC0518mo = (AbstractC0518mo) this.d.a(new V3((AbstractC0518mo) this.c.a(bVar), hpB.c));
        if (C0777tw.b(abstractC0518mo.b(), abstractC0518mo.h())) {
            a(abstractC0518mo, hpB.c);
        }
        hpB.getClass();
        throw null;
    }
}
