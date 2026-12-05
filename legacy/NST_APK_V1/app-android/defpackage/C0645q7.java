package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: q7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraManagerCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0645q7 {
    public final b a;
    public final Map<String, K6> b = new ArrayMap(4);

    /* JADX INFO: renamed from: q7$a */
    /* JADX INFO: compiled from: CameraManagerCompat.java */
    public static final class a extends CameraManager.AvailabilityCallback {
        public final Executor a;
        public final CameraManager.AvailabilityCallback b;
        public final Object c = new Object();
        public boolean d = false;

        public a(ExecutorC0272fs executorC0272fs, O5.b bVar) {
            this.a = executorC0272fs;
            this.b = bVar;
        }

        public final void a() {
            synchronized (this.c) {
                this.d = true;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraAccessPrioritiesChanged() {
            synchronized (this.c) {
                try {
                    if (!this.d) {
                        this.a.execute(new I(7, this));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraAvailable(String str) {
            synchronized (this.c) {
                try {
                    if (!this.d) {
                        this.a.execute(new RunnableC0609p7(this, str, 0));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraUnavailable(String str) {
            synchronized (this.c) {
                try {
                    if (!this.d) {
                        this.a.execute(new RunnableC0609p7(this, str, 1));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: q7$b */
    /* JADX INFO: compiled from: CameraManagerCompat.java */
    public interface b {
        Set<Set<String>> a();

        void b(ExecutorC0272fs executorC0272fs, O5.b bVar);

        void c(CameraManager.AvailabilityCallback availabilityCallback);

        CameraCharacteristics d(String str);

        void e(String str, Executor executor, CameraDevice.StateCallback stateCallback);
    }

    public C0645q7(C0788u7 c0788u7) {
        this.a = c0788u7;
    }

    public static C0645q7 a(Context context, Handler handler) {
        C0788u7 c0680r7;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            c0680r7 = new C0752t7(context);
        } else if (i >= 29) {
            c0680r7 = new C0716s7(context);
        } else {
            c0680r7 = i >= 28 ? new C0680r7(context) : new C0788u7(context, new C0788u7.a(handler));
        }
        return new C0645q7(c0680r7);
    }

    public final K6 b(String str) {
        K6 k6;
        synchronized (this.b) {
            k6 = (K6) ((ArrayMap) this.b).get(str);
            if (k6 == null) {
                try {
                    K6 k7 = new K6(this.a.d(str), str);
                    ((ArrayMap) this.b).put(str, k7);
                    k6 = k7;
                } catch (AssertionError e) {
                    throw new C0500m6(e.getMessage(), e);
                }
            }
        }
        return k6;
    }
}
