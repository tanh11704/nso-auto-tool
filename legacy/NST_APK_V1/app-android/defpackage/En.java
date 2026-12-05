package defpackage;

/* JADX INFO: compiled from: ObservableProperty.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class En<V> {
    public V a;

    public En(V v) {
        this.a = v;
    }

    public abstract void a(InterfaceC0513mj<?> interfaceC0513mj, V v, V v2);

    public final Object b(InterfaceC0513mj interfaceC0513mj) {
        Bi.e("property", interfaceC0513mj);
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(InterfaceC0513mj interfaceC0513mj, Object obj) {
        Bi.e("property", interfaceC0513mj);
        V v = this.a;
        this.a = obj;
        a(interfaceC0513mj, v, obj);
    }
}
