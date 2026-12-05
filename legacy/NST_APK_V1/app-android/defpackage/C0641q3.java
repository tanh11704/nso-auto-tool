package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0641q3 extends C0548ni {
    public static List A(Object[] objArr) {
        Bi.e("<this>", objArr);
        List listAsList = Arrays.asList(objArr);
        Bi.d("asList(this)", listAsList);
        return listAsList;
    }

    public static void B(int i, int i2, Object[] objArr, int i3, Object[] objArr2) {
        Bi.e("<this>", objArr);
        Bi.e("destination", objArr2);
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static String C(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : objArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            C0509mf.b(sb, obj, null);
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        Bi.d("joinTo(StringBuilder(), …ed, transform).toString()", string);
        return string;
    }

    public static List D(Object[] objArr, Comparator comparator) {
        Bi.e("<this>", objArr);
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, objArr.length);
            Bi.d("copyOf(this, size)", objArr);
            if (objArr.length > 1) {
                Arrays.sort(objArr, comparator);
            }
        }
        return A(objArr);
    }

    public static List E(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? new ArrayList(new C0355i3(objArr)) : C0505mb.D(objArr[0]);
        }
        return C0830vd.b;
    }
}
