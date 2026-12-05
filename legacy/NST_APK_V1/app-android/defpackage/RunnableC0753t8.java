package defpackage;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: t8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChainingListenableFuture.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class RunnableC0753t8<I, O> extends C0761tg<O> implements Runnable {
    public InterfaceC0784u3<? super I, ? extends O> d;
    public final LinkedBlockingQueue e = new LinkedBlockingQueue(1);
    public final CountDownLatch f = new CountDownLatch(1);
    public Xj<? extends I> g;
    public volatile Xj<? extends O> h;

    /* JADX INFO: renamed from: t8$a */
    /* JADX INFO: compiled from: ChainingListenableFuture.java */
    public class a implements Runnable {
        public final /* synthetic */ Xj b;

        public a(Xj xj) {
            this.b = xj;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                try {
                    RunnableC0753t8 runnableC0753t8 = RunnableC0753t8.this;
                    Object objB = C0797ug.b(this.b);
                    C0607p5.a<V> aVar = runnableC0753t8.c;
                    if (aVar != 0) {
                        aVar.a((V) objB);
                    }
                } catch (CancellationException unused) {
                    RunnableC0753t8.this.cancel(false);
                } catch (ExecutionException e) {
                    RunnableC0753t8 runnableC0753t9 = RunnableC0753t8.this;
                    Throwable cause = e.getCause();
                    C0607p5.a<V> aVar2 = runnableC0753t9.c;
                    if (aVar2 != 0) {
                        aVar2.b(cause);
                    }
                }
            } finally {
                RunnableC0753t8.this.h = null;
            }
        }
    }

    public RunnableC0753t8(InterfaceC0784u3<? super I, ? extends O> interfaceC0784u3, Xj<? extends I> xj) {
        this.d = interfaceC0784u3;
        xj.getClass();
        this.g = xj;
    }

    public static Object c(LinkedBlockingQueue linkedBlockingQueue) {
        Object objTake;
        boolean z = false;
        while (true) {
            try {
                objTake = linkedBlockingQueue.take();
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
        return objTake;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.C0761tg, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean z2 = false;
        if (!this.b.cancel(z)) {
            return false;
        }
        while (true) {
            try {
                this.e.put(Boolean.valueOf(z));
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        Xj<? extends I> xj = this.g;
        if (xj != null) {
            xj.cancel(z);
        }
        Xj<? extends O> xj2 = this.h;
        if (xj2 != null) {
            xj2.cancel(z);
        }
        return true;
    }

    @Override // defpackage.C0761tg, java.util.concurrent.Future
    public final O get() throws ExecutionException, InterruptedException {
        if (!this.b.isDone()) {
            Xj<? extends I> xj = this.g;
            if (xj != null) {
                xj.get();
            }
            this.f.await();
            Xj<? extends O> xj2 = this.h;
            if (xj2 != null) {
                xj2.get();
            }
        }
        return (O) this.b.get();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Xj<? extends I>, u3<? super I, ? extends O>] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r0 = (InterfaceC0784u3<? super I, ? extends O>) null;
        try {
            try {
                try {
                    try {
                        try {
                            Xj<? extends O> xjApply = this.d.apply(C0797ug.b(this.g));
                            this.h = xjApply;
                            if (!this.b.isCancelled()) {
                                xjApply.a(new a(xjApply), C0505mb.p());
                            } else {
                                xjApply.cancel(((Boolean) c(this.e)).booleanValue());
                                this.h = null;
                            }
                        } catch (Exception e) {
                            C0607p5.a<V> aVar = this.c;
                            if (aVar != 0) {
                                aVar.b(e);
                            }
                        }
                    } catch (Error e2) {
                        C0607p5.a<V> aVar2 = this.c;
                        if (aVar2 != 0) {
                            aVar2.b(e2);
                        }
                    }
                } finally {
                    this.d = null;
                    this.g = null;
                    this.f.countDown();
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e3) {
                Throwable cause = e3.getCause();
                C0607p5.a<V> aVar3 = this.c;
                if (aVar3 != 0) {
                    aVar3.b(cause);
                }
            }
        } catch (UndeclaredThrowableException e4) {
            Throwable cause2 = e4.getCause();
            C0607p5.a<V> aVar4 = this.c;
            if (aVar4 != 0) {
                aVar4.b(cause2);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.C0761tg, java.util.concurrent.Future
    public final O get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!this.b.isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j = timeUnit2.convert(j, timeUnit);
                timeUnit = timeUnit2;
            }
            Xj<? extends I> xj = this.g;
            if (xj != null) {
                long jNanoTime = System.nanoTime();
                xj.get(j, timeUnit);
                j -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.f.await(j, timeUnit)) {
                j -= Math.max(0L, System.nanoTime() - jNanoTime2);
                Xj<? extends O> xj2 = this.h;
                if (xj2 != null) {
                    xj2.get(j, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return (O) this.b.get(j, timeUnit);
    }
}
