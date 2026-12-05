package androidx.emoji2.text;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.C0670qw;
import defpackage.Cj;
import defpackage.D2;
import defpackage.InterfaceC0262fi;
import defpackage.Rf;
import defpackage.RunnableC0221ed;
import defpackage.S9;
import defpackage.T9;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class EmojiCompatInitializer implements InterfaceC0262fi<Boolean> {

    public static class a extends androidx.emoji2.text.c.AbstractC0024c {
        public a(Context context) {
            super(new b(context));
            this.b = 1;
        }
    }

    public static class b implements androidx.emoji2.text.c.g {
        public final Context a;

        public b(Context context) {
            this.a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.c.g
        public final void a(androidx.emoji2.text.c.h hVar) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new S9("EmojiCompatInitializer"));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            threadPoolExecutor.execute(new RunnableC0221ed(this, hVar, threadPoolExecutor, 0));
        }
    }

    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                C0670qw.a("EmojiCompat.EmojiCompatInitializer.run");
                if (androidx.emoji2.text.c.j != null) {
                    androidx.emoji2.text.c.a().c();
                }
            } finally {
                C0670qw.b();
            }
        }
    }

    @Override // defpackage.InterfaceC0262fi
    public final List<Class<? extends InterfaceC0262fi<?>>> a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.InterfaceC0262fi
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean create(Context context) {
        if (Build.VERSION.SDK_INT < 19) {
            return Boolean.FALSE;
        }
        a aVar = new a(context);
        if (androidx.emoji2.text.c.j == null) {
            synchronized (androidx.emoji2.text.c.i) {
                try {
                    if (androidx.emoji2.text.c.j == null) {
                        androidx.emoji2.text.c.j = new androidx.emoji2.text.c(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object objB;
        D2 d2C = D2.c(context);
        d2C.getClass();
        synchronized (D2.e) {
            try {
                objB = d2C.a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = d2C.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        final androidx.lifecycle.c lifecycle = ((Cj) objB).getLifecycle();
        lifecycle.a(new Rf() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // defpackage.Rf
            public final void onResume(Cj cj) {
                EmojiCompatInitializer.this.getClass();
                (Build.VERSION.SDK_INT >= 28 ? T9.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new c(), 500L);
                lifecycle.c(this);
            }
        });
    }
}
