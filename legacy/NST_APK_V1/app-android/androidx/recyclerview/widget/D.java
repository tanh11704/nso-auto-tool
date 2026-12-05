package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: ViewBoundsCheck.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class D {
    public final b a;
    public final a b = new a();

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    public static class a {
        public int a = 0;
        public int b;
        public int c;
        public int d;
        public int e;

        public final boolean a() {
            int i;
            int i2;
            int i3;
            int i4 = this.a;
            int i5 = 2;
            if ((i4 & 7) != 0) {
                int i6 = this.d;
                int i7 = this.b;
                if (i6 > i7) {
                    i3 = 1;
                } else {
                    i3 = i6 == i7 ? 2 : 4;
                }
                if ((i3 & i4) == 0) {
                    return false;
                }
            }
            if ((i4 & 112) != 0) {
                int i8 = this.d;
                int i9 = this.c;
                if (i8 > i9) {
                    i2 = 1;
                } else {
                    i2 = i8 == i9 ? 2 : 4;
                }
                if (((i2 << 4) & i4) == 0) {
                    return false;
                }
            }
            if ((i4 & 1792) != 0) {
                int i10 = this.e;
                int i11 = this.b;
                if (i10 > i11) {
                    i = 1;
                } else {
                    i = i10 == i11 ? 2 : 4;
                }
                if (((i << 8) & i4) == 0) {
                    return false;
                }
            }
            if ((i4 & 28672) != 0) {
                int i12 = this.e;
                int i13 = this.c;
                if (i12 > i13) {
                    i5 = 1;
                } else if (i12 != i13) {
                    i5 = 4;
                }
                if ((i4 & (i5 << 12)) == 0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    public interface b {
        int a();

        int b(View view);

        View c(int i);

        int d();

        int e(View view);
    }

    public D(b bVar) {
        this.a = bVar;
    }

    public final View a(int i, int i2, int i3, int i4) {
        b bVar = this.a;
        int iD = bVar.d();
        int iA = bVar.a();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewC = bVar.c(i);
            int iB = bVar.b(viewC);
            int iE = bVar.e(viewC);
            a aVar = this.b;
            aVar.b = iD;
            aVar.c = iA;
            aVar.d = iB;
            aVar.e = iE;
            if (i3 != 0) {
                aVar.a = i3;
                if (aVar.a()) {
                    return viewC;
                }
            }
            if (i4 != 0) {
                aVar.a = i4;
                if (aVar.a()) {
                    view = viewC;
                }
            }
            i += i5;
        }
        return view;
    }

    public final boolean b(View view) {
        b bVar = this.a;
        int iD = bVar.d();
        int iA = bVar.a();
        int iB = bVar.b(view);
        int iE = bVar.e(view);
        a aVar = this.b;
        aVar.b = iD;
        aVar.c = iA;
        aVar.d = iB;
        aVar.e = iE;
        aVar.a = 24579;
        return aVar.a();
    }
}
