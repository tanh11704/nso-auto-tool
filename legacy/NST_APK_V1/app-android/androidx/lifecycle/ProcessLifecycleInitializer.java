package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.Aj;
import defpackage.Cj;
import defpackage.D2;
import defpackage.InterfaceC0262fi;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ProcessLifecycleInitializer implements InterfaceC0262fi<Cj> {
    @Override // defpackage.InterfaceC0262fi
    public final List<Class<? extends InterfaceC0262fi<?>>> a() {
        return Collections.emptyList();
    }

    @Override // defpackage.InterfaceC0262fi
    public final Cj create(Context context) {
        if (!D2.c(context).b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily. \nPlease ensure that you have: \n<meta-data\n    android:name='androidx.lifecycle.ProcessLifecycleInitializer' \n    android:value='androidx.startup' /> \nunder InitializationProvider in your AndroidManifest.xml");
        }
        if (!Aj.a.getAndSet(true)) {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new Aj.a());
        }
        g gVar = g.j;
        gVar.getClass();
        gVar.f = new Handler();
        gVar.g.f(c.b.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new h(gVar));
        return gVar;
    }
}
