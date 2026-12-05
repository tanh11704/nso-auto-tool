package androidx.activity;

import android.annotation.SuppressLint;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.i;
import androidx.lifecycle.c;
import androidx.lifecycle.d;
import defpackage.C0107b5;
import defpackage.Cj;
import defpackage.In;
import defpackage.Jn;
import defpackage.M7;
import defpackage.V4;
import defpackage.Y7;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class OnBackPressedDispatcher {
    public final Runnable a;
    public final Y7 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public final ArrayDeque<In> b = new ArrayDeque<>();
    public boolean f = false;

    public class LifecycleOnBackPressedCancellable implements d, M7 {
        public final c a;
        public final In b;
        public b c;

        public LifecycleOnBackPressedCancellable(c cVar, i.c cVar2) {
            this.a = cVar;
            this.b = cVar2;
            cVar.a(this);
        }

        @Override // defpackage.M7
        public final void cancel() {
            this.a.c(this);
            this.b.b.remove(this);
            b bVar = this.c;
            if (bVar != null) {
                bVar.cancel();
                this.c = null;
            }
        }

        @Override // androidx.lifecycle.d
        public final void d(Cj cj, c.b bVar) {
            if (bVar != c.b.ON_START) {
                if (bVar != c.b.ON_STOP) {
                    if (bVar == c.b.ON_DESTROY) {
                        cancel();
                        return;
                    }
                    return;
                } else {
                    b bVar2 = this.c;
                    if (bVar2 != null) {
                        bVar2.cancel();
                        return;
                    }
                    return;
                }
            }
            OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
            ArrayDeque<In> arrayDeque = onBackPressedDispatcher.b;
            In in = this.b;
            arrayDeque.add(in);
            b bVar3 = onBackPressedDispatcher.new b((i.c) in);
            in.b.add(bVar3);
            if (C0107b5.a()) {
                onBackPressedDispatcher.c();
                in.c = onBackPressedDispatcher.c;
            }
            this.c = bVar3;
        }
    }

    public static class a {
        public static OnBackInvokedCallback a(Runnable runnable) {
            runnable.getClass();
            return new Jn(runnable);
        }

        public static void b(Object obj, int i, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
        }

        public static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public class b implements M7 {
        public final In a;

        public b(i.c cVar) {
            this.a = cVar;
        }

        @Override // defpackage.M7
        public final void cancel() {
            OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
            ArrayDeque<In> arrayDeque = onBackPressedDispatcher.b;
            In in = this.a;
            arrayDeque.remove(in);
            in.b.remove(this);
            if (C0107b5.a()) {
                in.c = null;
                onBackPressedDispatcher.c();
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.a = runnable;
        if (C0107b5.a()) {
            this.c = new Y7(1, this);
            this.d = a.a(new V4(16, this));
        }
    }

    @SuppressLint({"LambdaLast"})
    public final void a(Cj cj, i.c cVar) {
        c lifecycle = cj.getLifecycle();
        if (lifecycle.b() == c.EnumC0027c.DESTROYED) {
            return;
        }
        cVar.b.add(new LifecycleOnBackPressedCancellable(lifecycle, cVar));
        if (C0107b5.a()) {
            c();
            cVar.c = this.c;
        }
    }

    public final void b() {
        Iterator<In> itDescendingIterator = this.b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            In next = itDescendingIterator.next();
            if (next.a) {
                next.a();
                return;
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void c() {
        boolean z;
        Iterator<In> itDescendingIterator = this.b.descendingIterator();
        while (true) {
            if (!itDescendingIterator.hasNext()) {
                z = false;
                break;
            } else if (itDescendingIterator.next().a) {
                z = true;
                break;
            }
        }
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher != null) {
            if (z && !this.f) {
                a.b(onBackInvokedDispatcher, 0, this.d);
                this.f = true;
            } else {
                if (z || !this.f) {
                    return;
                }
                a.c(onBackInvokedDispatcher, this.d);
                this.f = false;
            }
        }
    }
}
