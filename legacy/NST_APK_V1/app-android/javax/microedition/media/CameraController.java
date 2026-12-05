package javax.microedition.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import androidx.camera.core.c;
import defpackage.C0505mb;
import defpackage.C0519mp;
import defpackage.C0555np;
import defpackage.C0607p5;
import defpackage.C0690rh;
import defpackage.C0797ug;
import defpackage.C0798uh;
import defpackage.C0908xj;
import defpackage.C0914xp;
import defpackage.C0932y7;
import defpackage.Cj;
import defpackage.D6;
import defpackage.Da;
import defpackage.Eh;
import defpackage.I7;
import defpackage.J1;
import defpackage.Kh;
import defpackage.R2;
import defpackage.RunnableC0753t8;
import defpackage.V1;
import defpackage.Xj;
import defpackage.Zn;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import javax.microedition.shell.MicroActivity;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class CameraController {
    private Xj<androidx.camera.lifecycle.b> cameraProviderFuture;
    private C0690rh imageCapture;
    private byte[] result = null;
    private final Object monitor = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void lambda$setUp$0(C0914xp c0914xp, Context context) {
        try {
            androidx.camera.lifecycle.b bVar = this.cameraProviderFuture.get();
            C0555np c0555np = new C0555np(Zn.K(new C0519mp.a().a));
            Kh.e(c0555np);
            C0519mp c0519mp = new C0519mp(c0555np);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(new C0908xj(1));
            C0932y7 c0932y7 = new C0932y7(linkedHashSet);
            this.imageCapture = new C0690rh.b().c();
            c0519mp.E(c0914xp.getSurfaceProvider());
            bVar.c();
            bVar.a((Cj) context, c0932y7, this.imageCapture, c0519mp);
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    private Bitmap rotateImage(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap rotateImageIfRequired(Bitmap bitmap, int i) {
        if (i == 90) {
            return rotateImage(bitmap, 90);
        }
        if (i != 180) {
            return i != 270 ? bitmap : rotateImage(bitmap, 270);
        }
        return rotateImage(bitmap, 180);
    }

    public byte[] getSnapshot() {
        this.imageCapture.H(Executors.newSingleThreadExecutor(), new C0690rh.d() { // from class: javax.microedition.media.CameraController.1
            @Override // defpackage.C0690rh.d
            public void onCaptureSuccess(c cVar) {
                Eh ehI = cVar.i();
                ByteBuffer byteBufferC = cVar.f()[0].c();
                int iRemaining = byteBufferC.remaining();
                byte[] bArr = new byte[iRemaining];
                byteBufferC.get(bArr);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining);
                try {
                    bitmapDecodeByteArray = CameraController.this.rotateImageIfRequired(bitmapDecodeByteArray, ehI.c());
                } catch (IOException e) {
                    e.printStackTrace();
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapDecodeByteArray.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                CameraController.this.result = byteArrayOutputStream.toByteArray();
                synchronized (CameraController.this.monitor) {
                    CameraController.this.monitor.notifyAll();
                }
            }

            @Override // defpackage.C0690rh.d
            public void onError(C0798uh c0798uh) {
                CameraController.this.result = null;
                synchronized (CameraController.this.monitor) {
                    CameraController.this.monitor.notifyAll();
                }
            }
        });
        synchronized (this.monitor) {
            try {
                this.monitor.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return this.result;
    }

    public void setUp(C0914xp c0914xp) {
        C0607p5.d dVarA;
        int i = 6;
        MicroActivity activity = ContextHolder.getActivity();
        androidx.camera.lifecycle.b bVar = androidx.camera.lifecycle.b.f;
        activity.getClass();
        androidx.camera.lifecycle.b bVar2 = androidx.camera.lifecycle.b.f;
        synchronized (bVar2.a) {
            try {
                dVarA = bVar2.b;
                if (dVarA == null) {
                    dVarA = C0607p5.a(new J1(bVar2, i, new I7(activity)));
                    bVar2.b = dVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        R2 r2 = new R2(16, activity);
        RunnableC0753t8 runnableC0753t8F = C0797ug.f(dVarA, new V1(i, r2), C0505mb.p());
        this.cameraProviderFuture = runnableC0753t8F;
        runnableC0753t8F.a(new D6(this, c0914xp, activity, 1), Da.e(activity));
    }
}
