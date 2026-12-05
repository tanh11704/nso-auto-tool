package defpackage;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import androidx.camera.core.impl.MetadataHolderService;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import javax.microedition.shell.MicroActivity;

/* JADX INFO: compiled from: CameraX.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class I7 {
    public static final Object l = new Object();
    public static final SparseArray<Integer> m = new SparseArray<>();
    public final J7 c;
    public final Executor d;
    public final Handler e;
    public InterfaceC0429k7 f;
    public InterfaceC0215e7 g;
    public InterfaceC0563nx h;
    public Context i;
    public final C0607p5.d j;
    public final C0860w7 a = new C0860w7();
    public final Object b = new Object();
    public int k = 1;

    public I7(MicroActivity microActivity) {
        J7.b bVar;
        Object objJ;
        Object objJ2;
        ComponentCallbacks2 componentCallbacks2B = Fa.b(microActivity);
        if (componentCallbacks2B instanceof J7.b) {
            bVar = (J7.b) componentCallbacks2B;
        } else {
            try {
                Context contextA = Fa.a(microActivity);
                Bundle bundle = contextA.getPackageManager().getServiceInfo(new ComponentName(contextA, (Class<?>) MetadataHolderService.class), 640).metaData;
                String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
                if (string == null) {
                    C0622pk.b("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
                    bVar = null;
                } else {
                    bVar = (J7.b) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
                }
            } catch (PackageManager.NameNotFoundException e) {
                e = e;
                C0622pk.c("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            } catch (ClassNotFoundException e2) {
                e = e2;
                C0622pk.c("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            } catch (IllegalAccessException e3) {
                e = e3;
                C0622pk.c("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            } catch (InstantiationException e4) {
                e = e4;
                C0622pk.c("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            } catch (NoSuchMethodException e5) {
                e = e5;
                C0622pk.c("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            } catch (NullPointerException e6) {
                e = e6;
                C0622pk.c("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            } catch (InvocationTargetException e7) {
                e = e7;
                C0622pk.c("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            }
        }
        if (bVar == null) {
            throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
        }
        J7 cameraXConfig = bVar.getCameraXConfig();
        this.c = cameraXConfig;
        S3 s3 = J7.I;
        Zn zn = cameraXConfig.E;
        zn.getClass();
        try {
            objJ = zn.j(s3);
        } catch (IllegalArgumentException unused) {
            objJ = null;
        }
        Executor executor = (Executor) objJ;
        J7 j7 = this.c;
        S3 s4 = J7.J;
        Zn zn2 = j7.E;
        zn2.getClass();
        try {
            objJ2 = zn2.j(s4);
        } catch (IllegalArgumentException unused2) {
            objJ2 = null;
        }
        Handler handler = (Handler) objJ2;
        this.d = executor == null ? new ExecutorC0393j7() : executor;
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            handlerThread.start();
            this.e = Fg.a(handlerThread.getLooper());
        } else {
            this.e = handler;
        }
        J7 j8 = this.c;
        S3 s5 = J7.K;
        j8.getClass();
        Integer num = (Integer) ((Zn) j8.r()).q(s5, null);
        synchronized (l) {
            try {
                if (num != null) {
                    C0509mf.e(num.intValue(), 3, 6, "minLogLevel");
                    SparseArray<Integer> sparseArray = m;
                    sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + sparseArray.get(num.intValue()).intValue() : 1));
                    if (sparseArray.size() == 0 || sparseArray.get(3) != null) {
                        C0622pk.a = 3;
                    } else if (sparseArray.get(4) != null) {
                        C0622pk.a = 4;
                    } else if (sparseArray.get(5) != null) {
                        C0622pk.a = 5;
                    } else if (sparseArray.get(6) != null) {
                        C0622pk.a = 6;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.j = a(microActivity);
    }

    public final C0607p5.d a(MicroActivity microActivity) {
        C0607p5.d dVarA;
        synchronized (this.b) {
            boolean z = true;
            if (this.k != 1) {
                z = false;
            }
            C0509mf.i("CameraX.initInternal() should only be called once per instance", z);
            this.k = 2;
            dVarA = C0607p5.a(new J1(this, 3, microActivity));
        }
        return dVarA;
    }

    public final void b() {
        synchronized (this.b) {
            this.k = 4;
        }
    }
}
