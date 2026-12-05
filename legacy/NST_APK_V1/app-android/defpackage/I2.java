package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import javax.microedition.media.control.MetaDataControl;
import javax.microedition.sensor.SensorInfo;

/* JADX INFO: compiled from: AppItemDao_Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class I2 implements H2 {
    public final AbstractC0485lr a;
    public final a b;
    public final b c;
    public final c d;
    public final d e;
    public final e f;

    /* JADX INFO: compiled from: AppItemDao_Impl.java */
    public class a extends Bd {
        public a(AbstractC0485lr abstractC0485lr) {
            super(abstractC0485lr, 1);
        }

        @Override // defpackage.Cs
        public final String c() {
            return "INSERT OR REPLACE INTO `apps` (`id`,`imagePath`,`title`,`author`,`version`,`path`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        public final void e(InterfaceC0560nu interfaceC0560nu, Object obj) {
            G2 g2 = (G2) obj;
            interfaceC0560nu.z(1, g2.a);
            String str = g2.b;
            if (str == null) {
                interfaceC0560nu.p(2);
            } else {
                interfaceC0560nu.j(2, str);
            }
            String str2 = g2.c;
            if (str2 == null) {
                interfaceC0560nu.p(3);
            } else {
                interfaceC0560nu.j(3, str2);
            }
            String str3 = g2.d;
            if (str3 == null) {
                interfaceC0560nu.p(4);
            } else {
                interfaceC0560nu.j(4, str3);
            }
            String str4 = g2.e;
            if (str4 == null) {
                interfaceC0560nu.p(5);
            } else {
                interfaceC0560nu.j(5, str4);
            }
            String str5 = g2.f;
            if (str5 == null) {
                interfaceC0560nu.p(6);
            } else {
                interfaceC0560nu.j(6, str5);
            }
        }
    }

    /* JADX INFO: compiled from: AppItemDao_Impl.java */
    public class b extends Bd {
        public b(AbstractC0485lr abstractC0485lr) {
            super(abstractC0485lr, 1);
        }

        @Override // defpackage.Cs
        public final String c() {
            return "INSERT OR IGNORE INTO `apps` (`id`,`imagePath`,`title`,`author`,`version`,`path`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        public final void e(InterfaceC0560nu interfaceC0560nu, Object obj) {
            G2 g2 = (G2) obj;
            interfaceC0560nu.z(1, g2.a);
            String str = g2.b;
            if (str == null) {
                interfaceC0560nu.p(2);
            } else {
                interfaceC0560nu.j(2, str);
            }
            String str2 = g2.c;
            if (str2 == null) {
                interfaceC0560nu.p(3);
            } else {
                interfaceC0560nu.j(3, str2);
            }
            String str3 = g2.d;
            if (str3 == null) {
                interfaceC0560nu.p(4);
            } else {
                interfaceC0560nu.j(4, str3);
            }
            String str4 = g2.e;
            if (str4 == null) {
                interfaceC0560nu.p(5);
            } else {
                interfaceC0560nu.j(5, str4);
            }
            String str5 = g2.f;
            if (str5 == null) {
                interfaceC0560nu.p(6);
            } else {
                interfaceC0560nu.j(6, str5);
            }
        }
    }

    /* JADX INFO: compiled from: AppItemDao_Impl.java */
    public class c extends Bd {
        public c(AbstractC0485lr abstractC0485lr) {
            super(abstractC0485lr, 0);
        }

        @Override // defpackage.Cs
        public final String c() {
            return "DELETE FROM `apps` WHERE `id` = ?";
        }

        public final void e(InterfaceC0560nu interfaceC0560nu, Object obj) {
            interfaceC0560nu.z(1, ((G2) obj).a);
        }
    }

    /* JADX INFO: compiled from: AppItemDao_Impl.java */
    public class d extends Bd {
        public d(AbstractC0485lr abstractC0485lr) {
            super(abstractC0485lr, 0);
        }

        @Override // defpackage.Cs
        public final String c() {
            return "UPDATE OR ABORT `apps` SET `id` = ?,`imagePath` = ?,`title` = ?,`author` = ?,`version` = ?,`path` = ? WHERE `id` = ?";
        }

        public final void e(InterfaceC0560nu interfaceC0560nu, Object obj) {
            G2 g2 = (G2) obj;
            interfaceC0560nu.z(1, g2.a);
            String str = g2.b;
            if (str == null) {
                interfaceC0560nu.p(2);
            } else {
                interfaceC0560nu.j(2, str);
            }
            String str2 = g2.c;
            if (str2 == null) {
                interfaceC0560nu.p(3);
            } else {
                interfaceC0560nu.j(3, str2);
            }
            String str3 = g2.d;
            if (str3 == null) {
                interfaceC0560nu.p(4);
            } else {
                interfaceC0560nu.j(4, str3);
            }
            String str4 = g2.e;
            if (str4 == null) {
                interfaceC0560nu.p(5);
            } else {
                interfaceC0560nu.j(5, str4);
            }
            String str5 = g2.f;
            if (str5 == null) {
                interfaceC0560nu.p(6);
            } else {
                interfaceC0560nu.j(6, str5);
            }
            interfaceC0560nu.z(7, g2.a);
        }
    }

    /* JADX INFO: compiled from: AppItemDao_Impl.java */
    public class e extends Cs {
        public e(AbstractC0485lr abstractC0485lr) {
            super(abstractC0485lr);
        }

        @Override // defpackage.Cs
        public final String c() {
            return "DELETE FROM apps";
        }
    }

    public I2(AbstractC0485lr abstractC0485lr) {
        this.a = abstractC0485lr;
        this.b = new a(abstractC0485lr);
        this.c = new b(abstractC0485lr);
        this.d = new c(abstractC0485lr);
        this.e = new d(abstractC0485lr);
        this.f = new e(abstractC0485lr);
    }

    public static G2 i(I2 i2, Cursor cursor) {
        i2.getClass();
        int iS = C0505mb.s(cursor, "id");
        int iS2 = C0505mb.s(cursor, "imagePath");
        int iS3 = C0505mb.s(cursor, MetaDataControl.TITLE_KEY);
        int iS4 = C0505mb.s(cursor, MetaDataControl.AUTHOR_KEY);
        int iS5 = C0505mb.s(cursor, SensorInfo.PROP_VERSION);
        int iS6 = C0505mb.s(cursor, "path");
        G2 g2 = new G2((iS6 == -1 || cursor.isNull(iS6)) ? null : cursor.getString(iS6), (iS3 == -1 || cursor.isNull(iS3)) ? null : cursor.getString(iS3), (iS4 == -1 || cursor.isNull(iS4)) ? null : cursor.getString(iS4), (iS5 == -1 || cursor.isNull(iS5)) ? null : cursor.getString(iS5));
        if (iS != -1) {
            g2.a = cursor.getInt(iS);
        }
        if (iS2 != -1) {
            g2.b = cursor.isNull(iS2) ? null : cursor.getString(iS2);
        }
        return g2;
    }

    @Override // defpackage.H2
    public final void a(ArrayList arrayList) {
        AbstractC0485lr abstractC0485lr = this.a;
        abstractC0485lr.b();
        abstractC0485lr.c();
        try {
            b bVar = this.c;
            bVar.getClass();
            InterfaceC0560nu interfaceC0560nuA = bVar.a();
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bVar.e(interfaceC0560nuA, it.next());
                    interfaceC0560nuA.I();
                }
                bVar.d(interfaceC0560nuA);
                abstractC0485lr.n();
                abstractC0485lr.l();
            } catch (Throwable th) {
                bVar.d(interfaceC0560nuA);
                throw th;
            }
        } catch (Throwable th2) {
            abstractC0485lr.l();
            throw th2;
        }
    }

    @Override // defpackage.H2
    public final G2 b(String str, String str2) {
        C0557nr c0557nrQ = C0557nr.q(2, "SELECT * FROM apps WHERE title = ? AND author = ?");
        if (str == null) {
            c0557nrQ.p(1);
        } else {
            c0557nrQ.j(1, str);
        }
        if (str2 == null) {
            c0557nrQ.p(2);
        } else {
            c0557nrQ.j(2, str2);
        }
        AbstractC0485lr abstractC0485lr = this.a;
        abstractC0485lr.b();
        G2 g2 = null;
        String string = null;
        Cursor cursorM = abstractC0485lr.m(c0557nrQ, null);
        try {
            int iT = C0505mb.t(cursorM, "id");
            int iT2 = C0505mb.t(cursorM, "imagePath");
            int iT3 = C0505mb.t(cursorM, MetaDataControl.TITLE_KEY);
            int iT4 = C0505mb.t(cursorM, MetaDataControl.AUTHOR_KEY);
            int iT5 = C0505mb.t(cursorM, SensorInfo.PROP_VERSION);
            int iT6 = C0505mb.t(cursorM, "path");
            if (cursorM.moveToFirst()) {
                G2 g3 = new G2(cursorM.isNull(iT6) ? null : cursorM.getString(iT6), cursorM.isNull(iT3) ? null : cursorM.getString(iT3), cursorM.isNull(iT4) ? null : cursorM.getString(iT4), cursorM.isNull(iT5) ? null : cursorM.getString(iT5));
                g3.a = cursorM.getInt(iT);
                if (!cursorM.isNull(iT2)) {
                    string = cursorM.getString(iT2);
                }
                g3.b = string;
                g2 = g3;
            }
            return g2;
        } finally {
            cursorM.close();
            c0557nrQ.t();
        }
    }

    @Override // defpackage.H2
    public final void c(ArrayList arrayList) {
        AbstractC0485lr abstractC0485lr = this.a;
        abstractC0485lr.b();
        abstractC0485lr.c();
        try {
            c cVar = this.d;
            cVar.getClass();
            InterfaceC0560nu interfaceC0560nuA = cVar.a();
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    cVar.e(interfaceC0560nuA, it.next());
                    interfaceC0560nuA.m();
                }
                cVar.d(interfaceC0560nuA);
                abstractC0485lr.n();
                abstractC0485lr.l();
            } catch (Throwable th) {
                cVar.d(interfaceC0560nuA);
                throw th;
            }
        } catch (Throwable th2) {
            abstractC0485lr.l();
            throw th2;
        }
    }

    @Override // defpackage.H2
    public final void d(G2 g2) {
        AbstractC0485lr abstractC0485lr = this.a;
        abstractC0485lr.b();
        abstractC0485lr.c();
        try {
            d dVar = this.e;
            InterfaceC0560nu interfaceC0560nuA = dVar.a();
            try {
                dVar.e(interfaceC0560nuA, g2);
                interfaceC0560nuA.m();
                dVar.d(interfaceC0560nuA);
                abstractC0485lr.n();
                abstractC0485lr.l();
            } catch (Throwable th) {
                dVar.d(interfaceC0560nuA);
                throw th;
            }
        } catch (Throwable th2) {
            abstractC0485lr.l();
            throw th2;
        }
    }

    @Override // defpackage.H2
    public final void deleteAll() {
        AbstractC0485lr abstractC0485lr = this.a;
        abstractC0485lr.b();
        e eVar = this.f;
        InterfaceC0560nu interfaceC0560nuA = eVar.a();
        abstractC0485lr.c();
        try {
            interfaceC0560nuA.m();
            abstractC0485lr.n();
        } finally {
            abstractC0485lr.l();
            eVar.d(interfaceC0560nuA);
        }
    }

    @Override // defpackage.H2
    public final Qe e(W2.b bVar) {
        String[] strArr = {"apps"};
        J2 j2 = new J2(this, bVar);
        AbstractC0485lr abstractC0485lr = this.a;
        Executor executor = abstractC0485lr.b;
        if (executor == null) {
            Bi.h("internalQueryExecutor");
            throw null;
        }
        Sr sr = Wr.a;
        Md md = new Md(executor);
        CallableC0802ul callableC0802ul = new CallableC0802ul(j2);
        Ar ar = new Ar(strArr, abstractC0485lr);
        int i = Me.a;
        Xe xe = new Xe(new Ve(new Ne(ar), md, false), md);
        int i2 = Me.a;
        C0840vn.c(i2, "bufferSize");
        Se se = new Se(xe, md, i2);
        C0646q8 c0646q8 = new C0646q8(9, callableC0802ul);
        C0840vn.c(ReverbSourceControl.DISCONNECT, "maxConcurrency");
        return new Qe(se, c0646q8);
    }

    @Override // defpackage.H2
    public final void f(G2 g2) {
        AbstractC0485lr abstractC0485lr = this.a;
        abstractC0485lr.b();
        abstractC0485lr.c();
        try {
            a aVar = this.b;
            InterfaceC0560nu interfaceC0560nuA = aVar.a();
            try {
                aVar.e(interfaceC0560nuA, g2);
                interfaceC0560nuA.I();
                aVar.d(interfaceC0560nuA);
                abstractC0485lr.n();
                abstractC0485lr.l();
            } catch (Throwable th) {
                aVar.d(interfaceC0560nuA);
                throw th;
            }
        } catch (Throwable th2) {
            abstractC0485lr.l();
            throw th2;
        }
    }

    @Override // defpackage.H2
    public final void g(G2 g2) {
        AbstractC0485lr abstractC0485lr = this.a;
        abstractC0485lr.b();
        abstractC0485lr.c();
        try {
            c cVar = this.d;
            InterfaceC0560nu interfaceC0560nuA = cVar.a();
            try {
                cVar.e(interfaceC0560nuA, g2);
                interfaceC0560nuA.m();
                cVar.d(interfaceC0560nuA);
                abstractC0485lr.n();
                abstractC0485lr.l();
            } catch (Throwable th) {
                cVar.d(interfaceC0560nuA);
                throw th;
            }
        } catch (Throwable th2) {
            abstractC0485lr.l();
            throw th2;
        }
    }

    @Override // defpackage.H2
    public final G2 get(int i) {
        C0557nr c0557nrQ = C0557nr.q(1, "SELECT * FROM apps WHERE id = ?");
        c0557nrQ.z(1, i);
        AbstractC0485lr abstractC0485lr = this.a;
        abstractC0485lr.b();
        G2 g2 = null;
        String string = null;
        Cursor cursorM = abstractC0485lr.m(c0557nrQ, null);
        try {
            int iT = C0505mb.t(cursorM, "id");
            int iT2 = C0505mb.t(cursorM, "imagePath");
            int iT3 = C0505mb.t(cursorM, MetaDataControl.TITLE_KEY);
            int iT4 = C0505mb.t(cursorM, MetaDataControl.AUTHOR_KEY);
            int iT5 = C0505mb.t(cursorM, SensorInfo.PROP_VERSION);
            int iT6 = C0505mb.t(cursorM, "path");
            if (cursorM.moveToFirst()) {
                G2 g3 = new G2(cursorM.isNull(iT6) ? null : cursorM.getString(iT6), cursorM.isNull(iT3) ? null : cursorM.getString(iT3), cursorM.isNull(iT4) ? null : cursorM.getString(iT4), cursorM.isNull(iT5) ? null : cursorM.getString(iT5));
                g3.a = cursorM.getInt(iT);
                if (!cursorM.isNull(iT2)) {
                    string = cursorM.getString(iT2);
                }
                g3.b = string;
                g2 = g3;
            }
            return g2;
        } finally {
            cursorM.close();
            c0557nrQ.t();
        }
    }

    @Override // defpackage.H2
    public final Ss h(W2.b bVar) {
        return new Ss(new V1(10, new K2(this, bVar)));
    }
}
