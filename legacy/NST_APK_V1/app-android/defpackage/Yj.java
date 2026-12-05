package defpackage;

import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: LiveDataObservable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Yj<T> implements InterfaceC0912xn<T> {
    public final Em<b<T>> a = new Em<>();
    public final HashMap b = new HashMap();

    /* JADX INFO: compiled from: LiveDataObservable.java */
    public static final class a<T> implements Gn<b<T>> {
        public final AtomicBoolean b = new AtomicBoolean(true);
        public final InterfaceC0912xn.a<? super T> c;
        public final Executor d;

        public a(Executor executor, C0770tp c0770tp) {
            this.d = executor;
            this.c = c0770tp;
        }

        @Override // defpackage.Gn
        public final void a(Object obj) {
            this.d.execute(new RunnableC0459l1(this, 13, (b) obj));
        }
    }

    /* JADX INFO: compiled from: LiveDataObservable.java */
    public static final class b<T> {
        public final T a;
        public final Throwable b = null;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Object obj) {
            this.a = obj;
        }

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder("[Result: <");
            Throwable th = this.b;
            if (th == null) {
                str = "Value: " + this.a;
            } else {
                str = "Error: " + th;
            }
            return Yt.d(sb, str, ">]");
        }
    }
}
