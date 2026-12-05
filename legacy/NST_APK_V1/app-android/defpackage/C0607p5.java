package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CallbackToFutureAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0607p5 {

    /* JADX INFO: renamed from: p5$a */
    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class a<T> {
        public Object a;
        public d<T> b;
        public Vq<Void> c = new Vq<>();
        public boolean d;

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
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
        public final boolean a(T t) {
            boolean z = true;
            this.d = true;
            d<T> dVar = this.b;
            if (dVar != null) {
                d.a aVar = dVar.c;
                aVar.getClass();
                if (t == null) {
                    t = (T) D.h;
                }
                if (D.g.b(aVar, null, t)) {
                    D.c(aVar);
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                this.a = null;
                this.b = null;
                this.c = null;
            }
            return z;
        }

        public final boolean b(Throwable th) {
            this.d = true;
            d<T> dVar = this.b;
            boolean z = dVar != null && dVar.c.i(th);
            if (z) {
                this.a = null;
                this.b = null;
                this.c = null;
            }
            return z;
        }

        public final void finalize() {
            Vq<Void> vq;
            d<T> dVar = this.b;
            if (dVar != null) {
                d.a aVar = dVar.c;
                if (!aVar.isDone()) {
                    aVar.i(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a));
                }
            }
            if (this.d || (vq = this.c) == null) {
                return;
            }
            vq.j(null);
        }
    }

    /* JADX INFO: renamed from: p5$b */
    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class b extends Throwable {
        public b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: p5$c */
    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public interface c<T> {
        Object e(a<T> aVar);
    }

    /* JADX INFO: renamed from: p5$d */
    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class d<T> implements Xj<T> {
        public final WeakReference<a<T>> b;
        public final a c = new a();

        /* JADX INFO: renamed from: p5$d$a */
        /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
        public class a extends D<T> {
            public a() {
            }

            @Override // defpackage.D
            public final String g() {
                a<T> aVar = d.this.b.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.a + "]";
            }
        }

        public d(a<T> aVar) {
            this.b = new WeakReference<>(aVar);
        }

        @Override // defpackage.Xj
        public final void a(Runnable runnable, Executor executor) {
            this.c.a(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            a<T> aVar = this.b.get();
            boolean zCancel = this.c.cancel(z);
            if (zCancel && aVar != null) {
                aVar.a = null;
                aVar.b = null;
                aVar.c.j(null);
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public final T get() {
            return this.c.get();
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.c.b instanceof D.b;
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
            return this.c.isDone();
        }

        public final String toString() {
            return this.c.toString();
        }

        @Override // java.util.concurrent.Future
        public final T get(long j, TimeUnit timeUnit) {
            return this.c.get(j, timeUnit);
        }
    }

    public static d a(c cVar) {
        a aVar = new a();
        d<T> dVar = new d<>(aVar);
        aVar.b = dVar;
        aVar.a = cVar.getClass();
        try {
            Object objE = cVar.e(aVar);
            if (objE != null) {
                aVar.a = objE;
            }
        } catch (Exception e) {
            dVar.c.i(e);
        }
        return dVar;
    }
}
