package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Wr {
    public static final Sr a = C0916xr.a(new h());
    public static final Sr b = C0916xr.a(new b());
    public static final Sr c = C0916xr.a(new c());

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class a {
        public static final R9 a = new R9();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class b implements Callable<Sr> {
        @Override // java.util.concurrent.Callable
        public final Sr call() {
            return a.a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class c implements Callable<Sr> {
        @Override // java.util.concurrent.Callable
        public final Sr call() {
            return d.a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class d {
        public static final Ii a = new Ii();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class e {
        public static final C0082an a = new C0082an();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class f implements Callable<Sr> {
        @Override // java.util.concurrent.Callable
        public final Sr call() {
            return e.a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class g {
        public static final Ys a = new Ys();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class h implements Callable<Sr> {
        @Override // java.util.concurrent.Callable
        public final Sr call() {
            return g.a;
        }
    }

    static {
        int i = C0705rw.a;
        C0916xr.a(new f());
    }
}
