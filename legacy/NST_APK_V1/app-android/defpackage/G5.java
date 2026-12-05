package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Camera2CameraCoordinator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class G5 implements T6 {
    public final Set<Set<String>> d;
    public int e = 0;
    public final HashMap b = new HashMap();
    public final ArrayList a = new ArrayList();
    public final ArrayList c = new ArrayList();

    public G5(C0645q7 c0645q7) {
        this.d = new HashSet();
        try {
            this.d = c0645q7.a.a();
        } catch (C0500m6 unused) {
            C0622pk.b("Camera2CameraCoordinator", "Failed to get concurrent camera ids");
        }
        Iterator<Set<String>> it = this.d.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = new ArrayList(it.next());
            if (arrayList.size() >= 2) {
                String str = (String) arrayList.get(0);
                String str2 = (String) arrayList.get(1);
                HashMap map = this.b;
                if (!map.containsKey(str)) {
                    map.put(str, new ArrayList());
                }
                if (!map.containsKey(str2)) {
                    map.put(str2, new ArrayList());
                }
                ((List) map.get(arrayList.get(0))).add((String) arrayList.get(1));
                ((List) map.get(arrayList.get(1))).add((String) arrayList.get(0));
            }
        }
    }

    public final String a(String str) {
        HashMap map = this.b;
        if (!map.containsKey(str)) {
            return null;
        }
        for (String str2 : (List) map.get(str)) {
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                InterfaceC0537n7 interfaceC0537n7H = ((InterfaceC0537n7) ((InterfaceC0501m7) it.next())).h();
                C0509mf.c("CameraInfo doesn't contain Camera2 implementation.", interfaceC0537n7H instanceof S5);
                if (str2.equals(((S5) interfaceC0537n7H).c.a.a)) {
                    return str2;
                }
            }
        }
        return null;
    }
}
