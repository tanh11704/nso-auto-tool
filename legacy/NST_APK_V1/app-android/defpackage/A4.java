package defpackage;

import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;

/* JADX INFO: compiled from: BasicNetwork.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class A4 implements Sm {
    public final AbstractC0713s4 a;
    public final C0249f5 b;

    public A4(Zg zg) {
        C0249f5 c0249f5 = new C0249f5();
        this.a = zg;
        this.b = c0249f5;
    }

    public final Vm a(Oq<?> oq) throws Dy {
        Wm.a aVar;
        String str;
        int i;
        Map mapEmptyMap;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            Yg yg = null;
            try {
                InterfaceC0357i5.a aVar2 = oq.m;
                if (aVar2 == null) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map = new HashMap();
                    String str2 = aVar2.b;
                    if (str2 != null) {
                        map.put("If-None-Match", str2);
                    }
                    long j = aVar2.d;
                    if (j > 0) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                        map.put("If-Modified-Since", simpleDateFormat.format(new Date(j)));
                    }
                    mapEmptyMap = map;
                }
                Yg ygC = this.a.c(oq, mapEmptyMap);
                try {
                    int i2 = ygC.a;
                    List listUnmodifiableList = Collections.unmodifiableList(ygC.b);
                    if (i2 == 304) {
                        return Wm.a(oq, SystemClock.elapsedRealtime() - jElapsedRealtime, listUnmodifiableList);
                    }
                    InputStream inputStream = ygC.d;
                    if (inputStream == null) {
                        inputStream = null;
                    }
                    byte[] bArrB = inputStream != null ? Wm.b(inputStream, ygC.c, this.b) : new byte[0];
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (Ey.a || jElapsedRealtime2 > 3000) {
                        Ey.a("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", oq, Long.valueOf(jElapsedRealtime2), bArrB != null ? Integer.valueOf(bArrB.length) : "null", Integer.valueOf(i2), Integer.valueOf(oq.l.b));
                    }
                    if (i2 < 200 || i2 > 299) {
                        throw new IOException();
                    }
                    return new Vm(i2, bArrB, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listUnmodifiableList);
                } catch (IOException e) {
                    e = e;
                    yg = ygC;
                    if (e instanceof SocketTimeoutException) {
                        aVar = new Wm.a("socket", new A3(1));
                    } else {
                        boolean z = e instanceof MalformedURLException;
                        String str3 = oq.d;
                        if (z) {
                            throw new RuntimeException("Bad URL " + str3, e);
                        }
                        if (yg == null) {
                            throw new C0231en(e);
                        }
                        int i3 = yg.a;
                        Ey.b("Unexpected response code %d for %s", Integer.valueOf(i3), str3);
                        if (0 != 0) {
                            List<Ng> listUnmodifiableList2 = Collections.unmodifiableList(yg.b);
                            SystemClock.elapsedRealtime();
                            if (listUnmodifiableList2 != null) {
                                if (listUnmodifiableList2.isEmpty()) {
                                    Collections.emptyMap();
                                } else {
                                    TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                                    for (Ng ng : listUnmodifiableList2) {
                                        treeMap.put(ng.a, ng.b);
                                    }
                                }
                            }
                            if (listUnmodifiableList2 != null) {
                                Collections.unmodifiableList(listUnmodifiableList2);
                            }
                            if (i3 != 401 && i3 != 403) {
                                if (i3 < 400 || i3 > 499) {
                                    throw new Um(1);
                                }
                                throw new C0217e9();
                            }
                            aVar = new Wm.a("auth", new A3(0));
                        } else {
                            aVar = new Wm.a("network", new Um(0));
                        }
                    }
                    str = aVar.a;
                    C0864wb c0864wb = oq.l;
                    i = c0864wb.a;
                    try {
                        Dy dy = aVar.b;
                        int i4 = c0864wb.b + 1;
                        c0864wb.b = i4;
                        c0864wb.a = ((int) (i * 1.0f)) + i;
                        if (i4 > 1) {
                            throw dy;
                        }
                        oq.a(str + "-retry [timeout=" + i + "]");
                    } catch (Dy e2) {
                        oq.a(str + "-timeout-giveup [timeout=" + i + "]");
                        throw e2;
                    }
                }
            } catch (IOException e3) {
                e = e3;
            }
            oq.a(str + "-retry [timeout=" + i + "]");
        }
    }
}
