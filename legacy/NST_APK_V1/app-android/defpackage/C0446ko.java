package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.arthenica.mobileffmpeg.Config;
import java.io.ByteArrayInputStream;
import java.util.Arrays;
import java.util.zip.Checksum;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import javax.microedition.pki.CertificateException;

/* JADX INFO: renamed from: ko, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PNGUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0446ko {
    public static final byte[] a = {-119, 80, 78, 71, CertificateException.UNSUPPORTED_PUBLIC_KEY_TYPE, 10, 26, 10};

    /* JADX WARN: Code duplicated, block: B:164:0x02f5 A[LOOP:6: B:163:0x02f3->B:164:0x02f5, LOOP_END] */
    public static Bitmap a(ByteArrayInputStream byteArrayInputStream) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char c = 0;
        int i8 = 2;
        Xo xo = new Xo(byteArrayInputStream);
        N8 n8 = xo.d;
        n8.u = false;
        Dh dh = xo.b;
        int i9 = dh.a;
        if (n8.q < 4) {
            xo.a();
        }
        C0646q8 c0646q8 = xo.f;
        So so = (So) ((V1) c0646q8.c).a("tRNS");
        if (n8.q < 4) {
            xo.a();
        }
        Oo oo = (Oo) ((V1) c0646q8.c).a("PLTE");
        int i10 = n8.o.b;
        if (n8.q < 4) {
            xo.a();
        }
        if (i10 < 0) {
            i10 = n8.o.b;
        }
        if (i10 != 0) {
            Dh dh2 = n8.o;
            if (i10 <= dh2.b) {
                if (xo.g >= 0) {
                    throw new C0090ap("readRows cannot be mixed with readRow");
                }
                V1 v1 = xo.i;
                v1.getClass();
                xo.h = new Ih(v1, i10, dh2);
                int i11 = ReverbSourceControl.DISCONNECT;
                C0064a5 c0064a5 = xo.e;
                if (xo.c) {
                    C0439kh c0439khD = n8.D();
                    int i12 = 0;
                    while (true) {
                        if ((!(n8.D().e == 1)) || c0064a5.a(n8, ReverbSourceControl.DISCONNECT) <= 0) {
                            if (!(!(n8.D().e == 1))) {
                                throw new C0090ap("Premature ending?");
                            }
                            C0439kh c0439khD2 = n8.D();
                            Checksum[] checksumArr = new Checksum[2];
                            checksumArr[c] = null;
                            checksumArr[1] = null;
                            c0439khD2.getClass();
                            int i13 = 0;
                            for (int i14 = 2; i13 < i14; i14 = 2) {
                                Checksum checksum = checksumArr[i13];
                                if (checksum != null) {
                                    checksum.update(c0439khD2.m, 1, c0439khD2.b - 1);
                                }
                                i13++;
                                checksumArr = checksumArr;
                            }
                            int i15 = c0439khD.q.f;
                            Ih ih = xo.h;
                            if (!ih.a ? ih.c(i15) >= 0 : ih.f == i15) {
                                InterfaceC0154ch interfaceC0154chB = xo.h.b(i15);
                                byte[] bArr = c0439khD.m;
                                C0772tr c0772tr = c0439khD.q;
                                interfaceC0154chB.a(c0772tr.i, c0772tr.e, c0772tr.d, bArr);
                                i12++;
                            }
                            c0439khD.f();
                            if (i12 >= i10 && V0.k(c0439khD.e)) {
                                c0439khD.c();
                                int i16 = 0;
                                int i17 = 0;
                                while (i16 < i10) {
                                    xo.h.b(i17).getClass();
                                    i16++;
                                    i17++;
                                }
                                break;
                            }
                            c = 0;
                        }
                    }
                } else {
                    int i18 = -1;
                    while (i18 < i10 - 1) {
                        while (true) {
                            if (!(!(n8.D().e == 1))) {
                                if (c0064a5.a(n8, i11) < 1) {
                                    throw new C0090ap("Premature ending");
                                }
                            }
                        }
                        xo.g++;
                        C0439kh c0439khD3 = n8.D();
                        Checksum[] checksumArr2 = new Checksum[i8];
                        checksumArr2[0] = null;
                        checksumArr2[1] = null;
                        c0439khD3.getClass();
                        int i19 = 0;
                        while (i19 < i8) {
                            Checksum checksum2 = checksumArr2[i19];
                            if (checksum2 != null) {
                                checksum2.update(c0439khD3.m, 1, c0439khD3.b - 1);
                            }
                            i19++;
                            i8 = 2;
                        }
                        i18 = xo.g;
                        if (i18 >= 0) {
                            xo.h.b(i18).a(n8.o.j + 1, 0, 1, n8.D().m);
                        }
                        n8.D().f();
                        i8 = 2;
                        i11 = ReverbSourceControl.DISCONNECT;
                    }
                }
                n8.D().c();
                Ih ih2 = xo.h;
                int i20 = dh.b;
                int[] iArr = new int[i9 * i20];
                int[] iArr2 = new int[i9];
                int i21 = 0;
                while (i21 < i20) {
                    Hh hh = (Hh) ih2.b(i21);
                    int[] iArr3 = Gh.a;
                    Dh dh3 = hh.a;
                    boolean z = dh3.g;
                    int[] iArr4 = hh.b;
                    if (!z && (i7 = dh3.c) < 8) {
                        int[] iArr5 = Gh.d[i7];
                        for (int i22 = 0; i22 < hh.c; i22++) {
                            iArr4[i22] = iArr5[iArr4[i22]];
                        }
                    }
                    Dh dh4 = hh.a;
                    boolean z2 = dh4.e;
                    int i23 = dh4.a;
                    int[] iArr6 = i9 < i23 ? new int[i23] : iArr2;
                    int[] iArr7 = iArr2;
                    if (dh4.g) {
                        int length = so != null ? so.h.length : 0;
                        int i24 = 0;
                        while (i24 < i23) {
                            int i25 = iArr4[i24];
                            int i26 = length;
                            iArr6[i24] = ((i25 < length ? so.h[i25] : Config.RETURN_CODE_CANCEL) << 24) | oo.e[i25];
                            i24++;
                            length = i26;
                        }
                    } else {
                        boolean z3 = dh4.f;
                        int i27 = dh4.c;
                        if (z3) {
                            if (so == null) {
                                i4 = -1;
                            } else {
                                if (!so.b.f) {
                                    throw new Zo("only grayscale images support this");
                                }
                                byte b = (byte) so.d;
                                if (i27 < 8) {
                                    b = (byte) Gh.d[i27][b];
                                } else {
                                    int[] iArr8 = Gh.a;
                                }
                                i4 = b & 255;
                            }
                            int i28 = 0;
                            int i29 = 0;
                            while (i28 < i23) {
                                int i30 = i29 + 1;
                                int i31 = iArr4[i29];
                                if (z2) {
                                    i29 += 2;
                                    i5 = iArr4[i30];
                                } else {
                                    i29 = i30;
                                    i5 = i31 != i4 ? Config.RETURN_CODE_CANCEL : 0;
                                }
                                iArr6[i28] = (i5 << 24) | i31 | (i31 << 8) | (i31 << 16);
                                i28++;
                                i4 = i4;
                            }
                        } else {
                            i = 1;
                            if (i27 == 16) {
                                int iC = so != null ? so.c() : -1;
                                int i32 = 0;
                                for (int i33 = 0; i33 < i23; i33++) {
                                    int i34 = i32 + 3;
                                    int i35 = ((iArr4[i32] & 65280) << 8) | (iArr4[i32 + 1] & 65280) | ((iArr4[i32 + 2] & 65280) >> 8);
                                    if (z2) {
                                        i32 += 4;
                                        i3 = (iArr4[i34] & 65280) >> 8;
                                    } else {
                                        i32 = i34;
                                        i3 = i35 != iC ? Config.RETURN_CODE_CANCEL : 0;
                                    }
                                    iArr6[i33] = (i3 << 24) | i35;
                                    i = 1;
                                }
                            } else {
                                int iC2 = so != null ? so.c() : -1;
                                int i36 = 0;
                                for (int i37 = 0; i37 < i23; i37++) {
                                    int i38 = i36 + 3;
                                    int i39 = (iArr4[i36] << 16) | (iArr4[i36 + 1] << 8) | iArr4[i36 + 2];
                                    if (z2) {
                                        i36 += 4;
                                        i2 = iArr4[i38];
                                    } else {
                                        i36 = i38;
                                        i2 = i39 != iC2 ? Config.RETURN_CODE_CANCEL : 0;
                                    }
                                    iArr6[i37] = (i2 << 24) | i39;
                                    i = 1;
                                }
                            }
                        }
                        for (i6 = 0; i6 < i9; i6 += i) {
                            iArr[(i21 * i9) + i6] = iArr6[i6];
                        }
                        i21 += i;
                        ih2 = ih2;
                        iArr2 = iArr7;
                    }
                    i = 1;
                    while (i6 < i9) {
                        iArr[(i21 * i9) + i6] = iArr6[i6];
                    }
                    i21 += i;
                    ih2 = ih2;
                    iArr2 = iArr7;
                }
                try {
                    if (n8.q < 4) {
                        xo.a();
                    }
                    if (n8.D() != null && !V0.k(n8.D().e)) {
                        n8.D().c();
                    }
                    while (!n8.f && c0064a5.a(n8, ReverbSourceControl.DISCONNECT) > 0) {
                    }
                    xo.close();
                    return Bitmap.createBitmap(iArr, i9, i20, Bitmap.Config.ARGB_8888);
                } catch (Throwable th) {
                    xo.close();
                    throw th;
                }
            }
        }
        throw new C0090ap("bad args");
    }

    public static Bitmap b(int i, int i2, byte[] bArr) {
        if (!Arrays.equals(Arrays.copyOfRange(bArr, i, i + 8), a)) {
            return BitmapFactory.decodeByteArray(bArr, i, i2);
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, i, i2);
            try {
                Bitmap bitmapA = a(byteArrayInputStream);
                byteArrayInputStream.close();
                return bitmapA;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BitmapFactory.decodeByteArray(bArr, i, i2);
        }
    }
}
