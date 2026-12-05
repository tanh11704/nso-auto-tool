package defpackage;

import androidx.appcompat.widget.SearchView;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: yn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableCreate.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0948yn<T> extends AbstractC0713s4 {
    public final J1 c;

    /* JADX INFO: renamed from: yn$a */
    /* JADX INFO: compiled from: ObservableCreate.java */
    public static final class a<T> extends AtomicReference<InterfaceC0865wc> implements Bn<T>, InterfaceC0865wc {
        public final Fn<? super T> b;

        public a(Fn<? super T> fn) {
            this.b = fn;
        }

        public final boolean a() {
            return EnumC0973zc.b(get());
        }

        @Override // defpackage.InterfaceC0186dd
        public final void b(T t) {
            if (t == null) {
                d(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                if (a()) {
                    return;
                }
                this.b.b(t);
            }
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            EnumC0973zc.a(this);
        }

        public final void d(Throwable th) {
            if (a()) {
                C0916xr.b(th);
                return;
            }
            try {
                this.b.onError(th);
            } finally {
                EnumC0973zc.a(this);
            }
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return a.class.getSimpleName() + "{" + super.toString() + "}";
        }
    }

    public C0948yn(J1 j1) {
        this.c = j1;
    }

    @Override // defpackage.AbstractC0713s4
    public final void m(Fn<? super T> fn) {
        a aVar = new a(fn);
        fn.onSubscribe(aVar);
        try {
            J1 j1 = this.c;
            j1.getClass();
            ((C0211e3) j1.c).getClass();
            ((SearchView) j1.d).setOnQueryTextListener(new C0211e3.a(aVar));
        } catch (Throwable th) {
            C0505mb.J(th);
            aVar.d(th);
        }
    }
}
