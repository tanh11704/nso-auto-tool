package defpackage;

/* JADX INFO: renamed from: pd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0615pd implements Zh {
    public final boolean b;

    public C0615pd(boolean z) {
        this.b = z;
    }

    @Override // defpackage.Zh
    public final boolean a() {
        return this.b;
    }

    @Override // defpackage.Zh
    public final C0374in f() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.b ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
