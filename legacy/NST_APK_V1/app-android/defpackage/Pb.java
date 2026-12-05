package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Pb implements InterfaceC0093as<C0943yi> {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final InterfaceC0367ig<CharSequence, Integer, C0590oo<Integer, Integer>> d;

    /* JADX INFO: compiled from: Strings.kt */
    public static final class a implements Iterator<C0943yi> {
        public int b = -1;
        public int c;
        public int d;
        public C0943yi e;
        public int f;

        public a() {
            int i = Pb.this.b;
            int length = Pb.this.a.length();
            if (length < 0) {
                throw new IllegalArgumentException(V0.p("Cannot coerce value to an empty range: maximum ", length, " is less than minimum 0."));
            }
            if (i < 0) {
                i = 0;
            } else if (i > length) {
                i = length;
            }
            this.c = i;
            this.d = i;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0023 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:17:0x006f  */
        /* JADX WARN: Code duplicated, block: B:18:0x0072  */
        /* JADX WARN: Code duplicated, block: B:21:0x0081  */
        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        public final void a() {
            C0590oo<Integer, Integer> c0590ooA;
            int iIntValue;
            int i;
            C0943yi c0943yi;
            int i2 = this.d;
            if (i2 < 0) {
                this.b = 0;
                this.e = null;
                return;
            }
            Pb pb = Pb.this;
            int i3 = pb.c;
            if (i3 > 0) {
                int i4 = this.f + 1;
                this.f = i4;
                if (i4 >= i3) {
                    this.e = new C0943yi(this.c, Vt.L(pb.a));
                    this.d = -1;
                } else if (i2 > pb.a.length() && (c0590ooA = pb.d.a(pb.a, Integer.valueOf(this.d))) != null) {
                    iIntValue = c0590ooA.b.intValue();
                    int iIntValue2 = c0590ooA.c.intValue();
                    i = this.c;
                    if (iIntValue <= Integer.MIN_VALUE) {
                        c0943yi = C0943yi.e;
                    } else {
                        c0943yi = new C0943yi(i, iIntValue - 1);
                    }
                    this.e = c0943yi;
                    int i5 = iIntValue + iIntValue2;
                    this.c = i5;
                    this.d = i5 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.e = new C0943yi(this.c, Vt.L(pb.a));
                    this.d = -1;
                }
            } else if (i2 > pb.a.length()) {
                this.e = new C0943yi(this.c, Vt.L(pb.a));
                this.d = -1;
            } else {
                iIntValue = c0590ooA.b.intValue();
                int iIntValue3 = c0590ooA.c.intValue();
                i = this.c;
                if (iIntValue <= Integer.MIN_VALUE) {
                    c0943yi = C0943yi.e;
                } else {
                    c0943yi = new C0943yi(i, iIntValue - 1);
                }
                this.e = c0943yi;
                int i6 = iIntValue + iIntValue3;
                this.c = i6;
                this.d = i6 + (iIntValue3 == 0 ? 1 : 0);
            }
            this.b = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b == -1) {
                a();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public final C0943yi next() {
            if (this.b == -1) {
                a();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            C0943yi c0943yi = this.e;
            Bi.c("null cannot be cast to non-null type kotlin.ranges.IntRange", c0943yi);
            this.e = null;
            this.b = -1;
            return c0943yi;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public Pb(CharSequence charSequence, int i, int i2, Ut ut) {
        Bi.e("input", charSequence);
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = ut;
    }

    @Override // defpackage.InterfaceC0093as
    public final Iterator<C0943yi> iterator() {
        return new a();
    }
}
