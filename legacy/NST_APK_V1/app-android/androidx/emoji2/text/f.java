package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import defpackage.C0188df;
import defpackage.C0364ic;
import defpackage.C0437kf;
import defpackage.C0473lf;
import defpackage.C0509mf;
import defpackage.I;
import defpackage.S9;
import defpackage.V0;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class f extends c.AbstractC0024c {
    public static final a d = new a();

    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    public static class a {
    }

    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    public static class b implements c.g {
        public final Context a;
        public final C0364ic b;
        public final a c;
        public final Object d;
        public Handler e;
        public Executor f;
        public ThreadPoolExecutor g;
        public c.h h;

        public b(Context context, C0364ic c0364ic) {
            a aVar = f.d;
            this.d = new Object();
            C0509mf.g("Context cannot be null", context);
            this.a = context.getApplicationContext();
            this.b = c0364ic;
            this.c = aVar;
        }

        @Override // androidx.emoji2.text.c.g
        public final void a(c.h hVar) {
            synchronized (this.d) {
                this.h = hVar;
            }
            c();
        }

        public final void b() {
            synchronized (this.d) {
                try {
                    this.h = null;
                    Handler handler = this.e;
                    if (handler != null) {
                        handler.removeCallbacks(null);
                    }
                    this.e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f = null;
                    this.g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void c() {
            synchronized (this.d) {
                try {
                    if (this.h == null) {
                        return;
                    }
                    if (this.f == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new S9("emojiCompat"));
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        this.g = threadPoolExecutor;
                        this.f = threadPoolExecutor;
                    }
                    this.f.execute(new I(15, this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final C0473lf d() {
            try {
                a aVar = this.c;
                Context context = this.a;
                C0364ic c0364ic = this.b;
                aVar.getClass();
                C0437kf c0437kfA = C0188df.a(context, c0364ic);
                int i = c0437kfA.a;
                if (i != 0) {
                    throw new RuntimeException(V0.p("fetchFonts failed (", i, ")"));
                }
                C0473lf[] c0473lfArr = (C0473lf[]) c0437kfA.b;
                if (c0473lfArr == null || c0473lfArr.length == 0) {
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                return c0473lfArr[0];
            } catch (PackageManager.NameNotFoundException e) {
                throw new RuntimeException("provider not found", e);
            }
        }
    }

    public f(Context context, C0364ic c0364ic) {
        super(new b(context, c0364ic));
    }
}
