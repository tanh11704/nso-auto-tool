package defpackage;

/* JADX INFO: compiled from: Edge.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Uc<T> implements InterfaceC0863wa<T> {
    public InterfaceC0863wa<T> a;

    @Override // defpackage.InterfaceC0863wa
    public final void accept(T t) {
        Bi.c("Listener is not set.", this.a);
        this.a.accept(t);
    }
}
