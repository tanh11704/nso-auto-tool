package defpackage;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: HandlerScheduler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Kg extends Sr {
    public final Handler a;
    public final boolean b = false;

    /* JADX INFO: compiled from: HandlerScheduler.java */
    public static final class a extends Sr.b {
        public final Handler b;
        public final boolean c;
        public volatile boolean d;

        public a(Handler handler, boolean z) {
            this.b = handler;
            this.c = z;
        }

        @Override // Sr.b
        @SuppressLint({"NewApi"})
        public final InterfaceC0865wc b(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            boolean z = this.d;
            EnumC0758td enumC0758td = EnumC0758td.INSTANCE;
            if (z) {
                return enumC0758td;
            }
            Handler handler = this.b;
            b bVar = new b(handler, runnable);
            Message messageObtain = Message.obtain(handler, bVar);
            messageObtain.obj = this;
            if (this.c) {
                messageObtain.setAsynchronous(true);
            }
            this.b.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.d) {
                return bVar;
            }
            this.b.removeCallbacks(bVar);
            return enumC0758td;
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            this.d = true;
            this.b.removeCallbacksAndMessages(this);
        }
    }

    /* JADX INFO: compiled from: HandlerScheduler.java */
    public static final class b implements Runnable, InterfaceC0865wc {
        public final Handler b;
        public final Runnable c;

        public b(Handler handler, Runnable runnable) {
            this.b = handler;
            this.c = runnable;
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            this.b.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.c.run();
            } catch (Throwable th) {
                C0916xr.b(th);
            }
        }
    }

    public Kg(Handler handler) {
        this.a = handler;
    }

    @Override // defpackage.Sr
    public final Sr.b a() {
        return new a(this.a, this.b);
    }

    @Override // defpackage.Sr
    @SuppressLint({"NewApi"})
    public final InterfaceC0865wc c(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        Handler handler = this.a;
        b bVar = new b(handler, runnable);
        Message messageObtain = Message.obtain(handler, bVar);
        if (this.b) {
            messageObtain.setAsynchronous(true);
        }
        handler.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return bVar;
    }
}
