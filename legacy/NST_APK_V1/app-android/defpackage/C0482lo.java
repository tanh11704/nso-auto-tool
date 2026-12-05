package defpackage;

/* JADX INFO: renamed from: lo, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PackageReference.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0482lo implements V8 {
    public final Class<?> a;

    public C0482lo(Class cls) {
        Bi.e("jClass", cls);
        this.a = cls;
    }

    @Override // defpackage.V8
    public final Class<?> a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0482lo) {
            if (Bi.a(this.a, ((C0482lo) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
