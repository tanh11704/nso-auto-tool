package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: js, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SessionConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0414js {
    public final List<e> a;
    public final List<CameraDevice.StateCallback> b;
    public final List<CameraCaptureSession.StateCallback> c;
    public final List<AbstractC0572o6> d;
    public final List<c> e;
    public final W7 f;
    public final InputConfiguration g;

    /* JADX INFO: renamed from: js$a */
    /* JADX INFO: compiled from: SessionConfig.java */
    public static class a {
        public final LinkedHashSet a = new LinkedHashSet();
        public final W7.a b = new W7.a();
        public final ArrayList c = new ArrayList();
        public final ArrayList d = new ArrayList();
        public final ArrayList e = new ArrayList();
        public final ArrayList f = new ArrayList();
        public InputConfiguration g;
    }

    /* JADX INFO: renamed from: js$b */
    /* JADX INFO: compiled from: SessionConfig.java */
    public static class b extends a {
        public static b d(InterfaceC0527mx<?> interfaceC0527mx, Size size) {
            d dVarZ = interfaceC0527mx.z();
            if (dVarZ != null) {
                b bVar = new b();
                dVarZ.a(size, interfaceC0527mx, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + interfaceC0527mx.E(interfaceC0527mx.toString()));
        }

        public final void a(W9 w9) {
            this.b.c(w9);
        }

        public final void b(Eb eb, Nc nc) {
            C0212e4.a aVarA = e.a(eb);
            if (nc == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            aVarA.e = nc;
            this.a.add(aVarA.a());
            this.b.a.add(eb);
        }

        public final C0414js c() {
            return new C0414js(new ArrayList(this.a), new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.f), new ArrayList(this.e), this.b.d(), this.g);
        }
    }

    /* JADX INFO: renamed from: js$c */
    /* JADX INFO: compiled from: SessionConfig.java */
    public interface c {
        void a();
    }

    /* JADX INFO: renamed from: js$d */
    /* JADX INFO: compiled from: SessionConfig.java */
    public interface d {
        void a(Size size, InterfaceC0527mx<?> interfaceC0527mx, b bVar);
    }

    /* JADX INFO: renamed from: js$e */
    /* JADX INFO: compiled from: SessionConfig.java */
    public static abstract class e {

        /* JADX INFO: renamed from: js$e$a */
        /* JADX INFO: compiled from: SessionConfig.java */
        public static abstract class a {
        }

        public static C0212e4.a a(Eb eb) {
            C0212e4.a aVar = new C0212e4.a();
            if (eb == null) {
                throw new NullPointerException("Null surface");
            }
            aVar.a = eb;
            List<Eb> listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            aVar.b = listEmptyList;
            aVar.c = null;
            aVar.d = -1;
            aVar.e = Nc.d;
            return aVar;
        }

        public abstract Nc b();

        public abstract String c();

        public abstract List<Eb> d();

        public abstract Eb e();

        public abstract int f();
    }

    /* JADX INFO: renamed from: js$f */
    /* JADX INFO: compiled from: SessionConfig.java */
    public static final class f extends a {
        public static final List<Integer> k = Arrays.asList(1, 5, 3);
        public final Mu h = new Mu();
        public boolean i = true;
        public boolean j = false;

        public final void a(C0414js c0414js) {
            Map<String, Object> map;
            W7 w7 = c0414js.f;
            int i = w7.c;
            W7.a aVar = this.b;
            if (i != -1) {
                this.j = true;
                int i2 = aVar.c;
                Integer numValueOf = Integer.valueOf(i);
                List<Integer> list = k;
                if (list.indexOf(numValueOf) < list.indexOf(Integer.valueOf(i2))) {
                    i = i2;
                }
                aVar.c = i;
            }
            Range<Integer> range = w7.d;
            Range<Integer> range2 = Lt.a;
            if (!range.equals(range2)) {
                if (aVar.d.equals(range2)) {
                    aVar.d = range;
                } else if (!aVar.d.equals(range)) {
                    this.i = false;
                    C0622pk.a("ValidatingBuilder");
                }
            }
            W7 w8 = c0414js.f;
            C0381iv c0381iv = w8.g;
            Map<String, Object> map2 = aVar.g.a;
            if (map2 != null && (map = c0381iv.a) != null) {
                map2.putAll(map);
            }
            this.c.addAll(c0414js.b);
            this.d.addAll(c0414js.c);
            aVar.a(w8.e);
            this.f.addAll(c0414js.d);
            this.e.addAll(c0414js.e);
            InputConfiguration inputConfiguration = c0414js.g;
            if (inputConfiguration != null) {
                this.g = inputConfiguration;
            }
            LinkedHashSet<e> linkedHashSet = this.a;
            linkedHashSet.addAll(c0414js.a);
            HashSet hashSet = aVar.a;
            hashSet.addAll(Collections.unmodifiableList(w7.a));
            ArrayList arrayList = new ArrayList();
            for (e eVar : linkedHashSet) {
                arrayList.add(eVar.e());
                Iterator<Eb> it = eVar.d().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            if (!arrayList.containsAll(hashSet)) {
                C0622pk.a("ValidatingBuilder");
                this.i = false;
            }
            aVar.c(w7.b);
        }

        public final C0414js b() {
            if (!this.i) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList arrayList = new ArrayList(this.a);
            final Mu mu = this.h;
            if (mu.a) {
                Collections.sort(arrayList, new Comparator() { // from class: Lu
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        int i;
                        C0414js.e eVar = (C0414js.e) obj2;
                        mu.getClass();
                        Eb ebE = ((C0414js.e) obj).e();
                        int i2 = 1;
                        if (ebE.h == K.h()) {
                            i = 2;
                        } else {
                            i = ebE.h == C0519mp.class ? 0 : 1;
                        }
                        Eb ebE2 = eVar.e();
                        if (ebE2.h == K.h()) {
                            i2 = 2;
                        } else if (ebE2.h == C0519mp.class) {
                            i2 = 0;
                        }
                        return i - i2;
                    }
                });
            }
            return new C0414js(arrayList, new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.f), new ArrayList(this.e), this.b.d(), this.g);
        }
    }

    public C0414js(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, W7 w7, InputConfiguration inputConfiguration) {
        this.a = arrayList;
        this.b = Collections.unmodifiableList(arrayList2);
        this.c = Collections.unmodifiableList(arrayList3);
        this.d = Collections.unmodifiableList(arrayList4);
        this.e = Collections.unmodifiableList(arrayList5);
        this.f = w7;
        this.g = inputConfiguration;
    }

    public static C0414js a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        ArrayList arrayList5 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        Hm hmL = Hm.L();
        return new C0414js(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, new W7(new ArrayList(hashSet), Zn.K(hmL), -1, Lt.a, new ArrayList(new ArrayList()), false, C0381iv.a(Km.b()), null), null);
    }

    public final List<Eb> b() {
        ArrayList arrayList = new ArrayList();
        for (e eVar : this.a) {
            arrayList.add(eVar.e());
            Iterator<Eb> it = eVar.d().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
