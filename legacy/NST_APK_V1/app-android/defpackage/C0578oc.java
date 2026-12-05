package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import com.arthenica.mobileffmpeg.Config;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: oc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DiskBasedCache.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0578oc implements InterfaceC0357i5 {
    public final c c;
    public final LinkedHashMap a = new LinkedHashMap(16, 0.75f, true);
    public long b = 0;
    public final int d = 5242880;

    /* JADX INFO: renamed from: oc$c */
    /* JADX INFO: compiled from: DiskBasedCache.java */
    public interface c {
    }

    public C0578oc(By by) {
        this.c = by;
    }

    public static String c(String str) {
        int length = str.length() / 2;
        return String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode());
    }

    public static int h(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        throw new EOFException();
    }

    public static int i(InputStream inputStream) {
        return (h(inputStream) << 24) | h(inputStream) | (h(inputStream) << 8) | (h(inputStream) << 16);
    }

    public static long j(InputStream inputStream) {
        return (((long) h(inputStream)) & 255) | ((((long) h(inputStream)) & 255) << 8) | ((((long) h(inputStream)) & 255) << 16) | ((((long) h(inputStream)) & 255) << 24) | ((((long) h(inputStream)) & 255) << 32) | ((((long) h(inputStream)) & 255) << 40) | ((((long) h(inputStream)) & 255) << 48) | ((255 & ((long) h(inputStream))) << 56);
    }

    public static String k(b bVar) {
        return new String(m(bVar, j(bVar)), "UTF-8");
    }

    public static byte[] m(b bVar, long j) throws IOException {
        long j2 = bVar.b - bVar.c;
        if (j >= 0 && j <= j2) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(bVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j + ", maxLength=" + j2);
    }

    public static void n(BufferedOutputStream bufferedOutputStream, int i) throws IOException {
        bufferedOutputStream.write(i & Config.RETURN_CODE_CANCEL);
        bufferedOutputStream.write((i >> 8) & Config.RETURN_CODE_CANCEL);
        bufferedOutputStream.write((i >> 16) & Config.RETURN_CODE_CANCEL);
        bufferedOutputStream.write((i >> 24) & Config.RETURN_CODE_CANCEL);
    }

    public static void o(BufferedOutputStream bufferedOutputStream, long j) throws IOException {
        bufferedOutputStream.write((byte) j);
        bufferedOutputStream.write((byte) (j >>> 8));
        bufferedOutputStream.write((byte) (j >>> 16));
        bufferedOutputStream.write((byte) (j >>> 24));
        bufferedOutputStream.write((byte) (j >>> 32));
        bufferedOutputStream.write((byte) (j >>> 40));
        bufferedOutputStream.write((byte) (j >>> 48));
        bufferedOutputStream.write((byte) (j >>> 56));
    }

    public static void p(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        o(bufferedOutputStream, bytes.length);
        bufferedOutputStream.write(bytes, 0, bytes.length);
    }

    public final synchronized InterfaceC0357i5.a a(String str) {
        a aVar = (a) this.a.get(str);
        if (aVar == null) {
            return null;
        }
        File fileB = b(str);
        try {
            b bVar = new b(new BufferedInputStream(new FileInputStream(fileB)), fileB.length());
            try {
                a aVarA = a.a(bVar);
                if (TextUtils.equals(str, aVarA.b)) {
                    InterfaceC0357i5.a aVarB = aVar.b(m(bVar, bVar.b - bVar.c));
                    bVar.close();
                    return aVarB;
                }
                Ey.a("%s: key=%s, found=%s", fileB.getAbsolutePath(), str, aVarA.b);
                a aVar2 = (a) this.a.remove(str);
                if (aVar2 != null) {
                    this.b -= aVar2.a;
                }
                bVar.close();
                return null;
            } catch (Throwable th) {
                bVar.close();
                throw th;
            }
        } catch (IOException e) {
            Ey.a("%s: %s", fileB.getAbsolutePath(), e.toString());
            l(str);
            return null;
        }
    }

    public final File b(String str) {
        return new File(((By) this.c).a(), c(str));
    }

    public final synchronized void d() {
        synchronized (this) {
            try {
                File fileA = ((By) this.c).a();
                if (!fileA.exists()) {
                    if (!fileA.mkdirs()) {
                        Ey.b("Unable to create cache dir %s", fileA.getAbsolutePath());
                    }
                    return;
                }
                File[] fileArrListFiles = fileA.listFiles();
                if (fileArrListFiles == null) {
                    return;
                }
                for (File file : fileArrListFiles) {
                    try {
                        long length = file.length();
                        b bVar = new b(new BufferedInputStream(new FileInputStream(file)), length);
                        try {
                            a aVarA = a.a(bVar);
                            aVarA.a = length;
                            g(aVarA.b, aVarA);
                            bVar.close();
                        } catch (Throwable th) {
                            bVar.close();
                            throw th;
                        }
                    } catch (IOException unused) {
                        file.delete();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e() {
        long j = this.b;
        int i = this.d;
        if (j < i) {
            return;
        }
        if (Ey.a) {
            Ey.c("Pruning old cache entries.", new Object[0]);
        }
        long j2 = this.b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator it = this.a.entrySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            a aVar = (a) ((Map.Entry) it.next()).getValue();
            if (b(aVar.b).delete()) {
                this.b -= aVar.a;
            } else {
                String str = aVar.b;
                Ey.a("Could not delete cache entry for key=%s, filename=%s", str, c(str));
            }
            it.remove();
            i2++;
            if (this.b < i * 0.9f) {
                break;
            }
        }
        if (Ey.a) {
            Ey.c("pruned %d files, %d bytes, %d ms", Integer.valueOf(i2), Long.valueOf(this.b - j2), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    public final synchronized void f(String str, InterfaceC0357i5.a aVar) {
        long j = this.b;
        byte[] bArr = aVar.a;
        long length = j + ((long) bArr.length);
        int i = this.d;
        if (length > i && bArr.length > i * 0.9f) {
            return;
        }
        File fileB = b(str);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileB));
            a aVar2 = new a(str, aVar);
            if (!aVar2.c(bufferedOutputStream)) {
                bufferedOutputStream.close();
                Ey.a("Failed to write header for %s", fileB.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(aVar.a);
            bufferedOutputStream.close();
            aVar2.a = fileB.length();
            g(str, aVar2);
            e();
        } catch (IOException unused) {
            if (!fileB.delete()) {
                Ey.a("Could not clean up file %s", fileB.getAbsolutePath());
            }
            if (!((By) this.c).a().exists()) {
                Ey.a("Re-initializing cache after external clearing.", new Object[0]);
                this.a.clear();
                this.b = 0L;
                d();
            }
        }
    }

    public final void g(String str, a aVar) {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(str)) {
            this.b = (aVar.a - ((a) linkedHashMap.get(str)).a) + this.b;
        } else {
            this.b += aVar.a;
        }
        linkedHashMap.put(str, aVar);
    }

    public final synchronized void l(String str) {
        boolean zDelete = b(str).delete();
        a aVar = (a) this.a.remove(str);
        if (aVar != null) {
            this.b -= aVar.a;
        }
        if (!zDelete) {
            Ey.a("Could not delete cache entry for key=%s, filename=%s", str, c(str));
        }
    }

    /* JADX INFO: renamed from: oc$b */
    /* JADX INFO: compiled from: DiskBasedCache.java */
    public static class b extends FilterInputStream {
        public final long b;
        public long c;

        public b(BufferedInputStream bufferedInputStream, long j) {
            super(bufferedInputStream);
            this.b = j;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read() throws IOException {
            int i = super.read();
            if (i != -1) {
                this.c++;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = super.read(bArr, i, i2);
            if (i3 != -1) {
                this.c += (long) i3;
            }
            return i3;
        }
    }

    /* JADX INFO: renamed from: oc$a */
    /* JADX INFO: compiled from: DiskBasedCache.java */
    public static class a {
        public long a;
        public final String b;
        public final String c;
        public final long d;
        public final long e;
        public final long f;
        public final long g;
        public final List<Ng> h;

        public a(String str, String str2, long j, long j2, long j3, long j4, List<Ng> list) {
            this.b = str;
            this.c = "".equals(str2) ? null : str2;
            this.d = j;
            this.e = j2;
            this.f = j3;
            this.g = j4;
            this.h = list;
        }

        public static a a(b bVar) throws IOException {
            if (C0578oc.i(bVar) != 538247942) {
                throw new IOException();
            }
            String strK = C0578oc.k(bVar);
            String strK2 = C0578oc.k(bVar);
            long j = C0578oc.j(bVar);
            long j2 = C0578oc.j(bVar);
            long j3 = C0578oc.j(bVar);
            long j4 = C0578oc.j(bVar);
            int i = C0578oc.i(bVar);
            if (i < 0) {
                throw new IOException(Yt.c(i, "readHeaderList size="));
            }
            List listEmptyList = i == 0 ? Collections.emptyList() : new ArrayList();
            for (int i2 = 0; i2 < i; i2++) {
                listEmptyList.add(new Ng(C0578oc.k(bVar).intern(), C0578oc.k(bVar).intern()));
            }
            return new a(strK, strK2, j, j2, j3, j4, listEmptyList);
        }

        public final InterfaceC0357i5.a b(byte[] bArr) {
            InterfaceC0357i5.a aVar = new InterfaceC0357i5.a();
            aVar.a = bArr;
            aVar.b = this.c;
            aVar.c = this.d;
            aVar.d = this.e;
            aVar.e = this.f;
            aVar.f = this.g;
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            List<Ng> list = this.h;
            for (Ng ng : list) {
                treeMap.put(ng.a, ng.b);
            }
            aVar.g = treeMap;
            aVar.h = Collections.unmodifiableList(list);
            return aVar;
        }

        public final boolean c(BufferedOutputStream bufferedOutputStream) {
            try {
                C0578oc.n(bufferedOutputStream, 538247942);
                C0578oc.p(bufferedOutputStream, this.b);
                String str = this.c;
                if (str == null) {
                    str = "";
                }
                C0578oc.p(bufferedOutputStream, str);
                C0578oc.o(bufferedOutputStream, this.d);
                C0578oc.o(bufferedOutputStream, this.e);
                C0578oc.o(bufferedOutputStream, this.f);
                C0578oc.o(bufferedOutputStream, this.g);
                List<Ng> list = this.h;
                if (list != null) {
                    C0578oc.n(bufferedOutputStream, list.size());
                    for (Ng ng : list) {
                        C0578oc.p(bufferedOutputStream, ng.a);
                        C0578oc.p(bufferedOutputStream, ng.b);
                    }
                } else {
                    C0578oc.n(bufferedOutputStream, 0);
                }
                bufferedOutputStream.flush();
                return true;
            } catch (IOException e) {
                Ey.a("%s", e.toString());
                return false;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List<Ng>] */
        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
        public a(String str, InterfaceC0357i5.a aVar) {
            String str2 = aVar.b;
            long j = aVar.c;
            long j2 = aVar.d;
            long j3 = aVar.e;
            long j4 = aVar.f;
            ?? arrayList = aVar.h;
            if (arrayList == 0) {
                Map<String, String> map = aVar.g;
                arrayList = new ArrayList(map.size());
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    arrayList.add(new Ng(entry.getKey(), entry.getValue()));
                }
            }
            this(str, str2, j, j2, j3, j4, arrayList);
        }
    }
}
