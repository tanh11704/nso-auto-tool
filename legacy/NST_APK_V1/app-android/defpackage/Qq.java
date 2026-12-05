package defpackage;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: RequestExecutor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Qq<T> implements Runnable {
    public final Callable<T> b;
    public final InterfaceC0863wa<T> c;
    public final Handler d;

    /* JADX INFO: compiled from: RequestExecutor.java */
    public class a implements Runnable {
        public final /* synthetic */ InterfaceC0863wa b;
        public final /* synthetic */ Object c;

        public a(C0331hf c0331hf, Object obj) {
            this.b = c0331hf;
            this.c = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.b.accept(this.c);
        }
    }

    public Qq(Handler handler, CallableC0295gf callableC0295gf, C0331hf c0331hf) {
        this.b = callableC0295gf;
        this.c = c0331hf;
        this.d = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        T tCall;
        try {
            tCall = this.b.call();
        } catch (Exception unused) {
            tCall = null;
        }
        this.d.post(new a((C0331hf) this.c, tCall));
    }
}
