package defpackage;

/* JADX INFO: renamed from: cx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0170cx implements Ma.b, Ma.c<C0170cx> {
    public static final C0170cx b = new C0170cx();

    @Override // defpackage.Ma
    public final <R> R fold(R r, InterfaceC0367ig<? super R, ? super Ma.b, ? extends R> interfaceC0367ig) {
        return interfaceC0367ig.a(r, this);
    }

    @Override // defpackage.Ma
    public final <E extends Ma.b> E get(Ma.c<E> cVar) {
        return (E) Ma.b.a.a(this, cVar);
    }

    @Override // defpackage.Ma
    public final Ma minusKey(Ma.c<?> cVar) {
        return Ma.b.a.b(this, cVar);
    }

    @Override // Ma.b
    public final Ma.c<?> getKey() {
        return this;
    }
}
