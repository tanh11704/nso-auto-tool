package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: renamed from: l9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0467l9 extends C0682r9 {
    public static String T(List list, CharSequence charSequence, Uf uf, int i) {
        if ((i & 1) != 0) {
            charSequence = ", ";
        }
        if ((i & 32) != 0) {
            uf = null;
        }
        Bi.e("separator", charSequence);
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : list) {
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            C0509mf.b(sb, obj, uf);
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        Bi.d("joinTo(StringBuilder(), …ed, transform).toString()", string);
        return string;
    }

    public static List U(List list, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(V0.p("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return C0830vd.b;
        }
        int size = list.size();
        if (i >= size) {
            return V(list);
        }
        if (i == 1) {
            if (list.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            return C0505mb.D(list.get(list.size() - 1));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static List V(Iterable iterable) {
        ArrayList arrayList;
        Bi.e("<this>", iterable);
        boolean z = iterable instanceof Collection;
        C0830vd c0830vd = C0830vd.b;
        if (z) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return c0830vd;
            }
            if (size != 1) {
                return new ArrayList(collection);
            }
            return C0505mb.D(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        if (z) {
            arrayList = new ArrayList((Collection) iterable);
        } else {
            arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        int size2 = arrayList.size();
        if (size2 != 0) {
            return size2 != 1 ? arrayList : C0505mb.D(arrayList.get(0));
        }
        return c0830vd;
    }
}
