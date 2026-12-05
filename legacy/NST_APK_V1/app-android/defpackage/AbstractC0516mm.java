package defpackage;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import androidx.recyclerview.widget.B;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: mm, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ModernAsyncTask.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0516mm<Params, Progress, Result> {
    public static final ThreadPoolExecutor g;
    public static e h;
    public final b b;
    public final c c;
    public volatile int d = 1;
    public final AtomicBoolean e = new AtomicBoolean();
    public final AtomicBoolean f = new AtomicBoolean();

    /* JADX INFO: renamed from: mm$a */
    /* JADX INFO: compiled from: ModernAsyncTask.java */
    public static class a implements ThreadFactory {
        public final AtomicInteger b = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.b.getAndIncrement());
        }
    }

    /* JADX INFO: renamed from: mm$b */
    /* JADX INFO: compiled from: ModernAsyncTask.java */
    public class b extends f<Params, Result> {
        public b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.concurrent.Callable
        public final Result call() {
            AbstractC0516mm abstractC0516mm = AbstractC0516mm.this;
            abstractC0516mm.f.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) abstractC0516mm.a();
                Binder.flushPendingCommands();
                abstractC0516mm.d(result);
                return result;
            } catch (Throwable th) {
                try {
                    abstractC0516mm.e.set(true);
                    throw th;
                } catch (Throwable th2) {
                    abstractC0516mm.d(result);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: mm$c */
    /* JADX INFO: compiled from: ModernAsyncTask.java */
    public class c extends FutureTask<Result> {
        public c(b bVar) {
            super(bVar);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            AbstractC0516mm abstractC0516mm = AbstractC0516mm.this;
            try {
                Result result = get();
                if (abstractC0516mm.f.get()) {
                    return;
                }
                abstractC0516mm.d(result);
            } catch (InterruptedException e) {
                Log.w("AsyncTask", e);
            } catch (CancellationException unused) {
                if (abstractC0516mm.f.get()) {
                    return;
                }
                abstractC0516mm.d(null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* JADX INFO: renamed from: mm$d */
    /* JADX INFO: compiled from: ModernAsyncTask.java */
    public static class d<Data> {
        public final AbstractC0516mm a;
        public final Data[] b;

        public d(AbstractC0516mm abstractC0516mm, Data... dataArr) {
            this.a = abstractC0516mm;
            this.b = dataArr;
        }
    }

    /* JADX INFO: renamed from: mm$e */
    /* JADX INFO: compiled from: ModernAsyncTask.java */
    public static class e extends Handler {
        public e() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            d dVar = (d) message.obj;
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                dVar.a.getClass();
            } else {
                AbstractC0516mm abstractC0516mm = dVar.a;
                Object obj = dVar.b[0];
                if (abstractC0516mm.e.get()) {
                    abstractC0516mm.b(obj);
                } else {
                    abstractC0516mm.c(obj);
                }
                abstractC0516mm.d = 3;
            }
        }
    }

    /* JADX INFO: renamed from: mm$f */
    /* JADX INFO: compiled from: ModernAsyncTask.java */
    public static abstract class f<Params, Result> implements Callable<Result> {
        public Params[] b;
    }

    static {
        a aVar = new a();
        g = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), aVar);
    }

    public AbstractC0516mm() {
        b bVar = new b();
        this.b = bVar;
        this.c = new c(bVar);
    }

    public abstract B a();

    public final void d(Object obj) {
        e eVar;
        synchronized (AbstractC0516mm.class) {
            try {
                if (h == null) {
                    h = new e();
                }
                eVar = h;
            } catch (Throwable th) {
                throw th;
            }
        }
        eVar.obtainMessage(1, new d(this, obj)).sendToTarget();
    }

    public void b(Result result) {
    }

    public void c(Result result) {
    }
}
