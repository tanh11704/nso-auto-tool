package defpackage;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: StreamReader.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ht {
    public final InputStream a;
    public int b;
    public int c;
    public Uf<? super String, Boolean> d;

    public Ht(InputStream inputStream) {
        Bi.e("inputStream", inputStream);
        this.a = inputStream;
        this.b = -1;
        this.c = -1;
        this.d = null;
    }

    public final String a() {
        String strY;
        int i;
        int i2 = this.c;
        InputStream inputStream = this.a;
        if (i2 == -1) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, C0825v8.a), 8192);
            try {
                strY = C0509mf.y(bufferedReader);
                C0548ni.l(bufferedReader, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0548ni.l(bufferedReader, th);
                    throw th2;
                }
            }
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis() + ((long) this.c);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (true) {
                    int i3 = 0;
                    while (System.currentTimeMillis() < jCurrentTimeMillis && i3 < 8192 && (i = inputStream.read(bArr, i3, Math.min(inputStream.available(), 8192 - i3))) != -1) {
                        i3 += i;
                    }
                    if (i3 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                }
                String string = byteArrayOutputStream.toString();
                C0548ni.l(inputStream, null);
                Bi.d("inputStream.use { input …tput.toString()\n        }", string);
                strY = string;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    C0548ni.l(inputStream, th3);
                    throw th4;
                }
            }
        }
        Uf<? super String, Boolean> uf = this.d;
        if (uf == null) {
            return this.b == -1 ? strY : C0467l9.T(C0467l9.U(Vt.S(strY, new String[]{"\\r?\\n"}, 0, 6), this.b), "\n", null, 62);
        }
        List listS = Vt.S(strY, new String[]{"\\r?\\n"}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (uf.d(obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        int i4 = this.b;
        List listU = arrayList;
        if (i4 != -1) {
            listU = C0467l9.U(arrayList, i4);
        }
        return C0467l9.T(listU, "\n", null, 62);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Ht(File file) {
        this(new FileInputStream(file));
        Bi.e("file", file);
    }
}
