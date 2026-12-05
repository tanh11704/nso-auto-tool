package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: compiled from: JpegImage2Result.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Vi {
    public /* synthetic */ Vi() {
    }

    public static C0558ns a(C0558ns c0558ns) {
        Gk<E, ?> gk = c0558ns.b;
        gk.d();
        gk.m = true;
        return c0558ns;
    }

    public static byte[] b(char[] cArr) {
        try {
            ByteBuffer byteBufferEncode = Ai.a.encode(CharBuffer.wrap(cArr));
            byte[] bArr = new byte[byteBufferEncode.limit()];
            byteBufferEncode.get(bArr);
            return bArr;
        } catch (Exception unused) {
            byte[] bArr2 = new byte[cArr.length];
            for (int i = 0; i < cArr.length; i++) {
                bArr2[i] = (byte) cArr[i];
            }
            return bArr2;
        }
    }

    public static AbstractC0667qt c(rz rzVar) {
        return rzVar.g.getName().endsWith(".zip.001") ? new C0696rn(rzVar.g, rzVar.c.c) : new tz(rzVar.g, rzVar.f, rzVar.c.c);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a A[EDGE_INSN: B:19:0x004a->B:20:0x004b BREAK  A[LOOP:0: B:12:0x002b->B:30:0x002b]] */
    public static final AbstractC0485lr.a d(Context context, String str) {
        boolean z;
        Bi.e("context", context);
        if (str != null && str.length() != 0) {
            z = false;
            Iterable c0943yi = new C0943yi(0, str.length() - 1);
            if (!(c0943yi instanceof Collection) || !((Collection) c0943yi).isEmpty()) {
                Iterator<Integer> it = c0943yi.iterator();
                while (true) {
                    if (!((C0907xi) it).d) {
                        z = true;
                        break;
                    }
                    char cCharAt = str.charAt(((AbstractC0835vi) it).a());
                    if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                        break;
                    }
                }
            } else {
                z = true;
                break;
            }
        } else {
            z = true;
            break;
        }
        if (true ^ z) {
            return new AbstractC0485lr.a(context, str);
        }
        throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder".toString());
    }

    public static float e(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    public static View f(int i, View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewFindViewById = viewGroup.getChildAt(i2).findViewById(i);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    public static int g(int i, View view) {
        Context context = view.getContext();
        TypedValue typedValueC = Sk.c(i, view.getContext(), view.getClass().getCanonicalName());
        int i2 = typedValueC.resourceId;
        return i2 != 0 ? Da.b(context, i2) : typedValueC.data;
    }

    public static int h(Context context, int i, int i2) {
        TypedValue typedValueA = Sk.a(context, i);
        if (typedValueA == null) {
            return i2;
        }
        int i3 = typedValueA.resourceId;
        return i3 != 0 ? Da.b(context, i3) : typedValueA.data;
    }

    public static int i(AbstractC0601p abstractC0601p) throws oz {
        int i = abstractC0601p.d;
        if (i != 3) {
            return i;
        }
        C0243f c0243f = abstractC0601p.o;
        if (c0243f != null) {
            return c0243f.e;
        }
        throw new oz("AesExtraDataRecord not present in local header for aes encrypted data");
    }

    public static File j(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        int iIndexOf = encodedPath.indexOf(47, 1);
        String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
        String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
        if (!"root".equalsIgnoreCase(strDecode)) {
            throw new IllegalArgumentException(V0.r("Can't decode paths to '", strDecode, "', only for 'root' paths."));
        }
        File file = new File("/");
        File file2 = new File(file, strDecode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            if (canonicalFile.getPath().startsWith(file.getPath())) {
                return canonicalFile;
            }
            throw new SecurityException("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
        }
    }

    public static boolean k(int i) {
        if (i != 0) {
            ThreadLocal<double[]> threadLocal = C0826v9.a;
            double[] dArr = threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int iRed = Color.red(i);
            int iGreen = Color.green(i);
            int iBlue = Color.blue(i);
            if (dArr.length != 3) {
                throw new IllegalArgumentException("outXyz must have a length of 3.");
            }
            double d = iRed;
            Double.isNaN(d);
            double d2 = d / 255.0d;
            double dPow = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
            double d3 = iGreen;
            Double.isNaN(d3);
            double d4 = d3 / 255.0d;
            double dPow2 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
            double d5 = iBlue;
            Double.isNaN(d5);
            double d6 = d5 / 255.0d;
            double dPow3 = d6 < 0.04045d ? d6 / 12.92d : Math.pow((d6 + 0.055d) / 1.055d, 2.4d);
            dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
            double d7 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
            dArr[1] = d7;
            dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
            if (d7 / 100.0d > 0.5d) {
                return true;
            }
        }
        return false;
    }

    public static boolean l(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }

    public static int m(int i, int i2, float f) {
        return C0826v9.b(C0826v9.d(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    public static final List n(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        Lj lj = new Lj();
        while (cursor.moveToNext()) {
            int i = cursor.getInt(columnIndex);
            int i2 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            Bi.d("cursor.getString(fromColumnIndex)", string);
            String string2 = cursor.getString(columnIndex4);
            Bi.d("cursor.getString(toColumnIndex)", string2);
            lj.add(new C0347hv.c(string, i, i2, string2));
        }
        if (lj.f != null) {
            throw new IllegalStateException();
        }
        lj.d();
        lj.e = true;
        if (lj.d <= 1) {
            return C0467l9.V(lj);
        }
        Object[] array = lj.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return C0641q3.A(array);
    }

    public static int o(InputStream inputStream, byte[] bArr) throws IOException {
        int i = inputStream.read(bArr);
        if (i == -1) {
            throw new IOException("Unexpected EOF reached when trying to read stream");
        }
        if (i != bArr.length) {
            if (i < 0) {
                throw new IOException("Invalid readLength");
            }
            int i2 = 0;
            if (i == 0) {
                i = 0;
            } else {
                int length = bArr.length - i;
                for (int i3 = 1; i < bArr.length && i2 != -1 && i3 < 15; i3++) {
                    i2 = inputStream.read(bArr, i, length);
                    if (i2 > 0) {
                        i += i2;
                        length -= i2;
                    }
                }
            }
            if (i != bArr.length) {
                throw new IOException("Cannot read fully into byte buffer");
            }
        }
        return i;
    }

    public static int p(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        if (i < 0) {
            throw new IllegalArgumentException("Negative offset");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (i + i2 > bArr.length) {
            throw new IllegalArgumentException("Length greater than buffer size");
        }
        while (i3 != i2) {
            int i4 = inputStream.read(bArr, i + i3, i2 - i3);
            if (i4 == -1) {
                if (i3 == 0) {
                    return -1;
                }
                return i3;
            }
            i3 += i4;
        }
        return i3;
    }

    public static final C0347hv.d q(Lf lf, String str, boolean z) {
        C0347hv.d dVar;
        Cursor cursorA = lf.a("PRAGMA index_xinfo(`" + str + "`)");
        if (Build.VERSION.SDK_INT <= 15) {
            try {
                int columnIndex = cursorA.getColumnIndex("seqno");
                int columnIndex2 = cursorA.getColumnIndex("cid");
                int columnIndex3 = cursorA.getColumnIndex("name");
                int columnIndex4 = cursorA.getColumnIndex("desc");
                if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                    TreeMap treeMap = new TreeMap();
                    TreeMap treeMap2 = new TreeMap();
                    while (cursorA.moveToNext()) {
                        if (cursorA.getInt(columnIndex2) >= 0) {
                            int i = cursorA.getInt(columnIndex);
                            String string = cursorA.getString(columnIndex3);
                            Object obj = cursorA.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                            Integer numValueOf = Integer.valueOf(i);
                            Bi.d("columnName", string);
                            treeMap.put(numValueOf, string);
                            treeMap2.put(Integer.valueOf(i), obj);
                            columnIndex = columnIndex;
                            columnIndex2 = columnIndex2;
                        }
                    }
                    Collection collectionValues = treeMap.values();
                    Bi.d("columnsMap.values", collectionValues);
                    List listV = C0467l9.V(collectionValues);
                    Collection collectionValues2 = treeMap2.values();
                    Bi.d("ordersMap.values", collectionValues2);
                    dVar = new C0347hv.d(str, z, listV, C0467l9.V(collectionValues2));
                }
                return null;
            } finally {
                cursorA.close();
            }
        }
        try {
            int columnIndex5 = cursorA.getColumnIndex("seqno");
            int columnIndex6 = cursorA.getColumnIndex("cid");
            int columnIndex7 = cursorA.getColumnIndex("name");
            int columnIndex8 = cursorA.getColumnIndex("desc");
            if (columnIndex5 == -1 || columnIndex6 == -1 || columnIndex7 == -1 || columnIndex8 == -1) {
                C0548ni.l(cursorA, null);
                return null;
            }
            TreeMap treeMap3 = new TreeMap();
            TreeMap treeMap4 = new TreeMap();
            while (cursorA.moveToNext()) {
                if (cursorA.getInt(columnIndex6) >= 0) {
                    int i2 = cursorA.getInt(columnIndex5);
                    String string2 = cursorA.getString(columnIndex7);
                    Object obj2 = cursorA.getInt(columnIndex8) > 0 ? "DESC" : "ASC";
                    Integer numValueOf2 = Integer.valueOf(i2);
                    Bi.d("columnName", string2);
                    treeMap3.put(numValueOf2, string2);
                    treeMap4.put(Integer.valueOf(i2), obj2);
                    columnIndex5 = columnIndex5;
                    columnIndex6 = columnIndex6;
                }
            }
            Collection collectionValues3 = treeMap3.values();
            Bi.d("columnsMap.values", collectionValues3);
            List listV2 = C0467l9.V(collectionValues3);
            Collection collectionValues4 = treeMap4.values();
            Bi.d("ordersMap.values", collectionValues4);
            dVar = new C0347hv.d(str, z, listV2, C0467l9.V(collectionValues4));
            C0548ni.l(cursorA, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0548ni.l(cursorA, th);
                throw th2;
            }
        }
        return dVar;
    }

    public static final void r(int i, int i2, Object[] objArr) {
        Bi.e("<this>", objArr);
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093 A[LOOP:0: B:32:0x0063->B:47:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:68:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x002a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x002a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x002c A[SYNTHETIC] */
    public static final long s(String str, long j, long j2, long j3) {
        String property;
        byte b;
        boolean z;
        long j4;
        long j5;
        String str2;
        Long lValueOf;
        int iDigit;
        long j6;
        long j7;
        int i = C0203dv.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        if (10 > new C0943yi(2, 36).c) {
            throw new IllegalArgumentException("radix 10 was not in valid range " + new C0943yi(2, 36));
        }
        int length = property.length();
        if (length == 0) {
            str2 = property;
            lValueOf = null;
        } else {
            int i2 = 0;
            char cCharAt = property.charAt(0);
            if (cCharAt < '0') {
                b = -1;
            } else {
                b = cCharAt == '0' ? (byte) 0 : (byte) 1;
            }
            long j8 = -9223372036854775807L;
            if (b >= 0) {
                z = false;
                j4 = 0;
                j5 = -256204778801521550L;
                while (true) {
                    if (i2 >= length) {
                        str2 = property;
                        if (!z) {
                            j4 = -j4;
                        }
                        lValueOf = Long.valueOf(j4);
                    } else {
                        iDigit = Character.digit((int) property.charAt(i2), 10);
                        if (iDigit >= 0) {
                            if (j4 >= j5) {
                                if (j5 == -256204778801521550L) {
                                    str2 = property;
                                    j5 = j8 / ((long) 10);
                                    if (j4 < j5) {
                                    }
                                }
                                lValueOf = null;
                            } else {
                                str2 = property;
                            }
                            j6 = j4 * ((long) 10);
                            j7 = iDigit;
                            if (j6 >= j8 + j7) {
                                lValueOf = null;
                            } else {
                                j4 = j6 - j7;
                                i2++;
                                length = length;
                                property = str2;
                            }
                        }
                    }
                }
            } else if (length != 1) {
                if (cCharAt == '-') {
                    j8 = Long.MIN_VALUE;
                    i2 = 1;
                    z = true;
                    j4 = 0;
                    j5 = -256204778801521550L;
                    while (true) {
                        if (i2 >= length) {
                            str2 = property;
                            if (!z) {
                                j4 = -j4;
                            }
                            lValueOf = Long.valueOf(j4);
                        } else {
                            iDigit = Character.digit((int) property.charAt(i2), 10);
                            if (iDigit >= 0) {
                                if (j4 >= j5) {
                                    if (j5 == -256204778801521550L) {
                                        str2 = property;
                                        j5 = j8 / ((long) 10);
                                        if (j4 < j5) {
                                        }
                                    }
                                    lValueOf = null;
                                } else {
                                    str2 = property;
                                }
                                j6 = j4 * ((long) 10);
                                j7 = iDigit;
                                if (j6 >= j8 + j7) {
                                    lValueOf = null;
                                } else {
                                    j4 = j6 - j7;
                                    i2++;
                                    length = length;
                                    property = str2;
                                }
                            }
                        }
                    }
                } else {
                    if (cCharAt == '+') {
                        i2 = 1;
                        z = false;
                        j4 = 0;
                        j5 = -256204778801521550L;
                        while (true) {
                            if (i2 >= length) {
                                str2 = property;
                                if (!z) {
                                    j4 = -j4;
                                }
                                lValueOf = Long.valueOf(j4);
                            } else {
                                iDigit = Character.digit((int) property.charAt(i2), 10);
                                if (iDigit >= 0) {
                                    if (j4 >= j5) {
                                        str2 = property;
                                    } else if (j5 == -256204778801521550L) {
                                        str2 = property;
                                        j5 = j8 / ((long) 10);
                                        if (j4 < j5) {
                                        }
                                    }
                                    j6 = j4 * ((long) 10);
                                    j7 = iDigit;
                                    if (j6 >= j8 + j7) {
                                        j4 = j6 - j7;
                                        i2++;
                                        length = length;
                                        property = str2;
                                    }
                                }
                            }
                        }
                    }
                    lValueOf = null;
                }
            }
            str2 = property;
            lValueOf = null;
        }
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int t(String str, int i, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = ReverbSourceControl.DISCONNECT;
        }
        return (int) s(str, i, i2, i3);
    }

    public static Map u(Map map) {
        Bi.e("<this>", map);
        return map instanceof Fm ? u(((Fm) map).a()) : new Gm(map);
    }

    public static void v() {
        File file = new File(X9.b, "log.txt");
        if (file.exists()) {
            file.delete();
        }
        Runtime.getRuntime().exec("logcat -t 500 -f " + file);
    }

    public /* synthetic */ Vi(int i) {
    }
}
