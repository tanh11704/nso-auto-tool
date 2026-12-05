package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: av, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SynchronizedCaptureSessionOpener.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0096av {
    public final b a;

    /* JADX INFO: renamed from: av$a */
    /* JADX INFO: compiled from: SynchronizedCaptureSessionOpener.java */
    public static class a {
        public final Executor a;
        public final ScheduledExecutorService b;
        public final Handler c;
        public final C0360i8 d;
        public final C0270fq e;
        public final C0270fq f;
        public final boolean g;

        public a(ExecutorC0272fs executorC0272fs, Jg jg, Handler handler, C0360i8 c0360i8, C0270fq c0270fq, C0270fq c0270fq2) {
            this.a = executorC0272fs;
            this.b = jg;
            this.c = handler;
            this.d = c0360i8;
            this.e = c0270fq;
            this.f = c0270fq2;
            this.g = c0270fq2.a(Ev.class) || c0270fq.a(C0591op.class) || c0270fq.a(C0362ia.class) || new Fy(c0270fq).a || ((C0324h8) c0270fq2.b(C0324h8.class)) != null;
        }

        public final C0096av a() {
            Xu xu;
            if (this.g) {
                xu = new Zu(this.e, this.f, this.d, this.a, this.b, this.c);
            } else {
                xu = new Xu(this.d, this.a, this.b, this.c);
            }
            return new C0096av(xu);
        }
    }

    /* JADX INFO: renamed from: av$b */
    /* JADX INFO: compiled from: SynchronizedCaptureSessionOpener.java */
    public interface b {
        Xj c(ArrayList arrayList);

        Xj<Void> d(CameraDevice cameraDevice, C0450ks c0450ks, List<Eb> list);

        boolean stop();
    }

    public C0096av(Xu xu) {
        this.a = xu;
    }
}
