package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Pi extends H9 implements InterfaceC0937yc, Zh {
    public Qi e;

    @Override // defpackage.Zh
    public final boolean a() {
        return true;
    }

    @Override // defpackage.InterfaceC0937yc
    public final void c() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Qi qi = this.e;
        if (qi == null) {
            Bi.h("job");
            throw null;
        }
        while (true) {
            Object objP = qi.p();
            if (!(objP instanceof Pi)) {
                if (!(objP instanceof Zh) || ((Zh) objP).f() == null) {
                    return;
                }
                m();
                return;
            }
            if (objP != this) {
                return;
            }
            C0615pd c0615pd = C0505mb.n;
            do {
                atomicReferenceFieldUpdater = Qi.b;
                if (atomicReferenceFieldUpdater.compareAndSet(qi, objP, c0615pd)) {
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(qi) == objP);
        }
    }

    @Override // defpackage.Zh
    public final C0374in f() {
        return null;
    }

    @Override // defpackage.C0478lk
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('@');
        sb.append(C0505mb.u(this));
        sb.append("[job@");
        Qi qi = this.e;
        if (qi == null) {
            Bi.h("job");
            throw null;
        }
        sb.append(C0505mb.u(qi));
        sb.append(']');
        return sb.toString();
    }
}
