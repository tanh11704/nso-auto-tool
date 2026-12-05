package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.ArrayMap;
import android.util.Pair;
import android.util.Size;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Camera2CameraInfoImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class S5 implements InterfaceC0537n7 {
    public final String a;
    public final K6 b;
    public final R5 c;
    public F5 e;
    public final a<AbstractC0968z7> f;
    public final C0270fq h;
    public final Object d = new Object();
    public ArrayList g = null;

    /* JADX INFO: compiled from: Camera2CameraInfoImpl.java */
    public static class a<T> extends Al<T> {
        public LiveData<T> m;
        public final T n;

        /* JADX WARN: Multi-variable type inference failed */
        public a(N3 n3) {
            this.n = n3;
        }

        @Override // androidx.lifecycle.LiveData
        public final T d() {
            LiveData<T> liveData = this.m;
            return liveData == null ? this.n : liveData.d();
        }
    }

    public S5(String str, C0645q7 c0645q7) {
        str.getClass();
        this.a = str;
        K6 k6B = c0645q7.b(str);
        this.b = k6B;
        this.c = new R5(this);
        this.h = C0505mb.r(k6B);
        new C0286g6(str);
        this.f = new a<>(new N3(5, null));
    }

    @Override // defpackage.InterfaceC0501m7
    public final int a() {
        return g(0);
    }

    @Override // defpackage.InterfaceC0501m7
    public final int b() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.LENS_FACING);
        C0509mf.c("Unable to get the lens facing of the camera.", num != null);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return 0;
        }
        if (iIntValue == 1) {
            return 1;
        }
        if (iIntValue == 2) {
            return 2;
        }
        throw new IllegalArgumentException(V0.p("The given lens facing integer: ", iIntValue, " can not be recognized."));
    }

    @Override // defpackage.InterfaceC0537n7
    public final String c() {
        return this.a;
    }

    @Override // defpackage.InterfaceC0501m7
    public final String d() {
        return l() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // defpackage.InterfaceC0537n7
    public final List<Size> e(int i) {
        Size[] sizeArrA = this.b.b().a(i);
        return sizeArrA != null ? Arrays.asList(sizeArrA) : Collections.emptyList();
    }

    @Override // defpackage.InterfaceC0537n7
    public final void f(ExecutorC0470lc executorC0470lc, C0734sp c0734sp) {
        synchronized (this.d) {
            try {
                F5 f5 = this.e;
                if (f5 != null) {
                    f5.c.execute(new D5(f5, executorC0470lc, c0734sp));
                } else {
                    if (this.g == null) {
                        this.g = new ArrayList();
                    }
                    this.g.add(new Pair(c0734sp, executorC0470lc));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC0501m7
    public final int g(int i) {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        return C0548ni.t(C0548ni.x(i), num.intValue(), 1 == b());
    }

    @Override // defpackage.InterfaceC0537n7
    public final C0270fq i() {
        return this.h;
    }

    @Override // defpackage.InterfaceC0537n7
    public final List<Size> j(int i) {
        Size[] sizeArrB = this.b.b().b(i);
        return sizeArrB != null ? Arrays.asList(sizeArrB) : Collections.emptyList();
    }

    @Override // defpackage.InterfaceC0537n7
    public final void k(final AbstractC0572o6 abstractC0572o6) {
        synchronized (this.d) {
            try {
                final F5 f5 = this.e;
                if (f5 != null) {
                    f5.c.execute(new Runnable() { // from class: B5
                        @Override // java.lang.Runnable
                        public final void run() {
                            F5.a aVar = f5.x;
                            HashSet hashSet = aVar.a;
                            AbstractC0572o6 abstractC0572o7 = abstractC0572o6;
                            hashSet.remove(abstractC0572o7);
                            ((ArrayMap) aVar.b).remove(abstractC0572o7);
                        }
                    });
                    return;
                }
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Pair) it.next()).first == abstractC0572o6) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int l() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        return num.intValue();
    }

    public final void m(F5 f5) {
        synchronized (this.d) {
            try {
                this.e = f5;
                ArrayList<Pair> arrayList = this.g;
                if (arrayList != null) {
                    for (Pair pair : arrayList) {
                        F5 f6 = this.e;
                        Executor executor = (Executor) pair.second;
                        AbstractC0572o6 abstractC0572o6 = (AbstractC0572o6) pair.first;
                        f6.getClass();
                        f6.c.execute(new D5(f6, executor, abstractC0572o6));
                    }
                    this.g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int iL = l();
        if (iL != 0 && iL != 1 && iL != 2 && iL != 3 && iL != 4) {
            new StringBuilder("Unknown value: ").append(iL);
        }
        C0622pk.e(4, C0622pk.f("Camera2CameraInfo"));
    }

    @Override // defpackage.InterfaceC0537n7
    public final InterfaceC0537n7 h() {
        return this;
    }
}
