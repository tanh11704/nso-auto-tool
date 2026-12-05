package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.acra.sender.ReportSenderFactory;

/* JADX INFO: renamed from: rp, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PreviewStreamStateObserver.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0698rp implements InterfaceC0725sg {
    public final Object b;
    public final Object c;
    public final Object d;

    public C0698rp(Context context, Ja ja) {
        Bi.e("context", context);
        Bi.e("config", ja);
        this.b = context;
        this.c = ja;
        this.d = new C0646q8(context);
    }

    @Override // defpackage.InterfaceC0725sg
    public void a(Throwable th) {
        ((C0770tp) this.d).e = null;
        List list = (List) this.b;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC0537n7) ((InterfaceC0501m7) this.c)).k((AbstractC0572o6) it.next());
        }
        list.clear();
    }

    public ArrayList b(boolean z) {
        C0101b c0101b = C0101b.a;
        Ja ja = (Ja) this.c;
        ArrayList arrayListJ = ja.z.j(ja, ReportSenderFactory.class);
        ArrayList arrayList = new ArrayList(C0539n9.S(arrayListJ));
        Iterator it = arrayListJ.iterator();
        while (it.hasNext()) {
            Kq kqCreate = ((ReportSenderFactory) it.next()).create((Context) this.b, ja);
            C0101b c0101b2 = C0101b.a;
            arrayList.add(kqCreate);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            ((Kq) obj).getClass();
            if (!z) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public void c(boolean z, Bundle bundle) {
        Ja ja = (Ja) this.c;
        C0101b c0101b = C0101b.a;
        try {
            ArrayList arrayList = new ArrayList(b(z));
            if (arrayList.isEmpty()) {
                arrayList.add(new C0661qn());
            }
            File[] fileArrF = ((C0646q8) this.d).f();
            Fq fq = new Fq((Context) this.b, ja, arrayList, bundle);
            int i = 0;
            boolean z2 = false;
            for (File file : fileArrF) {
                String name = file.getName();
                Bi.d("report.name", name);
                boolean z3 = !Vt.K(name, C0136c.a);
                if (!bundle.getBoolean("onlySendSilentReports") || !z3) {
                    z2 |= z3;
                    if (i >= 5) {
                        break;
                    } else if (fq.a(file)) {
                        i++;
                    }
                }
            }
            String str = i > 0 ? ja.w : ja.x;
            if (z2 && str != null && str.length() > 0) {
                C0101b c0101b2 = C0101b.a;
                new Handler(Looper.getMainLooper()).post(new RunnableC0459l1(this, 21, str));
            }
        } catch (Exception e) {
            C0101b.c.n(C0101b.b, "", e);
        }
        C0101b c0101b3 = C0101b.a;
    }

    @Override // defpackage.InterfaceC0725sg
    public void onSuccess(Object obj) {
        ((C0770tp) this.d).e = null;
    }

    public C0698rp(C0770tp c0770tp, ArrayList arrayList, InterfaceC0501m7 interfaceC0501m7) {
        this.d = c0770tp;
        this.b = arrayList;
        this.c = interfaceC0501m7;
    }
}
