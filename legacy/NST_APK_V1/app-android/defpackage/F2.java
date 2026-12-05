package defpackage;

import android.app.Application;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import org.microemu.cldc.socket.proxy.ProxyInfo;

/* JADX INFO: compiled from: AppInstaller.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class F2 {
    public final int a;
    public final Application b;
    public final W2 c;
    public final File d;
    public final Uri e;
    public Ub f;
    public Ub g;
    public String h;
    public File i;
    public File j;
    public File k;
    public G2 l;
    public File m;

    public F2(String str, Uri uri, Application application, W2 w2) {
        this.a = -1;
        this.c = w2;
        if (str != null) {
            this.m = new File(str);
        }
        this.e = uri;
        this.b = application;
        this.d = new File(application.getCacheDir(), "installer");
    }

    public static Ub d(File file) {
        pz pzVar = new pz(file);
        C0759te c0759teA = pzVar.a("META-INF/MANIFEST.MF");
        if (c0759teA == null) {
            throw new IOException("JAR not have META-INF/MANIFEST.MF");
        }
        qz qzVarO = pzVar.o(c0759teA);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(20480);
            byte[] bArr = new byte[4096];
            while (true) {
                int i = qzVarO.read(bArr, 0, 4096);
                if (i == -1) {
                    Ub ub = new Ub(byteArrayOutputStream.toString());
                    qzVarO.close();
                    return ub;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                qzVarO.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    public final int a() {
        int i;
        int i2;
        String strC = this.g.c();
        G2 g2B = this.c.i.b(strC, this.g.d());
        this.l = g2B;
        if (g2B == null) {
            String strTrim = strC.replaceAll("[/\\\\:*?\"<>|]", "").trim();
            String str = X9.f;
            File file = new File(str, strTrim);
            int i3 = 1;
            while (file.exists()) {
                file = new File(str, strTrim + "_" + i3);
                i3++;
            }
            this.h = file.getName();
            this.i = file;
            return 2;
        }
        this.h = g2B.f;
        this.i = new File(X9.f, this.h);
        Ub ub = this.g;
        String str2 = this.l.e;
        if (str2 == null) {
            ub.getClass();
            return 1;
        }
        String[] strArrSplit = ub.e().split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        for (int i4 = 0; i4 < iMax; i4++) {
            if (i4 < strArrSplit.length) {
                try {
                    i = Integer.parseInt(strArrSplit[i4].trim());
                } catch (NumberFormatException unused) {
                    i = 0;
                }
            } else {
                i = 0;
            }
            if (i4 < strArrSplit2.length) {
                try {
                    i2 = Integer.parseInt(strArrSplit2[i4].trim());
                } catch (NumberFormatException unused2) {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            if (i != i2) {
                return Integer.signum(i - i2);
            }
        }
        return 0;
    }

    public final void b() {
        File file = this.k;
        if (file != null) {
            Be.d(file);
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x035e A[PHI: r0 r6
      0x035e: PHI (r0v10 'e' java.io.IOException) = (r0v8 'e' java.io.IOException), (r0v9 'e' java.io.IOException), (r0v12 'e' java.io.IOException) binds: [B:172:0x035c, B:176:0x0365, B:174:0x0362] A[DONT_GENERATE, DONT_INLINE]
      0x035e: PHI (r6v9 java.net.HttpURLConnection) = (r6v7 java.net.HttpURLConnection), (r6v8 java.net.HttpURLConnection), (r6v10 java.net.HttpURLConnection) binds: [B:172:0x035c, B:176:0x0365, B:174:0x0362] A[DONT_GENERATE, DONT_INLINE]] */
    public final void c(Ss.a aVar) {
        HttpURLConnection httpURLConnection;
        boolean z;
        int i = this.a;
        if (i != -1) {
            this.l = this.c.i.get(i);
            this.j = new File(this.l.b(), "/res.jar");
            this.g = new Ub(new File(this.l.b(), "/converted.dex.conf"), false);
            this.h = this.l.f;
            this.i = new File(X9.f, this.h);
            aVar.a(0);
            return;
        }
        Uri uri = this.e;
        boolean zEquals = uri.getScheme().equals("content");
        boolean zEquals2 = ProxyInfo.TYPE_HTTP.equals(uri.getScheme());
        File file = this.d;
        if (!zEquals2 && !"https".equals(uri.getScheme())) {
            this.m = Be.f(this.b, uri);
            z = true;
        } else {
            if (!file.exists() && !file.mkdirs()) {
                throw new Q6("Can't create cache dir");
            }
            this.m = new File(file, "tmp.jad");
            HttpURLConnection httpURLConnection2 = null;
            try {
                HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL(uri.toString()).openConnection();
                try {
                    httpURLConnection3.setInstanceFollowRedirects(true);
                    httpURLConnection3.setReadTimeout(180000);
                    httpURLConnection3.setConnectTimeout(15000);
                    int responseCode = httpURLConnection3.getResponseCode();
                    if (responseCode == 301 || responseCode == 302) {
                        String headerField = httpURLConnection3.getHeaderField("Location");
                        httpURLConnection3.disconnect();
                        HttpURLConnection httpURLConnection4 = (HttpURLConnection) new URL(headerField).openConnection();
                        try {
                            httpURLConnection4.setInstanceFollowRedirects(true);
                            httpURLConnection4.setReadTimeout(180000);
                            httpURLConnection4.setConnectTimeout(15000);
                            httpURLConnection = httpURLConnection4;
                        } catch (FileNotFoundException e) {
                            e = e;
                            httpURLConnection2 = httpURLConnection4;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            b();
                            throw new Q6("Can't download jad", e);
                        } catch (MalformedURLException e2) {
                            e = e2;
                            httpURLConnection2 = httpURLConnection4;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            b();
                            throw new Q6("Can't download jad", e);
                        } catch (IOException e3) {
                            e = e3;
                            httpURLConnection2 = httpURLConnection4;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            b();
                            throw new Q6("Can't download jad", e);
                        } catch (Throwable th) {
                            th = th;
                            httpURLConnection2 = httpURLConnection4;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            throw th;
                        }
                    } else {
                        httpURLConnection = httpURLConnection3;
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(this.m);
                        try {
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int i2 = inputStream.read(bArr);
                                if (i2 <= 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i2);
                                }
                            }
                            fileOutputStream.close();
                            inputStream.close();
                            httpURLConnection.disconnect();
                            httpURLConnection.disconnect();
                            z = false;
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                    throw th2;
                                } catch (Exception unused) {
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        if (inputStream == null) {
                            throw th4;
                        }
                        try {
                            inputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th4, th5);
                            throw th4;
                        }
                    }
                } catch (FileNotFoundException e4) {
                    e = e4;
                    httpURLConnection2 = httpURLConnection3;
                } catch (MalformedURLException e5) {
                    e = e5;
                    httpURLConnection2 = httpURLConnection3;
                } catch (IOException e6) {
                    e = e6;
                    httpURLConnection2 = httpURLConnection3;
                } catch (Throwable th6) {
                    th = th6;
                    httpURLConnection2 = httpURLConnection3;
                }
            } catch (FileNotFoundException e7) {
                e = e7;
            } catch (MalformedURLException e8) {
                e = e8;
            } catch (IOException e9) {
                e = e9;
            } catch (Throwable th7) {
                th = th7;
            }
        }
        String name = this.m.getName();
        if (name.toLowerCase().endsWith(".jad")) {
            Ub ub = new Ub(this.m, true);
            this.g = ub;
            String str = (String) ub.b.get("MIDlet-Jar-URL");
            if (str == null) {
                throw new Q6("Jad not have MIDlet-Jar-URL");
            }
            Uri uri2 = Uri.parse(str);
            String scheme = uri2.getScheme();
            String host = uri2.getHost();
            if (z && scheme == null && host == null) {
                if (zEquals && !Be.i()) {
                    aVar.a(4);
                    return;
                }
                File file2 = this.m;
                File parentFile = file2.getParentFile();
                String str2 = (String) this.g.b.get("MIDlet-Jar-URL");
                File file3 = new File(parentFile, str2);
                if (!file3.exists()) {
                    String name2 = file2.getName();
                    file3 = new File(parentFile, name2.substring(0, name2.length() - 4) + ".jar");
                    if (!file3.exists()) {
                        throw new Q6(P5.l("Jar-file not found for url: ", str2));
                    }
                }
                this.j = file3;
                Ub ubD = d(file3);
                this.f = ubD;
                if (!ubD.equals(this.g)) {
                    aVar.a(3);
                    return;
                }
            }
        } else if (!name.toLowerCase().endsWith(".kjx")) {
            File file4 = this.m;
            this.j = file4;
            this.g = d(file4);
        } else {
            if (!file.exists() && !file.mkdirs()) {
                throw new Q6("Can't create cache dir");
            }
            try {
                DataInputStream dataInputStream = new DataInputStream(new FileInputStream(this.m));
                try {
                    byte[] bArr2 = new byte[3];
                    dataInputStream.readFully(bArr2, 0, 3);
                    if (!Arrays.equals(bArr2, "KJX".getBytes())) {
                        throw new Q6("Magic KJX does not match: ".concat(new String(bArr2)));
                    }
                    dataInputStream.readByte();
                    dataInputStream.skipBytes(dataInputStream.readByte());
                    int unsignedShort = dataInputStream.readUnsignedShort();
                    int i3 = dataInputStream.readByte();
                    byte[] bArr3 = new byte[i3];
                    dataInputStream.readFully(bArr3, 0, i3);
                    String str3 = new String(bArr3);
                    byte[] bArr4 = new byte[2048];
                    File file5 = new File(file, str3);
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file5);
                    while (unsignedShort > 0) {
                        try {
                            int i4 = dataInputStream.read(bArr4, 0, Math.min(unsignedShort, 2048));
                            fileOutputStream2.write(bArr4, 0, i4);
                            unsignedShort -= i4;
                        } catch (Throwable th8) {
                            try {
                                fileOutputStream2.close();
                                throw th8;
                            } catch (Throwable th9) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th8, th9);
                                    throw th8;
                                } catch (Exception unused2) {
                                    throw th8;
                                }
                            }
                        }
                    }
                    fileOutputStream2.close();
                    File file6 = new File(file, str3.substring(0, str3.length() - 4) + ".jar");
                    FileOutputStream fileOutputStream3 = new FileOutputStream(file6);
                    while (true) {
                        try {
                            int i5 = dataInputStream.read(bArr4);
                            if (i5 <= 0) {
                                break;
                            } else {
                                fileOutputStream3.write(bArr4, 0, i5);
                            }
                        } catch (Throwable th10) {
                            try {
                                fileOutputStream3.close();
                                throw th10;
                            } catch (Throwable th11) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th10, th11);
                                    throw th10;
                                } catch (Exception unused3) {
                                    throw th10;
                                }
                            }
                        }
                    }
                    fileOutputStream3.close();
                    this.m = file5;
                    this.j = file6;
                    dataInputStream.close();
                    this.g = new Ub(this.m, true);
                } catch (Throwable th12) {
                    try {
                        dataInputStream.close();
                        throw th12;
                    } catch (Throwable th13) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th12, th13);
                            throw th12;
                        } catch (Exception unused4) {
                            throw th12;
                        }
                    }
                }
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        aVar.a(Integer.valueOf(a()));
    }

    public F2(int i, Application application, W2 w2) {
        this.a = i;
        this.b = application;
        this.c = w2;
        this.d = new File(application.getCacheDir(), "installer");
    }
}
