package defpackage;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.microemu.cldc.socket.proxy.ProxyDialer;

/* JADX INFO: compiled from: Camera2CameraImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class O5 implements InterfaceC0573o7 {
    public final Qc A;
    public volatile int B = 1;
    public final C0491lx a;
    public final C0645q7 b;
    public final ExecutorC0272fs c;
    public final Jg d;
    public final Yj<InterfaceC0573o7.a> e;
    public final A7 f;
    public final F5 g;
    public final e h;
    public final S5 i;
    public CameraDevice j;
    public int k;
    public InterfaceC0288g8 l;
    public final LinkedHashMap m;
    public final b n;
    public final T6 o;
    public final B7 p;
    public final HashSet q;
    public Sl r;
    public final C0360i8 s;
    public final C0096av.a t;
    public final HashSet u;
    public P6.a v;
    public final Object w;
    public InterfaceC0486ls x;
    public boolean y;
    public final C0829vc z;

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    public class a implements InterfaceC0725sg<Void> {
        public a() {
        }

        @Override // defpackage.InterfaceC0725sg
        public final void a(Throwable th) {
            C0414js next;
            if (!(th instanceof Eb.a)) {
                if (th instanceof CancellationException) {
                    O5.this.r("Unable to configure camera cancelled");
                    return;
                }
                if (O5.this.B == 4) {
                    O5.this.E(4, new O3(4, th), true);
                }
                if (N5.v(th)) {
                    O5.this.r("Unable to configure camera due to " + th.getMessage());
                    return;
                }
                if (th instanceof TimeoutException) {
                    C0622pk.b("Camera2CameraImpl", "Unable to configure camera " + O5.this.i.a + ", timeout!");
                    return;
                }
                return;
            }
            O5 o5 = O5.this;
            Eb eb = ((Eb.a) th).b;
            Iterator<C0414js> it = o5.a.b().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!next.b().contains(eb));
            if (next != null) {
                O5 o6 = O5.this;
                o6.getClass();
                Jg jgE = C0505mb.E();
                List<C0414js.c> list = next.e;
                if (list.isEmpty()) {
                    return;
                }
                C0414js.c cVar = list.get(0);
                new Throwable();
                o6.r("Posting surface closed");
                jgE.execute(new I(cVar, next));
            }
        }

        @Override // defpackage.InterfaceC0725sg
        public final void onSuccess(Void r3) {
            O5 o5 = O5.this;
            if (((G5) o5.o).e == 2 && o5.B == 4) {
                O5.this.D(5);
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    public final class b extends CameraManager.AvailabilityCallback implements B7.c {
        public final String a;
        public boolean b = true;

        public b(String str) {
            this.a = str;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraAvailable(String str) {
            if (this.a.equals(str)) {
                this.b = true;
                if (O5.this.B == 2) {
                    O5.this.I(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraUnavailable(String str) {
            if (this.a.equals(str)) {
                this.b = false;
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    public final class c implements B7.b {
        public c() {
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    public final class d implements R6.c {
        public d() {
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    public final class e extends CameraDevice.StateCallback {
        public final Executor a;
        public final ScheduledExecutorService b;
        public b c;
        public ScheduledFuture<?> d;
        public final a e = new a();

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        public class a {
            public long a = -1;

            public a() {
            }

            public final int a() {
                if (!e.this.c()) {
                    return 700;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.a == -1) {
                    this.a = jUptimeMillis;
                }
                long j = jUptimeMillis - this.a;
                if (j <= 120000) {
                    return 1000;
                }
                return j <= 300000 ? 2000 : 4000;
            }
        }

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        public class b implements Runnable {
            public final Executor b;
            public boolean c = false;

            public b(Executor executor) {
                this.b = executor;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.b.execute(new I(5, this));
            }
        }

        public e(ExecutorC0272fs executorC0272fs, Jg jg) {
            this.a = executorC0272fs;
            this.b = jg;
        }

        public final boolean a() {
            if (this.d == null) {
                return false;
            }
            O5.this.r("Cancelling scheduled re-open: " + this.c);
            this.c.c = true;
            this.c = null;
            this.d.cancel(false);
            this.d = null;
            return true;
        }

        public final void b() {
            C0509mf.i(null, this.c == null);
            C0509mf.i(null, this.d == null);
            a aVar = this.e;
            aVar.getClass();
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (aVar.a == -1) {
                aVar.a = jUptimeMillis;
            }
            if (jUptimeMillis - aVar.a >= (!e.this.c() ? ProxyDialer.DNS_RESOLVE_TIMEOUT_MS : 1800000)) {
                aVar.a = -1L;
                StringBuilder sb = new StringBuilder("Camera reopening attempted for ");
                sb.append(e.this.c() ? 1800000 : ProxyDialer.DNS_RESOLVE_TIMEOUT_MS);
                sb.append("ms without success.");
                C0622pk.b("Camera2CameraImpl", sb.toString());
                O5.this.E(2, null, false);
                return;
            }
            this.c = new b(this.a);
            O5.this.r("Attempting camera re-open in " + this.e.a() + "ms: " + this.c + " activeResuming = " + O5.this.y);
            this.d = this.b.schedule(this.c, (long) this.e.a(), TimeUnit.MILLISECONDS);
        }

        public final boolean c() {
            int i;
            O5 o5 = O5.this;
            return o5.y && ((i = o5.k) == 1 || i == 2);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onClosed(CameraDevice cameraDevice) {
            O5.this.r("CameraDevice.onClosed()");
            C0509mf.i("Unexpected onClose callback on camera device: " + cameraDevice, O5.this.j == null);
            int iS = P5.s(O5.this.B);
            if (iS != 5) {
                if (iS == 6) {
                    O5 o5 = O5.this;
                    int i = o5.k;
                    if (i == 0) {
                        o5.I(false);
                        return;
                    } else {
                        o5.r("Camera closed due to error: ".concat(O5.t(i)));
                        b();
                        return;
                    }
                }
                if (iS != 7) {
                    throw new IllegalStateException("Camera closed while in state: ".concat(V0.x(O5.this.B)));
                }
            }
            C0509mf.i(null, O5.this.w());
            O5.this.s();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onDisconnected(CameraDevice cameraDevice) {
            O5.this.r("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onError(CameraDevice cameraDevice, int i) {
            O5 o5 = O5.this;
            o5.j = cameraDevice;
            o5.k = i;
            switch (P5.s(o5.B)) {
                case 2:
                case 3:
                case 4:
                case 6:
                    cameraDevice.getId();
                    V0.w(O5.this.B);
                    C0622pk.a("Camera2CameraImpl");
                    int i2 = 3;
                    C0509mf.i("Attempt to handle open error from non open state: ".concat(V0.x(O5.this.B)), O5.this.B == 3 || O5.this.B == 4 || O5.this.B == 5 || O5.this.B == 7);
                    if (i != 1 && i != 2 && i != 4) {
                        C0622pk.b("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + O5.t(i) + " closing camera.");
                        O5.this.E(6, new O3(i != 3 ? 6 : 5, null), true);
                        O5.this.p();
                        return;
                    }
                    cameraDevice.getId();
                    C0622pk.a("Camera2CameraImpl");
                    C0509mf.i("Can only reopen camera device after error if the camera device is actually in an error state.", O5.this.k != 0);
                    if (i == 1) {
                        i2 = 2;
                    } else if (i == 2) {
                        i2 = 1;
                    }
                    O5.this.E(7, new O3(i2, null), true);
                    O5.this.p();
                    return;
                case 5:
                case 7:
                    C0622pk.b("Camera2CameraImpl", "CameraDevice.onError(): " + cameraDevice.getId() + " failed with " + O5.t(i) + " while in " + V0.w(O5.this.B) + " state. Will finish closing camera.");
                    O5.this.p();
                    return;
                default:
                    throw new IllegalStateException("onError() should not be possible from state: ".concat(V0.x(O5.this.B)));
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onOpened(CameraDevice cameraDevice) {
            O5.this.r("CameraDevice.onOpened()");
            O5 o5 = O5.this;
            o5.j = cameraDevice;
            o5.k = 0;
            this.e.a = -1L;
            int iS = P5.s(o5.B);
            if (iS != 2) {
                if (iS != 5) {
                    if (iS != 6) {
                        if (iS != 7) {
                            throw new IllegalStateException("onOpened() should not be possible from state: ".concat(V0.x(O5.this.B)));
                        }
                    }
                }
                C0509mf.i(null, O5.this.w());
                O5.this.j.close();
                O5.this.j = null;
                return;
            }
            O5.this.D(4);
            B7 b7 = O5.this.p;
            String id = cameraDevice.getId();
            O5 o6 = O5.this;
            if (b7.e(id, ((G5) o6.o).a(o6.j.getId()))) {
                O5.this.z();
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    public static abstract class f {
        public abstract C0414js a();

        public abstract Size b();

        public abstract InterfaceC0527mx<?> c();

        public abstract String d();

        public abstract Class<?> e();
    }

    public O5(C0645q7 c0645q7, String str, S5 s5, T6 t6, B7 b7, Executor executor, Handler handler, C0829vc c0829vc) throws D7 {
        Al.a<?> aVarD;
        Yj<InterfaceC0573o7.a> yj = new Yj<>();
        this.e = yj;
        this.k = 0;
        new AtomicInteger(0);
        this.m = new LinkedHashMap();
        this.q = new HashSet();
        this.u = new HashSet();
        this.v = P6.a;
        this.w = new Object();
        this.y = false;
        this.b = c0645q7;
        this.o = t6;
        this.p = b7;
        Jg jg = new Jg(handler);
        this.d = jg;
        ExecutorC0272fs executorC0272fs = new ExecutorC0272fs(executor);
        this.c = executorC0272fs;
        this.h = new e(executorC0272fs, jg);
        this.a = new C0491lx(str);
        yj.a.k(new Yj.b<>(InterfaceC0573o7.a.h));
        A7 a7 = new A7(b7);
        this.f = a7;
        C0360i8 c0360i8 = new C0360i8(executorC0272fs);
        this.s = c0360i8;
        this.z = c0829vc;
        try {
            K6 k6B = c0645q7.b(str);
            F5 f5 = new F5(k6B, jg, executorC0272fs, new d(), s5.h);
            this.g = f5;
            this.i = s5;
            s5.m(f5);
            Em<AbstractC0968z7> em = a7.b;
            S5.a<AbstractC0968z7> aVar = s5.f;
            LiveData<AbstractC0968z7> liveData = aVar.m;
            Er<LiveData<?>, Al.a<?>> er = aVar.l;
            if (liveData != null && (aVarD = er.d(liveData)) != null) {
                aVarD.b.i(aVarD);
            }
            aVar.m = em;
            R2 r2 = new R2(5, aVar);
            Al.a<?> aVar2 = new Al.a<>(em, r2);
            Al.a<?> aVarC = er.c(em, aVar2);
            if (aVarC != null && aVarC.c != r2) {
                throw new IllegalArgumentException("This source was already added with the different observer");
            }
            if (aVarC == null && aVar.c > 0) {
                em.f(aVar2);
            }
            this.A = Qc.a(k6B);
            this.l = x();
            this.t = new C0096av.a(executorC0272fs, jg, handler, c0360i8, s5.h, Zb.a);
            b bVar = new b(str);
            this.n = bVar;
            c cVar = new c();
            synchronized (b7.b) {
                C0509mf.i("Camera is already registered: " + this, !b7.e.containsKey(this));
                b7.e.put(this, new B7.a(executorC0272fs, cVar, bVar));
            }
            c0645q7.a.b(executorC0272fs, bVar);
        } catch (C0500m6 e2) {
            throw C0505mb.o(e2);
        }
    }

    public static ArrayList F(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC0455kx abstractC0455kx = (AbstractC0455kx) it.next();
            String strV = v(abstractC0455kx);
            Class<?> cls = abstractC0455kx.getClass();
            C0414js c0414js = abstractC0455kx.m;
            InterfaceC0527mx<?> interfaceC0527mx = abstractC0455kx.f;
            Lt lt = abstractC0455kx.g;
            arrayList2.add(new M3(strV, cls, c0414js, interfaceC0527mx, lt != null ? lt.d() : null));
        }
        return arrayList2;
    }

    public static String t(int i) {
        if (i == 0) {
            return "ERROR_NONE";
        }
        if (i == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i != 4) {
            return i != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    public static String u(Sl sl) {
        StringBuilder sb = new StringBuilder("MeteringRepeating");
        sl.getClass();
        sb.append(sl.hashCode());
        return sb.toString();
    }

    public static String v(AbstractC0455kx abstractC0455kx) {
        return abstractC0455kx.f() + abstractC0455kx.hashCode();
    }

    public final Xj A(InterfaceC0288g8 interfaceC0288g8) {
        interfaceC0288g8.close();
        Xj xjA = interfaceC0288g8.a();
        r("Releasing session in state ".concat(V0.w(this.B)));
        this.m.put(interfaceC0288g8, xjA);
        C0282g2 c0282g2 = new C0282g2(this, interfaceC0288g8);
        xjA.a(new C0797ug.b(xjA, c0282g2), C0505mb.p());
        return xjA;
    }

    public final void B() {
        if (this.r != null) {
            StringBuilder sb = new StringBuilder("MeteringRepeating");
            this.r.getClass();
            sb.append(this.r.hashCode());
            String string = sb.toString();
            C0491lx c0491lx = this.a;
            LinkedHashMap linkedHashMap = c0491lx.a;
            if (linkedHashMap.containsKey(string)) {
                C0491lx.a aVar = (C0491lx.a) linkedHashMap.get(string);
                aVar.c = false;
                if (!aVar.d) {
                    linkedHashMap.remove(string);
                }
            }
            StringBuilder sb2 = new StringBuilder("MeteringRepeating");
            this.r.getClass();
            sb2.append(this.r.hashCode());
            String string2 = sb2.toString();
            LinkedHashMap linkedHashMap2 = c0491lx.a;
            if (linkedHashMap2.containsKey(string2)) {
                C0491lx.a aVar2 = (C0491lx.a) linkedHashMap2.get(string2);
                aVar2.d = false;
                if (!aVar2.c) {
                    linkedHashMap2.remove(string2);
                }
            }
            Sl sl = this.r;
            sl.getClass();
            C0622pk.a("MeteringRepeating");
            Uh uh = sl.a;
            if (uh != null) {
                uh.a();
            }
            sl.a = null;
            this.r = null;
        }
    }

    public final void C() {
        C0509mf.i(null, this.l != null);
        r("Resetting Capture Session");
        InterfaceC0288g8 interfaceC0288g8 = this.l;
        C0414js c0414jsF = interfaceC0288g8.f();
        List<W7> listD = interfaceC0288g8.d();
        InterfaceC0288g8 interfaceC0288g8X = x();
        this.l = interfaceC0288g8X;
        interfaceC0288g8X.h(c0414jsF);
        this.l.e(listD);
        A(interfaceC0288g8);
    }

    public final void D(int i) {
        E(i, null, true);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c8  */
    public final void E(int i, O3 o3, boolean z) {
        InterfaceC0573o7.a aVar;
        InterfaceC0573o7.a aVar2;
        B7.a aVarB;
        r("Transitioning camera internal state: " + V0.x(this.B) + " --> " + V0.x(i));
        this.B = i;
        switch (P5.s(i)) {
            case 0:
                aVar = InterfaceC0573o7.a.h;
                break;
            case 1:
                aVar = InterfaceC0573o7.a.c;
                break;
            case 2:
            case 6:
                aVar = InterfaceC0573o7.a.d;
                break;
            case 3:
                aVar = InterfaceC0573o7.a.e;
                break;
            case 4:
                aVar = InterfaceC0573o7.a.f;
                break;
            case 5:
                aVar = InterfaceC0573o7.a.g;
                break;
            case 7:
                aVar = InterfaceC0573o7.a.i;
                break;
            case 8:
                aVar = InterfaceC0573o7.a.j;
                break;
            default:
                throw new IllegalStateException("Unknown state: ".concat(V0.x(i)));
        }
        B7 b7 = this.p;
        synchronized (b7.b) {
            try {
                int i2 = b7.f;
                HashMap map = null;
                if (aVar == InterfaceC0573o7.a.j) {
                    B7.a aVar3 = (B7.a) b7.e.remove(this);
                    if (aVar3 != null) {
                        b7.c();
                        aVar2 = aVar3.a;
                    } else {
                        aVar2 = null;
                    }
                } else {
                    B7.a aVar4 = (B7.a) b7.e.get(this);
                    C0509mf.g("Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()", aVar4);
                    InterfaceC0573o7.a aVar5 = aVar4.a;
                    aVar4.a = aVar;
                    InterfaceC0573o7.a aVar6 = InterfaceC0573o7.a.d;
                    if (aVar == aVar6) {
                        C0509mf.i("Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()", aVar.b || aVar5 == aVar6);
                    }
                    if (aVar5 != aVar) {
                        b7.c();
                    }
                    aVar2 = aVar5;
                }
                if (aVar2 != aVar) {
                    if (((G5) b7.d).e == 2 && aVar == InterfaceC0573o7.a.f) {
                        String strA = ((G5) b7.d).a(i().c());
                        if (strA != null) {
                            aVarB = b7.b(strA);
                        } else {
                            aVarB = null;
                        }
                    } else {
                        aVarB = null;
                    }
                    if (i2 < 1 && b7.f > 0) {
                        map = new HashMap();
                        for (Map.Entry entry : b7.e.entrySet()) {
                            if (((B7.a) entry.getValue()).a == InterfaceC0573o7.a.c) {
                                map.put((InterfaceC0464l6) entry.getKey(), (B7.a) entry.getValue());
                            }
                        }
                    } else if (aVar == InterfaceC0573o7.a.c && b7.f > 0) {
                        map = new HashMap();
                        map.put(this, (B7.a) b7.e.get(this));
                    }
                    if (map != null && !z) {
                        map.remove(this);
                    }
                    if (map != null) {
                        for (B7.a aVar7 : map.values()) {
                            aVar7.getClass();
                            try {
                                Executor executor = aVar7.b;
                                B7.c cVar = aVar7.d;
                                cVar.getClass();
                                executor.execute(new V4(3, (b) cVar));
                            } catch (RejectedExecutionException e2) {
                                C0622pk.c("CameraStateRegistry", "Unable to notify camera to open.", e2);
                            }
                        }
                    }
                    if (aVarB != null) {
                        try {
                            Executor executor2 = aVarB.b;
                            B7.b bVar = aVarB.c;
                            bVar.getClass();
                            executor2.execute(new I(8, (c) bVar));
                        } catch (RejectedExecutionException e3) {
                            C0622pk.c("CameraStateRegistry", "Unable to notify camera to configure.", e3);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e.a.k(new Yj.b<>(aVar));
        this.f.a(aVar, o3);
    }

    public final void G(ArrayList arrayList) {
        Size sizeB;
        boolean zIsEmpty = this.a.b().isEmpty();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        Rational rational = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            f fVar = (f) it.next();
            if (!this.a.d(fVar.d())) {
                C0491lx c0491lx = this.a;
                String strD = fVar.d();
                C0414js c0414jsA = fVar.a();
                InterfaceC0527mx<?> interfaceC0527mxC = fVar.c();
                LinkedHashMap linkedHashMap = c0491lx.a;
                C0491lx.a aVar = (C0491lx.a) linkedHashMap.get(strD);
                if (aVar == null) {
                    aVar = new C0491lx.a(c0414jsA, interfaceC0527mxC);
                    linkedHashMap.put(strD, aVar);
                }
                aVar.c = true;
                arrayList2.add(fVar.d());
                if (fVar.e() == C0519mp.class && (sizeB = fVar.b()) != null) {
                    rational = new Rational(sizeB.getWidth(), sizeB.getHeight());
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        r("Use cases [" + TextUtils.join(", ", arrayList2) + "] now ATTACHED");
        if (zIsEmpty) {
            this.g.o(true);
            F5 f5 = this.g;
            synchronized (f5.d) {
                f5.o++;
            }
        }
        o();
        K();
        J();
        C();
        if (this.B == 4) {
            z();
        } else {
            int iS = P5.s(this.B);
            if (iS == 0 || iS == 1) {
                H(false);
            } else if (iS != 5) {
                r("open() ignored due to being in state: ".concat(V0.x(this.B)));
            } else {
                D(7);
                if (!w() && this.k == 0) {
                    C0509mf.i("Camera Device should be open if session close is not complete", this.j != null);
                    D(4);
                    z();
                }
            }
        }
        if (rational != null) {
            this.g.h.getClass();
        }
    }

    public final void H(boolean z) {
        r("Attempting to force open the camera.");
        if (this.p.d(this)) {
            y(z);
        } else {
            r("No cameras available. Waiting for available camera before opening camera.");
            D(2);
        }
    }

    public final void I(boolean z) {
        r("Attempting to open the camera.");
        if (this.n.b && this.p.d(this)) {
            y(z);
        } else {
            r("No cameras available. Waiting for available camera before opening camera.");
            D(2);
        }
    }

    public final void J() {
        C0491lx c0491lx = this.a;
        c0491lx.getClass();
        C0414js.f fVar = new C0414js.f();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : c0491lx.a.entrySet()) {
            C0491lx.a aVar = (C0491lx.a) entry.getValue();
            if (aVar.d && aVar.c) {
                String str = (String) entry.getKey();
                fVar.a(aVar.a);
                arrayList.add(str);
            }
        }
        arrayList.toString();
        C0622pk.a("UseCaseAttachState");
        boolean z = fVar.j && fVar.i;
        F5 f5 = this.g;
        if (!z) {
            f5.v = 1;
            f5.h.c = 1;
            f5.n.g = 1;
            this.l.h(f5.k());
            return;
        }
        int i = fVar.b().f.c;
        f5.v = i;
        f5.h.c = i;
        f5.n.g = i;
        fVar.a(f5.k());
        this.l.h(fVar.b());
    }

    public final void K() {
        Iterator<InterfaceC0527mx<?>> it = this.a.c().iterator();
        boolean zF = false;
        while (it.hasNext()) {
            zF |= it.next().F();
        }
        this.g.l.f(zF);
    }

    @Override // defpackage.InterfaceC0573o7, defpackage.InterfaceC0464l6
    public final InterfaceC0501m7 a() {
        return i();
    }

    @Override // defpackage.InterfaceC0573o7
    public final void b(final boolean z) {
        this.c.execute(new Runnable() { // from class: L5
            @Override // java.lang.Runnable
            public final void run() {
                O5 o5 = this.b;
                boolean z2 = z;
                o5.y = z2;
                if (z2 && o5.B == 2) {
                    o5.H(false);
                }
            }
        });
    }

    @Override // defpackage.InterfaceC0573o7
    public final void c(M6 m6) {
        if (m6 == null) {
            m6 = P6.a;
        }
        P6.a aVar = (P6.a) m6;
        InterfaceC0486ls interfaceC0486ls = (InterfaceC0486ls) ((Zn) aVar.r()).q(M6.c, null);
        this.v = aVar;
        synchronized (this.w) {
            this.x = interfaceC0486ls;
        }
    }

    @Override // defpackage.AbstractC0455kx.b
    public final void d(AbstractC0455kx abstractC0455kx) {
        abstractC0455kx.getClass();
        this.c.execute(new M5(this, v(abstractC0455kx), abstractC0455kx.m, abstractC0455kx.f, 0));
    }

    @Override // defpackage.InterfaceC0573o7
    public final boolean e() {
        return ((S5) a()).b() == 0;
    }

    @Override // defpackage.InterfaceC0573o7
    public final void f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(F(arrayList2));
        for (AbstractC0455kx abstractC0455kx : new ArrayList(arrayList2)) {
            String strV = v(abstractC0455kx);
            HashSet hashSet = this.u;
            if (hashSet.contains(strV)) {
                abstractC0455kx.u();
                hashSet.remove(strV);
            }
        }
        this.c.execute(new K5(this, arrayList3, 0));
    }

    @Override // defpackage.InterfaceC0573o7
    public final void g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        F5 f5 = this.g;
        synchronized (f5.d) {
            f5.o++;
        }
        for (AbstractC0455kx abstractC0455kx : new ArrayList(arrayList2)) {
            String strV = v(abstractC0455kx);
            HashSet hashSet = this.u;
            if (!hashSet.contains(strV)) {
                hashSet.add(strV);
                abstractC0455kx.t();
                abstractC0455kx.r();
            }
        }
        try {
            this.c.execute(new K5(this, new ArrayList(F(arrayList2)), 1));
        } catch (RejectedExecutionException unused) {
            r("Unable to attach use cases.");
            f5.i();
        }
    }

    @Override // defpackage.InterfaceC0573o7
    public final /* synthetic */ boolean h() {
        return true;
    }

    @Override // defpackage.InterfaceC0573o7
    public final InterfaceC0537n7 i() {
        return this.i;
    }

    @Override // defpackage.AbstractC0455kx.b
    public final void j(AbstractC0455kx abstractC0455kx) {
        abstractC0455kx.getClass();
        this.c.execute(new M5(this, v(abstractC0455kx), abstractC0455kx.m, abstractC0455kx.f, 1));
    }

    @Override // defpackage.InterfaceC0573o7
    public final InterfaceC0912xn<InterfaceC0573o7.a> k() {
        return this.e;
    }

    @Override // defpackage.InterfaceC0573o7
    public final R6 l() {
        return this.g;
    }

    @Override // defpackage.AbstractC0455kx.b
    public final void m(AbstractC0455kx abstractC0455kx) {
        abstractC0455kx.getClass();
        this.c.execute(new N2(this, 5, v(abstractC0455kx)));
    }

    @Override // defpackage.InterfaceC0573o7
    public final M6 n() {
        return this.v;
    }

    public final void o() {
        C0491lx c0491lx = this.a;
        C0414js c0414jsB = c0491lx.a().b();
        W7 w7 = c0414jsB.f;
        int size = Collections.unmodifiableList(w7.a).size();
        int size2 = c0414jsB.b().size();
        if (c0414jsB.b().isEmpty()) {
            return;
        }
        if (!Collections.unmodifiableList(w7.a).isEmpty()) {
            if (size2 == 1 && size == 1) {
                B();
                return;
            } else if (size >= 2) {
                B();
                return;
            } else {
                C0622pk.a("Camera2CameraImpl");
                return;
            }
        }
        if (this.r == null) {
            this.r = new Sl(this.i.b, this.z, new S2(3, this));
        }
        Sl sl = this.r;
        if (sl != null) {
            String strU = u(sl);
            Sl sl2 = this.r;
            C0414js c0414js = sl2.b;
            LinkedHashMap linkedHashMap = c0491lx.a;
            C0491lx.a aVar = (C0491lx.a) linkedHashMap.get(strU);
            if (aVar == null) {
                aVar = new C0491lx.a(c0414js, sl2.c);
                linkedHashMap.put(strU, aVar);
            }
            aVar.c = true;
            Sl sl3 = this.r;
            C0414js c0414js2 = sl3.b;
            C0491lx.a aVar2 = (C0491lx.a) linkedHashMap.get(strU);
            if (aVar2 == null) {
                aVar2 = new C0491lx.a(c0414js2, sl3.c);
                linkedHashMap.put(strU, aVar2);
            }
            aVar2.d = true;
        }
    }

    public final void p() {
        C0509mf.i("closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + V0.x(this.B) + " (error: " + t(this.k) + ")", this.B == 6 || this.B == 8 || (this.B == 7 && this.k != 0));
        int i = Build.VERSION.SDK_INT;
        if (i <= 23 || i >= 29 || this.i.l() != 2 || this.k != 0) {
            C();
        } else {
            C0216e8 c0216e8 = new C0216e8(this.A);
            this.q.add(c0216e8);
            C();
            SurfaceTexture surfaceTexture = new SurfaceTexture(0);
            surfaceTexture.setDefaultBufferSize(640, 480);
            Surface surface = new Surface(surfaceTexture);
            N2 n2 = new N2(surface, 4, surfaceTexture);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            HashSet hashSet = new HashSet();
            Hm hmL = Hm.L();
            Range<Integer> range = Lt.a;
            ArrayList arrayList = new ArrayList();
            Km kmB = Km.b();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            Uh uh = new Uh(surface);
            Nc nc = Nc.d;
            C0212e4.a aVarA = C0414js.e.a(uh);
            aVarA.e = nc;
            linkedHashSet.add(aVarA.a());
            r("Start configAndClose.");
            C0414js c0414js = new C0414js(new ArrayList(linkedHashSet), new ArrayList(arrayList2), new ArrayList(arrayList3), new ArrayList(arrayList5), new ArrayList(arrayList4), new W7(new ArrayList(hashSet), Zn.K(hmL), 1, range, new ArrayList(arrayList), false, C0381iv.a(kmB), null), null);
            CameraDevice cameraDevice = this.j;
            cameraDevice.getClass();
            c0216e8.c(c0414js, V.e(cameraDevice), this.t.a()).a(new RunnableC0785u4(this, c0216e8, uh, n2, 1), this.c);
        }
        this.l.g();
    }

    public final CameraDevice.StateCallback q() {
        ArrayList arrayList = new ArrayList(this.a.a().b().b);
        arrayList.add(this.s.f);
        arrayList.add(this.h);
        if (arrayList.isEmpty()) {
            return new C0180d7();
        }
        return arrayList.size() == 1 ? C0966z5.g(arrayList.get(0)) : new C0144c7(arrayList);
    }

    public final void r(String str) {
        toString();
        C0622pk.e(3, C0622pk.f("Camera2CameraImpl"));
    }

    public final void s() {
        C0509mf.i(null, this.B == 8 || this.B == 6);
        C0509mf.i(null, this.m.isEmpty());
        this.j = null;
        if (this.B == 6) {
            D(1);
            return;
        }
        this.b.a.c(this.n);
        D(9);
    }

    public final String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.i.a);
    }

    public final boolean w() {
        return this.m.isEmpty() && this.q.isEmpty();
    }

    public final InterfaceC0288g8 x() {
        synchronized (this.w) {
            try {
                if (this.x == null) {
                    return new C0216e8(this.A);
                }
                return new Ep(this.x, this.i, this.A, this.c, this.d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void y(boolean z) {
        e eVar = this.h;
        if (!z) {
            eVar.e.a = -1L;
        }
        eVar.a();
        r("Opening camera.");
        D(3);
        try {
            this.b.a.e(this.i.a, this.c, q());
        } catch (SecurityException e2) {
            r("Unable to open camera due to " + e2.getMessage());
            D(7);
            eVar.b();
        } catch (C0500m6 e3) {
            r("Unable to open camera due to " + e3.getMessage());
            if (e3.b != 10001) {
                return;
            }
            E(1, new O3(7, e3), true);
        }
    }

    public final void z() {
        C0509mf.i(null, this.B == 4);
        C0414js.f fVarA = this.a.a();
        if (!fVarA.j || !fVarA.i) {
            r("Unable to create capture session due to conflicting configurations");
            return;
        }
        if (!this.p.e(this.j.getId(), ((G5) this.o).a(this.j.getId()))) {
            r("Unable to create capture session in camera operating mode = " + ((G5) this.o).e);
            return;
        }
        HashMap map = new HashMap();
        Collection<C0414js> collectionB = this.a.b();
        Collection<InterfaceC0527mx<?>> collectionC = this.a.c();
        S3 s3 = Mt.a;
        ArrayList arrayList = new ArrayList(collectionC);
        for (C0414js c0414js : collectionB) {
            W9 w9 = c0414js.f.b;
            S3 s4 = Mt.a;
            if (w9.C(s4) && c0414js.b().size() != 1) {
                C0622pk.b("Camera2CameraImpl", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(c0414js.b().size())));
                break;
            }
            if (c0414js.f.b.C(s4)) {
                int i = 0;
                for (C0414js c0414js2 : collectionB) {
                    if (((InterfaceC0527mx) arrayList.get(i)).d() == InterfaceC0563nx.b.METERING_REPEATING) {
                        map.put(c0414js2.b().get(0), 1L);
                    } else if (c0414js2.f.b.C(s4)) {
                        map.put(c0414js2.b().get(0), (Long) c0414js2.f.b.j(s4));
                    }
                    i++;
                }
                break;
            }
        }
        this.l.b(map);
        InterfaceC0288g8 interfaceC0288g8 = this.l;
        C0414js c0414jsB = fVarA.b();
        CameraDevice cameraDevice = this.j;
        cameraDevice.getClass();
        Xj<Void> xjC = interfaceC0288g8.c(c0414jsB, V.e(cameraDevice), this.t.a());
        xjC.a(new C0797ug.b(xjC, new a()), this.c);
    }
}
