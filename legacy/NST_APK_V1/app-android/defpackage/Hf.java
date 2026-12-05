package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.c;
import androidx.lifecycle.e;
import androidx.lifecycle.j;

/* JADX INFO: compiled from: FragmentViewLifecycleOwner.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Hf implements Lg, Nr, Ux {
    public final ComponentCallbacksC0760tf b;
    public final Tx c;
    public Rx.b d;
    public e e = null;
    public Mr f = null;

    public Hf(ComponentCallbacksC0760tf componentCallbacksC0760tf, Tx tx) {
        this.b = componentCallbacksC0760tf;
        this.c = tx;
    }

    public final void a(c.b bVar) {
        this.e.f(bVar);
    }

    public final void b() {
        if (this.e == null) {
            this.e = new e(this);
            this.f = new Mr(this);
        }
    }

    @Override // defpackage.Lg
    public final Ya getDefaultViewModelCreationExtras() {
        return Ya.a.b;
    }

    @Override // defpackage.Lg
    public final Rx.b getDefaultViewModelProviderFactory() {
        Application application;
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.b;
        Rx.b defaultViewModelProviderFactory = componentCallbacksC0760tf.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(componentCallbacksC0760tf.S)) {
            this.d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.d == null) {
            Context applicationContext = componentCallbacksC0760tf.Y().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.d = new j(application, this, componentCallbacksC0760tf.g);
        }
        return this.d;
    }

    @Override // defpackage.Cj
    public final c getLifecycle() {
        b();
        return this.e;
    }

    @Override // defpackage.Nr
    public final Lr getSavedStateRegistry() {
        b();
        return this.f.b;
    }

    @Override // defpackage.Ux
    public final Tx getViewModelStore() {
        b();
        return this.c;
    }
}
