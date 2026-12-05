package defpackage;

import androidx.activity.result.a;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: uf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Fragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0796uf extends ComponentCallbacksC0760tf.e {
    public final /* synthetic */ InterfaceC0654qg a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ K0 c;
    public final /* synthetic */ J0 d;
    public final /* synthetic */ ComponentCallbacksC0760tf e;

    public C0796uf(ComponentCallbacksC0760tf componentCallbacksC0760tf, ComponentCallbacksC0760tf.b bVar, AtomicReference atomicReference, K0 k0, J0 j0) {
        this.e = componentCallbacksC0760tf;
        this.a = bVar;
        this.b = atomicReference;
        this.c = k0;
        this.d = j0;
    }

    @Override // defpackage.ComponentCallbacksC0760tf.e
    public final void a() {
        StringBuilder sb = new StringBuilder("fragment_");
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.e;
        sb.append(componentCallbacksC0760tf.f);
        sb.append("_rq#");
        sb.append(componentCallbacksC0760tf.U.getAndIncrement());
        this.b.set(((a) this.a.mo0apply(null)).c(sb.toString(), componentCallbacksC0760tf, this.c, this.d));
    }
}
