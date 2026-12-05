package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: ug, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0797ug {
    public static final a a = new a();

    /* JADX INFO: renamed from: ug$b */
    /* JADX INFO: compiled from: Futures.java */
    public static final class b<V> implements Runnable {
        public final Future<V> b;
        public final InterfaceC0725sg<? super V> c;

        public b(Future<V> future, InterfaceC0725sg<? super V> interfaceC0725sg) {
            this.b = future;
            this.c = interfaceC0725sg;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC0725sg<? super V> interfaceC0725sg = this.c;
            try {
                interfaceC0725sg.onSuccess((Object) C0797ug.a(this.b));
            } catch (Error e) {
                e = e;
                interfaceC0725sg.a(e);
            } catch (RuntimeException e2) {
                e = e2;
                interfaceC0725sg.a(e);
            } catch (ExecutionException e3) {
                Throwable cause = e3.getCause();
                if (cause == null) {
                    interfaceC0725sg.a(e3);
                } else {
                    interfaceC0725sg.a(cause);
                }
            }
        }

        public final String toString() {
            return b.class.getSimpleName() + "," + this.c;
        }
    }

    public static <V> V a(Future<V> future) {
        C0509mf.i("Future was expected to be done, " + future, future.isDone());
        return (V) b(future);
    }

    public static <V> V b(Future<V> future) {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    public static Th.c c(Object obj) {
        return obj == null ? Th.c.c : new Th.c(obj);
    }

    public static <V> Xj<V> d(Xj<V> xj) {
        xj.getClass();
        return xj.isDone() ? xj : C0607p5.a(new R2(10, xj));
    }

    public static void e(boolean z, Xj xj, C0607p5.a aVar, ExecutorC0470lc executorC0470lc) {
        xj.getClass();
        aVar.getClass();
        executorC0470lc.getClass();
        xj.a(new b(xj, new C0833vg(aVar)), executorC0470lc);
        if (z) {
            RunnableC0869wg runnableC0869wg = new RunnableC0869wg(xj);
            ExecutorC0470lc executorC0470lcP = C0505mb.p();
            Vq<Void> vq = aVar.c;
            if (vq != null) {
                vq.a(runnableC0869wg, executorC0470lcP);
            }
        }
    }

    public static RunnableC0753t8 f(Xj xj, InterfaceC0784u3 interfaceC0784u3, Executor executor) {
        RunnableC0753t8 runnableC0753t8 = new RunnableC0753t8(interfaceC0784u3, xj);
        xj.a(runnableC0753t8, executor);
        return runnableC0753t8;
    }

    /* JADX INFO: renamed from: ug$a */
    /* JADX INFO: compiled from: Futures.java */
    public class a implements InterfaceC0654qg<Object, Object> {
        @Override // defpackage.InterfaceC0654qg
        /* JADX INFO: renamed from: apply */
        public final Object mo0apply(Object obj) {
            return obj;
        }
    }
}
