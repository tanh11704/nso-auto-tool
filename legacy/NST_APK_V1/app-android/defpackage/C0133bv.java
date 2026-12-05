package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: bv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0133bv extends Uu.a {
    public final ArrayList a;

    public C0133bv(List<Uu.a> list) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.addAll(list);
    }

    @Override // Uu.a
    public final void k(Xu xu) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Uu.a) it.next()).k(xu);
        }
    }

    @Override // Uu.a
    public final void l(Xu xu) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Uu.a) it.next()).l(xu);
        }
    }

    @Override // Uu.a
    public final void m(Uu uu) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Uu.a) it.next()).m(uu);
        }
    }

    @Override // Uu.a
    public final void n(Uu uu) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Uu.a) it.next()).n(uu);
        }
    }

    @Override // Uu.a
    public final void o(Xu xu) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Uu.a) it.next()).o(xu);
        }
    }

    @Override // Uu.a
    public final void p(Xu xu) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Uu.a) it.next()).p(xu);
        }
    }

    @Override // Uu.a
    public final void q(Uu uu) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Uu.a) it.next()).q(uu);
        }
    }

    @Override // Uu.a
    public final void r(Xu xu, Surface surface) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Uu.a) it.next()).r(xu, surface);
        }
    }

    /* JADX INFO: renamed from: bv$a */
    /* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
    public static class a extends Uu.a {
        public final CameraCaptureSession.StateCallback a;

        public a(List<CameraCaptureSession.StateCallback> list) {
            this.a = list.isEmpty() ? new H6() : list.size() == 1 ? N5.b(list.get(0)) : new G6(list);
        }

        @Override // Uu.a
        public final void k(Xu xu) {
            this.a.onActive(xu.h().a.a);
        }

        @Override // Uu.a
        public final void l(Xu xu) {
            F1.b(this.a, xu.h().a.a);
        }

        @Override // Uu.a
        public final void m(Uu uu) {
            this.a.onClosed(uu.h().a.a);
        }

        @Override // Uu.a
        public final void n(Uu uu) {
            this.a.onConfigureFailed(uu.h().a.a);
        }

        @Override // Uu.a
        public final void o(Xu xu) {
            this.a.onConfigured(xu.h().a.a);
        }

        @Override // Uu.a
        public final void p(Xu xu) {
            this.a.onReady(xu.h().a.a);
        }

        @Override // Uu.a
        public final void r(Xu xu, Surface surface) {
            D1.a(this.a, xu.h().a.a, surface);
        }

        @Override // Uu.a
        public final void q(Uu uu) {
        }
    }
}
