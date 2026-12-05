package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Cb implements Cu, SurfaceTexture.OnFrameAvailableListener {
    public final Xn a;
    public final HandlerThread b;
    public final Jg c;
    public final Handler d;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final float[] f = new float[16];
    public final float[] g = new float[16];
    public final LinkedHashMap h = new LinkedHashMap();
    public int i = 0;
    public boolean j = false;
    public final ArrayList k = new ArrayList();

    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    public static abstract class a {
        public abstract C0607p5.a<Void> a();

        public abstract int b();

        public abstract int c();
    }

    public Cb(Nc nc) {
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.d = handler;
        this.c = new Jg(handler);
        this.a = new Xn();
        try {
            try {
                C0607p5.a(new C0181d8(this, nc)).get();
            } catch (InterruptedException | ExecutionException e) {
                e = e;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (!(e instanceof RuntimeException)) {
                    throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
                }
                throw ((RuntimeException) e);
            }
        } catch (RuntimeException e2) {
            a();
            throw e2;
        }
    }

    @Override // defpackage.Cu
    public final void a() {
        if (this.e.getAndSet(true)) {
            return;
        }
        f(new I(12, this), new H3(1));
    }

    @Override // defpackage.Cu
    public final Xj<Void> b(final int i, final int i2) {
        return C0797ug.d(C0607p5.a(new C0607p5.c() { // from class: Bb
            @Override // defpackage.C0607p5.c
            public final Object e(C0607p5.a aVar) {
                Cb cb = this.b;
                cb.getClass();
                cb.f(new N2(cb, 8, new T3(i, i2, aVar)), new V4(7, aVar));
                return "DefaultSurfaceProcessor#snapshot";
            }
        }));
    }

    @Override // defpackage.Cu
    public final void c(Iu iu) {
        if (this.e.get()) {
            iu.c();
        } else {
            f(new N2(this, 10, iu), new V4(9, iu));
        }
    }

    @Override // defpackage.Cu
    public final void d(Au au) throws IOException {
        if (this.e.get()) {
            au.close();
            return;
        }
        N2 n2 = new N2(this, 9, au);
        au.getClass();
        f(n2, new V4(8, au));
    }

    public final void e() {
        if (this.j && this.i == 0) {
            LinkedHashMap linkedHashMap = this.h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((Au) it.next()).close();
            }
            Iterator it2 = this.k.iterator();
            while (it2.hasNext()) {
                ((a) it2.next()).a().b(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            linkedHashMap.clear();
            Xn xn = this.a;
            if (xn.a.getAndSet(false)) {
                xn.c();
                xn.q();
            }
            this.b.quit();
        }
    }

    public final void f(Runnable runnable, Runnable runnable2) {
        try {
            this.c.execute(new D6(this, runnable2, runnable, 3));
        } catch (RejectedExecutionException e) {
            C0622pk.h("DefaultSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    public final void g(Exception exc) {
        ArrayList arrayList = this.k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a().b(exc);
        }
        arrayList.clear();
    }

    public final Bitmap h(Size size, float[] fArr, int i) {
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        C0509mf.w(fArr2);
        C0509mf.v(fArr2, i);
        Matrix.multiplyMM(fArr2, 0, fArr2, 0, fArr, 0);
        Size sizeF = C0777tw.f(size, i);
        Xn xn = this.a;
        xn.getClass();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(sizeF.getHeight() * sizeF.getWidth() * 4);
        C0509mf.c("ByteBuffer capacity is not equal to width * height * 4.", byteBufferAllocateDirect.capacity() == (sizeF.getHeight() * sizeF.getWidth()) * 4);
        C0509mf.c("ByteBuffer is not direct.", byteBufferAllocateDirect.isDirect());
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        Xn.b("glGenTextures");
        int i2 = iArr[0];
        GLES20.glActiveTexture(33985);
        Xn.b("glActiveTexture");
        GLES20.glBindTexture(3553, i2);
        Xn.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, sizeF.getWidth(), sizeF.getHeight(), 0, 6407, 5121, null);
        Xn.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr2 = new int[1];
        GLES20.glGenFramebuffers(1, iArr2, 0);
        Xn.b("glGenFramebuffers");
        int i3 = iArr2[0];
        GLES20.glBindFramebuffer(36160, i3);
        Xn.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
        Xn.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        Xn.b("glActiveTexture");
        GLES20.glBindTexture(36197, xn.i);
        Xn.b("glBindTexture");
        xn.h = null;
        GLES20.glViewport(0, 0, sizeF.getWidth(), sizeF.getHeight());
        GLES20.glScissor(0, 0, sizeF.getWidth(), sizeF.getHeight());
        GLES20.glUniformMatrix4fv(xn.k, 1, false, fArr2, 0);
        Xn.b("glUniformMatrix4fv");
        GLES20.glDrawArrays(5, 0, 4);
        Xn.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, sizeF.getWidth(), sizeF.getHeight(), 6408, 5121, byteBufferAllocateDirect);
        Xn.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
        Xn.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
        Xn.b("glDeleteFramebuffers");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, xn.i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sizeF.getWidth(), sizeF.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.c(bitmapCreateBitmap, byteBufferAllocateDirect, sizeF.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public final void i(Hw<Surface, Size, float[]> hw) {
        ArrayList arrayList = this.k;
        if (arrayList.isEmpty()) {
            return;
        }
        if (hw == null) {
            g(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                Bitmap bitmapH = null;
                byte[] byteArray = null;
                int iC = -1;
                int iB = -1;
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    if (iC != aVar.c() || bitmapH == null) {
                        iC = aVar.c();
                        if (bitmapH != null) {
                            bitmapH.recycle();
                        }
                        bitmapH = h(C0946yl.j(hw.c), hw.d, iC);
                        iB = -1;
                    }
                    if (iB != aVar.b()) {
                        byteArrayOutputStream.reset();
                        iB = aVar.b();
                        bitmapH.compress(Bitmap.CompressFormat.JPEG, iB, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surface = hw.b;
                    byteArray.getClass();
                    ImageProcessingUtil.d(byteArray, surface);
                    aVar.a().a(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            g(e);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        float[] fArr = this.f;
        surfaceTexture.getTransformMatrix(fArr);
        Hw<Surface, Size, float[]> hw = null;
        for (Map.Entry entry : this.h.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            Au au = (Au) entry.getKey();
            float[] fArr2 = this.g;
            au.k(fArr2, fArr);
            if (au.getFormat() == 34) {
                this.a.s(surfaceTexture.getTimestamp(), fArr2, surface);
            } else {
                C0509mf.i("Unsupported format: " + au.getFormat(), au.getFormat() == 256);
                C0509mf.i("Only one JPEG output is supported.", hw == null);
                hw = new Hw<>(surface, au.getSize(), (float[]) fArr2.clone());
            }
        }
        try {
            i(hw);
        } catch (RuntimeException e) {
            g(e);
        }
    }
}
