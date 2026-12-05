package defpackage;

import com.android.dx.cf.attrib.AttDeprecated;
import com.android.dx.cf.attrib.AttSignature;
import com.android.dx.cf.attrib.AttSynthetic;

/* JADX INFO: renamed from: z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Attribute.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0964z3 {
    public final String a;
    public C0321h5 b;
    public C0964z3 c;

    /* JADX INFO: renamed from: z3$a */
    /* JADX INFO: compiled from: Attribute.java */
    public static final class a {
        public int a;
        public C0964z3[] b = new C0964z3[6];

        public final void a(C0964z3 c0964z3) {
            while (c0964z3 != null) {
                int i = 0;
                while (true) {
                    int i2 = this.a;
                    if (i >= i2) {
                        C0964z3[] c0964z3Arr = this.b;
                        if (i2 >= c0964z3Arr.length) {
                            C0964z3[] c0964z3Arr2 = new C0964z3[c0964z3Arr.length + 6];
                            System.arraycopy(c0964z3Arr, 0, c0964z3Arr2, 0, i2);
                            this.b = c0964z3Arr2;
                        }
                        C0964z3[] c0964z3Arr3 = this.b;
                        int i3 = this.a;
                        this.a = i3 + 1;
                        c0964z3Arr3[i3] = c0964z3;
                        break;
                    }
                    if (this.b[i].a.equals(c0964z3.a)) {
                        break;
                    } else {
                        i++;
                    }
                }
                c0964z3 = c0964z3.c;
            }
        }
    }

    public C0964z3(String str) {
        this.a = str;
    }

    public static int a(Tu tu, int i, int i2) {
        int i3;
        if ((i & 4096) == 0 || tu.c >= 49) {
            i3 = 0;
        } else {
            tu.i(AttSynthetic.ATTRIBUTE_NAME);
            i3 = 6;
        }
        if (i2 != 0) {
            tu.i(AttSignature.ATTRIBUTE_NAME);
            i3 += 8;
        }
        if ((i & 131072) == 0) {
            return i3;
        }
        tu.i(AttDeprecated.ATTRIBUTE_NAME);
        return i3 + 6;
    }

    public static void b(Tu tu, int i, int i2, C0321h5 c0321h5) {
        if ((i & 4096) != 0 && tu.c < 49) {
            c0321h5.k(tu.i(AttSynthetic.ATTRIBUTE_NAME));
            c0321h5.j(0);
        }
        if (i2 != 0) {
            c0321h5.k(tu.i(AttSignature.ATTRIBUTE_NAME));
            c0321h5.j(2);
            c0321h5.k(i2);
        }
        if ((i & 131072) != 0) {
            c0321h5.k(tu.i(AttDeprecated.ATTRIBUTE_NAME));
            c0321h5.j(0);
        }
    }
}
