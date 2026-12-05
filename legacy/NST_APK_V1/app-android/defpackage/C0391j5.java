package defpackage;

import android.content.Context;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.k;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: j5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0391j5 {
    public Object a;
    public final Object b;
    public Object c;

    public C0391j5(int i) {
        switch (i) {
            case 2:
                this.a = new ArrayList();
                this.b = new HashMap();
                break;
            case 3:
                this.b = new C0391j5(5);
                this.c = new byte[4];
                break;
            case 4:
            default:
                this.a = new C0437kf(2);
                this.b = new C0437kf(2);
                this.c = new C0487lt[32];
                break;
            case 5:
                this.a = new byte[2];
                this.b = new byte[4];
                this.c = new byte[8];
                break;
        }
    }

    public static void j(AbstractC0601p abstractC0601p, C0391j5 c0391j5) throws oz {
        List<C0222ee> list = abstractC0601p.q;
        if (list == null || list.size() <= 0) {
            return;
        }
        List<C0222ee> list2 = abstractC0601p.q;
        C0243f c0243f = null;
        if (list2 != null) {
            for (C0222ee c0222ee : list2) {
                if (c0222ee != null && c0222ee.c == 39169) {
                    byte[] bArr = c0222ee.e;
                    if (bArr == null || bArr.length != 7) {
                        throw new oz("corrupt AES extra data records");
                    }
                    c0243f = new C0243f();
                    c0391j5.getClass();
                    int i = 0;
                    int iQ = q(0, bArr);
                    int[] iArrW = P5.w(2);
                    int length = iArrW.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            throw new oz("Unsupported Aes version");
                        }
                        int i3 = iArrW[i2];
                        int i4 = 1;
                        if (i3 != 1) {
                            i4 = 2;
                            if (i3 != 2) {
                                throw null;
                            }
                        }
                        if (i4 == iQ) {
                            c0243f.c = i3;
                            byte[] bArr2 = new byte[2];
                            System.arraycopy(bArr, 2, bArr2, 0, 2);
                            new String(bArr2);
                            int i5 = bArr[4] & 255;
                            for (int i6 : P5.w(3)) {
                                int i7 = 1;
                                if (i6 != 1) {
                                    i7 = 2;
                                    if (i6 != 2) {
                                        i7 = 3;
                                        if (i6 != 3) {
                                            throw null;
                                        }
                                    }
                                }
                                if (i7 == i5) {
                                    i = i6;
                                    break;
                                }
                            }
                            c0243f.d = i;
                            c0243f.e = P5.f(q(5, bArr));
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        if (c0243f != null) {
            abstractC0601p.o = c0243f;
            abstractC0601p.l = 4;
        }
    }

    public static void m(InputStream inputStream, byte[] bArr, int i) throws oz {
        if (Vi.p(inputStream, bArr, 0, i) != i) {
            throw new oz("Could not fill buffer");
        }
    }

    public static int n(int i, byte[] bArr) {
        return ((((bArr[i + 3] & 255) << 8) | (bArr[i + 2] & 255)) << 16) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8);
    }

    public static int q(int i, byte[] bArr) {
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }

    public static lz r(List list, C0391j5 c0391j5, long j, long j2, long j3, int i) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0222ee c0222ee = (C0222ee) it.next();
            if (c0222ee != null && 1 == c0222ee.c) {
                lz lzVar = new lz();
                byte[] bArr = c0222ee.e;
                int i2 = c0222ee.d;
                if (i2 <= 0) {
                    return null;
                }
                int i3 = 0;
                if (i2 > 0 && j == 4294967295L) {
                    lzVar.d = c0391j5.p(0, bArr);
                    i3 = 8;
                }
                if (i3 < c0222ee.d && j2 == 4294967295L) {
                    lzVar.c = c0391j5.p(i3, bArr);
                    i3 += 8;
                }
                if (i3 < c0222ee.d && j3 == 4294967295L) {
                    lzVar.e = c0391j5.p(i3, bArr);
                    i3 += 8;
                }
                if (i3 < c0222ee.d && i == 65535) {
                    c0391j5.getClass();
                    lzVar.f = n(i3, bArr);
                }
                return lzVar;
            }
        }
        return null;
    }

    public static void s(RandomAccessFile randomAccessFile, long j) throws IOException {
        if (randomAccessFile instanceof C0732sn) {
            ((C0732sn) randomAccessFile).d.seek(j);
        } else {
            randomAccessFile.seek(j);
        }
    }

    public void a(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (((ArrayList) this.a).contains(componentCallbacksC0760tf)) {
            throw new IllegalStateException("Fragment already added: " + componentCallbacksC0760tf);
        }
        synchronized (((ArrayList) this.a)) {
            ((ArrayList) this.a).add(componentCallbacksC0760tf);
        }
        componentCallbacksC0760tf.l = true;
    }

    public ComponentCallbacksC0760tf b(String str) {
        k kVar = (k) ((HashMap) this.b).get(str);
        if (kVar != null) {
            return kVar.c;
        }
        return null;
    }

    public ComponentCallbacksC0760tf c(String str) {
        for (k kVar : ((HashMap) this.b).values()) {
            if (kVar != null) {
                ComponentCallbacksC0760tf componentCallbacksC0760tfC = kVar.c;
                if (!str.equals(componentCallbacksC0760tfC.f)) {
                    componentCallbacksC0760tfC = componentCallbacksC0760tfC.u.c.c(str);
                }
                if (componentCallbacksC0760tfC != null) {
                    return componentCallbacksC0760tfC;
                }
            }
        }
        return null;
    }

    public ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (k kVar : ((HashMap) this.b).values()) {
            if (kVar != null) {
                arrayList.add(kVar);
            }
        }
        return arrayList;
    }

    public ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (k kVar : ((HashMap) this.b).values()) {
            if (kVar != null) {
                arrayList.add(kVar.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List f() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.a)) {
            arrayList = new ArrayList((ArrayList) this.a);
        }
        return arrayList;
    }

    public void g(k kVar) {
        ComponentCallbacksC0760tf componentCallbacksC0760tf = kVar.c;
        String str = componentCallbacksC0760tf.f;
        HashMap map = (HashMap) this.b;
        if (map.get(str) != null) {
            return;
        }
        map.put(componentCallbacksC0760tf.f, kVar);
        if (componentCallbacksC0760tf.C) {
            if (componentCallbacksC0760tf.B) {
                ((Ef) this.c).c(componentCallbacksC0760tf);
            } else {
                ((Ef) this.c).d(componentCallbacksC0760tf);
            }
            componentCallbacksC0760tf.C = false;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            componentCallbacksC0760tf.toString();
        }
    }

    public void h(k kVar) {
        ComponentCallbacksC0760tf componentCallbacksC0760tf = kVar.c;
        if (componentCallbacksC0760tf.B) {
            ((Ef) this.c).d(componentCallbacksC0760tf);
        }
        if (((k) ((HashMap) this.b).put(componentCallbacksC0760tf.f, null)) != null && Log.isLoggable("FragmentManager", 2)) {
            componentCallbacksC0760tf.toString();
        }
    }

    public ArrayList i(int i, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < i) {
            C0222ee c0222ee = new C0222ee();
            ((C0391j5) this.b).getClass();
            c0222ee.c = q(i2, bArr);
            int iQ = q(i2 + 2, bArr);
            c0222ee.d = iQ;
            int i3 = i2 + 4;
            if (iQ > 0) {
                byte[] bArr2 = new byte[iQ];
                System.arraycopy(bArr, i3, bArr2, 0, iQ);
                c0222ee.e = bArr2;
            }
            i2 = i3 + iQ;
            arrayList.add(c0222ee);
        }
        if (arrayList.size() > 0) {
            return arrayList;
        }
        return null;
    }

    public rz k(RandomAccessFile randomAccessFile, C0321h5 c0321h5) throws IOException {
        byte b;
        List<C0222ee> listEmptyList;
        byte[] bArr;
        int i;
        C0759te c0759te;
        byte[] bArr2;
        rz rzVar;
        Charset charset;
        byte[] bArr3;
        ArrayList arrayList;
        byte[] bArr4;
        byte[] bArr5;
        C0391j5 c0391j5 = this;
        C0321h5 c0321h6 = c0321h5;
        C0391j5 c0391j6 = (C0391j5) c0391j5.b;
        if (randomAccessFile.length() < 22) {
            throw new oz("Zip file size less than minimum expected zip file size. Probably not a zip file or a corrupted zip file");
        }
        rz rzVar2 = new rz();
        c0391j5.a = rzVar2;
        int i2 = 0;
        try {
            rzVar2.c = c0391j5.l(randomAccessFile, c0391j6, c0321h6);
            rz rzVar3 = (rz) c0391j5.a;
            Ad ad = rzVar3.c;
            if (ad.d == 0) {
                return rzVar3;
            }
            long j = ad.f;
            jz jzVar = new jz();
            s(randomAccessFile, j - 20);
            byte[] bArr6 = (byte[]) c0391j6.b;
            randomAccessFile.readFully(bArr6);
            long jN = n(0, bArr6);
            char c = 1;
            byte[] bArr7 = (byte[]) c0391j6.c;
            if (jN == 117853008) {
                ((rz) c0391j5.a).h = true;
                randomAccessFile.readFully(bArr6);
                n(0, bArr6);
                randomAccessFile.readFully(bArr7);
                jzVar.c = c0391j6.p(0, bArr7);
                randomAccessFile.readFully(bArr6);
                n(0, bArr6);
            } else {
                ((rz) c0391j5.a).h = false;
                jzVar = null;
            }
            rzVar3.d = jzVar;
            rz rzVar4 = (rz) c0391j5.a;
            boolean z = rzVar4.h;
            byte[] bArr8 = (byte[]) c0391j6.a;
            if (z) {
                jz jzVar2 = rzVar4.d;
                if (jzVar2 == null) {
                    throw new oz("invalid zip64 end of central directory locator");
                }
                long j2 = jzVar2.c;
                if (j2 < 0) {
                    throw new oz("invalid offset for start of end of central directory record");
                }
                randomAccessFile.seek(j2);
                kz kzVar = new kz();
                randomAccessFile.readFully(bArr6);
                if (n(0, bArr6) != 101075792) {
                    throw new oz("invalid signature for zip64 end of central directory record");
                }
                randomAccessFile.readFully(bArr7);
                kzVar.c = c0391j6.p(0, bArr7);
                randomAccessFile.readFully(bArr8);
                q(0, bArr8);
                randomAccessFile.readFully(bArr8);
                q(0, bArr8);
                randomAccessFile.readFully(bArr6);
                kzVar.d = n(0, bArr6);
                randomAccessFile.readFully(bArr6);
                n(0, bArr6);
                randomAccessFile.readFully(bArr7);
                c0391j6.p(0, bArr7);
                randomAccessFile.readFully(bArr7);
                kzVar.e = c0391j6.p(0, bArr7);
                randomAccessFile.readFully(bArr7);
                c0391j6.p(0, bArr7);
                randomAccessFile.readFully(bArr7);
                kzVar.f = c0391j6.p(0, bArr7);
                long j3 = kzVar.c - 44;
                if (j3 > 0) {
                    randomAccessFile.readFully(new byte[(int) j3]);
                }
                rzVar4.e = kzVar;
                rz rzVar5 = (rz) c0391j5.a;
                kz kzVar2 = rzVar5.e;
                if (kzVar2 == null || kzVar2.d <= 0) {
                    rzVar5.f = false;
                } else {
                    rzVar5.f = true;
                }
            }
            rz rzVar6 = (rz) c0391j5.a;
            C0646q8 c0646q8 = new C0646q8(0);
            ArrayList arrayList2 = new ArrayList();
            rz rzVar7 = (rz) c0391j5.a;
            boolean z2 = rzVar7.h;
            long j4 = z2 ? rzVar7.e.f : rzVar7.c.e;
            long j5 = z2 ? rzVar7.e.e : rzVar7.c.d;
            randomAccessFile.seek(j4);
            byte[] bArr9 = new byte[4];
            byte[] bArr10 = new byte[2];
            int i3 = 0;
            while (i3 < j5) {
                C0759te c0759te2 = new C0759te();
                randomAccessFile.readFully(bArr6);
                byte[] bArr11 = bArr6;
                if (n(i2, bArr6) != 33639248) {
                    throw new oz("Expected central directory entry not found (#" + (i3 + 1) + ")");
                }
                randomAccessFile.readFully(bArr8);
                q(0, bArr8);
                randomAccessFile.readFully(bArr8);
                q(0, bArr8);
                byte[] bArr12 = new byte[2];
                randomAccessFile.readFully(bArr12);
                c0759te2.k = C0505mb.A(bArr12[0], 0);
                c0759te2.m = C0505mb.A(bArr12[0], 3);
                c0759te2.p = C0505mb.A(bArr12[c], 3);
                c0759te2.c = (byte[]) bArr12.clone();
                randomAccessFile.readFully(bArr8);
                c0759te2.d = P5.f(q(0, bArr8));
                randomAccessFile.readFully(bArr11);
                C0646q8 c0646q9 = c0646q8;
                c0759te2.e = n(0, bArr11);
                randomAccessFile.readFully(bArr9);
                c0759te2.f = c0391j6.p(0, bArr9);
                Arrays.fill(bArr7, (byte) 0);
                randomAccessFile.readFully(bArr7, 0, 4);
                c0759te2.g = c0391j6.p(0, bArr7);
                Arrays.fill(bArr7, (byte) 0);
                randomAccessFile.readFully(bArr7, 0, 4);
                c0759te2.h = c0391j6.p(0, bArr7);
                randomAccessFile.readFully(bArr8);
                int iQ = q(0, bArr8);
                randomAccessFile.readFully(bArr8);
                c0759te2.i = q(0, bArr8);
                randomAccessFile.readFully(bArr8);
                int iQ2 = q(0, bArr8);
                randomAccessFile.readFully(bArr8);
                c0759te2.s = q(0, bArr8);
                byte[] bArr13 = bArr10;
                randomAccessFile.readFully(bArr13);
                randomAccessFile.readFully(bArr9);
                c0759te2.t = (byte[]) bArr9.clone();
                randomAccessFile.readFully(bArr9);
                ArrayList arrayList3 = arrayList2;
                c0759te2.u = c0391j6.p(0, bArr9);
                if (iQ <= 0) {
                    throw new oz("Invalid entry name in file header");
                }
                byte[] bArr14 = new byte[iQ];
                randomAccessFile.readFully(bArr14);
                boolean z3 = c0759te2.p;
                Charset charset2 = (Charset) c0321h6.b;
                String strO = C0509mf.o(bArr14, z3, charset2);
                c0759te2.j = strO;
                byte[] bArr15 = c0759te2.t;
                byte b2 = bArr15[0];
                c0759te2.r = (b2 != 0 && C0505mb.A(b2, 4)) || ((b = bArr15[3]) != 0 && C0505mb.A(b, 6)) || strO.endsWith("/") || strO.endsWith("\\");
                int i4 = c0759te2.i;
                if (i4 > 0) {
                    if (i4 < 4) {
                        if (i4 > 0) {
                            randomAccessFile.skipBytes(i4);
                        }
                        listEmptyList = null;
                    } else {
                        byte[] bArr16 = new byte[i4];
                        randomAccessFile.read(bArr16);
                        try {
                            listEmptyList = c0391j5.i(i4, bArr16);
                        } catch (Exception unused) {
                            listEmptyList = Collections.emptyList();
                        }
                    }
                    c0759te2.q = listEmptyList;
                }
                List<C0222ee> list = c0759te2.q;
                if (list == null || list.size() <= 0) {
                    bArr = bArr9;
                    i = i3;
                    c0759te = c0759te2;
                    bArr2 = bArr8;
                    rzVar = rzVar6;
                    charset = charset2;
                    bArr3 = bArr11;
                    arrayList = arrayList3;
                    bArr4 = bArr13;
                    bArr5 = bArr7;
                } else {
                    charset = charset2;
                    bArr = bArr9;
                    i = i3;
                    c0759te = c0759te2;
                    bArr4 = bArr13;
                    bArr3 = bArr11;
                    arrayList = arrayList3;
                    bArr2 = bArr8;
                    rzVar = rzVar6;
                    bArr5 = bArr7;
                    lz lzVarR = r(c0759te2.q, c0391j6, c0759te2.h, c0759te2.g, c0759te2.u, c0759te2.s);
                    if (lzVarR != null) {
                        c0759te.n = lzVarR;
                        long j6 = lzVarR.d;
                        if (j6 != -1) {
                            c0759te.h = j6;
                        }
                        long j7 = lzVarR.c;
                        if (j7 != -1) {
                            c0759te.g = j7;
                        }
                        long j8 = lzVarR.e;
                        if (j8 != -1) {
                            c0759te.u = j8;
                        }
                        int i5 = lzVarR.f;
                        if (i5 != -1) {
                            c0759te.s = i5;
                        }
                    }
                }
                j(c0759te, c0391j6);
                if (iQ2 > 0) {
                    byte[] bArr17 = new byte[iQ2];
                    randomAccessFile.readFully(bArr17);
                    C0509mf.o(bArr17, c0759te.p, charset);
                }
                if (c0759te.k) {
                    if (c0759te.o != null) {
                        c0759te.l = 4;
                    } else {
                        c0759te.l = 2;
                    }
                    arrayList.add(c0759te);
                    i3 = i + 1;
                    c0391j5 = this;
                    c0321h6 = c0321h5;
                    bArr7 = bArr5;
                    arrayList2 = arrayList;
                    bArr10 = bArr4;
                    c0646q8 = c0646q9;
                    bArr9 = bArr;
                    bArr6 = bArr3;
                    bArr8 = bArr2;
                    rzVar6 = rzVar;
                    i2 = 0;
                    c = 1;
                }
                arrayList.add(c0759te);
                i3 = i + 1;
                c0391j5 = this;
                c0321h6 = c0321h5;
                bArr7 = bArr5;
                arrayList2 = arrayList;
                bArr10 = bArr4;
                c0646q8 = c0646q9;
                bArr9 = bArr;
                bArr6 = bArr3;
                bArr8 = bArr2;
                rzVar6 = rzVar;
                i2 = 0;
                c = 1;
            }
            C0646q8 c0646q10 = c0646q8;
            byte[] bArr18 = bArr8;
            rz rzVar8 = rzVar6;
            byte[] bArr19 = bArr6;
            c0646q10.c = arrayList2;
            randomAccessFile.readFully(bArr19);
            if (n(0, bArr19) == 84233040) {
                randomAccessFile.readFully(bArr18);
                int iQ3 = q(0, bArr18);
                if (iQ3 > 0) {
                    byte[] bArr20 = new byte[iQ3];
                    randomAccessFile.readFully(bArr20);
                    new String(bArr20);
                }
            }
            rzVar8.b = c0646q10;
            return (rz) this.a;
        } catch (oz e) {
            throw e;
        } catch (IOException e2) {
            e2.printStackTrace();
            throw new oz(e2, 0);
        }
    }

    public Ad l(RandomAccessFile randomAccessFile, C0391j5 c0391j5, C0321h5 c0321h5) throws IOException {
        long length = randomAccessFile.length();
        if (length < 22) {
            throw new oz("Zip file size less than size of zip headers. Probably not a zip file.");
        }
        long length2 = length - 22;
        s(randomAccessFile, length2);
        C0391j5 c0391j6 = (C0391j5) this.b;
        byte[] bArr = (byte[]) c0391j6.b;
        randomAccessFile.readFully(bArr);
        if (n(0, bArr) != 101010256) {
            length2 = randomAccessFile.length() - 22;
            long length3 = randomAccessFile.length() < 65536 ? randomAccessFile.length() : 65536L;
            while (true) {
                if (length3 <= 0 || length2 <= 0) {
                    throw new oz("Zip headers not found. Probably not a zip file");
                }
                length2--;
                s(randomAccessFile, length2);
                byte[] bArr2 = (byte[]) c0391j6.b;
                randomAccessFile.readFully(bArr2);
                if (n(0, bArr2) == 101010256) {
                    break;
                }
                length3--;
            }
        }
        s(randomAccessFile, 4 + length2);
        Ad ad = new Ad();
        byte[] bArr3 = (byte[]) c0391j5.a;
        randomAccessFile.readFully(bArr3);
        ad.c = q(0, bArr3);
        byte[] bArr4 = (byte[]) c0391j5.a;
        randomAccessFile.readFully(bArr4);
        q(0, bArr4);
        randomAccessFile.readFully(bArr4);
        q(0, bArr4);
        randomAccessFile.readFully(bArr4);
        ad.d = q(0, bArr4);
        byte[] bArr5 = (byte[]) c0391j5.b;
        randomAccessFile.readFully(bArr5);
        n(0, bArr5);
        ad.f = length2;
        byte[] bArr6 = (byte[]) this.c;
        randomAccessFile.readFully(bArr6);
        ad.e = c0391j5.p(0, bArr6);
        randomAccessFile.readFully(bArr4);
        int iQ = q(0, bArr4);
        if (iQ > 0) {
            try {
                byte[] bArr7 = new byte[iQ];
                randomAccessFile.readFully(bArr7);
                Charset charset = (Charset) c0321h5.b;
                if (charset == null) {
                    charset = Ai.b;
                }
                C0509mf.o(bArr7, false, charset);
            } catch (IOException unused) {
            }
        }
        ((rz) this.a).f = ad.c > 0;
        return ad;
    }

    public int o(InputStream inputStream) throws oz {
        byte[] bArr = (byte[]) this.b;
        m(inputStream, bArr, 4);
        return n(0, bArr);
    }

    public long p(int i, byte[] bArr) {
        int length = bArr.length - i;
        byte[] bArr2 = (byte[]) this.c;
        if (length < 8) {
            Arrays.fill(bArr2, (byte) 0);
        }
        System.arraycopy(bArr, i, bArr2, 0, Math.min(bArr.length - i, 8));
        return (((((((((((((((long) (bArr2[7] & 255)) << 8) | ((long) (bArr2[6] & 255))) << 8) | ((long) (bArr2[5] & 255))) << 8) | ((long) (bArr2[4] & 255))) << 8) | ((long) (bArr2[3] & 255))) << 8) | ((long) (bArr2[2] & 255))) << 8) | ((long) (bArr2[1] & 255))) << 8) | ((long) (bArr2[0] & 255));
    }

    public C0391j5(LinearLayout linearLayout, ProgressBar progressBar, TextView textView) {
        this.a = linearLayout;
        this.b = progressBar;
        this.c = textView;
    }

    public C0391j5(Context context, Ja ja, C0764tj c0764tj) {
        Bi.e("context", context);
        this.a = context;
        this.b = ja;
        this.c = c0764tj;
    }
}
