package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Camera2CapturePipeline.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class W5 {
    public static final Set<EnumC0679r6> h = Collections.unmodifiableSet(EnumSet.of(EnumC0679r6.PASSIVE_FOCUSED, EnumC0679r6.PASSIVE_NOT_FOCUSED, EnumC0679r6.LOCKED_FOCUSED, EnumC0679r6.LOCKED_NOT_FOCUSED));
    public static final Set<EnumC0715s6> i = Collections.unmodifiableSet(EnumSet.of(EnumC0715s6.CONVERGED, EnumC0715s6.UNKNOWN));
    public static final Set<EnumC0644q6> j;
    public static final Set<EnumC0644q6> k;
    public final F5 a;
    public final C0635px b;
    public final boolean c;
    public final C0270fq d;
    public final Executor e;
    public final boolean f;
    public int g = 1;

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    public static class a implements d {
        public final F5 a;
        public final C3 b;
        public final int c;
        public boolean d = false;

        public a(F5 f5, int i, C3 c3) {
            this.a = f5;
            this.c = i;
            this.b = c3;
        }

        @Override // W5.d
        public final boolean a() {
            return this.c == 0;
        }

        @Override // W5.d
        public final Xj<Boolean> b(TotalCaptureResult totalCaptureResult) {
            if (!W5.b(this.c, totalCaptureResult)) {
                return C0797ug.c(Boolean.FALSE);
            }
            C0622pk.a("Camera2CapturePipeline");
            this.d = true;
            C0761tg c0761tgB = C0761tg.b(C0607p5.a(new R2(6, this)));
            V0 v0 = new V0(8);
            ExecutorC0470lc executorC0470lcP = C0505mb.p();
            c0761tgB.getClass();
            return C0797ug.f(c0761tgB, new V1(6, v0), executorC0470lcP);
        }

        @Override // W5.d
        public final void c() {
            if (this.d) {
                C0622pk.a("Camera2CapturePipeline");
                this.a.h.b(false, true);
                this.b.b = false;
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    public static class b implements d {
        public final F5 a;
        public boolean b = false;

        public b(F5 f5) {
            this.a = f5;
        }

        @Override // W5.d
        public final boolean a() {
            return true;
        }

        @Override // W5.d
        public final Xj<Boolean> b(TotalCaptureResult totalCaptureResult) {
            Integer num;
            Th.c cVarC = C0797ug.c(Boolean.TRUE);
            if (totalCaptureResult == null || (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) == null) {
                return cVarC;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 1 || iIntValue == 2) {
                C0622pk.a("Camera2CapturePipeline");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    C0622pk.a("Camera2CapturePipeline");
                    this.b = true;
                    C0117bf c0117bf = this.a.h;
                    if (c0117bf.b) {
                        W7.a aVar = new W7.a();
                        aVar.c = c0117bf.c;
                        aVar.f = true;
                        Hm hmL = Hm.L();
                        hmL.O(C0322h6.K(CaptureRequest.CONTROL_AF_TRIGGER), 1);
                        aVar.c(new C0322h6(Zn.K(hmL)));
                        aVar.b(new Ze());
                        c0117bf.a.p(Collections.singletonList(aVar.d()));
                    }
                }
            }
            return cVarC;
        }

        @Override // W5.d
        public final void c() {
            if (this.b) {
                C0622pk.a("Camera2CapturePipeline");
                this.a.h.b(true, false);
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    public static class c {
        public static final long i;
        public static final long j;
        public final int a;
        public final Executor b;
        public final F5 c;
        public final C3 d;
        public final boolean e;
        public long f = i;
        public final ArrayList g = new ArrayList();
        public final a h = new a();

        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        public class a implements d {
            public a() {
            }

            @Override // W5.d
            public final boolean a() {
                Iterator it = c.this.g.iterator();
                while (it.hasNext()) {
                    if (((d) it.next()).a()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // W5.d
            public final Xj<Boolean> b(TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                Iterator it = c.this.g.iterator();
                while (it.hasNext()) {
                    arrayList.add(((d) it.next()).b(totalCaptureResult));
                }
                Qj qj = new Qj(new ArrayList(arrayList), true, C0505mb.p());
                P5 p5 = new P5(10);
                return C0797ug.f(qj, new V1(6, p5), C0505mb.p());
            }

            @Override // W5.d
            public final void c() {
                Iterator it = c.this.g.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).c();
                }
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            i = timeUnit.toNanos(1L);
            j = timeUnit.toNanos(5L);
        }

        public c(int i2, Executor executor, F5 f5, boolean z, C3 c3) {
            this.a = i2;
            this.b = executor;
            this.c = f5;
            this.e = z;
            this.d = c3;
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    public interface d {
        boolean a();

        Xj<Boolean> b(TotalCaptureResult totalCaptureResult);

        void c();
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    public static class e implements F5.c {
        public C0607p5.a<TotalCaptureResult> a;
        public final long c;
        public final a d;
        public final C0607p5.d b = C0607p5.a(new S2(6, this));
        public volatile Long e = null;

        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        public interface a {
            boolean a(TotalCaptureResult totalCaptureResult);
        }

        public e(long j, a aVar) {
            this.c = j;
            this.d = aVar;
        }

        @Override // F5.c
        public final boolean a(TotalCaptureResult totalCaptureResult) {
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && this.e == null) {
                this.e = l;
            }
            Long l2 = this.e;
            if (0 != this.c && l2 != null && l != null && l.longValue() - l2.longValue() > this.c) {
                this.a.a(null);
                C0622pk.a("Camera2CapturePipeline");
                return true;
            }
            a aVar = this.d;
            if (aVar != null && !aVar.a(totalCaptureResult)) {
                return false;
            }
            this.a.a(totalCaptureResult);
            return true;
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    public static class f implements d {
        public static final long e = TimeUnit.SECONDS.toNanos(2);
        public static final /* synthetic */ int f = 0;
        public final F5 a;
        public final int b;
        public boolean c = false;
        public final Executor d;

        public f(F5 f5, int i, Executor executor) {
            this.a = f5;
            this.b = i;
            this.d = executor;
        }

        @Override // W5.d
        public final boolean a() {
            return this.b == 0;
        }

        @Override // W5.d
        public final Xj<Boolean> b(TotalCaptureResult totalCaptureResult) {
            if (W5.b(this.b, totalCaptureResult)) {
                if (!this.a.p) {
                    C0622pk.a("Camera2CapturePipeline");
                    this.c = true;
                    C0761tg c0761tgB = C0761tg.b(C0607p5.a(new S2(7, this)));
                    R2 r2 = new R2(7, this);
                    Executor executor = this.d;
                    c0761tgB.getClass();
                    RunnableC0753t8 runnableC0753t8F = C0797ug.f(c0761tgB, r2, executor);
                    C0966z5 c0966z5 = new C0966z5();
                    return C0797ug.f(runnableC0753t8F, new V1(6, c0966z5), C0505mb.p());
                }
                C0622pk.a("Camera2CapturePipeline");
            }
            return C0797ug.c(Boolean.FALSE);
        }

        @Override // W5.d
        public final void c() {
            if (this.c) {
                this.a.j.a(null, false);
                C0622pk.a("Camera2CapturePipeline");
            }
        }
    }

    static {
        EnumC0644q6 enumC0644q6 = EnumC0644q6.CONVERGED;
        EnumC0644q6 enumC0644q7 = EnumC0644q6.FLASH_REQUIRED;
        EnumC0644q6 enumC0644q8 = EnumC0644q6.UNKNOWN;
        Set<EnumC0644q6> setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(enumC0644q6, enumC0644q7, enumC0644q8));
        j = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(enumC0644q7);
        enumSetCopyOf.remove(enumC0644q8);
        k = Collections.unmodifiableSet(enumSetCopyOf);
    }

    public W5(F5 f5, K6 k6, C0270fq c0270fq, ExecutorC0272fs executorC0272fs) {
        this.a = f5;
        Integer num = (Integer) k6.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f = num != null && num.intValue() == 2;
        this.e = executorC0272fs;
        this.d = c0270fq;
        this.b = new C0635px(c0270fq);
        this.c = Fe.a(new S2(4, k6));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    public static boolean a(TotalCaptureResult totalCaptureResult, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        if (totalCaptureResult == null) {
            return false;
        }
        C0822v5 c0822v5 = new C0822v5(C0381iv.b, totalCaptureResult);
        if (c0822v5.h() == 2 || c0822v5.h() == 1) {
            z2 = true;
        } else {
            if (h.contains(c0822v5.g())) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        boolean z5 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 0;
        if (z) {
            if (!z5) {
                if (!k.contains(c0822v5.c())) {
                    z3 = false;
                }
            }
            z3 = true;
        } else {
            if (!z5) {
                if (!j.contains(c0822v5.c())) {
                    z3 = false;
                }
            }
            z3 = true;
        }
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AWB_MODE)).intValue() == 0) {
            z4 = true;
        } else {
            if (i.contains(c0822v5.d())) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        c0822v5.c().toString();
        c0822v5.g().toString();
        c0822v5.d().toString();
        C0622pk.a("Camera2CapturePipeline");
        return z2 && z3 && z4;
    }

    public static boolean b(int i2, TotalCaptureResult totalCaptureResult) {
        if (i2 == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            return num != null && num.intValue() == 4;
        }
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        throw new AssertionError(i2);
    }
}
