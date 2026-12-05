package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: e8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSession.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0216e8 implements InterfaceC0288g8 {
    public C0096av e;
    public Uu f;
    public C0414js g;
    public int l;
    public C0607p5.d m;
    public C0607p5.a<Void> n;
    public final Qc r;
    public final Object a = new Object();
    public final ArrayList b = new ArrayList();
    public final a c = new a();
    public Zn h = Zn.G;
    public C0323h7 i = new C0323h7(new AbstractC0287g7[0]);
    public final HashMap j = new HashMap();
    public List<Eb> k = Collections.emptyList();
    public Map<Eb, Long> o = new HashMap();
    public final Ct p = new Ct();
    public final C0562nw q = new C0562nw();
    public final c d = new c();

    /* JADX INFO: renamed from: e8$b */
    /* JADX INFO: compiled from: CaptureSession.java */
    public class b implements InterfaceC0725sg<Void> {
        public b() {
        }

        @Override // defpackage.InterfaceC0725sg
        public final void a(Throwable th) {
            synchronized (C0216e8.this.a) {
                try {
                    C0216e8.this.e.a.stop();
                    int iS = P5.s(C0216e8.this.l);
                    if ((iS == 3 || iS == 5 || iS == 6) && !(th instanceof CancellationException)) {
                        C0622pk.h("CaptureSession", "Opening session with fail ".concat(V0.y(C0216e8.this.l)), th);
                        C0216e8.this.j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // defpackage.InterfaceC0725sg
        public final /* bridge */ /* synthetic */ void onSuccess(Void r1) {
        }
    }

    /* JADX INFO: renamed from: e8$c */
    /* JADX INFO: compiled from: CaptureSession.java */
    public final class c extends Uu.a {
        public c() {
        }

        @Override // Uu.a
        public final void n(Uu uu) {
            synchronized (C0216e8.this.a) {
                try {
                    switch (P5.s(C0216e8.this.l)) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                            throw new IllegalStateException("onConfigureFailed() should not be possible in state: ".concat(V0.y(C0216e8.this.l)));
                        case 3:
                        case 5:
                        case 6:
                            C0216e8.this.j();
                            break;
                        case 7:
                            C0622pk.a("CaptureSession");
                            break;
                    }
                    C0622pk.b("CaptureSession", "CameraCaptureSession.onConfigureFailed() ".concat(V0.y(C0216e8.this.l)));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Uu.a
        public final void o(Xu xu) {
            synchronized (C0216e8.this.a) {
                try {
                    switch (P5.s(C0216e8.this.l)) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                            throw new IllegalStateException("onConfigured() should not be possible in state: ".concat(V0.y(C0216e8.this.l)));
                        case 3:
                            C0216e8 c0216e8 = C0216e8.this;
                            c0216e8.l = 5;
                            c0216e8.f = xu;
                            if (c0216e8.g != null) {
                                C0323h7 c0323h7 = c0216e8.i;
                                c0323h7.getClass();
                                List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(c0323h7.a));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = listUnmodifiableList.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((AbstractC0287g7) it.next());
                                }
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    ((AbstractC0287g7) it2.next()).getClass();
                                }
                                if (!arrayList2.isEmpty()) {
                                    C0216e8 c0216e9 = C0216e8.this;
                                    c0216e9.m(c0216e9.q(arrayList2));
                                }
                            }
                            C0622pk.a("CaptureSession");
                            C0216e8 c0216e10 = C0216e8.this;
                            c0216e10.n(c0216e10.g);
                            C0216e8 c0216e11 = C0216e8.this;
                            ArrayList arrayList3 = c0216e11.b;
                            if (!arrayList3.isEmpty()) {
                                try {
                                    c0216e11.m(arrayList3);
                                    arrayList3.clear();
                                } catch (Throwable th) {
                                    arrayList3.clear();
                                    throw th;
                                }
                            }
                            int i = C0216e8.this.l;
                            C0622pk.a("CaptureSession");
                            break;
                        case 5:
                            C0216e8.this.f = xu;
                            int i2 = C0216e8.this.l;
                            C0622pk.a("CaptureSession");
                            break;
                        case 6:
                            xu.close();
                            int i3 = C0216e8.this.l;
                            C0622pk.a("CaptureSession");
                            break;
                        default:
                            int i4 = C0216e8.this.l;
                            C0622pk.a("CaptureSession");
                            break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
                throw th2;
            }
        }

        @Override // Uu.a
        public final void p(Xu xu) {
            synchronized (C0216e8.this.a) {
                try {
                    if (P5.s(C0216e8.this.l) == 0) {
                        throw new IllegalStateException("onReady() should not be possible in state: ".concat(V0.y(C0216e8.this.l)));
                    }
                    int i = C0216e8.this.l;
                    C0622pk.a("CaptureSession");
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Uu.a
        public final void q(Uu uu) {
            synchronized (C0216e8.this.a) {
                try {
                    if (C0216e8.this.l == 1) {
                        throw new IllegalStateException("onSessionFinished() should not be possible in state: ".concat(V0.y(C0216e8.this.l)));
                    }
                    C0622pk.a("CaptureSession");
                    C0216e8.this.j();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public C0216e8(Qc qc) {
        this.l = 1;
        this.l = 2;
        this.r = qc;
    }

    public static T5 i(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        CameraCaptureSession.CaptureCallback captureCallbackD;
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0572o6 abstractC0572o6 = (AbstractC0572o6) it.next();
            if (abstractC0572o6 == null) {
                captureCallbackD = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                V7.a(abstractC0572o6, arrayList2);
                captureCallbackD = arrayList2.size() == 1 ? C0966z5.d(arrayList2.get(0)) : new T5(arrayList2);
            }
            arrayList.add(captureCallbackD);
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return new T5(arrayList);
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0089ao c0089ao = (C0089ao) it.next();
            if (!arrayList2.contains(c0089ao.a.a())) {
                arrayList2.add(c0089ao.a.a());
                arrayList3.add(c0089ao);
            }
        }
        return arrayList3;
    }

    public static Hm o(ArrayList arrayList) {
        Hm hmL = Hm.L();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            W9 w9 = ((W7) it.next()).b;
            for (W9.a<?> aVar : w9.w()) {
                Object objJ = null;
                Object objQ = w9.q(aVar, null);
                if (hmL.E.containsKey(aVar)) {
                    try {
                        objJ = hmL.j(aVar);
                    } catch (IllegalArgumentException unused) {
                    }
                    if (objJ != objQ && (objJ == null || !objJ.equals(objQ))) {
                        aVar.b();
                        V0.u(objQ);
                        V0.u(objJ);
                        C0622pk.a("CaptureSession");
                    }
                } else {
                    hmL.O(aVar, objQ);
                }
            }
        }
        return hmL;
    }

    @Override // defpackage.InterfaceC0288g8
    public final Xj a() {
        synchronized (this.a) {
            try {
                switch (P5.s(this.l)) {
                    case 0:
                        throw new IllegalStateException("release() should not be possible in state: ".concat(V0.y(this.l)));
                    case 2:
                        C0509mf.g("The Opener shouldn't null in state:".concat(V0.y(this.l)), this.e);
                        this.e.a.stop();
                    case 1:
                        this.l = 8;
                        return Th.c.c;
                    case 4:
                    case 5:
                        Uu uu = this.f;
                        if (uu != null) {
                            uu.close();
                            break;
                        }
                    case 3:
                        C0323h7 c0323h7 = this.i;
                        c0323h7.getClass();
                        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(c0323h7.a));
                        ArrayList arrayList = new ArrayList();
                        Iterator it = listUnmodifiableList.iterator();
                        while (it.hasNext()) {
                            arrayList.add((AbstractC0287g7) it.next());
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((AbstractC0287g7) it2.next()).getClass();
                        }
                        this.l = 7;
                        C0509mf.g("The Opener shouldn't null in state:" + V0.y(this.l), this.e);
                        if (this.e.a.stop()) {
                            j();
                            return Th.c.c;
                        }
                    case 6:
                        if (this.m == null) {
                            this.m = C0607p5.a(new S2(9, this));
                        }
                        return this.m;
                    default:
                        return Th.c.c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC0288g8
    public final void b(HashMap map) {
        synchronized (this.a) {
            this.o = map;
        }
    }

    @Override // defpackage.InterfaceC0288g8
    public final Xj<Void> c(C0414js c0414js, CameraDevice cameraDevice, C0096av c0096av) {
        synchronized (this.a) {
            try {
                if (P5.s(this.l) != 1) {
                    C0622pk.b("CaptureSession", "Open not allowed in state: ".concat(V0.y(this.l)));
                    return new Th.a(new IllegalStateException("open() should not allow the state: ".concat(V0.y(this.l))));
                }
                this.l = 3;
                ArrayList arrayList = new ArrayList(c0414js.b());
                this.k = arrayList;
                this.e = c0096av;
                C0761tg c0761tgB = C0761tg.b(c0096av.a.c(arrayList));
                C0181d8 c0181d8 = new C0181d8(this, c0414js, cameraDevice, 0);
                Executor executor = ((Xu) this.e.a).d;
                c0761tgB.getClass();
                RunnableC0753t8 runnableC0753t8F = C0797ug.f(c0761tgB, c0181d8, executor);
                b bVar = new b();
                runnableC0753t8F.a(new C0797ug.b(runnableC0753t8F, bVar), ((Xu) this.e.a).d);
                return C0797ug.d(runnableC0753t8F);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC0288g8
    public final void close() {
        synchronized (this.a) {
            int iS = P5.s(this.l);
            if (iS == 0) {
                throw new IllegalStateException("close() should not be possible in state: ".concat(V0.y(this.l)));
            }
            if (iS == 1) {
                this.l = 8;
            } else if (iS == 2) {
                C0509mf.g("The Opener shouldn't null in state:".concat(V0.y(this.l)), this.e);
                this.e.a.stop();
                this.l = 8;
            } else if (iS == 3) {
                C0509mf.g("The Opener shouldn't null in state:" + V0.y(this.l), this.e);
                this.e.a.stop();
                this.l = 6;
                this.g = null;
            } else if (iS == 4) {
                if (this.g != null) {
                    C0323h7 c0323h7 = this.i;
                    c0323h7.getClass();
                    List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(c0323h7.a));
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listUnmodifiableList.iterator();
                    while (it.hasNext()) {
                        arrayList.add((AbstractC0287g7) it.next());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((AbstractC0287g7) it2.next()).getClass();
                    }
                    if (!arrayList2.isEmpty()) {
                        try {
                            e(q(arrayList2));
                        } catch (IllegalStateException e) {
                            C0622pk.c("CaptureSession", "Unable to issue the request before close the capture session", e);
                        }
                    }
                }
                C0509mf.g("The Opener shouldn't null in state:" + V0.y(this.l), this.e);
                this.e.a.stop();
                this.l = 6;
                this.g = null;
            }
        }
    }

    @Override // defpackage.InterfaceC0288g8
    public final List<W7> d() {
        List<W7> listUnmodifiableList;
        synchronized (this.a) {
            listUnmodifiableList = Collections.unmodifiableList(this.b);
        }
        return listUnmodifiableList;
    }

    @Override // defpackage.InterfaceC0288g8
    public final void e(List<W7> list) {
        synchronized (this.a) {
            try {
                switch (P5.s(this.l)) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: ".concat(V0.y(this.l)));
                    case 1:
                    case 2:
                    case 3:
                        this.b.addAll(list);
                        break;
                    case 4:
                        this.b.addAll(list);
                        ArrayList arrayList = this.b;
                        if (!arrayList.isEmpty()) {
                            try {
                                m(arrayList);
                                arrayList.clear();
                            } catch (Throwable th) {
                                arrayList.clear();
                                throw th;
                            }
                        }
                        break;
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                    default:
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.InterfaceC0288g8
    public final C0414js f() {
        C0414js c0414js;
        synchronized (this.a) {
            c0414js = this.g;
        }
        return c0414js;
    }

    @Override // defpackage.InterfaceC0288g8
    public final void g() {
        ArrayList arrayList;
        synchronized (this.a) {
            try {
                if (this.b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.b);
                    this.b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Iterator<AbstractC0572o6> it2 = ((W7) it.next()).e.iterator();
                while (it2.hasNext()) {
                    it2.next().a();
                }
            }
        }
    }

    @Override // defpackage.InterfaceC0288g8
    public final void h(C0414js c0414js) {
        synchronized (this.a) {
            try {
                switch (P5.s(this.l)) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: ".concat(V0.y(this.l)));
                    case 1:
                    case 2:
                    case 3:
                        this.g = c0414js;
                        break;
                    case 4:
                        this.g = c0414js;
                        if (c0414js == null) {
                            return;
                        }
                        if (!this.j.keySet().containsAll(c0414js.b())) {
                            C0622pk.b("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            C0622pk.a("CaptureSession");
                            n(this.g);
                        }
                        break;
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        if (this.l == 8) {
            C0622pk.a("CaptureSession");
            return;
        }
        this.l = 8;
        this.f = null;
        C0607p5.a<Void> aVar = this.n;
        if (aVar != null) {
            aVar.a(null);
            this.n = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0095  */
    public final C0089ao k(C0414js.e eVar, Map<Eb, Surface> map, String str) {
        long jLongValue;
        Surface surface = map.get(eVar.e());
        C0509mf.g("Surface in OutputConfig not found in configuredSurfaceMap.", surface);
        C0089ao c0089ao = new C0089ao(eVar.f(), surface);
        C0089ao.a aVar = c0089ao.a;
        if (str != null) {
            aVar.h(str);
        } else {
            aVar.h(eVar.c());
        }
        if (!eVar.d().isEmpty()) {
            aVar.f();
            Iterator<Eb> it = eVar.d().iterator();
            while (it.hasNext()) {
                Surface surface2 = map.get(it.next());
                C0509mf.g("Surface in OutputConfig not found in configuredSurfaceMap.", surface2);
                aVar.c(surface2);
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            Qc qc = this.r;
            qc.getClass();
            C0509mf.i("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", i >= 33);
            DynamicRangeProfiles dynamicRangeProfilesB = qc.a.b();
            if (dynamicRangeProfilesB == null) {
                jLongValue = 1;
            } else {
                Nc ncB = eVar.b();
                Long lA = Oc.a(ncB, dynamicRangeProfilesB);
                if (lA == null) {
                    C0622pk.b("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + ncB);
                    jLongValue = 1;
                } else {
                    jLongValue = lA.longValue();
                }
            }
        } else {
            jLongValue = 1;
        }
        aVar.d(jLongValue);
        return c0089ao;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(List list) {
        InterfaceC0751t6 interfaceC0751t6;
        synchronized (this.a) {
            try {
                if (this.l != 5) {
                    C0622pk.a("CaptureSession");
                    return;
                }
                if (list.isEmpty()) {
                    return;
                }
                try {
                    C0536n6 c0536n6 = new C0536n6();
                    ArrayList arrayList = new ArrayList();
                    C0622pk.a("CaptureSession");
                    Iterator it = list.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        W7 w7 = (W7) it.next();
                        if (!Collections.unmodifiableList(w7.a).isEmpty()) {
                            Iterator it2 = Collections.unmodifiableList(w7.a).iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    if (w7.c == 2) {
                                        z = true;
                                    }
                                    W7.a aVar = new W7.a(w7);
                                    if (w7.c == 5 && (interfaceC0751t6 = w7.h) != null) {
                                        aVar.h = interfaceC0751t6;
                                    }
                                    C0414js c0414js = this.g;
                                    if (c0414js != null) {
                                        aVar.c(c0414js.f.b);
                                    }
                                    aVar.c(this.h);
                                    aVar.c(w7.b);
                                    CaptureRequest captureRequestB = C0108b6.b(aVar.d(), this.f.i(), this.j);
                                    if (captureRequestB != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator<AbstractC0572o6> it3 = w7.e.iterator();
                                        while (it3.hasNext()) {
                                            V7.a(it3.next(), arrayList2);
                                        }
                                        c0536n6.a(captureRequestB, arrayList2);
                                        arrayList.add(captureRequestB);
                                        break;
                                    }
                                    C0622pk.a("CaptureSession");
                                    return;
                                }
                                Eb eb = (Eb) it2.next();
                                if (!this.j.containsKey(eb)) {
                                    V0.u(eb);
                                    C0622pk.a("CaptureSession");
                                    break;
                                }
                            }
                        } else {
                            C0622pk.a("CaptureSession");
                        }
                    }
                    if (arrayList.isEmpty()) {
                        C0622pk.a("CaptureSession");
                        return;
                    }
                    if (this.p.a(arrayList, z)) {
                        this.f.b();
                        c0536n6.b = new R2(9, this);
                    }
                    if (this.q.b(arrayList, z)) {
                        c0536n6.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new C0252f8(this)));
                    }
                    this.f.f(arrayList, c0536n6);
                } catch (CameraAccessException e) {
                    C0622pk.b("CaptureSession", "Unable to access camera: " + e.getMessage());
                    Thread.dumpStack();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(C0414js c0414js) {
        synchronized (this.a) {
            try {
                if (c0414js == null) {
                    C0622pk.a("CaptureSession");
                    return;
                }
                if (this.l != 5) {
                    C0622pk.a("CaptureSession");
                    return;
                }
                W7 w7 = c0414js.f;
                if (Collections.unmodifiableList(w7.a).isEmpty()) {
                    C0622pk.a("CaptureSession");
                    try {
                        this.f.b();
                    } catch (CameraAccessException e) {
                        C0622pk.b("CaptureSession", "Unable to access camera: " + e.getMessage());
                        Thread.dumpStack();
                    }
                    return;
                }
                try {
                    C0622pk.a("CaptureSession");
                    W7.a aVar = new W7.a(w7);
                    C0323h7 c0323h7 = this.i;
                    c0323h7.getClass();
                    List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(c0323h7.a));
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listUnmodifiableList.iterator();
                    while (it.hasNext()) {
                        arrayList.add((AbstractC0287g7) it.next());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((AbstractC0287g7) it2.next()).getClass();
                    }
                    Hm hmO = o(arrayList2);
                    this.h = hmO;
                    aVar.c(hmO);
                    CaptureRequest captureRequestB = C0108b6.b(aVar.d(), this.f.i(), this.j);
                    if (captureRequestB == null) {
                        C0622pk.a("CaptureSession");
                        return;
                    } else {
                        this.f.j(captureRequestB, i(w7.e, this.c));
                        return;
                    }
                } catch (CameraAccessException e2) {
                    C0622pk.b("CaptureSession", "Unable to access camera: " + e2.getMessage());
                    Thread.dumpStack();
                    return;
                }
                throw th;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Xj<Void> p(List<Surface> list, C0414js c0414js, CameraDevice cameraDevice) {
        InputConfiguration inputConfiguration;
        synchronized (this.a) {
            try {
                int iS = P5.s(this.l);
                if (iS != 0 && iS != 1) {
                    if (iS == 2) {
                        this.j.clear();
                        for (int i = 0; i < list.size(); i++) {
                            this.j.put(this.k.get(i), list.get(i));
                        }
                        this.l = 4;
                        C0622pk.a("CaptureSession");
                        C0133bv c0133bv = new C0133bv(Arrays.asList(this.d, new C0133bv.a(c0414js.c)));
                        W9 w9 = c0414js.f.b;
                        C0322h6 c0322h6 = new C0322h6(w9);
                        C0323h7 c0323h7 = (C0323h7) w9.q(C0322h6.K, new C0323h7(new AbstractC0287g7[0]));
                        this.i = c0323h7;
                        c0323h7.getClass();
                        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(c0323h7.a));
                        ArrayList arrayList = new ArrayList();
                        Iterator it = listUnmodifiableList.iterator();
                        while (it.hasNext()) {
                            arrayList.add((AbstractC0287g7) it.next());
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((AbstractC0287g7) it2.next()).getClass();
                        }
                        W7.a aVar = new W7.a(c0414js.f);
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            aVar.c(((W7) it3.next()).b);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        CaptureRequest captureRequestBuild = null;
                        String str = (String) c0322h6.E.q(C0322h6.M, null);
                        for (C0414js.e eVar : c0414js.a) {
                            C0089ao c0089aoK = k(eVar, this.j, str);
                            if (this.o.containsKey(eVar.e())) {
                                c0089aoK.a.b(this.o.get(eVar.e()).longValue());
                            }
                            arrayList3.add(c0089aoK);
                        }
                        ArrayList arrayListL = l(arrayList3);
                        Xu xu = (Xu) this.e.a;
                        xu.f = c0133bv;
                        C0450ks c0450ks = new C0450ks(arrayListL, xu.d, new Yu(xu));
                        if (c0414js.f.c == 5 && (inputConfiguration = c0414js.g) != null) {
                            c0450ks.a.h(C0298gi.a(inputConfiguration));
                        }
                        try {
                            W7 w7D = aVar.d();
                            if (cameraDevice != null) {
                                CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(w7D.c);
                                C0108b6.a(builderCreateCaptureRequest, (Zn) w7D.b);
                                captureRequestBuild = builderCreateCaptureRequest.build();
                            }
                            if (captureRequestBuild != null) {
                                c0450ks.a.g(captureRequestBuild);
                            }
                            return this.e.a.d(cameraDevice, c0450ks, this.k);
                        } catch (CameraAccessException e) {
                            return new Th.a(e);
                        }
                    }
                    if (iS != 4) {
                        return new Th.a(new CancellationException("openCaptureSession() not execute in state: ".concat(V0.y(this.l))));
                    }
                }
                return new Th.a(new IllegalStateException("openCaptureSession() should not be possible in state: ".concat(V0.y(this.l))));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ArrayList q(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            W7 w7 = (W7) it.next();
            HashSet hashSet = new HashSet();
            Hm.L();
            Range<Integer> range = Lt.a;
            ArrayList arrayList3 = new ArrayList();
            Km.b();
            hashSet.addAll(w7.a);
            Hm hmM = Hm.M(w7.b);
            Range<Integer> range2 = w7.d;
            arrayList3.addAll(w7.e);
            Km kmC = Km.c(w7.g);
            Iterator it2 = Collections.unmodifiableList(this.g.f.a).iterator();
            while (it2.hasNext()) {
                hashSet.add((Eb) it2.next());
            }
            arrayList2.add(new W7(new ArrayList(hashSet), Zn.K(hmM), 1, range2, new ArrayList(arrayList3), w7.f, C0381iv.a(kmC), null));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: e8$a */
    /* JADX INFO: compiled from: CaptureSession.java */
    public class a extends CameraCaptureSession.CaptureCallback {
        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        }
    }
}
