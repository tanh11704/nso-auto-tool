package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import javax.microedition.io.HttpConnection;

/* JADX INFO: compiled from: NetworkUtility.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Wm {

    /* JADX INFO: compiled from: NetworkUtility.java */
    public static class a {
        public final String a;
        public final Dy b;

        public a(String str, Dy dy) {
            this.a = str;
            this.b = dy;
        }
    }

    public static Vm a(Oq<?> oq, long j, List<Ng> list) {
        InterfaceC0357i5.a aVar = oq.m;
        if (aVar == null) {
            return new Vm(HttpConnection.HTTP_NOT_MODIFIED, null, true, j, list);
        }
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator<Ng> it = list.iterator();
            while (it.hasNext()) {
                treeSet.add(it.next().a);
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List<Ng> list2 = aVar.h;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (Ng ng : aVar.h) {
                    if (!treeSet.contains(ng.a)) {
                        arrayList.add(ng);
                    }
                }
            }
        } else if (!aVar.g.isEmpty()) {
            for (Map.Entry<String, String> entry : aVar.g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new Ng(entry.getKey(), entry.getValue()));
                }
            }
        }
        return new Vm(HttpConnection.HTTP_NOT_MODIFIED, aVar.a, true, j, arrayList);
    }

    public static byte[] b(InputStream inputStream, int i, C0249f5 c0249f5) throws Throwable {
        byte[] bArrA;
        C0127bp c0127bp = new C0127bp(c0249f5, i);
        try {
            bArrA = c0249f5.a(1024);
            while (true) {
                try {
                    int i2 = inputStream.read(bArrA);
                    if (i2 == -1) {
                        break;
                    }
                    c0127bp.write(bArrA, 0, i2);
                } catch (Throwable th) {
                    th = th;
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                        Ey.c("Error occurred when closing InputStream", new Object[0]);
                    }
                    c0249f5.b(bArrA);
                    c0127bp.close();
                    throw th;
                }
            }
            byte[] byteArray = c0127bp.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Ey.c("Error occurred when closing InputStream", new Object[0]);
            }
            c0249f5.b(bArrA);
            c0127bp.close();
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            bArrA = null;
        }
    }
}
