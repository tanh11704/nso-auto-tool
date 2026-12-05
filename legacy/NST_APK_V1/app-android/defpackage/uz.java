package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.Range;

/* JADX INFO: compiled from: ZoomControl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class uz {
    public final F5 a;
    public final vz b;
    public final Em<Object> c;
    public final b d;
    public boolean e = false;
    public final a f = new a();

    /* JADX INFO: compiled from: ZoomControl.java */
    public class a implements F5.c {
        public a() {
        }

        @Override // F5.c
        public final boolean a(TotalCaptureResult totalCaptureResult) {
            uz.this.d.a(totalCaptureResult);
            return false;
        }
    }

    /* JADX INFO: compiled from: ZoomControl.java */
    public interface b {
        void a(TotalCaptureResult totalCaptureResult);

        float b();

        void c(C0322h6.a aVar);

        float d();

        void e();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    public uz(F5 f5, K6 k6) {
        Range rangeJ;
        b c0531n1;
        this.a = f5;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                rangeJ = U.j(k6.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE));
            } catch (AssertionError e) {
                C0622pk.h("ZoomControl", "AssertionError, fail to get camera characteristic.", e);
                rangeJ = null;
            }
            if (rangeJ != null) {
                c0531n1 = new C0531n1(k6);
            } else {
                c0531n1 = new Za(k6);
            }
        } else {
            c0531n1 = new Za(k6);
        }
        this.d = c0531n1;
        vz vzVar = new vz(c0531n1.b(), c0531n1.d());
        this.b = vzVar;
        vzVar.e();
        this.c = new Em<>(new X3(vzVar.d(), vzVar.b(), vzVar.c(), vzVar.a()));
        f5.h(this.f);
    }
}
