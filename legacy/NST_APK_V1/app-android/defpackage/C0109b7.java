package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: b7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraDeviceCompatBaseImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0109b7 implements U6.a {
    public final CameraDevice a;
    public final Object b;

    /* JADX INFO: renamed from: b7$a */
    /* JADX INFO: compiled from: CameraDeviceCompatBaseImpl.java */
    public static class a {
        public final Handler a;

        public a(Handler handler) {
            this.a = handler;
        }
    }

    public C0109b7(CameraDevice cameraDevice, a aVar) {
        cameraDevice.getClass();
        this.a = V.e(cameraDevice);
        this.b = aVar;
    }

    public static void b(CameraDevice cameraDevice, C0450ks c0450ks) {
        cameraDevice.getClass();
        c0450ks.getClass();
        C0450ks.c cVar = c0450ks.a;
        cVar.a().getClass();
        List<C0089ao> listE = cVar.e();
        if (listE == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (cVar.f() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        String id = cameraDevice.getId();
        Iterator<C0089ao> it = listE.iterator();
        while (it.hasNext()) {
            String strE = it.next().a.e();
            if (strE != null && !strE.isEmpty()) {
                C0622pk.g("CameraDeviceCompat", "Camera " + id + ": Camera doesn't support physicalCameraId " + strE + ". Ignoring.");
            }
        }
    }

    public static void c(CameraDevice cameraDevice, ArrayList arrayList, C0823v6.c cVar, Handler handler) {
        try {
            cameraDevice.createCaptureSession(arrayList, cVar, handler);
        } catch (CameraAccessException e) {
            throw new C0500m6(e);
        }
    }

    public static ArrayList d(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0089ao) it.next()).a.a());
        }
        return arrayList;
    }

    @Override // U6.a
    public void a(C0450ks c0450ks) {
        b(this.a, c0450ks);
        C0450ks.c cVar = c0450ks.a;
        if (cVar.b() != null) {
            throw new IllegalArgumentException("Reprocessing sessions not supported until API 23");
        }
        if (cVar.d() == 1) {
            throw new IllegalArgumentException("High speed capture sessions not supported until API 23");
        }
        C0823v6.c cVar2 = new C0823v6.c(cVar.f(), cVar.a());
        c(this.a, d(cVar.e()), cVar2, ((a) this.b).a);
    }
}
