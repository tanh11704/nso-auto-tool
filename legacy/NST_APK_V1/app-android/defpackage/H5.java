package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Camera2CameraFactory.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class H5 implements InterfaceC0429k7 {
    public final G5 a;
    public final C7 b;
    public final B7 c;
    public final C0645q7 d;
    public final ArrayList e;
    public final C0829vc f;
    public final HashMap g = new HashMap();

    public H5(Context context, P3 p3, C0932y7 c0932y7) throws C0226ei {
        String strA;
        this.b = p3;
        C0645q7 c0645q7A = C0645q7.a(context, p3.b);
        this.d = c0645q7A;
        this.f = C0829vc.b(context);
        try {
            ArrayList<String> arrayList = new ArrayList();
            List<String> listAsList = Arrays.asList(((C0788u7) c0645q7A.a).f());
            if (c0932y7 == null) {
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
            } else {
                try {
                    strA = C0896x7.a(c0645q7A, c0932y7.c(), listAsList);
                } catch (IllegalStateException unused) {
                    strA = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : listAsList) {
                    if (!str.equals(strA)) {
                        arrayList2.add(e(str));
                    }
                }
                Iterator it2 = c0932y7.b(arrayList2).iterator();
                while (it2.hasNext()) {
                    arrayList.add(((InterfaceC0537n7) ((InterfaceC0501m7) it2.next())).c());
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (String str2 : arrayList) {
                if (str2.equals("0") || str2.equals("1")) {
                    arrayList3.add(str2);
                } else {
                    if (!"robolectric".equals(Build.FINGERPRINT)) {
                        try {
                            int[] iArr = (int[]) this.d.b(str2).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                            if (iArr != null) {
                                int length = iArr.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        if (iArr[i] != 0) {
                                            i++;
                                        }
                                    }
                                }
                            }
                            C0622pk.a("Camera2CameraFactory");
                        } catch (C0500m6 e) {
                            throw new C0226ei(C0505mb.o(e));
                        }
                    }
                    arrayList3.add(str2);
                }
            }
            this.e = arrayList3;
            G5 g5 = new G5(this.d);
            this.a = g5;
            B7 b7 = new B7(g5);
            this.c = b7;
            g5.a.add(b7);
        } catch (D7 e2) {
            throw new C0226ei(e2);
        } catch (C0500m6 e3) {
            throw new C0226ei(C0505mb.o(e3));
        }
    }

    @Override // defpackage.InterfaceC0429k7
    public final C0645q7 a() {
        return this.d;
    }

    @Override // defpackage.InterfaceC0429k7
    public final O5 b(String str) throws D7 {
        if (!this.e.contains(str)) {
            throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
        }
        S5 s5E = e(str);
        C7 c7 = this.b;
        Executor executorA = c7.a();
        Handler handlerB = c7.b();
        return new O5(this.d, str, s5E, this.a, this.c, executorA, handlerB, this.f);
    }

    @Override // defpackage.InterfaceC0429k7
    public final LinkedHashSet c() {
        return new LinkedHashSet(this.e);
    }

    @Override // defpackage.InterfaceC0429k7
    public final G5 d() {
        return this.a;
    }

    public final S5 e(String str) throws D7 {
        HashMap map = this.g;
        try {
            S5 s5 = (S5) map.get(str);
            if (s5 != null) {
                return s5;
            }
            S5 s6 = new S5(str, this.d);
            map.put(str, s6);
            return s6;
        } catch (C0500m6 e) {
            throw C0505mb.o(e);
        }
    }
}
