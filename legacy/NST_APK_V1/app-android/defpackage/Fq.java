package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: compiled from: ReportDistributor.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Fq {
    public final Context a;
    public final Ja b;
    public final List<Kq> c;
    public final Bundle d;

    /* JADX INFO: compiled from: ReportDistributor.kt */
    public static final class a extends AbstractC0657qj implements Uf<InterfaceC0343hr.a, CharSequence> {
        public static final a b = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.Uf
        public final CharSequence d(InterfaceC0343hr.a aVar) {
            InterfaceC0343hr.a aVar2 = aVar;
            Bi.e("it", aVar2);
            return aVar2.a.getClass().getName();
        }
    }

    /* JADX INFO: compiled from: ReportDistributor.kt */
    public static final class b extends AbstractC0657qj implements Uf<InterfaceC0343hr.a, CharSequence> {
        public static final b b = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.Uf
        public final CharSequence d(InterfaceC0343hr.a aVar) {
            InterfaceC0343hr.a aVar2 = aVar;
            Bi.e("it", aVar2);
            Lq lq = aVar2.b;
            Bi.e("<this>", lq);
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            lq.printStackTrace(printWriter);
            printWriter.flush();
            String string = stringWriter.toString();
            Bi.d("sw.toString()", string);
            return string;
        }
    }

    public Fq(Context context, Ja ja, ArrayList arrayList, Bundle bundle) {
        Bi.e("context", context);
        Bi.e("config", ja);
        this.a = context;
        this.b = ja;
        this.c = arrayList;
        this.d = bundle;
    }

    public final boolean a(File file) {
        C0101b.c.u(C0101b.b, "Sending report " + file);
        try {
            b(new Ua(C0505mb.I(file)));
            C0509mf.p(file);
            return true;
        } catch (Lq e) {
            C0101b.c.n(C0101b.b, "Failed to send crash reports for " + file, e);
            return false;
        } catch (IOException e2) {
            C0101b.c.n(C0101b.b, "Failed to send crash reports for " + file, e2);
            C0509mf.p(file);
            return false;
        } catch (RuntimeException e3) {
            C0101b.c.n(C0101b.b, "Failed to send crash reports for " + file, e3);
            C0509mf.p(file);
            return false;
        } catch (JSONException e4) {
            C0101b.c.n(C0101b.b, "Failed to send crash reports for " + file, e4);
            C0509mf.p(file);
            return false;
        }
    }

    public final void b(Ua ua) throws Lq {
        InterfaceC0343hr c0828vb;
        Ja ja = this.b;
        Context context = this.a;
        try {
            if ((context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 2) > 0 && !ja.m) {
                return;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        LinkedList linkedList = new LinkedList();
        List<Kq> list = this.c;
        for (Kq kq : list) {
            try {
                C0101b c0101b = C0101b.a;
                kq.a(context, ua, this.d);
            } catch (Lq e) {
                linkedList.add(new InterfaceC0343hr.a(kq, e));
            }
        }
        if (linkedList.isEmpty()) {
            C0101b c0101b2 = C0101b.a;
            return;
        }
        Class<? extends InterfaceC0343hr> cls = ja.t;
        Bi.e("clazz", cls);
        try {
            c0828vb = cls.newInstance();
        } catch (IllegalAccessException e2) {
            C0101b.c.n(C0101b.b, "Failed to create instance of class ".concat(cls.getName()), e2);
            c0828vb = null;
        } catch (InstantiationException e3) {
            C0101b.c.n(C0101b.b, "Failed to create instance of class ".concat(cls.getName()), e3);
            c0828vb = null;
        }
        if (c0828vb == null) {
            c0828vb = new C0828vb();
        }
        if (c0828vb.a(list, linkedList)) {
            throw new Lq(((InterfaceC0343hr.a) linkedList.get(0)).b);
        }
        C0101b.c.y(C0101b.b, "ReportSenders of classes [" + C0467l9.T(linkedList, null, a.b, 31) + "] failed, but Policy marked this task as complete. ACRA will not send this report again.\nSuppressed:\n" + C0467l9.T(linkedList, "\n", b.b, 30));
    }
}
