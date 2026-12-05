package org.acra.startup;

import android.content.Context;
import defpackage.Bi;
import defpackage.C0548ni;
import defpackage.Dq;
import defpackage.Ja;
import defpackage.V0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: UnapprovedStartupProcessor.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class UnapprovedStartupProcessor implements StartupProcessor {

    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return C0548ni.m(Long.valueOf(((Dq) t).a.lastModified()), Long.valueOf(((Dq) t2).a.lastModified()));
        }
    }

    @Override // org.acra.startup.StartupProcessor, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }

    @Override // org.acra.startup.StartupProcessor
    public void processReports(Context context, Ja ja, List<Dq> list) {
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reports", list);
        if (ja.h) {
            ArrayList arrayList = new ArrayList();
            for (Dq dq : list) {
                if (!dq.b) {
                    arrayList.add(dq);
                }
            }
            if (!arrayList.isEmpty()) {
                if (arrayList.size() > 1) {
                    a aVar = new a();
                    if (arrayList.size() > 1) {
                        Collections.sort(arrayList, aVar);
                    }
                }
                int size = arrayList.size() - 1;
                for (int i = 0; i < size; i++) {
                    ((Dq) arrayList.get(i)).c = true;
                }
                ((Dq) V0.n(arrayList, 1)).d = true;
            }
        }
    }
}
