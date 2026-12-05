package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import kotlinx.coroutines.android.AndroidDispatcherFactory;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ck {
    public static final Ak a;

    static {
        String property;
        Object next;
        int i = C0203dv.a;
        Ak akCreateDispatcher = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            List<? extends Bk> listL = C0130bs.L(C0130bs.K(Arrays.asList(new AndroidDispatcherFactory()).iterator()));
            Iterator it = listL.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int loadPriority = ((Bk) next).getLoadPriority();
                    do {
                        Object next2 = it.next();
                        int loadPriority2 = ((Bk) next2).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            next = next2;
                            loadPriority = loadPriority2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Bk bk = (Bk) next;
            if (bk != null) {
                try {
                    akCreateDispatcher = bk.createDispatcher(listL);
                } catch (Throwable th) {
                    bk.hintOnError();
                    throw th;
                }
            }
            if (akCreateDispatcher == null) {
                throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            }
            a = akCreateDispatcher;
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
