package defpackage;

/* JADX INFO: renamed from: xb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0900xb extends Tr {
    public static final C0900xb d = new C0900xb();

    public C0900xb() {
        super(C0740sv.b, C0740sv.c, C0740sv.d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.Na
    public final String toString() {
        return "Dispatchers.Default";
    }
}
