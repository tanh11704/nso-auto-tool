package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: ZipFile.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class pz implements Closeable {
    public final File b;
    public rz c;
    public final ArrayList d = new ArrayList();

    public pz(File file) {
        if (file == null) {
            throw new IllegalArgumentException("input zip file parameter is null");
        }
        this.b = file;
    }

    public final C0759te a(String str) {
        if (str == null || str.trim().length() <= 0) {
            throw new oz("input file name is emtpy or null, cannot get FileHeader");
        }
        t();
        rz rzVar = this.c;
        if (rzVar == null || rzVar.b == null) {
            return null;
        }
        C0759te c0759teR = C0509mf.r(rzVar, str);
        if (c0759teR != null) {
            return c0759teR;
        }
        String strReplaceAll = str.replaceAll("\\\\", "/");
        C0759te c0759teR2 = C0509mf.r(rzVar, strReplaceAll);
        return c0759teR2 == null ? C0509mf.r(rzVar, strReplaceAll.replaceAll("/", "\\\\")) : c0759teR2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InputStream) it.next()).close();
        }
        arrayList.clear();
    }

    public final qz o(C0759te c0759te) throws IOException {
        t();
        rz rzVar = this.c;
        if (rzVar == null) {
            throw new oz("zip model is null, cannot get inputstream");
        }
        AbstractC0667qt abstractC0667qt = null;
        try {
            AbstractC0667qt abstractC0667qtC = Vi.c(rzVar);
            try {
                if (abstractC0667qtC.d) {
                    int i = abstractC0667qtC.e;
                    int i2 = c0759te.s;
                    if (i != i2) {
                        abstractC0667qtC.o(i2);
                        abstractC0667qtC.e = c0759te.s;
                    }
                }
                abstractC0667qtC.b.seek(c0759te.u);
                qz qzVar = new qz(abstractC0667qtC, null);
                if (qzVar.o(c0759te) == null) {
                    throw new oz("Could not locate local file header for corresponding file header");
                }
                this.d.add(qzVar);
                return qzVar;
            } catch (IOException e) {
                e = e;
                abstractC0667qt = abstractC0667qtC;
                if (abstractC0667qt != null) {
                    abstractC0667qt.close();
                }
                throw e;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    public final RandomAccessFile q() throws IOException {
        File file = this.b;
        if (!file.getName().endsWith(".zip.001")) {
            return new RandomAccessFile(file, "r");
        }
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(".");
        if (iLastIndexOf != -1) {
            name = name.substring(0, iLastIndexOf);
        }
        File[] fileArrListFiles = file.getParentFile().listFiles(new Ae(name));
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        } else {
            Arrays.sort(fileArrListFiles);
        }
        C0732sn c0732sn = new C0732sn(file, fileArrListFiles);
        c0732sn.a(c0732sn.c.length - 1);
        return c0732sn;
    }

    public final void t() throws oz {
        if (this.c != null) {
            return;
        }
        File file = this.b;
        if (!file.exists()) {
            rz rzVar = new rz();
            this.c = rzVar;
            rzVar.g = file;
            return;
        }
        if (!file.canRead()) {
            throw new oz("no read access for the input zip file");
        }
        try {
            RandomAccessFile randomAccessFileQ = q();
            try {
                rz rzVarK = new C0391j5(3).k(randomAccessFileQ, new C0321h5(4096, 2));
                this.c = rzVarK;
                rzVarK.g = file;
                randomAccessFileQ.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        randomAccessFileQ.close();
                    } catch (Throwable th3) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                        } catch (Exception unused) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (oz e) {
            throw e;
        } catch (IOException e2) {
            throw new oz(e2);
        }
    }

    public final String toString() {
        return this.b.toString();
    }
}
