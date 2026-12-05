package androidx.lifecycle;

import defpackage.Cj;
import defpackage.Rf;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class FullLifecycleObserverAdapter implements d {
    public final Rf a;
    public final d b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.b.values().length];
            a = iArr;
            try {
                iArr[c.b.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.b.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.b.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c.b.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[c.b.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[c.b.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[c.b.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public FullLifecycleObserverAdapter(Rf rf, d dVar) {
        this.a = rf;
        this.b = dVar;
    }

    @Override // androidx.lifecycle.d
    public final void d(Cj cj, c.b bVar) {
        int i = a.a[bVar.ordinal()];
        Rf rf = this.a;
        switch (i) {
            case 1:
                rf.getClass();
                break;
            case 2:
                rf.getClass();
                break;
            case 3:
                rf.onResume(cj);
                break;
            case 4:
                rf.getClass();
                break;
            case 5:
                rf.getClass();
                break;
            case 6:
                rf.getClass();
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        d dVar = this.b;
        if (dVar != null) {
            dVar.d(cj, bVar);
        }
    }
}
