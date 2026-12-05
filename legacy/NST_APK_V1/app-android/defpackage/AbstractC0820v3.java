package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import androidx.recyclerview.widget.B;
import java.io.File;
import java.lang.reflect.Array;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AsyncTaskLoader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0820v3<D> extends C0079ak<D> {
    public final Executor g;
    public volatile AbstractC0820v3<D>.a h;
    public volatile AbstractC0820v3<D>.a i;

    /* JADX INFO: renamed from: v3$a */
    /* JADX INFO: compiled from: AsyncTaskLoader.java */
    public final class a extends AbstractC0516mm<Void, Void, D> implements Runnable {
        public final CountDownLatch i = new CountDownLatch(1);

        public a() {
        }

        @Override // defpackage.AbstractC0516mm
        public final B a() {
            return AbstractC0820v3.this.c();
        }

        @Override // defpackage.AbstractC0516mm
        public final void b(D d) {
            CountDownLatch countDownLatch = this.i;
            try {
                AbstractC0820v3 abstractC0820v3 = AbstractC0820v3.this;
                if (abstractC0820v3.i == this) {
                    SystemClock.uptimeMillis();
                    abstractC0820v3.i = null;
                    abstractC0820v3.b();
                }
            } finally {
                countDownLatch.countDown();
            }
        }

        @Override // defpackage.AbstractC0516mm
        public final void c(D d) {
            try {
                AbstractC0820v3 abstractC0820v3 = AbstractC0820v3.this;
                if (abstractC0820v3.h != this) {
                    if (abstractC0820v3.i == this) {
                        SystemClock.uptimeMillis();
                        abstractC0820v3.i = null;
                        abstractC0820v3.b();
                    }
                } else if (!abstractC0820v3.d) {
                    SystemClock.uptimeMillis();
                    abstractC0820v3.h = null;
                    C0079ak.a<D> aVar = abstractC0820v3.b;
                    if (aVar != null) {
                        C0157ck.a aVar2 = (C0157ck.a) aVar;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            aVar2.j(d);
                        } else {
                            aVar2.k(d);
                        }
                    }
                }
            } finally {
                this.i.countDown();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC0820v3.this.b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0820v3(ActivityC0868wf activityC0868wf) {
        super(activityC0868wf);
        ThreadPoolExecutor threadPoolExecutor = AbstractC0516mm.g;
        this.g = threadPoolExecutor;
    }

    public final void b() {
        if (this.i != null || this.h == null) {
            return;
        }
        this.h.getClass();
        AbstractC0820v3<D>.a aVar = this.h;
        Executor executor = this.g;
        if (aVar.d == 1) {
            aVar.d = 2;
            aVar.b.b = null;
            executor.execute(aVar.c);
        } else {
            int iS = P5.s(aVar.d);
            if (iS == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (iS == 2) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
            throw new IllegalStateException("We should never reach this state");
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0069 A[EDGE_INSN: B:27:0x0069->B:51:0x00ad BREAK  A[LOOP:1: B:19:0x004b->B:89:0x004b]] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9 A[EDGE_INSN: B:49:0x00a9->B:51:0x00ad BREAK  A[LOOP:1: B:19:0x004b->B:89:0x004b]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11, types: [T[], java.lang.Object, java.lang.Object[]] */
    public final B c() {
        C0903xe c0903xe = (C0903xe) this;
        C0939ye c0939ye = c0903xe.k;
        File[] fileArrListFiles = ((File) c0939ye.a0).listFiles();
        B b = new B(new C0831ve(c0903xe, new C0795ue(c0939ye)), fileArrListFiles == null ? 0 : fileArrListFiles.length);
        B.b bVar = b.b;
        if (!(bVar instanceof B.a)) {
            if (b.c == null) {
                b.c = new B.a(bVar);
            }
            b.b = b.c;
        }
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (c0939ye.o0(file)) {
                    Object[] objArr = b.a;
                    int i = b.d;
                    int i2 = 0;
                    while (i2 < i) {
                        int i3 = (i2 + i) / 2;
                        Object obj = objArr[i3];
                        int iCompare = b.b.compare(obj, file);
                        if (iCompare < 0) {
                            i2 = i3 + 1;
                        } else {
                            if (iCompare == 0) {
                                if (!b.b.e(obj, file)) {
                                    int i4 = i3 - 1;
                                    while (true) {
                                        if (i4 >= i2) {
                                            Object obj2 = b.a[i4];
                                            if (b.b.compare(obj2, file) == 0) {
                                                if (!b.b.e(obj2, file)) {
                                                    i4--;
                                                }
                                            }
                                            if (i4 == -1) {
                                                i2 = i4;
                                                break;
                                            }
                                            i2 = i3;
                                            break;
                                        }
                                        i4 = i3 + 1;
                                        while (true) {
                                            if (i4 < i) {
                                                Object obj3 = b.a[i4];
                                                if (b.b.compare(obj3, file) == 0) {
                                                    if (b.b.e(obj3, file)) {
                                                        break;
                                                    }
                                                    i4++;
                                                }
                                            }
                                            i4 = -1;
                                            break;
                                        }
                                        if (i4 == -1) {
                                            i2 = i4;
                                            break;
                                        }
                                        i2 = i3;
                                        break;
                                    }
                                }
                                i2 = i3;
                                break;
                            }
                            i = i3;
                        }
                    }
                    if (i2 == -1) {
                        i2 = 0;
                    } else if (i2 < b.d) {
                        Object obj4 = b.a[i2];
                        if (b.b.e(obj4, file)) {
                            if (b.b.d(obj4, file)) {
                                b.a[i2] = file;
                            } else {
                                b.a[i2] = file;
                                B.b bVar2 = b.b;
                                bVar2.c(i2, 1, bVar2.f(obj4, file));
                            }
                        }
                    }
                    int i5 = b.d;
                    if (i2 > i5) {
                        throw new IndexOutOfBoundsException("cannot add item to " + i2 + " because size is " + b.d);
                    }
                    T[] tArr = b.a;
                    if (i5 == tArr.length) {
                        ?? r8 = (Object[]) Array.newInstance((Class<?>) b.e, tArr.length + 10);
                        System.arraycopy(b.a, 0, r8, 0, i2);
                        r8[i2] = file;
                        System.arraycopy(b.a, i2, r8, i2 + 1, b.d - i2);
                        b.a = r8;
                    } else {
                        System.arraycopy(tArr, i2, tArr, i2 + 1, i5 - i2);
                        b.a[i2] = file;
                    }
                    b.d++;
                    b.b.b(i2, 1);
                }
            }
        }
        B.b bVar3 = b.b;
        if (bVar3 instanceof B.a) {
            ((B.a) bVar3).b.d();
        }
        B.b bVar4 = b.b;
        B.a aVar = b.c;
        if (bVar4 == aVar) {
            b.b = aVar.a;
        }
        return b;
    }
}
