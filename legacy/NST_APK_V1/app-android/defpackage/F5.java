package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Range;
import androidx.camera.core.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Camera2CameraControlImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class F5 implements R6 {
    public final b b;
    public final Executor c;
    public final Object d = new Object();
    public final K6 e;
    public final R6.c f;
    public final C0414js.b g;
    public final C0117bf h;
    public final uz i;
    public final C0490lw j;
    public final Yd k;
    public final wz l;
    public final C0930y5 m;
    public final W5 n;
    public int o;
    public volatile boolean p;
    public volatile int q;
    public final S0 r;
    public final C3 s;
    public final AtomicLong t;
    public volatile Xj<Void> u;
    public int v;
    public long w;
    public final a x;

    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    public static final class a extends AbstractC0572o6 {
        public final HashSet a = new HashSet();
        public final Map<AbstractC0572o6, Executor> b = new ArrayMap();

        @Override // defpackage.AbstractC0572o6
        public final void a() {
            for (AbstractC0572o6 abstractC0572o6 : this.a) {
                try {
                    ((Executor) ((ArrayMap) this.b).get(abstractC0572o6)).execute(new I(3, abstractC0572o6));
                } catch (RejectedExecutionException e) {
                    C0622pk.c("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e);
                }
            }
        }

        @Override // defpackage.AbstractC0572o6
        public final void b(InterfaceC0751t6 interfaceC0751t6) {
            for (AbstractC0572o6 abstractC0572o6 : this.a) {
                try {
                    ((Executor) ((ArrayMap) this.b).get(abstractC0572o6)).execute(new RunnableC0459l1(abstractC0572o6, 2, interfaceC0751t6));
                } catch (RejectedExecutionException e) {
                    C0622pk.c("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e);
                }
            }
        }

        @Override // defpackage.AbstractC0572o6
        public final void c(C0505mb c0505mb) {
            for (AbstractC0572o6 abstractC0572o6 : this.a) {
                try {
                    ((Executor) ((ArrayMap) this.b).get(abstractC0572o6)).execute(new RunnableC0459l1(abstractC0572o6, 3, c0505mb));
                } catch (RejectedExecutionException e) {
                    C0622pk.c("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    public static final class b extends CameraCaptureSession.CaptureCallback {
        public final HashSet a = new HashSet();
        public final Executor b;

        public b(ExecutorC0272fs executorC0272fs) {
            this.b = executorC0272fs;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            this.b.execute(new N2(this, 3, totalCaptureResult));
        }
    }

    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    public interface c {
        boolean a(TotalCaptureResult totalCaptureResult);
    }

    public F5(K6 k6, Jg jg, ExecutorC0272fs executorC0272fs, O5.d dVar, C0270fq c0270fq) {
        C0414js.b bVar = new C0414js.b();
        this.g = bVar;
        this.o = 0;
        this.p = false;
        this.q = 2;
        this.t = new AtomicLong(0L);
        this.u = Th.c.c;
        this.v = 1;
        this.w = 0L;
        a aVar = new a();
        this.x = aVar;
        this.e = k6;
        this.f = dVar;
        this.c = executorC0272fs;
        b bVar2 = new b(executorC0272fs);
        this.b = bVar2;
        bVar.b.c = this.v;
        bVar.b.b(new U7(bVar2));
        bVar.b.b(aVar);
        this.k = new Yd(this);
        this.h = new C0117bf(this, jg, executorC0272fs, c0270fq);
        this.i = new uz(this, k6);
        this.j = new C0490lw(this, k6);
        if (Build.VERSION.SDK_INT >= 23) {
            this.l = new xz(k6);
        } else {
            this.l = new yz();
        }
        this.r = new S0(c0270fq);
        this.s = new C3(c0270fq, 0);
        this.m = new C0930y5(this, executorC0272fs);
        this.n = new W5(this, k6, c0270fq, executorC0272fs);
        executorC0272fs.execute(new V4(2, this));
    }

    public static boolean m(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean n(TotalCaptureResult totalCaptureResult, long j) {
        Long l;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof C0381iv) && (l = (Long) ((C0381iv) tag).a.get("CameraControlSessionUpdateId")) != null && l.longValue() >= j;
    }

    @Override // defpackage.R6
    public final void a(C0414js.b bVar) {
        this.l.a(bVar);
    }

    @Override // defpackage.R6
    public final W9 b() {
        return this.m.a();
    }

    @Override // defpackage.R6
    public final void c(W9 w9) {
        C0930y5 c0930y5 = this.m;
        C0145c8 c0145c8C = C0145c8.a.d(w9).c();
        synchronized (c0930y5.e) {
            try {
                for (W9.a<?> aVar : c0145c8C.r().w()) {
                    c0930y5.f.a.O(aVar, c0145c8C.r().j(aVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0797ug.d(C0607p5.a(new R2(3, c0930y5))).a(new H3(1), C0505mb.p());
    }

    @Override // defpackage.R6
    public final void d() {
        C0930y5 c0930y5 = this.m;
        synchronized (c0930y5.e) {
            c0930y5.f = new C0322h6.a();
        }
        C0797ug.d(C0607p5.a(new S2(1, c0930y5))).a(new H3(1), C0505mb.p());
    }

    @Override // defpackage.R6
    public final Rect e() {
        Rect rect = (Rect) this.e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        return rect;
    }

    @Override // defpackage.R6
    public final void f(int i) {
        int i2;
        synchronized (this.d) {
            i2 = this.o;
        }
        if (i2 <= 0) {
            C0622pk.g("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.q = i;
        wz wzVar = this.l;
        boolean z = true;
        if (this.q != 1 && this.q != 0) {
            z = false;
        }
        wzVar.e(z);
        this.u = C0797ug.d(C0607p5.a(new S2(2, this)));
    }

    @Override // defpackage.R6
    public final Xj g(final ArrayList arrayList, final int i, final int i2) {
        int i3;
        synchronized (this.d) {
            i3 = this.o;
        }
        if (i3 <= 0) {
            C0622pk.g("Camera2CameraControlImp", "Camera is not active.");
            return new Th.a(new Q6("Camera is not active."));
        }
        final int i4 = this.q;
        C0761tg c0761tgB = C0761tg.b(C0797ug.d(this.u));
        InterfaceC0784u3 interfaceC0784u3 = new InterfaceC0784u3() { // from class: C5
            @Override // defpackage.InterfaceC0784u3
            public final Xj apply(Object obj) {
                W5 w5 = this.b.n;
                C3 c3 = new C3(w5.d, 1);
                final W5.c cVar = new W5.c(w5.g, w5.e, w5.a, w5.f, c3);
                ArrayList arrayList2 = cVar.g;
                int i5 = i;
                F5 f5 = w5.a;
                if (i5 == 0) {
                    arrayList2.add(new W5.b(f5));
                }
                boolean z = w5.c;
                final int i6 = i4;
                if (z) {
                    if (w5.b.a || w5.g == 3 || i2 == 1) {
                        arrayList2.add(new W5.f(f5, i6, w5.e));
                    } else {
                        arrayList2.add(new W5.a(f5, i6, c3));
                    }
                }
                Xj xjF = Th.c.c;
                boolean zIsEmpty = arrayList2.isEmpty();
                W5.c.a aVar = cVar.h;
                Executor executor = cVar.b;
                if (!zIsEmpty) {
                    if (aVar.a()) {
                        W5.e eVar = new W5.e(0L, null);
                        cVar.c.h(eVar);
                        xjF = eVar.b;
                    }
                    C0761tg c0761tgB2 = C0761tg.b(xjF);
                    InterfaceC0784u3 interfaceC0784u4 = new InterfaceC0784u3() { // from class: X5
                        @Override // defpackage.InterfaceC0784u3
                        public final Xj apply(Object obj2) {
                            TotalCaptureResult totalCaptureResult = (TotalCaptureResult) obj2;
                            W5.c cVar2 = cVar;
                            cVar2.getClass();
                            if (W5.b(i6, totalCaptureResult)) {
                                cVar2.f = W5.c.j;
                            }
                            return cVar2.h.b(totalCaptureResult);
                        }
                    };
                    c0761tgB2.getClass();
                    xjF = C0797ug.f(C0797ug.f(c0761tgB2, interfaceC0784u4, executor), new S2(5, cVar), executor);
                }
                C0761tg c0761tgB3 = C0761tg.b(xjF);
                final ArrayList arrayList3 = (ArrayList) arrayList;
                InterfaceC0784u3 interfaceC0784u5 = new InterfaceC0784u3() { // from class: Y5
                    @Override // defpackage.InterfaceC0784u3
                    public final Xj apply(Object obj2) {
                        int i7;
                        c cVarG;
                        W5.c cVar2 = cVar;
                        cVar2.getClass();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it = arrayList3.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            F5 f6 = cVar2.c;
                            if (!zHasNext) {
                                f6.p(arrayList5);
                                return new Qj(new ArrayList(arrayList4), true, C0505mb.p());
                            }
                            W7 w7 = (W7) it.next();
                            W7.a aVar2 = new W7.a(w7);
                            InterfaceC0751t6 interfaceC0751t6 = null;
                            int i8 = w7.c;
                            if (i8 == 5 && !f6.l.c()) {
                                wz wzVar = f6.l;
                                if (!wzVar.b() && (cVarG = wzVar.g()) != null && wzVar.d(cVarG)) {
                                    Eh ehI = cVarG.i();
                                    if (ehI instanceof C0787u6) {
                                        interfaceC0751t6 = ((C0787u6) ehI).a;
                                    }
                                }
                            }
                            if (interfaceC0751t6 != null) {
                                aVar2.h = interfaceC0751t6;
                            } else {
                                if (cVar2.a != 3 || cVar2.e) {
                                    i7 = (i8 == -1 || i8 == 5) ? 2 : -1;
                                } else {
                                    i7 = 4;
                                }
                                if (i7 != -1) {
                                    aVar2.c = i7;
                                }
                            }
                            C3 c4 = cVar2.d;
                            if (c4.b && i6 == 0 && c4.a) {
                                Hm hmL = Hm.L();
                                hmL.O(C0322h6.K(CaptureRequest.CONTROL_AE_MODE), 3);
                                aVar2.c(new C0322h6(Zn.K(hmL)));
                            }
                            arrayList4.add(C0607p5.a(new J1(cVar2, 2, aVar2)));
                            arrayList5.add(aVar2.d());
                        }
                    }
                };
                c0761tgB3.getClass();
                RunnableC0753t8 runnableC0753t8F = C0797ug.f(c0761tgB3, interfaceC0784u5, executor);
                aVar.getClass();
                runnableC0753t8F.a(new I(6, aVar), executor);
                return C0797ug.d(runnableC0753t8F);
            }
        };
        Executor executor = this.c;
        c0761tgB.getClass();
        return C0797ug.f(c0761tgB, interfaceC0784u3, executor);
    }

    public final void h(c cVar) {
        this.b.a.add(cVar);
    }

    public final void i() {
        synchronized (this.d) {
            try {
                int i = this.o;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.o = i - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(boolean z) {
        this.p = z;
        if (!z) {
            W7.a aVar = new W7.a();
            aVar.c = this.v;
            int i = 1;
            aVar.f = true;
            Hm hmL = Hm.L();
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            int[] iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
            if (iArr == null || (!m(1, iArr) && !m(1, iArr))) {
                i = 0;
            }
            hmL.O(C0322h6.K(key), Integer.valueOf(i));
            hmL.O(C0322h6.K(CaptureRequest.FLASH_MODE), 0);
            aVar.c(new C0322h6(Zn.K(hmL)));
            p(Collections.singletonList(aVar.d()));
        }
        q();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd A[LOOP:0: B:41:0x00d7->B:43:0x00dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final C0414js k() {
        int i;
        int[] iArr;
        int[] iArr2;
        Zd zd;
        C0322h6 c0322h6A;
        Object objQ;
        C0414js.b bVar = this.g;
        bVar.b.c = this.v;
        C0322h6.a aVar = new C0322h6.a();
        int i2 = 1;
        aVar.c(CaptureRequest.CONTROL_MODE, 1);
        this.h.a(aVar);
        S0 s0 = this.r;
        if (s0.a != null) {
            aVar.c(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, s0.a);
        }
        this.i.d.c(aVar);
        if (!this.p) {
            int i3 = this.q;
            if (i3 == 0) {
                C3 c3 = this.s;
                i = (c3.a || c3.b) ? 1 : 2;
            } else if (i3 == 1) {
                i = 3;
            }
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
            if (iArr != null) {
                i = 0;
            } else if (!m(i, iArr)) {
                if (m(1, iArr)) {
                    i = 1;
                } else {
                    i = 0;
                }
            }
            aVar.c(key, Integer.valueOf(i));
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_AWB_MODE;
            iArr2 = (int[]) this.e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
            if (iArr2 != null || (!m(1, iArr2) && !m(1, iArr2))) {
                i2 = 0;
            }
            aVar.c(key2, Integer.valueOf(i2));
            Yd yd = this.k;
            yd.getClass();
            CaptureRequest.Key key3 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
            zd = yd.a;
            synchronized (zd.a) {
                int i4 = zd.b;
            }
            aVar.c(key3, Integer.valueOf(i4));
            c0322h6A = this.m.a();
            for (W9.a<?> aVar2 : c0322h6A.r().w()) {
                aVar.a.N(aVar2, W9.b.ALWAYS_OVERRIDE, c0322h6A.r().j(aVar2));
            }
            C0322h6 c0322h6 = new C0322h6(Zn.K(aVar.a));
            W7.a aVar3 = bVar.b;
            aVar3.getClass();
            aVar3.b = Hm.M(c0322h6);
            objQ = this.m.a().E.q(C0322h6.L, null);
            if (objQ != null && (objQ instanceof Integer)) {
                this.g.b.g.a.put("Camera2CameraControl", objQ);
            }
            this.g.b.g.a.put("CameraControlSessionUpdateId", Long.valueOf(this.w));
            return this.g.c();
        }
        aVar.c(CaptureRequest.FLASH_MODE, 2);
        i = 1;
        CaptureRequest.Key key4 = CaptureRequest.CONTROL_AE_MODE;
        iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr != null) {
            i = 0;
        } else if (!m(i, iArr)) {
            if (m(1, iArr)) {
                i = 1;
            } else {
                i = 0;
            }
        }
        aVar.c(key4, Integer.valueOf(i));
        CaptureRequest.Key key5 = CaptureRequest.CONTROL_AWB_MODE;
        iArr2 = (int[]) this.e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr2 != null) {
            i2 = 0;
        } else {
            i2 = 0;
        }
        aVar.c(key5, Integer.valueOf(i2));
        Yd yd2 = this.k;
        yd2.getClass();
        CaptureRequest.Key key6 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
        zd = yd2.a;
        synchronized (zd.a) {
            int i5 = zd.b;
            aVar.c(key6, Integer.valueOf(i5));
            c0322h6A = this.m.a();
            while (r3.hasNext()) {
                aVar.a.N(aVar2, W9.b.ALWAYS_OVERRIDE, c0322h6A.r().j(aVar2));
            }
            C0322h6 c0322h7 = new C0322h6(Zn.K(aVar.a));
            W7.a aVar4 = bVar.b;
            aVar4.getClass();
            aVar4.b = Hm.M(c0322h7);
            objQ = this.m.a().E.q(C0322h6.L, null);
            if (objQ != null) {
                this.g.b.g.a.put("Camera2CameraControl", objQ);
            }
            this.g.b.g.a.put("CameraControlSessionUpdateId", Long.valueOf(this.w));
            return this.g.c();
        }
    }

    public final int l(int i) {
        int[] iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (m(i, iArr)) {
            return i;
        }
        if (m(4, iArr)) {
            return 4;
        }
        return m(1, iArr) ? 1 : 0;
    }

    public final void o(final boolean z) {
        X3 x3;
        C0117bf c0117bf = this.h;
        if (z != c0117bf.b) {
            c0117bf.b = z;
            if (!c0117bf.b) {
                c0117bf.c(null);
            }
        }
        uz uzVar = this.i;
        if (uzVar.e != z) {
            uzVar.e = z;
            if (!z) {
                synchronized (uzVar.b) {
                    uzVar.b.e();
                    vz vzVar = uzVar.b;
                    x3 = new X3(vzVar.d(), vzVar.b(), vzVar.c(), vzVar.a());
                }
                Looper looperMyLooper = Looper.myLooper();
                Looper mainLooper = Looper.getMainLooper();
                Em<Object> em = uzVar.c;
                if (looperMyLooper == mainLooper) {
                    em.j(x3);
                } else {
                    em.k(x3);
                }
                uzVar.d.e();
                uzVar.a.q();
            }
        }
        C0490lw c0490lw = this.j;
        if (c0490lw.d != z) {
            c0490lw.d = z;
            if (!z) {
                if (c0490lw.f) {
                    c0490lw.f = false;
                    c0490lw.a.j(false);
                    Em<Integer> em2 = c0490lw.b;
                    if (Pv.b()) {
                        em2.j(0);
                    } else {
                        em2.k(0);
                    }
                }
                C0607p5.a<Void> aVar = c0490lw.e;
                if (aVar != null) {
                    aVar.b(new Q6("Camera is not active."));
                    c0490lw.e = null;
                }
            }
        }
        this.k.a(z);
        final C0930y5 c0930y5 = this.m;
        c0930y5.getClass();
        c0930y5.d.execute(new Runnable() { // from class: w5
            @Override // java.lang.Runnable
            public final void run() {
                C0930y5 c0930y6 = c0930y5;
                boolean z2 = c0930y6.a;
                boolean z3 = z;
                if (z2 == z3) {
                    return;
                }
                c0930y6.a = z3;
                if (!z3) {
                    C0607p5.a<Void> aVar2 = c0930y6.g;
                    if (aVar2 != null) {
                        aVar2.b(new Q6("The camera control has became inactive."));
                        c0930y6.g = null;
                        return;
                    }
                    return;
                }
                if (c0930y6.b) {
                    F5 f5 = c0930y6.c;
                    f5.getClass();
                    f5.c.execute(new I(2, f5));
                    c0930y6.b = false;
                }
            }
        });
    }

    public final void p(List<W7> list) {
        InterfaceC0751t6 interfaceC0751t6;
        O5.d dVar = (O5.d) this.f;
        dVar.getClass();
        list.getClass();
        O5 o5 = O5.this;
        o5.getClass();
        ArrayList arrayList = new ArrayList();
        for (W7 w7 : list) {
            HashSet hashSet = new HashSet();
            Hm.L();
            Range<Integer> range = Lt.a;
            ArrayList arrayList2 = new ArrayList();
            Km.b();
            hashSet.addAll(w7.a);
            Hm hmM = Hm.M(w7.b);
            Range<Integer> range2 = w7.d;
            arrayList2.addAll(w7.e);
            Km kmC = Km.c(w7.g);
            InterfaceC0751t6 interfaceC0751t7 = (w7.c != 5 || (interfaceC0751t6 = w7.h) == null) ? null : interfaceC0751t6;
            if (Collections.unmodifiableList(w7.a).isEmpty() && w7.f) {
                if (hashSet.isEmpty()) {
                    C0491lx c0491lx = o5.a;
                    c0491lx.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry entry : c0491lx.a.entrySet()) {
                        C0491lx.a aVar = (C0491lx.a) entry.getValue();
                        if (aVar.d && aVar.c) {
                            arrayList3.add(((C0491lx.a) entry.getValue()).a);
                        }
                    }
                    Iterator it = Collections.unmodifiableCollection(arrayList3).iterator();
                    while (it.hasNext()) {
                        List listUnmodifiableList = Collections.unmodifiableList(((C0414js) it.next()).f.a);
                        if (!listUnmodifiableList.isEmpty()) {
                            Iterator it2 = listUnmodifiableList.iterator();
                            while (it2.hasNext()) {
                                hashSet.add((Eb) it2.next());
                            }
                        }
                    }
                    if (hashSet.isEmpty()) {
                        C0622pk.g("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
                    }
                } else {
                    C0622pk.g("Camera2CameraImpl", "The capture config builder already has surface inside.");
                }
            }
            arrayList.add(new W7(new ArrayList(hashSet), Zn.K(hmM), w7.c, range2, new ArrayList(arrayList2), w7.f, C0381iv.a(kmC), interfaceC0751t7));
        }
        o5.r("Issue capture request");
        o5.l.e(arrayList);
    }

    public final long q() {
        this.w = this.t.getAndIncrement();
        O5.this.J();
        return this.w;
    }
}
