package defpackage;

/* JADX INFO: renamed from: n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0529n implements Ma.b {
    private final Ma.c<?> key;

    public AbstractC0529n(Ma.c<?> cVar) {
        Bi.e("key", cVar);
        this.key = cVar;
    }

    @Override // defpackage.Ma
    public <R> R fold(R r, InterfaceC0367ig<? super R, ? super Ma.b, ? extends R> interfaceC0367ig) {
        Bi.e("operation", interfaceC0367ig);
        return interfaceC0367ig.a(r, this);
    }

    @Override // defpackage.Ma
    public <E extends Ma.b> E get(Ma.c<E> cVar) {
        return (E) Ma.b.a.a(this, cVar);
    }

    @Override // Ma.b
    public Ma.c<?> getKey() {
        return this.key;
    }

    @Override // defpackage.Ma
    public Ma minusKey(Ma.c<?> cVar) {
        return Ma.b.a.b(this, cVar);
    }

    public Ma plus(Ma ma) {
        Bi.e("context", ma);
        Bi.e("context", ma);
        return ma == C0722sd.b ? this : (Ma) ma.fold(this, Ma.a.C0003a.b);
    }
}
