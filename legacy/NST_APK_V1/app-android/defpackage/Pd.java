package defpackage;

import android.util.Pair;
import com.android.dex.DexFormat;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.microedition.io.HttpConnection;
import javax.microedition.m3g.AnimationTrack;

/* JADX INFO: compiled from: ExifData.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Pd {
    public static final Td[] c;
    public static final Td[][] d;
    public static final HashSet<String> e;
    public final List<Map<String, Od>> a;
    public final ByteOrder b;

    /* JADX INFO: compiled from: ExifData.java */
    public static final class a {
        public static final Pattern c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
        public static final Pattern d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        public static final Pattern e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        public static final ArrayList f = Collections.list(new C0007a());
        public final ArrayList a = Collections.list(new b());
        public final ByteOrder b;

        /* JADX INFO: renamed from: Pd$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExifData.java */
        public class C0007a implements Enumeration<HashMap<String, Td>> {
            public int a = 0;

            @Override // java.util.Enumeration
            public final boolean hasMoreElements() {
                int i = this.a;
                Td[] tdArr = Pd.c;
                return i < 4;
            }

            @Override // java.util.Enumeration
            public final HashMap<String, Td> nextElement() {
                HashMap<String, Td> map = new HashMap<>();
                for (Td td : Pd.d[this.a]) {
                    map.put(td.b, td);
                }
                this.a++;
                return map;
            }
        }

        /* JADX INFO: compiled from: ExifData.java */
        public class b implements Enumeration<Map<String, Od>> {
            public int a = 0;

            @Override // java.util.Enumeration
            public final boolean hasMoreElements() {
                int i = this.a;
                Td[] tdArr = Pd.c;
                return i < 4;
            }

            @Override // java.util.Enumeration
            public final Map<String, Od> nextElement() {
                this.a++;
                return new HashMap();
            }
        }

        public a(ByteOrder byteOrder) {
            this.b = byteOrder;
        }

        public static Pair<Integer, Integer> a(String str) {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair<Integer, Integer> pairA = a(strArrSplit[0]);
                if (((Integer) pairA.first).intValue() == 2) {
                    return pairA;
                }
                for (int i = 1; i < strArrSplit.length; i++) {
                    Pair<Integer, Integer> pairA2 = a(strArrSplit[i]);
                    int iIntValue = (((Integer) pairA2.first).equals(pairA.first) || ((Integer) pairA2.second).equals(pairA.first)) ? ((Integer) pairA.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairA.second).intValue() == -1 || !(((Integer) pairA2.first).equals(pairA.second) || ((Integer) pairA2.second).equals(pairA.second))) ? -1 : ((Integer) pairA.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair<>(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairA = new Pair<>(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairA = new Pair<>(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairA;
            }
            if (!str.contains("/")) {
                try {
                    try {
                        long j = Long.parseLong(str);
                        if (j < 0 || j > 65535) {
                            return j < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                        }
                        return new Pair<>(3, 4);
                    } catch (NumberFormatException unused) {
                        return new Pair<>(2, -1);
                    }
                } catch (NumberFormatException unused2) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            }
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j2 >= 0 && j3 >= 0) {
                        if (j2 <= 2147483647L && j3 <= 2147483647L) {
                            return new Pair<>(10, 5);
                        }
                        return new Pair<>(5, -1);
                    }
                    return new Pair<>(10, -1);
                } catch (NumberFormatException unused3) {
                }
            }
            return new Pair<>(2, -1);
        }

        public final void b(String str, String str2, ArrayList arrayList) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((Map) it.next()).containsKey(str)) {
                    return;
                }
            }
            c(str, str2, arrayList);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:101:0x0308 A[LOOP:9: B:99:0x0305->B:101:0x0308, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:103:0x0322  */
        /* JADX WARN: Code duplicated, block: B:106:0x032e A[LOOP:10: B:104:0x032b->B:106:0x032e, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:109:0x0352 A[LOOP:11: B:108:0x0350->B:109:0x0352, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:111:0x036c  */
        /* JADX WARN: Code duplicated, block: B:112:0x038e  */
        /* JADX WARN: Code duplicated, block: B:114:0x039f  */
        /* JADX WARN: Code duplicated, block: B:119:0x03c0  */
        /* JADX WARN: Code duplicated, block: B:65:0x018f  */
        /* JADX WARN: Code duplicated, block: B:68:0x019a A[LOOP:1: B:66:0x0197->B:68:0x019a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:71:0x01be A[LOOP:2: B:70:0x01bc->B:71:0x01be, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:73:0x01dc  */
        /* JADX WARN: Code duplicated, block: B:76:0x01e7 A[LOOP:3: B:74:0x01e4->B:76:0x01e7, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:79:0x022b A[LOOP:4: B:78:0x0229->B:79:0x022b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:82:0x024c  */
        /* JADX WARN: Code duplicated, block: B:85:0x0258 A[LOOP:5: B:83:0x0255->B:85:0x0258, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:88:0x027d A[LOOP:6: B:87:0x027b->B:88:0x027d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:90:0x0292  */
        /* JADX WARN: Code duplicated, block: B:93:0x029e A[LOOP:7: B:91:0x029b->B:93:0x029e, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:96:0x02dd A[LOOP:8: B:95:0x02db->B:96:0x02dd, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:98:0x02fc  */
        public final void c(String str, String str2, List<Map<String, Od>> list) {
            String str3;
            ByteOrder byteOrder;
            Od od;
            String[] strArrSplit;
            int length;
            int[] iArr;
            int i;
            ByteBuffer byteBufferWrap;
            int i2;
            String[] strArrSplit2;
            long[] jArr;
            int i3;
            int i4;
            String[] strArrSplit3;
            int length2;
            C0693rk[] c0693rkArr;
            int i5;
            ByteBuffer byteBufferWrap2;
            int i6;
            String[] strArrSplit4;
            int length3;
            int[] iArr2;
            int i7;
            ByteBuffer byteBufferWrap3;
            int i8;
            String[] strArrSplit5;
            int length4;
            C0693rk[] c0693rkArr2;
            int i9;
            int i10;
            ByteBuffer byteBufferWrap4;
            int i11;
            String[] strArrSplit6;
            int length5;
            double[] dArr;
            int i12;
            ByteBuffer byteBufferWrap5;
            int i13;
            String str4 = str;
            String strReplaceAll = str2;
            char c2 = 0;
            int i14 = 1;
            if (("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) && strReplaceAll != null) {
                boolean zFind = d.matcher(strReplaceAll).find();
                boolean zFind2 = e.matcher(strReplaceAll).find();
                if (str2.length() != 19 || (!zFind && !zFind2)) {
                    C0622pk.g("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
            if ("ISOSpeedRatings".equals(str4)) {
                str4 = "PhotographicSensitivity";
            }
            String str5 = str4;
            int i15 = 2;
            if (strReplaceAll != null && Pd.e.contains(str5)) {
                if (str5.equals("GPSTimeStamp")) {
                    Matcher matcher = c.matcher(strReplaceAll);
                    if (!matcher.find()) {
                        C0622pk.g("ExifData", "Invalid value for " + str5 + " : " + strReplaceAll);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    sb.append(Integer.parseInt(strGroup));
                    sb.append("/1,");
                    String strGroup2 = matcher.group(2);
                    strGroup2.getClass();
                    sb.append(Integer.parseInt(strGroup2));
                    sb.append("/1,");
                    String strGroup3 = matcher.group(3);
                    strGroup3.getClass();
                    sb.append(Integer.parseInt(strGroup3));
                    sb.append("/1");
                    strReplaceAll = sb.toString();
                } else {
                    try {
                        strReplaceAll = ((long) (Double.parseDouble(strReplaceAll) * 10000.0d)) + "/10000";
                    } catch (NumberFormatException e2) {
                        C0622pk.h("ExifData", "Invalid value for " + str5 + " : " + strReplaceAll, e2);
                        return;
                    }
                }
            }
            int i16 = 0;
            while (true) {
                Td[] tdArr = Pd.c;
                if (i16 >= 4) {
                    return;
                }
                Td td = (Td) ((HashMap) f.get(i16)).get(str5);
                if (td != null) {
                    if (strReplaceAll != null) {
                        Pair<Integer, Integer> pairA = a(strReplaceAll);
                        int iIntValue = ((Integer) pairA.first).intValue();
                        int i17 = -1;
                        int i18 = td.c;
                        if (i18 != iIntValue && i18 != ((Integer) pairA.second).intValue()) {
                            int i19 = td.d;
                            if (i19 != -1 && (i19 == ((Integer) pairA.first).intValue() || i19 == ((Integer) pairA.second).intValue())) {
                                i18 = i19;
                            } else if (i18 == i14 || i18 == 7 || i18 == i15) {
                            }
                            str3 = "/";
                            byteOrder = this.b;
                            switch (i18) {
                                case 1:
                                    Map<String, Od> map = list.get(i16);
                                    Charset charset = Od.d;
                                    i14 = 1;
                                    if (strReplaceAll.length() == 1) {
                                        c2 = 0;
                                        if (strReplaceAll.charAt(0) < '0') {
                                        }
                                        map.put(str5, od);
                                    } else {
                                        c2 = 0;
                                    }
                                    byte[] bytes = strReplaceAll.getBytes(Od.d);
                                    od = new Od(1, bytes.length, bytes);
                                    map.put(str5, od);
                                    break;
                                case 2:
                                case 7:
                                    Map<String, Od> map2 = list.get(i16);
                                    Charset charset2 = Od.d;
                                    byte[] bytes2 = strReplaceAll.concat(DexFormat.MAGIC_SUFFIX).getBytes(Od.d);
                                    map2.put(str5, new Od(2, bytes2.length, bytes2));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 3:
                                    strArrSplit = strReplaceAll.split(",", -1);
                                    length = strArrSplit.length;
                                    iArr = new int[length];
                                    for (i = 0; i < strArrSplit.length; i++) {
                                        iArr[i] = Integer.parseInt(strArrSplit[i]);
                                    }
                                    Map<String, Od> map3 = list.get(i16);
                                    byteBufferWrap = ByteBuffer.wrap(new byte[Od.f[3] * length]);
                                    byteBufferWrap.order(byteOrder);
                                    for (i2 = 0; i2 < length; i2++) {
                                        byteBufferWrap.putShort((short) iArr[i2]);
                                    }
                                    map3.put(str5, new Od(3, length, byteBufferWrap.array()));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 4:
                                    strArrSplit2 = strReplaceAll.split(",", -1);
                                    jArr = new long[strArrSplit2.length];
                                    for (i3 = 0; i3 < strArrSplit2.length; i3++) {
                                        jArr[i3] = Long.parseLong(strArrSplit2[i3]);
                                    }
                                    list.get(i16).put(str5, Od.b(jArr, byteOrder));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 5:
                                    i4 = -1;
                                    strArrSplit3 = strReplaceAll.split(",", -1);
                                    length2 = strArrSplit3.length;
                                    c0693rkArr = new C0693rk[length2];
                                    i5 = 0;
                                    while (i5 < strArrSplit3.length) {
                                        String[] strArrSplit7 = strArrSplit3[i5].split(str3, i4);
                                        c0693rkArr[i5] = new C0693rk((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[1]));
                                        i5++;
                                        i4 = -1;
                                        str3 = str3;
                                    }
                                    Map<String, Od> map4 = list.get(i16);
                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[Od.f[5] * length2]);
                                    byteBufferWrap2.order(byteOrder);
                                    for (i6 = 0; i6 < length2; i6++) {
                                        C0693rk c0693rk = c0693rkArr[i6];
                                        byteBufferWrap2.putInt((int) c0693rk.a);
                                        byteBufferWrap2.putInt((int) c0693rk.b);
                                    }
                                    map4.put(str5, new Od(5, length2, byteBufferWrap2.array()));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 9:
                                    strArrSplit4 = strReplaceAll.split(",", -1);
                                    length3 = strArrSplit4.length;
                                    iArr2 = new int[length3];
                                    for (i7 = 0; i7 < strArrSplit4.length; i7++) {
                                        iArr2[i7] = Integer.parseInt(strArrSplit4[i7]);
                                    }
                                    Map<String, Od> map5 = list.get(i16);
                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[Od.f[9] * length3]);
                                    byteBufferWrap3.order(byteOrder);
                                    for (i8 = 0; i8 < length3; i8++) {
                                        byteBufferWrap3.putInt(iArr2[i8]);
                                    }
                                    map5.put(str5, new Od(9, length3, byteBufferWrap3.array()));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 10:
                                    strArrSplit5 = strReplaceAll.split(",", -1);
                                    length4 = strArrSplit5.length;
                                    c0693rkArr2 = new C0693rk[length4];
                                    i9 = 0;
                                    while (i9 < strArrSplit5.length) {
                                        String[] strArrSplit8 = strArrSplit5[i9].split("/", i17);
                                        c0693rkArr2[i9] = new C0693rk((long) Double.parseDouble(strArrSplit8[c2]), (long) Double.parseDouble(strArrSplit8[i14]));
                                        i9++;
                                        length4 = length4;
                                        c2 = 0;
                                        i14 = 1;
                                        i17 = -1;
                                    }
                                    i10 = length4;
                                    Map<String, Od> map6 = list.get(i16);
                                    byteBufferWrap4 = ByteBuffer.wrap(new byte[Od.f[10] * i10]);
                                    byteBufferWrap4.order(byteOrder);
                                    for (i11 = 0; i11 < i10; i11++) {
                                        C0693rk c0693rk2 = c0693rkArr2[i11];
                                        byteBufferWrap4.putInt((int) c0693rk2.a);
                                        byteBufferWrap4.putInt((int) c0693rk2.b);
                                    }
                                    map6.put(str5, new Od(10, i10, byteBufferWrap4.array()));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 12:
                                    strArrSplit6 = strReplaceAll.split(",", -1);
                                    length5 = strArrSplit6.length;
                                    dArr = new double[length5];
                                    for (i12 = 0; i12 < strArrSplit6.length; i12 += i14) {
                                        dArr[i12] = Double.parseDouble(strArrSplit6[i12]);
                                    }
                                    Map<String, Od> map7 = list.get(i16);
                                    byteBufferWrap5 = ByteBuffer.wrap(new byte[Od.f[12] * length5]);
                                    byteBufferWrap5.order(byteOrder);
                                    i13 = 0;
                                    while (i13 < length5) {
                                        byteBufferWrap5.putDouble(dArr[i13]);
                                        i13 += i14;
                                        strReplaceAll = strReplaceAll;
                                    }
                                    map7.put(str5, new Od(12, length5, byteBufferWrap5.array()));
                                    strReplaceAll = strReplaceAll;
                                    break;
                            }
                        } else {
                            str3 = "/";
                            byteOrder = this.b;
                            switch (i18) {
                                case 1:
                                    Map<String, Od> map8 = list.get(i16);
                                    Charset charset3 = Od.d;
                                    i14 = 1;
                                    if (strReplaceAll.length() == 1) {
                                        c2 = 0;
                                        if (strReplaceAll.charAt(0) < '0' && strReplaceAll.charAt(0) <= '1') {
                                            od = new Od(1, 1, new byte[]{(byte) (strReplaceAll.charAt(0) - '0')});
                                        }
                                        map8.put(str5, od);
                                    } else {
                                        c2 = 0;
                                    }
                                    byte[] bytes3 = strReplaceAll.getBytes(Od.d);
                                    od = new Od(1, bytes3.length, bytes3);
                                    map8.put(str5, od);
                                    break;
                                case 2:
                                case 7:
                                    Map<String, Od> map9 = list.get(i16);
                                    Charset charset4 = Od.d;
                                    byte[] bytes4 = strReplaceAll.concat(DexFormat.MAGIC_SUFFIX).getBytes(Od.d);
                                    map9.put(str5, new Od(2, bytes4.length, bytes4));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 3:
                                    strArrSplit = strReplaceAll.split(",", -1);
                                    length = strArrSplit.length;
                                    iArr = new int[length];
                                    while (i < strArrSplit.length) {
                                        iArr[i] = Integer.parseInt(strArrSplit[i]);
                                    }
                                    Map<String, Od> map10 = list.get(i16);
                                    byteBufferWrap = ByteBuffer.wrap(new byte[Od.f[3] * length]);
                                    byteBufferWrap.order(byteOrder);
                                    while (i2 < length) {
                                        byteBufferWrap.putShort((short) iArr[i2]);
                                    }
                                    map10.put(str5, new Od(3, length, byteBufferWrap.array()));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 4:
                                    strArrSplit2 = strReplaceAll.split(",", -1);
                                    jArr = new long[strArrSplit2.length];
                                    while (i3 < strArrSplit2.length) {
                                        jArr[i3] = Long.parseLong(strArrSplit2[i3]);
                                    }
                                    list.get(i16).put(str5, Od.b(jArr, byteOrder));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 5:
                                    i4 = -1;
                                    strArrSplit3 = strReplaceAll.split(",", -1);
                                    length2 = strArrSplit3.length;
                                    c0693rkArr = new C0693rk[length2];
                                    i5 = 0;
                                    while (i5 < strArrSplit3.length) {
                                        String[] strArrSplit9 = strArrSplit3[i5].split(str3, i4);
                                        c0693rkArr[i5] = new C0693rk((long) Double.parseDouble(strArrSplit9[0]), (long) Double.parseDouble(strArrSplit9[1]));
                                        i5++;
                                        i4 = -1;
                                        str3 = str3;
                                    }
                                    Map<String, Od> map11 = list.get(i16);
                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[Od.f[5] * length2]);
                                    byteBufferWrap2.order(byteOrder);
                                    while (i6 < length2) {
                                        C0693rk c0693rk3 = c0693rkArr[i6];
                                        byteBufferWrap2.putInt((int) c0693rk3.a);
                                        byteBufferWrap2.putInt((int) c0693rk3.b);
                                    }
                                    map11.put(str5, new Od(5, length2, byteBufferWrap2.array()));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 9:
                                    strArrSplit4 = strReplaceAll.split(",", -1);
                                    length3 = strArrSplit4.length;
                                    iArr2 = new int[length3];
                                    while (i7 < strArrSplit4.length) {
                                        iArr2[i7] = Integer.parseInt(strArrSplit4[i7]);
                                    }
                                    Map<String, Od> map12 = list.get(i16);
                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[Od.f[9] * length3]);
                                    byteBufferWrap3.order(byteOrder);
                                    while (i8 < length3) {
                                        byteBufferWrap3.putInt(iArr2[i8]);
                                    }
                                    map12.put(str5, new Od(9, length3, byteBufferWrap3.array()));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 10:
                                    strArrSplit5 = strReplaceAll.split(",", -1);
                                    length4 = strArrSplit5.length;
                                    c0693rkArr2 = new C0693rk[length4];
                                    i9 = 0;
                                    while (i9 < strArrSplit5.length) {
                                        String[] strArrSplit10 = strArrSplit5[i9].split("/", i17);
                                        c0693rkArr2[i9] = new C0693rk((long) Double.parseDouble(strArrSplit10[c2]), (long) Double.parseDouble(strArrSplit10[i14]));
                                        i9++;
                                        length4 = length4;
                                        c2 = 0;
                                        i14 = 1;
                                        i17 = -1;
                                    }
                                    i10 = length4;
                                    Map<String, Od> map13 = list.get(i16);
                                    byteBufferWrap4 = ByteBuffer.wrap(new byte[Od.f[10] * i10]);
                                    byteBufferWrap4.order(byteOrder);
                                    while (i11 < i10) {
                                        C0693rk c0693rk4 = c0693rkArr2[i11];
                                        byteBufferWrap4.putInt((int) c0693rk4.a);
                                        byteBufferWrap4.putInt((int) c0693rk4.b);
                                    }
                                    map13.put(str5, new Od(10, i10, byteBufferWrap4.array()));
                                    c2 = 0;
                                    i14 = 1;
                                    break;
                                case 12:
                                    strArrSplit6 = strReplaceAll.split(",", -1);
                                    length5 = strArrSplit6.length;
                                    dArr = new double[length5];
                                    while (i12 < strArrSplit6.length) {
                                        dArr[i12] = Double.parseDouble(strArrSplit6[i12]);
                                    }
                                    Map<String, Od> map14 = list.get(i16);
                                    byteBufferWrap5 = ByteBuffer.wrap(new byte[Od.f[12] * length5]);
                                    byteBufferWrap5.order(byteOrder);
                                    i13 = 0;
                                    while (i13 < length5) {
                                        byteBufferWrap5.putDouble(dArr[i13]);
                                        i13 += i14;
                                        strReplaceAll = strReplaceAll;
                                    }
                                    map14.put(str5, new Od(12, length5, byteBufferWrap5.array()));
                                    strReplaceAll = strReplaceAll;
                                    break;
                            }
                        }
                    } else {
                        list.get(i16).remove(str5);
                    }
                }
                i16 += i14;
                i15 = 2;
            }
        }

        public final void d(int i) {
            int i2;
            if (i == 0) {
                i2 = 1;
            } else if (i == 90) {
                i2 = 6;
            } else if (i == 180) {
                i2 = 3;
            } else if (i != 270) {
                C0622pk.g("ExifData", "Unexpected orientation value: " + i + ". Must be one of 0, 90, 180, 270.");
                i2 = 0;
            } else {
                i2 = 8;
            }
            c("Orientation", String.valueOf(i2), this.a);
        }
    }

    static {
        Td[] tdArr = {new Td(256, 3, 4, "ImageWidth"), new Td(AnimationTrack.AMBIENT_COLOR, 3, 4, "ImageLength"), new Td("Make", AnimationTrack.SHININESS, 2), new Td("Model", AnimationTrack.SPECULAR_COLOR, 2), new Td("Orientation", AnimationTrack.SPOT_EXPONENT, 3), new Td("XResolution", 282, 5), new Td("YResolution", 283, 5), new Td("ResolutionUnit", 296, 3), new Td("Software", HttpConnection.HTTP_USE_PROXY, 2), new Td("DateTime", 306, 2), new Td("YCbCrPositioning", 531, 3), new Td("SubIFDPointer", 330, 4), new Td("ExifIFDPointer", 34665, 4), new Td("GPSInfoIFDPointer", 34853, 4)};
        Td[] tdArr2 = {new Td("ExposureTime", 33434, 5), new Td("FNumber", 33437, 5), new Td("ExposureProgram", 34850, 3), new Td("PhotographicSensitivity", 34855, 3), new Td("SensitivityType", 34864, 3), new Td("ExifVersion", 36864, 2), new Td("DateTimeOriginal", 36867, 2), new Td("DateTimeDigitized", 36868, 2), new Td("ComponentsConfiguration", 37121, 7), new Td("ShutterSpeedValue", 37377, 10), new Td("ApertureValue", 37378, 5), new Td("BrightnessValue", 37379, 10), new Td("ExposureBiasValue", 37380, 10), new Td("MaxApertureValue", 37381, 5), new Td("MeteringMode", 37383, 3), new Td("LightSource", 37384, 3), new Td("Flash", 37385, 3), new Td("FocalLength", 37386, 5), new Td("SubSecTime", 37520, 2), new Td("SubSecTimeOriginal", 37521, 2), new Td("SubSecTimeDigitized", 37522, 2), new Td("FlashpixVersion", 40960, 7), new Td("ColorSpace", 40961, 3), new Td(40962, 3, 4, "PixelXDimension"), new Td(40963, 3, 4, "PixelYDimension"), new Td("InteroperabilityIFDPointer", 40965, 4), new Td("FocalPlaneResolutionUnit", 41488, 3), new Td("SensingMethod", 41495, 3), new Td("FileSource", 41728, 7), new Td("SceneType", 41729, 7), new Td("CustomRendered", 41985, 3), new Td("ExposureMode", 41986, 3), new Td("WhiteBalance", 41987, 3), new Td("SceneCaptureType", 41990, 3), new Td("Contrast", 41992, 3), new Td("Saturation", 41993, 3), new Td("Sharpness", 41994, 3)};
        Td[] tdArr3 = {new Td("GPSVersionID", 0, 1), new Td("GPSLatitudeRef", 1, 2), new Td(2, 5, 10, "GPSLatitude"), new Td("GPSLongitudeRef", 3, 2), new Td(4, 5, 10, "GPSLongitude"), new Td("GPSAltitudeRef", 5, 1), new Td("GPSAltitude", 6, 5), new Td("GPSTimeStamp", 7, 5), new Td("GPSSpeedRef", 12, 2), new Td("GPSTrackRef", 14, 2), new Td("GPSImgDirectionRef", 16, 2), new Td("GPSDestBearingRef", 23, 2), new Td("GPSDestDistanceRef", 25, 2)};
        c = new Td[]{new Td("SubIFDPointer", 330, 4), new Td("ExifIFDPointer", 34665, 4), new Td("GPSInfoIFDPointer", 34853, 4), new Td("InteroperabilityIFDPointer", 40965, 4)};
        d = new Td[][]{tdArr, tdArr2, tdArr3, new Td[]{new Td("InteroperabilityIndex", 1, 2)}};
        e = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    public Pd(ByteOrder byteOrder, ArrayList arrayList) {
        C0509mf.i("Malformed attributes list. Number of IFDs mismatch.", arrayList.size() == 4);
        this.b = byteOrder;
        this.a = arrayList;
    }

    public final Map<String, Od> a(int i) {
        C0509mf.e(i, 0, 4, V0.p("Invalid IFD index: ", i, ". Index should be between [0, EXIF_TAGS.length] "));
        return this.a.get(i);
    }
}
