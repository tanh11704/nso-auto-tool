package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: u7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraManagerCompatBaseImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0788u7 implements C0645q7.b {
    public final CameraManager a;
    public final Object b;

    /* JADX INFO: renamed from: u7$a */
    /* JADX INFO: compiled from: CameraManagerCompatBaseImpl.java */
    public static final class a {
        public final HashMap a = new HashMap();
        public final Handler b;

        public a(Handler handler) {
            this.b = handler;
        }
    }

    public C0788u7(Context context, a aVar) {
        this.a = N5.d(context.getSystemService("camera"));
        this.b = aVar;
    }

    @Override // defpackage.C0645q7.b
    public Set<Set<String>> a() {
        return Collections.emptySet();
    }

    @Override // defpackage.C0645q7.b
    public void b(ExecutorC0272fs executorC0272fs, O5.b bVar) {
        C0645q7.a aVar;
        a aVar2 = (a) this.b;
        synchronized (aVar2.a) {
            try {
                aVar = (C0645q7.a) aVar2.a.get(bVar);
                if (aVar == null) {
                    aVar = new C0645q7.a(executorC0272fs, bVar);
                    aVar2.a.put(bVar, aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.registerAvailabilityCallback(aVar, aVar2.b);
    }

    @Override // defpackage.C0645q7.b
    public void c(CameraManager.AvailabilityCallback availabilityCallback) {
        C0645q7.a aVar;
        if (availabilityCallback != null) {
            a aVar2 = (a) this.b;
            synchronized (aVar2.a) {
                aVar = (C0645q7.a) aVar2.a.remove(availabilityCallback);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.a();
        }
        this.a.unregisterAvailabilityCallback(aVar);
    }

    @Override // defpackage.C0645q7.b
    public CameraCharacteristics d(String str) throws C0500m6 {
        try {
            return this.a.getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw C0500m6.a(e);
        }
    }

    @Override // defpackage.C0645q7.b
    public void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C0500m6 {
        executor.getClass();
        stateCallback.getClass();
        try {
            this.a.openCamera(str, new U6.b(executor, stateCallback), ((a) this.b).b);
        } catch (CameraAccessException e) {
            throw C0500m6.a(e);
        }
    }

    public final String[] f() throws C0500m6 {
        try {
            return this.a.getCameraIdList();
        } catch (CameraAccessException e) {
            throw C0500m6.a(e);
        }
    }
}
