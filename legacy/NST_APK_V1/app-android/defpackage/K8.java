package defpackage;

import java.util.logging.Logger;

/* JADX INFO: compiled from: ChunkReader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class K8 implements InterfaceC0076ah {
    public static final Logger g = Logger.getLogger(K8.class.getName());
    public final int b;
    public final J8 c;
    public int d = 0;
    public int e = 0;
    public boolean f;

    public K8(int i, String str, long j, int i2) {
        String str2;
        if (i2 == 0 || str.length() != 4 || i < 0) {
            if (i2 == 1) {
                str2 = "BUFFER";
            } else if (i2 != 2) {
                str2 = i2 != 3 ? "null" : "SKIP";
            } else {
                str2 = "PROCESS";
            }
            throw new C0090ap("Bad chunk paramenters: ".concat(str2));
        }
        this.b = i2;
        J8 j8 = new J8(i, str, i2 == 1);
        this.c = j8;
        j8.e = j;
        this.f = i2 != 3;
    }

    @Override // defpackage.InterfaceC0076ah
    public final int a(int i, int i2, byte[] bArr) {
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            throw new Zo("negative length??");
        }
        int i4 = this.d;
        J8 j8 = this.c;
        if (i4 == 0 && this.e == 0 && this.f) {
            j8.a(0, 4, j8.b);
        }
        int i5 = j8.a - this.d;
        if (i5 > i2) {
            i5 = i2;
        }
        int i6 = this.b;
        if (i5 > 0 || this.e == 0) {
            if (this.f && i6 != 1 && i5 > 0) {
                j8.a(i, i5, bArr);
            }
            if (i6 == 1) {
                byte[] bArr2 = j8.d;
                if (bArr2 != bArr && i5 > 0) {
                    System.arraycopy(bArr, i, bArr2, this.d, i5);
                }
            } else if (i6 == 2) {
                c(this.d, i, i5, bArr);
            }
            this.d += i5;
            i += i5;
            i2 -= i5;
        }
        int i7 = this.d;
        int i8 = j8.a;
        if (i7 == i8) {
            int i9 = this.e;
            int i10 = 4 - i9;
            if (i10 <= i2) {
                i2 = i10;
            }
            if (i2 > 0) {
                byte[] bArr3 = j8.f;
                if (bArr != bArr3) {
                    System.arraycopy(bArr, i, bArr3, i9, i2);
                }
                int i11 = this.e + i2;
                this.e = i11;
                if (i11 == 4) {
                    if (this.f) {
                        if (i6 == 1) {
                            j8.a(0, i8, j8.d);
                        }
                        int value = (int) j8.g.getValue();
                        int iE = Vo.e(0, j8.f);
                        if (value != iE) {
                            J8.h.warning(String.format("Bad CRC in chunk: %s (offset:%d). Expected:%x Got:%x", j8.c, Long.valueOf(j8.e), Integer.valueOf(iE), Integer.valueOf(value)));
                        }
                    }
                    g.fine("Chunk done");
                    b();
                }
            }
            i3 = i2;
        }
        if (i5 > 0 || i3 > 0) {
            return i5 + i3;
        }
        return -1;
    }

    public abstract void b();

    public abstract void c(int i, int i2, int i3, byte[] bArr);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        J8 j8 = ((K8) obj).c;
        J8 j9 = this.c;
        if (j9 == null) {
            if (j8 != null) {
                return false;
            }
        } else if (!j9.equals(j8)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        J8 j8 = this.c;
        return 31 + (j8 == null ? 0 : j8.hashCode());
    }

    @Override // defpackage.InterfaceC0076ah
    public final boolean isDone() {
        return this.e == 4;
    }

    public final String toString() {
        return this.c.toString();
    }
}
