package androidx.camera.lifecycle;

import defpackage.AbstractC0455kx;
import defpackage.C0151ce;
import defpackage.C0235er;
import defpackage.C0607p5;
import defpackage.C0932y7;
import defpackage.Cj;
import defpackage.F7;
import defpackage.G5;
import defpackage.I7;
import defpackage.InterfaceC0215e7;
import defpackage.InterfaceC0429k7;
import defpackage.InterfaceC0465l7;
import defpackage.InterfaceC0563nx;
import defpackage.InterfaceC0573o7;
import defpackage.Pv;
import defpackage.T6;
import defpackage.Th;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: ProcessCameraProvider.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class b {
    public static final b f = new b();
    public C0607p5.d b;
    public I7 e;
    public final Object a = new Object();
    public final Th.c c = Th.c.c;
    public final LifecycleCameraRepository d = new LifecycleCameraRepository();

    public final void a(Cj cj, C0932y7 c0932y7, AbstractC0455kx... abstractC0455kxArr) {
        int i;
        LifecycleCamera lifecycleCameraB;
        I7 i7 = this.e;
        if (i7 == null) {
            i = 0;
        } else {
            InterfaceC0429k7 interfaceC0429k7 = i7.f;
            if (interfaceC0429k7 == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            i = interfaceC0429k7.d().e;
        }
        if (i == 2) {
            throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
        }
        b(1);
        List listEmptyList = Collections.emptyList();
        Pv.a();
        LinkedHashSet linkedHashSet = new LinkedHashSet(c0932y7.a);
        for (AbstractC0455kx abstractC0455kx : abstractC0455kxArr) {
            C0932y7 c0932y7F = abstractC0455kx.f.f();
            if (c0932y7F != null) {
                Iterator<InterfaceC0465l7> it = c0932y7F.a.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(it.next());
                }
            }
        }
        LinkedHashSet<InterfaceC0573o7> linkedHashSetA = new C0932y7(linkedHashSet).a(this.e.a.a());
        if (linkedHashSetA.isEmpty()) {
            throw new IllegalArgumentException("Provided camera selector unable to resolve a camera for the given use case");
        }
        F7.b bVar = new F7.b(linkedHashSetA);
        LifecycleCameraRepository lifecycleCameraRepository = this.d;
        synchronized (lifecycleCameraRepository.a) {
            lifecycleCameraB = (LifecycleCamera) lifecycleCameraRepository.b.get(new a(cj, bVar));
        }
        Collection<LifecycleCamera> collectionD = this.d.d();
        for (AbstractC0455kx abstractC0455kx2 : abstractC0455kxArr) {
            for (LifecycleCamera lifecycleCamera : collectionD) {
                if (lifecycleCamera.p(abstractC0455kx2) && lifecycleCamera != lifecycleCameraB) {
                    throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", abstractC0455kx2));
                }
            }
        }
        if (lifecycleCameraB == null) {
            LifecycleCameraRepository lifecycleCameraRepository2 = this.d;
            InterfaceC0429k7 interfaceC0429k8 = this.e.f;
            if (interfaceC0429k8 == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            G5 g5D = interfaceC0429k8.d();
            I7 i8 = this.e;
            InterfaceC0215e7 interfaceC0215e7 = i8.g;
            if (interfaceC0215e7 == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            InterfaceC0563nx interfaceC0563nx = i8.h;
            if (interfaceC0563nx == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            lifecycleCameraB = lifecycleCameraRepository2.b(cj, new F7(linkedHashSetA, g5D, interfaceC0215e7, interfaceC0563nx));
        }
        for (InterfaceC0465l7 interfaceC0465l7 : c0932y7.a) {
            if (interfaceC0465l7.a() != InterfaceC0465l7.a) {
                C0151ce.a(interfaceC0465l7.a());
                C0235er c0235er = lifecycleCameraB.c.q;
            }
        }
        lifecycleCameraB.c(null);
        if (abstractC0455kxArr.length == 0) {
            return;
        }
        LifecycleCameraRepository lifecycleCameraRepository3 = this.d;
        List listAsList = Arrays.asList(abstractC0455kxArr);
        InterfaceC0429k7 interfaceC0429k9 = this.e.f;
        if (interfaceC0429k9 == null) {
            throw new IllegalStateException("CameraX not initialized yet.");
        }
        lifecycleCameraRepository3.a(lifecycleCameraB, listEmptyList, listAsList, interfaceC0429k9.d());
    }

    public final void b(int i) {
        I7 i7 = this.e;
        if (i7 == null) {
            return;
        }
        InterfaceC0429k7 interfaceC0429k7 = i7.f;
        if (interfaceC0429k7 == null) {
            throw new IllegalStateException("CameraX not initialized yet.");
        }
        G5 g5D = interfaceC0429k7.d();
        if (i != g5D.e) {
            Iterator it = g5D.a.iterator();
            while (it.hasNext()) {
                ((T6.a) it.next()).a(g5D.e, i);
            }
        }
        if (g5D.e == 2 && i != 2) {
            g5D.c.clear();
        }
        g5D.e = i;
    }

    public final void c() {
        Pv.a();
        b(0);
        LifecycleCameraRepository lifecycleCameraRepository = this.d;
        synchronized (lifecycleCameraRepository.a) {
            try {
                Iterator it = lifecycleCameraRepository.b.keySet().iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = (LifecycleCamera) lifecycleCameraRepository.b.get((LifecycleCameraRepository.a) it.next());
                    lifecycleCamera.r();
                    lifecycleCameraRepository.h(lifecycleCamera.m());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
