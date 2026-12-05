package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: vf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Fragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0832vf extends N0<Object> {
    public final /* synthetic */ AtomicReference a;

    public C0832vf(AtomicReference atomicReference) {
        this.a = atomicReference;
    }

    @Override // defpackage.N0
    public final void a(Object obj) {
        N0 n0 = (N0) this.a.get();
        if (n0 == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        n0.a(obj);
    }
}
