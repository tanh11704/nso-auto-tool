package defpackage;

/* JADX INFO: renamed from: rg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Functions.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0689rg {
    public static final d a = new d();
    public static final c b = new c();
    public static final a c = new a();
    public static final b d = new b();
    public static final e e = new e();

    /* JADX INFO: renamed from: rg$e */
    /* JADX INFO: compiled from: Functions.java */
    public static final class e implements InterfaceC0827va<Throwable> {
        @Override // defpackage.InterfaceC0827va
        public final void accept(Throwable th) {
            C0916xr.b(new Mn(th));
        }
    }

    /* JADX INFO: renamed from: rg$a */
    /* JADX INFO: compiled from: Functions.java */
    public static final class a implements InterfaceC0673r0 {
        public final String toString() {
            return "EmptyAction";
        }

        @Override // defpackage.InterfaceC0673r0
        public final void run() {
        }
    }

    /* JADX INFO: renamed from: rg$c */
    /* JADX INFO: compiled from: Functions.java */
    public static final class c implements Runnable {
        public final String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* JADX INFO: renamed from: rg$b */
    /* JADX INFO: compiled from: Functions.java */
    public static final class b implements InterfaceC0827va<Object> {
        public final String toString() {
            return "EmptyConsumer";
        }

        @Override // defpackage.InterfaceC0827va
        public final void accept(Object obj) {
        }
    }

    /* JADX INFO: renamed from: rg$d */
    /* JADX INFO: compiled from: Functions.java */
    public static final class d implements InterfaceC0224eg<Object, Object> {
        public final String toString() {
            return "IdentityFunction";
        }

        @Override // defpackage.InterfaceC0224eg, defpackage.InterfaceC0654qg
        /* JADX INFO: renamed from: apply */
        public final Object mo0apply(Object obj) {
            return obj;
        }
    }
}
