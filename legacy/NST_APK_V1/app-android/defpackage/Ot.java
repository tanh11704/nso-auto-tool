package defpackage;

import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: compiled from: StringRequest.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Ot extends Oq<String> {
    public final Object o;
    public final C0129br.b<String> p;

    public Ot(P5 p5, J1 j1) {
        super(j1);
        this.o = new Object();
        this.p = p5;
    }

    @Override // defpackage.Oq
    public final void b(String str) {
        synchronized (this.o) {
        }
    }

    @Override // defpackage.Oq
    public final C0129br<String> k(Vm vm) {
        String str;
        boolean z;
        long j;
        long j2;
        long j3;
        long j4;
        InterfaceC0357i5.a aVar;
        long j5;
        Map<String, String> map = vm.b;
        byte[] bArr = vm.a;
        try {
            str = new String(bArr, Xg.a(map));
        } catch (UnsupportedEncodingException unused) {
            str = new String(bArr);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map != null) {
            String str2 = map.get("Date");
            long jB = str2 != null ? Xg.b(str2) : 0L;
            String str3 = map.get("Cache-Control");
            int i = 0;
            if (str3 != null) {
                String[] strArrSplit = str3.split(",", 0);
                z = false;
                j = 0;
                j2 = 0;
                while (true) {
                    if (i < strArrSplit.length) {
                        String strTrim = strArrSplit[i].trim();
                        if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                            str = str;
                            aVar = null;
                        } else {
                            if (strTrim.startsWith("max-age=")) {
                                try {
                                    j = Long.parseLong(strTrim.substring(8));
                                } catch (Exception unused2) {
                                }
                            } else if (strTrim.startsWith("stale-while-revalidate=")) {
                                j2 = Long.parseLong(strTrim.substring(23));
                            } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                                z = true;
                            }
                            i++;
                        }
                    } else {
                        i = 1;
                    }
                }
            } else {
                z = false;
                j = 0;
                j2 = 0;
            }
            String str4 = map.get("Expires");
            long jB2 = str4 != null ? Xg.b(str4) : 0L;
            String str5 = map.get("Last-Modified");
            long jB3 = str5 != null ? Xg.b(str5) : 0L;
            String str6 = map.get("ETag");
            if (i != 0) {
                j4 = jCurrentTimeMillis + (j * 1000);
                if (z) {
                    j5 = j4;
                } else {
                    Long.signum(j2);
                    j5 = (j2 * 1000) + j4;
                }
                j3 = j5;
            } else {
                j3 = 0;
                if (jB <= 0 || jB2 < jB) {
                    j4 = 0;
                } else {
                    j4 = jCurrentTimeMillis + (jB2 - jB);
                    j3 = j4;
                }
            }
            aVar = new InterfaceC0357i5.a();
            aVar.a = bArr;
            aVar.b = str6;
            aVar.f = j4;
            aVar.e = j3;
            aVar.c = jB;
            aVar.d = jB3;
            aVar.g = map;
            aVar.h = vm.c;
        } else {
            str = str;
            aVar = null;
        }
        return new C0129br<>(str, aVar);
    }
}
