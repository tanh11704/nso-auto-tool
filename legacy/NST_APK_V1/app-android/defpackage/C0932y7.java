package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: y7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraSelector.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0932y7 {
    public static final C0932y7 b;
    public static final C0932y7 c;
    public final LinkedHashSet<InterfaceC0465l7> a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C0908xj(0));
        b = new C0932y7(linkedHashSet);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new C0908xj(1));
        c = new C0932y7(linkedHashSet2);
    }

    public C0932y7(LinkedHashSet<InterfaceC0465l7> linkedHashSet) {
        this.a = linkedHashSet;
    }

    public final LinkedHashSet<InterfaceC0573o7> a(LinkedHashSet<InterfaceC0573o7> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC0573o7> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        List listB = b(arrayList);
        LinkedHashSet<InterfaceC0573o7> linkedHashSet2 = new LinkedHashSet<>();
        for (InterfaceC0573o7 interfaceC0573o7 : linkedHashSet) {
            if (listB.contains(interfaceC0573o7.a())) {
                linkedHashSet2.add(interfaceC0573o7);
            }
        }
        return linkedHashSet2;
    }

    public final List b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        Iterator<InterfaceC0465l7> it = this.a.iterator();
        while (it.hasNext()) {
            arrayList2 = it.next().b(Collections.unmodifiableList(arrayList2));
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final Integer c() {
        Integer num = null;
        for (InterfaceC0465l7 interfaceC0465l7 : this.a) {
            if (interfaceC0465l7 instanceof C0908xj) {
                Integer numValueOf = Integer.valueOf(((C0908xj) interfaceC0465l7).b);
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }
}
