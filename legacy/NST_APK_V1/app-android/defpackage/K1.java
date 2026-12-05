package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;
import org.acra.ReportField;
import ru.playsoftware.j2meloader.crashes.AppCenterCollector;

/* JADX INFO: compiled from: AppCenterSender.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class K1 implements Kq {
    public static final /* synthetic */ int a = 0;

    /* JADX INFO: compiled from: AppCenterSender.java */
    public class a extends Ot {
        public final /* synthetic */ Ua q;
        public final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(P5 p5, J1 j1, Ua ua, String str) {
            super(p5, j1);
            this.q = ua;
            this.r = str;
        }

        @Override // defpackage.Oq
        public final byte[] d() {
            return this.r.getBytes();
        }

        @Override // defpackage.Oq
        public final Map<String, String> f() {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("App-Secret", "a7a26221-df9a-4e50-87a0-f76856e6e71d");
            map.put("Install-ID", this.q.a(ReportField.INSTALLATION_ID));
            return map;
        }
    }

    @Override // defpackage.Kq
    public final void a(Context context, Ua ua, Bundle bundle) {
        Bi.e("context", context);
        Bi.e("extras", bundle);
        b(context, ua);
    }

    public final void b(Context context, Ua ua) {
        String str = (String) ua.a.opt(AppCenterCollector.APPCENTER_LOG);
        if (str == null || str.isEmpty()) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        Rq rq = new Rq(new C0578oc(new By(context.getApplicationContext())), new A4(new Zg(i >= 16 && i < 21 ? new C0275fv(context) : null)));
        C0463l5 c0463l5 = rq.i;
        if (c0463l5 != null) {
            c0463l5.b();
        }
        for (Tm tm : rq.h) {
            if (tm != null) {
                tm.f = true;
                tm.interrupt();
            }
        }
        C0463l5 c0463l6 = new C0463l5(rq.c, rq.d, (C0578oc) rq.e, (Ld) rq.g);
        rq.i = c0463l6;
        c0463l6.start();
        for (int i2 = 0; i2 < rq.h.length; i2++) {
            Tm tm2 = new Tm(rq.d, (A4) rq.f, (C0578oc) rq.e, (Ld) rq.g);
            rq.h[i2] = tm2;
            tm2.start();
        }
        a aVar = new a(new P5(4), new J1(ua, 0, context), ua, str);
        aVar.j = false;
        aVar.i = rq;
        synchronized (rq.b) {
            rq.b.add(aVar);
        }
        aVar.h = Integer.valueOf(rq.a.incrementAndGet());
        aVar.a("add-to-queue");
        rq.a(aVar, 0);
        if (aVar.j) {
            rq.c.add(aVar);
        } else {
            rq.d.add(aVar);
        }
    }
}
