package defpackage;

import Ma.b;

/* JADX INFO: renamed from: o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0565o<B extends Ma.b, E extends B> implements Ma.c<E> {
    public final Uf<Ma.b, E> b;
    public final Ma.c<?> c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [Ma$c<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [Uf<? super Ma$b, ? extends E extends B>, Uf<Ma$b, E extends B>] */
    public AbstractC0565o(Ma.c<B> cVar, Uf<? super Ma.b, ? extends E> uf) {
        Bi.e("baseKey", cVar);
        this.b = uf;
        this.c = cVar instanceof AbstractC0565o ? (Ma.c<B>) ((AbstractC0565o) cVar).c : cVar;
    }
}
