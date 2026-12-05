package androidx.fragment.app;

import defpackage.ComponentCallbacksC0760tf;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentTransaction.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class l {
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String i;
    public int j;
    public CharSequence k;
    public int l;
    public CharSequence m;
    public ArrayList<String> n;
    public ArrayList<String> o;
    public final ArrayList<a> a = new ArrayList<>();
    public boolean h = true;
    public boolean p = false;

    /* JADX INFO: compiled from: FragmentTransaction.java */
    public static final class a {
        public int a;
        public ComponentCallbacksC0760tf b;
        public int c;
        public int d;
        public int e;
        public int f;
        public androidx.lifecycle.c.EnumC0027c g;
        public androidx.lifecycle.c.EnumC0027c h;

        public a() {
        }

        public a(int i, ComponentCallbacksC0760tf componentCallbacksC0760tf) {
            this.a = i;
            this.b = componentCallbacksC0760tf;
            androidx.lifecycle.c.EnumC0027c enumC0027c = androidx.lifecycle.c.EnumC0027c.RESUMED;
            this.g = enumC0027c;
            this.h = enumC0027c;
        }
    }

    public final void b(a aVar) {
        this.a.add(aVar);
        aVar.c = this.b;
        aVar.d = this.c;
        aVar.e = this.d;
        aVar.f = this.e;
    }

    public abstract void c(int i, ComponentCallbacksC0760tf componentCallbacksC0760tf, String str, int i2);

    public final void d(int i, ComponentCallbacksC0760tf componentCallbacksC0760tf, String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        c(i, componentCallbacksC0760tf, str, 2);
    }
}
