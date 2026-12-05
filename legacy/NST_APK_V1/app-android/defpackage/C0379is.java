package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

/* JADX INFO: renamed from: is, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ServicePluginLoader.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0379is implements Fo {
    @Override // defpackage.Fo
    public final ArrayList j(Ja ja, Class cls) {
        Bi.e("config", ja);
        ArrayList arrayList = new ArrayList();
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(cls, C0379is.class.getClassLoader());
        C0101b c0101b = C0101b.a;
        Iterator it = serviceLoaderLoad.iterator();
        Bi.d("serviceLoader.iterator()", it);
        while (it.hasNext()) {
            try {
                try {
                    Eo eo = (Eo) it.next();
                    Bi.e("it", eo);
                    if (eo.enabled(ja)) {
                        C0101b c0101b2 = C0101b.a;
                        arrayList.add(eo);
                    } else {
                        C0101b c0101b3 = C0101b.a;
                    }
                } catch (ServiceConfigurationError e) {
                    C0101b.c.n(C0101b.b, "Unable to load ".concat(cls.getSimpleName()), e);
                }
            } catch (ServiceConfigurationError e2) {
                C0101b.c.n(C0101b.b, "Broken ServiceLoader for ".concat(cls.getSimpleName()), e2);
            }
        }
        return arrayList;
    }
}
