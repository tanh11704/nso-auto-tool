package defpackage;

/* JADX INFO: renamed from: ax, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Unconfined.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0098ax extends Na {
    public static final /* synthetic */ int c = 0;

    static {
        new C0098ax();
    }

    @Override // defpackage.Na
    public final void J(Ma ma, Runnable runnable) {
        if (((hz) ma.get(hz.b)) == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // defpackage.Na
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
