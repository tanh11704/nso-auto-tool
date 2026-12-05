package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.c;
import androidx.camera.core.d;
import androidx.camera.core.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ZslControlImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class xz implements wz {
    public final K6 a;
    public final Az b;
    public boolean c = false;
    public boolean d = false;
    public final boolean e;
    public final boolean f;
    public e g;
    public d.a h;
    public Uh i;
    public ImageWriter j;

    public xz(K6 k6) {
        boolean z;
        this.e = false;
        this.f = false;
        this.a = k6;
        int[] iArr = (int[]) k6.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr == null) {
            z = false;
            break;
        }
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            } else {
                if (iArr[i] == 4) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.e = z;
        this.f = Zb.a.b(zz.class) != null;
        this.b = new Az(new Yt());
    }

    @Override // defpackage.wz
    public final void a(C0414js.b bVar) throws Exception {
        boolean zIsEmpty;
        HashMap map;
        StreamConfigurationMap streamConfigurationMap;
        int[] validOutputFormatsForInput;
        Az az = this.b;
        while (true) {
            synchronized (az.b) {
                zIsEmpty = az.a.isEmpty();
            }
            if (zIsEmpty) {
                break;
            } else {
                ((c) az.a()).close();
            }
        }
        Uh uh = this.i;
        StreamConfigurationMap streamConfigurationMap2 = null;
        if (uh != null) {
            e eVar = this.g;
            if (eVar != null) {
                C0797ug.d(uh.e).a(new RunnableC0240ew(3, eVar), C0505mb.E());
                this.g = null;
            }
            uh.a();
            this.i = null;
        }
        ImageWriter imageWriter = this.j;
        if (imageWriter != null) {
            imageWriter.close();
            this.j = null;
        }
        if (this.c || this.f) {
            return;
        }
        try {
            streamConfigurationMap2 = (StreamConfigurationMap) this.a.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e) {
            C0622pk.b("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e.getMessage());
        }
        if (streamConfigurationMap2 == null || streamConfigurationMap2.getInputFormats() == null) {
            map = new HashMap();
        } else {
            map = new HashMap();
            for (int i : streamConfigurationMap2.getInputFormats()) {
                Size[] inputSizes = streamConfigurationMap2.getInputSizes(i);
                if (inputSizes != null) {
                    Arrays.sort(inputSizes, new C0898x9(true));
                    map.put(Integer.valueOf(i), inputSizes[0]);
                }
            }
        }
        if (!this.e || map.isEmpty() || !map.containsKey(34) || (streamConfigurationMap = (StreamConfigurationMap) this.a.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(34)) == null) {
            return;
        }
        for (int i2 : validOutputFormatsForInput) {
            if (i2 == 256) {
                Size size = (Size) map.get(34);
                d dVar = new d(size.getWidth(), size.getHeight(), 34, 9);
                this.h = dVar.b;
                this.g = new e(dVar);
                dVar.h(new R2(20, this), C0505mb.z());
                Uh uh2 = new Uh(this.g.a(), new Size(this.g.c(), this.g.b()), 34);
                this.i = uh2;
                e eVar2 = this.g;
                Xj xjD = C0797ug.d(uh2.e);
                eVar2.getClass();
                xjD.a(new RunnableC0240ew(3, eVar2), C0505mb.E());
                bVar.b(this.i, Nc.d);
                d.a aVar = this.h;
                bVar.b.b(aVar);
                ArrayList arrayList = bVar.f;
                if (!arrayList.contains(aVar)) {
                    arrayList.add(aVar);
                }
                a aVar2 = new a();
                ArrayList arrayList2 = bVar.d;
                if (!arrayList2.contains(aVar2)) {
                    arrayList2.add(aVar2);
                }
                bVar.g = new InputConfiguration(this.g.c(), this.g.b(), this.g.f());
                return;
            }
        }
    }

    @Override // defpackage.wz
    public final boolean b() {
        return this.c;
    }

    @Override // defpackage.wz
    public final boolean c() {
        return this.d;
    }

    @Override // defpackage.wz
    public final boolean d(c cVar) {
        ImageWriter imageWriter;
        Image imageS = cVar.s();
        int i = Build.VERSION.SDK_INT;
        if (i >= 23 && (imageWriter = this.j) != null && imageS != null) {
            try {
                if (i >= 23) {
                    Rh.b(imageWriter, imageS);
                    return true;
                }
                throw new RuntimeException("Unable to call queueInputImage() on API " + i + ". Version 23 or higher required.");
            } catch (IllegalStateException e) {
                C0622pk.b("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e.getMessage());
            }
        }
        return false;
    }

    @Override // defpackage.wz
    public final void e(boolean z) {
        this.d = z;
    }

    @Override // defpackage.wz
    public final void f(boolean z) {
        this.c = z;
    }

    @Override // defpackage.wz
    public final c g() {
        try {
            return (c) this.b.a();
        } catch (NoSuchElementException unused) {
            C0622pk.b("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    /* JADX INFO: compiled from: ZslControlImpl.java */
    public class a extends CameraCaptureSession.StateCallback {
        public a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                xz xzVar = xz.this;
                int i = Build.VERSION.SDK_INT;
                if (i < 23) {
                    throw new RuntimeException(V0.p("Unable to call newInstance(Surface, int) on API ", i, ". Version 23 or higher required."));
                }
                xzVar.j = Rh.a(inputSurface);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }
    }
}
