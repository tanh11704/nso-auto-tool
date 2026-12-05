package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: tu, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SurfaceCombination.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0775tu {
    public final ArrayList a = new ArrayList();

    public static void b(ArrayList arrayList, int i, int[] iArr, int i2) {
        if (i2 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    iArr[i2] = i3;
                    b(arrayList, i, iArr, i2 + 1);
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    public final void a(C0320h4 c0320h4) {
        this.a.add(c0320h4);
    }

    public final List<AbstractC0811uu> c(List<AbstractC0811uu> list) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        int size = list.size();
        ArrayList arrayList = this.a;
        if (size > arrayList.size()) {
            return null;
        }
        int size2 = arrayList.size();
        ArrayList<int[]> arrayList2 = new ArrayList();
        boolean z = false;
        b(arrayList2, size2, new int[size2], 0);
        AbstractC0811uu[] abstractC0811uuArr = new AbstractC0811uu[list.size()];
        for (int[] iArr : arrayList2) {
            boolean z2 = true;
            for (int i = 0; i < arrayList.size(); i++) {
                if (iArr[i] < list.size()) {
                    AbstractC0811uu abstractC0811uu = (AbstractC0811uu) arrayList.get(i);
                    AbstractC0811uu abstractC0811uu2 = list.get(iArr[i]);
                    abstractC0811uu.getClass();
                    z2 &= P5.s(abstractC0811uu2.b()) <= P5.s(abstractC0811uu.b()) && abstractC0811uu2.c() == abstractC0811uu.c();
                    if (!z2) {
                        break;
                    }
                    abstractC0811uuArr[iArr[i]] = (AbstractC0811uu) arrayList.get(i);
                }
            }
            if (z2) {
                z = true;
                break;
            }
        }
        if (z) {
            return Arrays.asList(abstractC0811uuArr);
        }
        return null;
    }
}
