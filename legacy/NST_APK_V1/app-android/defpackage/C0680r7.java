package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: r7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraManagerCompatApi28Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0680r7 extends C0788u7 {
    public C0680r7(Context context) {
        super(context, null);
    }

    public static boolean g(RuntimeException runtimeException) {
        StackTraceElement[] stackTrace;
        if (Build.VERSION.SDK_INT == 28) {
            return (!runtimeException.getClass().equals(RuntimeException.class) || (stackTrace = runtimeException.getStackTrace()) == null || stackTrace.length < 0) ? false : "_enableShutterSound".equals(stackTrace[0].getMethodName());
        }
        return false;
    }

    @Override // defpackage.C0788u7, defpackage.C0645q7.b
    public final void b(ExecutorC0272fs executorC0272fs, O5.b bVar) {
        this.a.registerAvailabilityCallback(executorC0272fs, bVar);
    }

    @Override // defpackage.C0788u7, defpackage.C0645q7.b
    public final void c(CameraManager.AvailabilityCallback availabilityCallback) {
        this.a.unregisterAvailabilityCallback(availabilityCallback);
    }

    @Override // defpackage.C0788u7, defpackage.C0645q7.b
    public CameraCharacteristics d(String str) throws C0500m6 {
        try {
            return super.d(str);
        } catch (RuntimeException e) {
            if (g(e)) {
                throw new C0500m6(e);
            }
            throw e;
        }
    }

    @Override // defpackage.C0788u7, defpackage.C0645q7.b
    public void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C0500m6 {
        try {
            this.a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw new C0500m6(e);
        } catch (IllegalArgumentException e2) {
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            if (!g(e4)) {
                throw e4;
            }
            throw new C0500m6(e4);
        }
    }
}
