package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CaptureConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class W7 {
    public static final S3 i = W9.a.a(Integer.TYPE, "camerax.core.captureConfig.rotation");
    public static final S3 j = W9.a.a(Integer.class, "camerax.core.captureConfig.jpegQuality");
    public final List<Eb> a;
    public final W9 b;
    public final int c;
    public final Range<Integer> d;
    public final List<AbstractC0572o6> e;
    public final boolean f;
    public final C0381iv g;
    public final InterfaceC0751t6 h;

    /* JADX INFO: compiled from: CaptureConfig.java */
    public interface b {
        void a(InterfaceC0527mx<?> interfaceC0527mx, a aVar);
    }

    public W7(ArrayList arrayList, Zn zn, int i2, Range range, ArrayList arrayList2, boolean z, C0381iv c0381iv, InterfaceC0751t6 interfaceC0751t6) {
        this.a = arrayList;
        this.b = zn;
        this.c = i2;
        this.d = range;
        this.e = Collections.unmodifiableList(arrayList2);
        this.f = z;
        this.g = c0381iv;
        this.h = interfaceC0751t6;
    }

    /* JADX INFO: compiled from: CaptureConfig.java */
    public static final class a {
        public final HashSet a;
        public Hm b;
        public int c;
        public Range<Integer> d;
        public final ArrayList e;
        public boolean f;
        public final Km g;
        public InterfaceC0751t6 h;

        public a() {
            this.a = new HashSet();
            this.b = Hm.L();
            this.c = -1;
            this.d = Lt.a;
            this.e = new ArrayList();
            this.f = false;
            this.g = Km.b();
        }

        public final void a(Collection<AbstractC0572o6> collection) {
            Iterator<AbstractC0572o6> it = collection.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        }

        public final void b(AbstractC0572o6 abstractC0572o6) {
            ArrayList arrayList = this.e;
            if (arrayList.contains(abstractC0572o6)) {
                return;
            }
            arrayList.add(abstractC0572o6);
        }

        public final void c(W9 w9) {
            Object objJ;
            for (W9.a<?> aVar : w9.w()) {
                Hm hm = this.b;
                hm.getClass();
                try {
                    objJ = hm.j(aVar);
                } catch (IllegalArgumentException unused) {
                    objJ = null;
                }
                Object objJ2 = w9.j(aVar);
                if (objJ instanceof AbstractC0983zm) {
                    AbstractC0983zm abstractC0983zm = (AbstractC0983zm) objJ2;
                    abstractC0983zm.getClass();
                    ((AbstractC0983zm) objJ).a.addAll(Collections.unmodifiableList(new ArrayList(abstractC0983zm.a)));
                } else {
                    if (objJ2 instanceof AbstractC0983zm) {
                        objJ2 = ((AbstractC0983zm) objJ2).clone();
                    }
                    this.b.N(aVar, w9.I(aVar), objJ2);
                }
            }
        }

        public final W7 d() {
            return new W7(new ArrayList(this.a), Zn.K(this.b), this.c, this.d, new ArrayList(this.e), this.f, C0381iv.a(this.g), this.h);
        }

        public a(W7 w7) {
            HashSet hashSet = new HashSet();
            this.a = hashSet;
            this.b = Hm.L();
            this.c = -1;
            this.d = Lt.a;
            ArrayList arrayList = new ArrayList();
            this.e = arrayList;
            this.f = false;
            this.g = Km.b();
            hashSet.addAll(w7.a);
            this.b = Hm.M(w7.b);
            this.c = w7.c;
            this.d = w7.d;
            arrayList.addAll(w7.e);
            this.f = w7.f;
            this.g = Km.c(w7.g);
        }
    }
}
