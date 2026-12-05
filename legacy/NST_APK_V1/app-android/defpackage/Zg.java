package defpackage;

import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.microedition.io.HttpConnection;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: HurlStack.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Zg extends AbstractC0713s4 {
    public final SSLSocketFactory c;

    /* JADX INFO: compiled from: HurlStack.java */
    public static class a extends FilterInputStream {
        public final HttpURLConnection b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(HttpURLConnection httpURLConnection) {
            InputStream errorStream;
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (IOException unused) {
                errorStream = httpURLConnection.getErrorStream();
            }
            super(errorStream);
            this.b = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            super.close();
            this.b.disconnect();
        }
    }

    public Zg(C0275fv c0275fv) {
        this.c = c0275fv;
    }

    public static void o(HttpURLConnection httpURLConnection, Oq oq, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
        }
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }

    public static ArrayList p(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new Ng((String) entry.getKey(), (String) it.next()));
                }
            }
        }
        return arrayList;
    }

    public static void q(HttpURLConnection httpURLConnection, Oq oq) throws IOException {
        switch (oq.c) {
            case -1:
                return;
            case 0:
                httpURLConnection.setRequestMethod(HttpConnection.GET);
                return;
            case 1:
                httpURLConnection.setRequestMethod(HttpConnection.POST);
                byte[] bArrD = oq.d();
                if (bArrD != null) {
                    o(httpURLConnection, oq, bArrD);
                    return;
                }
                return;
            case 2:
                httpURLConnection.setRequestMethod("PUT");
                byte[] bArrD2 = oq.d();
                if (bArrD2 != null) {
                    o(httpURLConnection, oq, bArrD2);
                    return;
                }
                return;
            case 3:
                httpURLConnection.setRequestMethod("DELETE");
                return;
            case 4:
                httpURLConnection.setRequestMethod(HttpConnection.HEAD);
                return;
            case 5:
                httpURLConnection.setRequestMethod("OPTIONS");
                return;
            case 6:
                httpURLConnection.setRequestMethod("TRACE");
                return;
            case 7:
                httpURLConnection.setRequestMethod("PATCH");
                byte[] bArrD3 = oq.d();
                if (bArrD3 != null) {
                    o(httpURLConnection, oq, bArrD3);
                    return;
                }
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    @Override // defpackage.AbstractC0713s4
    public final Yg c(Oq<?> oq, Map<String, String> map) throws Throwable {
        SSLSocketFactory sSLSocketFactory;
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(oq.f());
        URL url = new URL(oq.d);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int i = oq.l.a;
        httpURLConnection.setConnectTimeout(i);
        httpURLConnection.setReadTimeout(i);
        boolean z = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if ("https".equals(url.getProtocol()) && (sSLSocketFactory = this.c) != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
        }
        try {
            for (String str : map2.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) map2.get(str));
            }
            q(httpURLConnection, oq);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (oq.c == 4 || ((100 <= responseCode && responseCode < 200) || responseCode == 204 || responseCode == 304)) {
                Yg yg = new Yg(responseCode, p(httpURLConnection.getHeaderFields()), -1, null);
                httpURLConnection.disconnect();
                return yg;
            }
            try {
                return new Yg(responseCode, p(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new a(httpURLConnection));
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
