package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: TintContextWrapper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Tv extends ContextWrapper {
    public static final Object c = new Object();
    public static ArrayList<WeakReference<Tv>> d;
    public final C0092ar a;
    public final Resources.Theme b;

    public Tv(Context context) {
        super(context);
        if (!C0814ux.b()) {
            this.a = new Vv(this, context.getResources());
            this.b = null;
            return;
        }
        C0814ux c0814ux = new C0814ux(this, context.getResources());
        this.a = c0814ux;
        Resources.Theme themeNewTheme = c0814ux.newTheme();
        this.b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    public static Context a(Context context) {
        if ((context instanceof Tv) || (context.getResources() instanceof Vv) || (context.getResources() instanceof C0814ux) || (Build.VERSION.SDK_INT >= 21 && !C0814ux.b())) {
            return context;
        }
        synchronized (c) {
            try {
                ArrayList<WeakReference<Tv>> arrayList = d;
                if (arrayList == null) {
                    d = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<Tv> weakReference = d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            d.remove(size);
                        }
                    }
                    for (int size2 = d.size() - 1; size2 >= 0; size2--) {
                        WeakReference<Tv> weakReference2 = d.get(size2);
                        Tv tv = weakReference2 != null ? weakReference2.get() : null;
                        if (tv != null && tv.getBaseContext() == context) {
                            return tv;
                        }
                    }
                }
                Tv tv2 = new Tv(context);
                d.add(new WeakReference<>(tv2));
                return tv2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return this.a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return this.a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        Resources.Theme theme = this.b;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
