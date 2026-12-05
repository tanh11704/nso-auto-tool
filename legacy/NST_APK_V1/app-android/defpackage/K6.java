package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;

/* JADX INFO: compiled from: CameraCharacteristicsCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class K6 {
    public final J6 b;
    public final String c;
    public final HashMap a = new HashMap();
    public Et d = null;

    public K6(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.b = new I6(cameraCharacteristics);
        } else {
            this.b = new J6(cameraCharacteristics);
        }
        this.c = str;
    }

    public final <T> T a(CameraCharacteristics.Key<T> key) {
        if (key.equals(CameraCharacteristics.SENSOR_ORIENTATION)) {
            return (T) this.b.a.get(key);
        }
        synchronized (this) {
            try {
                T t = (T) this.a.get(key);
                if (t != null) {
                    return t;
                }
                T t2 = (T) this.b.a.get(key);
                if (t2 != null) {
                    this.a.put(key, t2);
                }
                return t2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Et b() {
        if (this.d == null) {
            StreamConfigurationMap streamConfigurationMapI = C0946yl.i(a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP));
            if (streamConfigurationMapI == null) {
                throw new IllegalArgumentException("StreamConfigurationMap is null!");
            }
            this.d = new Et(streamConfigurationMapI, new C0340ho(this.c));
        }
        return this.d;
    }
}
