package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import javax.microedition.media.control.StopTimeControl;
import ru.playsoftware.j2meloader.BuildConfig;

/* JADX INFO: renamed from: ni, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Installation.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"RestrictedAPI"})
public class C0548ni implements Ga, InterfaceC0804un {
    public static final C0755ta i;
    public static final C0755ta j;
    public static final /* synthetic */ int m = 0;
    public static Field n;
    public static boolean o;
    public final /* synthetic */ int b;
    public static final C0548ni c = new C0548ni(2);
    public static final C0755ta d = new C0755ta("NO_DECISION", 2);
    public static final C0548ni e = new C0548ni(4);
    public static final int[] f = new int[0];
    public static final Object[] g = new Object[0];
    public static final C0755ta h = new C0755ta("UNDEFINED", 2);
    public static final C0755ta k = new C0755ta("CONDITION_FALSE", 2);
    public static final boolean[] l = new boolean[3];

    static {
        int i2 = 2;
        i = new C0755ta("REMOVED_TASK", i2);
        j = new C0755ta("CLOSED_EMPTY", i2);
    }

    public /* synthetic */ C0548ni(int i2) {
        this.b = i2;
    }

    public static void a(AtomicLong atomicLong, long j2) {
        long j3;
        long j4;
        do {
            j3 = atomicLong.get();
            j4 = StopTimeControl.RESET;
            if (j3 == StopTimeControl.RESET) {
                return;
            }
            long j5 = j3 + j2;
            if (j5 >= 0) {
                j4 = j5;
            }
        } while (!atomicLong.compareAndSet(j3, j4));
    }

    public static void b(Throwable th, Throwable th2) {
        Bi.e("<this>", th);
        Bi.e("exception", th2);
        if (th != th2) {
            Co.a.a(th, th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:185:0x0285  */
    /* JADX WARN: Code duplicated, block: B:202:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:204:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:206:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:208:0x0303  */
    /* JADX WARN: Code duplicated, block: B:299:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:408:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:409:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:412:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:413:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:416:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:417:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:419:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:421:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:424:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:426:0x06f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:436:0x070c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:72:0x010b  */
    public static void e(C0683ra c0683ra, Gj gj, ArrayList arrayList, int i2) {
        int i3;
        C0681r8[] c0681r8Arr;
        int i4;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        C0540na[] c0540naArr;
        int i6;
        C0681r8[] c0681r8Arr2;
        C0648qa c0648qa;
        int i7;
        int i8;
        int i9;
        int i10;
        C0648qa c0648qa2;
        C0487lt c0487lt;
        C0487lt c0487lt2;
        C0540na c0540na;
        C0540na c0540na2;
        C0487lt c0487lt3;
        C0648qa c0648qa3;
        C0540na[] c0540naArr2;
        C0648qa c0648qa4;
        int i11;
        C0540na c0540na3;
        C0540na c0540na4;
        C0487lt c0487lt4;
        C0540na c0540na5;
        C0487lt c0487lt5;
        int size;
        C0540na c0540na6;
        C0648qa c0648qa5;
        int i12;
        C0648qa c0648qa6;
        C0683ra c0683ra2 = c0683ra;
        int i13 = 2;
        if (i2 == 0) {
            i3 = c0683ra2.B0;
            c0681r8Arr = c0683ra2.E0;
            i4 = 0;
        } else {
            i3 = c0683ra2.C0;
            c0681r8Arr = c0683ra2.D0;
            i4 = 2;
        }
        int i14 = 0;
        while (i14 < i3) {
            C0681r8 c0681r8 = c0681r8Arr[i14];
            boolean z4 = c0681r8.q;
            C0648qa c0648qa7 = c0681r8.a;
            int i15 = 3;
            int i16 = 1;
            int i17 = 8;
            if (z4) {
                i5 = i14;
            } else {
                int i18 = c0681r8.l;
                int i19 = i18 * 2;
                C0648qa c0648qa8 = c0648qa7;
                C0648qa c0648qa9 = c0648qa8;
                boolean z5 = false;
                while (!z5) {
                    c0681r8.i += i16;
                    c0648qa8.o0[i18] = null;
                    c0648qa8.n0[i18] = null;
                    int i20 = c0648qa8.i0;
                    C0540na[] c0540naArr3 = c0648qa8.S;
                    if (i20 != i17) {
                        c0648qa8.j(i18);
                        c0540naArr3[i19].e();
                        int i21 = i19 + 1;
                        c0540naArr3[i21].e();
                        c0540naArr3[i19].e();
                        c0540naArr3[i21].e();
                        if (c0681r8.b == null) {
                            c0681r8.b = c0648qa8;
                        }
                        c0681r8.d = c0648qa8;
                        int i22 = c0648qa8.r0[i18];
                        if (i22 == i15) {
                            int i23 = c0648qa8.u[i18];
                            if (i23 == 0 || i23 == i15 || i23 == i13) {
                                c0681r8.j++;
                                float f2 = c0648qa8.m0[i18];
                                if (f2 > 0.0f) {
                                    c0681r8.k += f2;
                                }
                                if (c0648qa8.i0 != 8 && i22 == 3 && (i23 == 0 || i23 == 3)) {
                                    if (f2 < 0.0f) {
                                        c0681r8.n = true;
                                    } else {
                                        c0681r8.o = true;
                                    }
                                    if (c0681r8.h == null) {
                                        c0681r8.h = new ArrayList<>();
                                    }
                                    c0681r8.h.add(c0648qa8);
                                }
                                if (c0681r8.f == null) {
                                    c0681r8.f = c0648qa8;
                                }
                                C0648qa c0648qa10 = c0681r8.g;
                                if (c0648qa10 != null) {
                                    c0648qa10.n0[i18] = c0648qa8;
                                }
                                c0681r8.g = c0648qa8;
                            }
                            if (i18 == 0) {
                                if (c0648qa8.s == 0 && c0648qa8.v == 0) {
                                    int i24 = c0648qa8.w;
                                }
                            } else if (c0648qa8.t == 0 && c0648qa8.y == 0) {
                                int i25 = c0648qa8.z;
                            }
                        } else {
                            i14 = i14;
                        }
                    } else {
                        i14 = i14;
                    }
                    C0648qa c0648qa11 = c0648qa9;
                    if (c0648qa11 != c0648qa8) {
                        c0648qa11.o0[i18] = c0648qa8;
                    }
                    C0540na c0540na7 = c0540naArr3[i19 + 1].f;
                    if (c0540na7 != null) {
                        c0648qa6 = c0540na7.d;
                        C0540na c0540na8 = c0648qa6.S[i19].f;
                        if (c0540na8 == null || c0540na8.d != c0648qa8) {
                            c0648qa6 = null;
                        }
                    } else {
                        c0648qa6 = null;
                    }
                    if (c0648qa6 == null) {
                        c0648qa6 = c0648qa8;
                        z5 = true;
                    }
                    c0648qa9 = c0648qa8;
                    i14 = i14;
                    i16 = 1;
                    i17 = 8;
                    i13 = 2;
                    c0648qa8 = c0648qa6;
                    i15 = 3;
                }
                i5 = i14;
                C0648qa c0648qa12 = c0681r8.b;
                if (c0648qa12 != null) {
                    c0648qa12.S[i19].e();
                }
                C0648qa c0648qa13 = c0681r8.d;
                if (c0648qa13 != null) {
                    c0648qa13.S[i19 + 1].e();
                }
                c0681r8.c = c0648qa8;
                if (i18 == 0 && c0681r8.m) {
                    c0681r8.e = c0648qa8;
                } else {
                    c0681r8.e = c0648qa7;
                }
                c0681r8.p = c0681r8.o && c0681r8.n;
            }
            c0681r8.q = true;
            if (arrayList == 0 || arrayList.contains(c0648qa7)) {
                C0648qa c0648qa14 = c0681r8.c;
                C0648qa c0648qa15 = c0681r8.b;
                C0648qa c0648qa16 = c0681r8.d;
                C0648qa c0648qa17 = c0681r8.e;
                float f3 = c0681r8.k;
                boolean z6 = c0683ra2.r0[i2] == 2;
                if (i2 == 0) {
                    int i26 = c0648qa17.k0;
                    boolean z7 = i26 == 0;
                    z3 = i26 == 1;
                    z = i26 == 2;
                    z2 = z7;
                } else {
                    int i27 = c0648qa17.l0;
                    boolean z8 = i27 == 0;
                    boolean z9 = i27 == 1;
                    z = i27 == 2;
                    z2 = z8;
                    z3 = z9;
                }
                boolean z10 = false;
                while (true) {
                    c0540naArr = c0683ra2.S;
                    if (z10) {
                        break;
                    }
                    C0540na c0540na9 = c0648qa7.S[i4];
                    int i28 = z ? 1 : 4;
                    int iE = c0540na9.e();
                    boolean z11 = z10;
                    int[] iArr = c0648qa7.r0;
                    int i29 = i3;
                    C0681r8[] c0681r8Arr3 = c0681r8Arr;
                    boolean z12 = iArr[i2] == 3 && c0648qa7.u[i2] == 0;
                    C0540na c0540na10 = c0540na9.f;
                    if (c0540na10 != null && c0648qa7 != c0648qa7) {
                        iE = c0540na10.e() + iE;
                    }
                    int i30 = iE;
                    if (z && c0648qa7 != c0648qa7 && c0648qa7 != c0648qa15) {
                        i28 = 8;
                    }
                    C0540na c0540na11 = c0540na9.f;
                    if (c0540na11 != null) {
                        if (c0648qa7 == c0648qa15) {
                            gj.f(c0540na9.i, c0540na11.i, i30, 6);
                        } else {
                            gj.f(c0540na9.i, c0540na11.i, i30, 8);
                        }
                        if (z12 && !z) {
                            i28 = 5;
                        }
                        gj.e(c0540na9.i, c0540na9.f.i, i30, (c0648qa7 == c0648qa15 && z && c0648qa7.U[i2]) ? 5 : i28);
                    } else {
                        c0681r8 = c0681r8;
                        c0648qa7 = c0648qa7;
                    }
                    C0540na[] c0540naArr4 = c0648qa7.S;
                    if (z6) {
                        if (c0648qa7.i0 == 8 || iArr[i2] != 3) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                            gj.f(c0540naArr4[i4 + 1].i, c0540naArr4[i4].i, 0, 5);
                        }
                        gj.f(c0540naArr4[i4].i, c0540naArr[i4].i, i12, 8);
                    }
                    C0540na c0540na12 = c0540naArr4[i4 + 1].f;
                    if (c0540na12 != null) {
                        c0648qa5 = c0540na12.d;
                        C0540na c0540na13 = c0648qa5.S[i4].f;
                        if (c0540na13 == null || c0540na13.d != c0648qa7) {
                            c0648qa5 = null;
                        }
                    } else {
                        c0648qa5 = null;
                    }
                    if (c0648qa5 != null) {
                        c0648qa7 = c0648qa5;
                        z10 = z11;
                    } else {
                        z10 = true;
                    }
                    c0648qa17 = c0648qa17;
                    i3 = i29;
                    c0681r8Arr = c0681r8Arr3;
                    c0648qa7 = c0648qa7;
                    c0681r8 = c0681r8;
                }
                C0681r8 c0681r9 = c0681r8;
                C0648qa c0648qa18 = c0648qa17;
                C0648qa c0648qa19 = c0648qa7;
                i6 = i3;
                c0681r8Arr2 = c0681r8Arr;
                if (c0648qa16 != null) {
                    int i31 = i4 + 1;
                    if (c0648qa14.S[i31].f != null) {
                        C0540na c0540na14 = c0648qa16.S[i31];
                        if (c0648qa16.r0[i2] == 3 && c0648qa16.u[i2] == 0 && !z) {
                            C0540na c0540na15 = c0540na14.f;
                            if (c0540na15.d == c0683ra2) {
                                gj.e(c0540na14.i, c0540na15.i, -c0540na14.e(), 5);
                            } else if (z) {
                                c0540na6 = c0540na14.f;
                                if (c0540na6.d == c0683ra2) {
                                    gj.e(c0540na14.i, c0540na6.i, -c0540na14.e(), 4);
                                }
                            }
                        } else if (z) {
                            c0540na6 = c0540na14.f;
                            if (c0540na6.d == c0683ra2) {
                                gj.e(c0540na14.i, c0540na6.i, -c0540na14.e(), 4);
                            }
                        }
                        gj.g(c0540na14.i, c0648qa14.S[i31].f.i, -c0540na14.e(), 6);
                    }
                }
                if (z6) {
                    int i32 = i4 + 1;
                    C0487lt c0487lt6 = c0540naArr[i32].i;
                    C0540na c0540na16 = c0648qa14.S[i32];
                    gj.f(c0487lt6, c0540na16.i, c0540na16.e(), 8);
                }
                C0681r8 c0681r10 = c0681r9;
                ArrayList<C0648qa> arrayList2 = c0681r10.h;
                if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                    float f4 = (!c0681r10.n || c0681r10.p) ? f3 : c0681r10.j;
                    C0648qa c0648qa20 = null;
                    float f5 = 0.0f;
                    int i33 = 0;
                    while (i33 < size) {
                        C0648qa c0648qa21 = arrayList2.get(i33);
                        float f6 = c0648qa21.m0[i2];
                        C0540na[] c0540naArr5 = c0648qa21.S;
                        if (f6 < 0.0f) {
                            if (c0681r10.p) {
                                gj.e(c0540naArr5[i4 + 1].i, c0540naArr5[i4].i, 0, 4);
                            } else {
                                f6 = 1.0f;
                            }
                            c0681r10 = c0681r10;
                            arrayList2 = arrayList2;
                            size = size;
                            i33++;
                            size = size;
                            arrayList2 = arrayList2;
                            c0681r10 = c0681r10;
                        }
                        if (f6 == 0.0f) {
                            gj.e(c0540naArr5[i4 + 1].i, c0540naArr5[i4].i, 0, 8);
                            c0681r10 = c0681r10;
                            arrayList2 = arrayList2;
                            size = size;
                        } else {
                            if (c0648qa20 != null) {
                                C0540na[] c0540naArr6 = c0648qa20.S;
                                C0487lt c0487lt7 = c0540naArr6[i4].i;
                                int i34 = i4 + 1;
                                C0487lt c0487lt8 = c0540naArr6[i34].i;
                                C0487lt c0487lt9 = c0540naArr5[i4].i;
                                C0487lt c0487lt10 = c0540naArr5[i34].i;
                                C0569o3 c0569o3L = gj.l();
                                c0569o3L.b = 0.0f;
                                if (f4 == 0.0f || f5 == f6) {
                                    c0569o3L.d.j(c0487lt7, 1.0f);
                                    c0569o3L.d.j(c0487lt8, -1.0f);
                                    c0569o3L.d.j(c0487lt10, 1.0f);
                                    c0569o3L.d.j(c0487lt9, -1.0f);
                                } else if (f5 == 0.0f) {
                                    c0569o3L.d.j(c0487lt7, 1.0f);
                                    c0569o3L.d.j(c0487lt8, -1.0f);
                                } else if (f6 == 0.0f) {
                                    c0569o3L.d.j(c0487lt9, 1.0f);
                                    c0569o3L.d.j(c0487lt10, -1.0f);
                                } else {
                                    float f7 = (f5 / f4) / (f6 / f4);
                                    c0569o3L.d.j(c0487lt7, 1.0f);
                                    c0569o3L.d.j(c0487lt8, -1.0f);
                                    c0569o3L.d.j(c0487lt10, f7);
                                    c0569o3L.d.j(c0487lt9, -f7);
                                }
                                gj.c(c0569o3L);
                            }
                            f5 = f6;
                            c0648qa20 = c0648qa21;
                        }
                        i33++;
                        size = size;
                        arrayList2 = arrayList2;
                        c0681r10 = c0681r10;
                    }
                }
                C0681r8 c0681r11 = c0681r10;
                if (c0648qa15 == null || !(c0648qa15 == c0648qa16 || z)) {
                    c0648qa = c0648qa16;
                    i7 = i5;
                    if (!z2 || c0648qa15 == null) {
                        int i35 = 8;
                        if (z3 && c0648qa15 != null) {
                            int i36 = c0681r11.j;
                            boolean z13 = i36 > 0 && c0681r11.i == i36;
                            C0648qa c0648qa22 = c0648qa15;
                            C0648qa c0648qa23 = c0648qa22;
                            while (c0648qa23 != null) {
                                C0648qa c0648qa24 = c0648qa23.o0[i2];
                                while (c0648qa24 != null && c0648qa24.i0 == i35) {
                                    c0648qa24 = c0648qa24.o0[i2];
                                }
                                if (c0648qa23 == c0648qa15 || c0648qa23 == c0648qa || c0648qa24 == null) {
                                    c0648qa22 = c0648qa22;
                                    i7 = i7;
                                    i10 = 8;
                                } else {
                                    C0648qa c0648qa25 = c0648qa24 == c0648qa ? null : c0648qa24;
                                    C0540na[] c0540naArr7 = c0648qa23.S;
                                    C0540na c0540na17 = c0540naArr7[i4];
                                    C0487lt c0487lt11 = c0540na17.i;
                                    int i37 = i4 + 1;
                                    C0487lt c0487lt12 = c0648qa22.S[i37].i;
                                    int iE2 = c0540na17.e();
                                    int iE3 = c0540naArr7[i37].e();
                                    if (c0648qa25 != null) {
                                        c0540na = c0648qa25.S[i4];
                                        c0487lt = c0540na.i;
                                        c0648qa2 = c0648qa25;
                                        C0540na c0540na18 = c0540na.f;
                                        c0487lt2 = c0540na18 != null ? c0540na18.i : null;
                                    } else {
                                        c0648qa2 = c0648qa25;
                                        C0540na c0540na19 = c0648qa.S[i4];
                                        c0487lt = c0540na19 != null ? c0540na19.i : null;
                                        c0487lt2 = c0540naArr7[i37].i;
                                        c0540na = c0540na19;
                                    }
                                    int iE4 = c0540na != null ? c0540na.e() + iE3 : iE3;
                                    int iE5 = c0648qa22.S[i37].e() + iE2;
                                    int i38 = z13 ? 8 : 4;
                                    if (c0487lt11 == null || c0487lt12 == null || c0487lt == null || c0487lt2 == null) {
                                        i10 = 8;
                                    } else {
                                        i10 = 8;
                                        gj.b(c0487lt11, c0487lt12, iE5, 0.5f, c0487lt, c0487lt2, iE4, i38);
                                    }
                                    c0648qa24 = c0648qa2;
                                }
                                c0648qa22 = c0648qa23.i0 != i10 ? c0648qa23 : c0648qa22;
                                c0648qa23 = c0648qa24;
                                i7 = i7;
                                i35 = 8;
                            }
                            i8 = i7;
                            C0540na c0540na20 = c0648qa15.S[i4];
                            C0540na c0540na21 = c0648qa19.S[i4].f;
                            int i39 = i4 + 1;
                            C0540na c0540na22 = c0648qa.S[i39];
                            C0540na c0540na23 = c0648qa14.S[i39].f;
                            if (c0540na21 == null) {
                                i9 = 5;
                            } else {
                                if (c0648qa15 != c0648qa) {
                                    gj.e(c0540na20.i, c0540na21.i, c0540na20.e(), 5);
                                } else if (c0540na23 != null) {
                                    i9 = 5;
                                    gj.b(c0540na20.i, c0540na21.i, c0540na20.e(), 0.5f, c0540na22.i, c0540na23.i, c0540na22.e(), 5);
                                }
                                i9 = 5;
                            }
                            if (c0540na23 != null && c0648qa15 != c0648qa) {
                                gj.e(c0540na22.i, c0540na23.i, -c0540na22.e(), i9);
                            }
                        }
                        if ((z2 || z3) && c0648qa15 != null && c0648qa15 != c0648qa) {
                            c0540naArr2 = c0648qa15.S;
                            C0540na c0540na24 = c0540naArr2[i4];
                            if (c0648qa == null) {
                                c0648qa4 = c0648qa15;
                            } else {
                                c0648qa4 = c0648qa;
                            }
                            i11 = i4 + 1;
                            C0540na[] c0540naArr8 = c0648qa4.S;
                            c0540na3 = c0540naArr8[i11];
                            c0540na4 = c0540na24.f;
                            if (c0540na4 != null) {
                                c0487lt4 = c0540na4.i;
                            } else {
                                c0487lt4 = null;
                            }
                            c0540na5 = c0540na3.f;
                            if (c0540na5 != null) {
                                c0487lt5 = c0540na5.i;
                            } else {
                                c0487lt5 = null;
                            }
                            if (c0648qa14 != c0648qa4) {
                                C0540na c0540na25 = c0648qa14.S[i11].f;
                                c0487lt5 = c0540na25 != null ? c0540na25.i : null;
                            }
                            if (c0648qa15 == c0648qa4) {
                                c0540na3 = c0540naArr2[i11];
                            }
                            if (c0487lt4 == null && c0487lt5 != null) {
                                gj.b(c0540na24.i, c0487lt4, c0540na24.e(), 0.5f, c0487lt5, c0540na3.i, c0540naArr8[i11].e(), 5);
                            }
                        }
                    } else {
                        int i40 = c0681r11.j;
                        boolean z14 = i40 > 0 && c0681r11.i == i40;
                        C0648qa c0648qa26 = c0648qa15;
                        C0648qa c0648qa27 = c0648qa26;
                        while (c0648qa27 != null) {
                            C0648qa c0648qa28 = c0648qa27.o0[i2];
                            while (c0648qa28 != null && c0648qa28.i0 == 8) {
                                c0648qa28 = c0648qa28.o0[i2];
                            }
                            if (c0648qa28 != null || c0648qa27 == c0648qa) {
                                C0540na[] c0540naArr9 = c0648qa27.S;
                                C0540na c0540na26 = c0540naArr9[i4];
                                C0487lt c0487lt13 = c0540na26.i;
                                C0540na c0540na27 = c0540na26.f;
                                C0487lt c0487lt14 = c0540na27 != null ? c0540na27.i : null;
                                if (c0648qa26 != c0648qa27) {
                                    c0487lt14 = c0648qa26.S[i4 + 1].i;
                                } else if (c0648qa27 == c0648qa15) {
                                    C0540na c0540na28 = c0648qa19.S[i4].f;
                                    c0487lt14 = c0540na28 != null ? c0540na28.i : null;
                                }
                                int iE6 = c0540na26.e();
                                int i41 = i4 + 1;
                                int iE7 = c0540naArr9[i41].e();
                                if (c0648qa28 != null) {
                                    c0540na2 = c0648qa28.S[i4];
                                    c0487lt3 = c0540na2.i;
                                } else {
                                    c0540na2 = c0648qa14.S[i41].f;
                                    c0487lt3 = c0540na2 != null ? c0540na2.i : null;
                                }
                                C0487lt c0487lt15 = c0540naArr9[i41].i;
                                if (c0540na2 != null) {
                                    iE7 = c0540na2.e() + iE7;
                                }
                                int iE8 = c0648qa26.S[i41].e() + iE6;
                                if (c0487lt13 == null || c0487lt14 == null || c0487lt3 == null || c0487lt15 == null) {
                                    c0648qa3 = c0648qa28;
                                } else {
                                    if (c0648qa27 == c0648qa15) {
                                        iE8 = c0648qa15.S[i4].e();
                                    }
                                    if (c0648qa27 == c0648qa) {
                                        iE7 = c0648qa.S[i41].e();
                                    }
                                    int i42 = iE7;
                                    c0648qa3 = c0648qa28;
                                    gj.b(c0487lt13, c0487lt14, iE8, 0.5f, c0487lt3, c0487lt15, i42, z14 ? 8 : 5);
                                }
                            } else {
                                c0648qa3 = c0648qa28;
                            }
                            c0648qa26 = c0648qa27.i0 != 8 ? c0648qa27 : c0648qa26;
                            c0648qa27 = c0648qa3;
                        }
                    }
                } else {
                    C0540na c0540na29 = c0648qa19.S[i4];
                    int i43 = i4 + 1;
                    C0540na c0540na30 = c0648qa14.S[i43];
                    C0540na c0540na31 = c0540na29.f;
                    C0487lt c0487lt16 = c0540na31 != null ? c0540na31.i : null;
                    C0540na c0540na32 = c0540na30.f;
                    C0487lt c0487lt17 = c0540na32 != null ? c0540na32.i : null;
                    C0540na c0540na33 = c0648qa15.S[i4];
                    if (c0648qa16 != null) {
                        c0540na30 = c0648qa16.S[i43];
                    }
                    if (c0487lt16 == null || c0487lt17 == null) {
                        c0648qa = c0648qa16;
                        i7 = i5;
                    } else {
                        c0648qa = c0648qa16;
                        i7 = i5;
                        gj.b(c0540na33.i, c0487lt16, c0540na33.e(), i2 == 0 ? c0648qa18.f0 : c0648qa18.g0, c0487lt17, c0540na30.i, c0540na30.e(), 7);
                    }
                }
                i8 = i7;
                if (z2) {
                    c0540naArr2 = c0648qa15.S;
                    C0540na c0540na210 = c0540naArr2[i4];
                    if (c0648qa == null) {
                        c0648qa4 = c0648qa15;
                    } else {
                        c0648qa4 = c0648qa;
                    }
                    i11 = i4 + 1;
                    C0540na[] c0540naArr10 = c0648qa4.S;
                    c0540na3 = c0540naArr10[i11];
                    c0540na4 = c0540na210.f;
                    if (c0540na4 != null) {
                        c0487lt4 = c0540na4.i;
                    } else {
                        c0487lt4 = null;
                    }
                    c0540na5 = c0540na3.f;
                    if (c0540na5 != null) {
                        c0487lt5 = c0540na5.i;
                    } else {
                        c0487lt5 = null;
                    }
                    if (c0648qa14 != c0648qa4) {
                        C0540na c0540na211 = c0648qa14.S[i11].f;
                        c0487lt5 = c0540na211 != null ? c0540na211.i : null;
                    }
                    if (c0648qa15 == c0648qa4) {
                        c0540na3 = c0540naArr2[i11];
                    }
                    if (c0487lt4 == null) {
                    }
                } else {
                    c0540naArr2 = c0648qa15.S;
                    C0540na c0540na212 = c0540naArr2[i4];
                    if (c0648qa == null) {
                        c0648qa4 = c0648qa15;
                    } else {
                        c0648qa4 = c0648qa;
                    }
                    i11 = i4 + 1;
                    C0540na[] c0540naArr11 = c0648qa4.S;
                    c0540na3 = c0540naArr11[i11];
                    c0540na4 = c0540na212.f;
                    if (c0540na4 != null) {
                        c0487lt4 = c0540na4.i;
                    } else {
                        c0487lt4 = null;
                    }
                    c0540na5 = c0540na3.f;
                    if (c0540na5 != null) {
                        c0487lt5 = c0540na5.i;
                    } else {
                        c0487lt5 = null;
                    }
                    if (c0648qa14 != c0648qa4) {
                        C0540na c0540na213 = c0648qa14.S[i11].f;
                        c0487lt5 = c0540na213 != null ? c0540na213.i : null;
                    }
                    if (c0648qa15 == c0648qa4) {
                        c0540na3 = c0540naArr2[i11];
                    }
                    if (c0487lt4 == null) {
                    }
                }
            } else {
                i6 = i3;
                c0681r8Arr2 = c0681r8Arr;
                i8 = i5;
            }
            i14 = i8 + 1;
            i13 = 2;
            c0683ra2 = c0683ra;
            i3 = i6;
            c0681r8Arr = c0681r8Arr2;
        }
    }

    public static int f(int[] iArr, int i2, int i3) {
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return i5 ^ (-1);
    }

    public static int g(long[] jArr, int i2, long j2) {
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return i4 ^ (-1);
    }

    public static void h(Object obj, StringBuilder sb) {
        int iLastIndexOf;
        if (obj == null) {
            sb.append("null");
            return;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(iLastIndexOf + 1);
        }
        sb.append(simpleName);
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    public static void i(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void j(C0683ra c0683ra, Gj gj, C0648qa c0648qa) {
        c0648qa.p = -1;
        c0648qa.q = -1;
        int i2 = c0683ra.r0[0];
        int[] iArr = c0648qa.r0;
        if (i2 != 2 && iArr[0] == 4) {
            C0540na c0540na = c0648qa.K;
            int i3 = c0540na.g;
            int iQ = c0683ra.q();
            C0540na c0540na2 = c0648qa.M;
            int i4 = iQ - c0540na2.g;
            c0540na.i = gj.k(c0540na);
            c0540na2.i = gj.k(c0540na2);
            gj.d(c0540na.i, i3);
            gj.d(c0540na2.i, i4);
            c0648qa.p = 2;
            c0648qa.a0 = i3;
            int i5 = i4 - i3;
            c0648qa.W = i5;
            int i6 = c0648qa.d0;
            if (i5 < i6) {
                c0648qa.W = i6;
            }
        }
        if (c0683ra.r0[1] == 2 || iArr[1] != 4) {
            return;
        }
        C0540na c0540na3 = c0648qa.L;
        int i7 = c0540na3.g;
        int iK = c0683ra.k();
        C0540na c0540na4 = c0648qa.N;
        int i8 = iK - c0540na4.g;
        c0540na3.i = gj.k(c0540na3);
        c0540na4.i = gj.k(c0540na4);
        gj.d(c0540na3.i, i7);
        gj.d(c0540na4.i, i8);
        if (c0648qa.c0 > 0 || c0648qa.i0 == 8) {
            C0540na c0540na5 = c0648qa.O;
            C0487lt c0487ltK = gj.k(c0540na5);
            c0540na5.i = c0487ltK;
            gj.d(c0487ltK, c0648qa.c0 + i7);
        }
        c0648qa.q = 2;
        c0648qa.b0 = i7;
        int i9 = i8 - i7;
        c0648qa.X = i9;
        int i10 = c0648qa.e0;
        if (i9 < i10) {
            c0648qa.X = i10;
        }
    }

    public static final void l(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                b(th, th2);
            }
        }
    }

    public static int m(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final boolean o(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    public static G2 p(String str, String str2, String str3) {
        File file = new File(X9.f);
        for (String str4 : file.list()) {
            File file2 = new File(file, str4);
            if (file2.isDirectory()) {
                if (new File(file2, "/converted.dex").isFile()) {
                    try {
                        Ub ub = new Ub(new File(file2, "/converted.dex.conf"), false);
                        HashMap map = ub.b;
                        if ((str3 != null && ((String) map.get("Nokia-MIDlet-UID-1")) != null && ((String) map.get("Nokia-MIDlet-UID-1")).equalsIgnoreCase(str3)) || (str != null && ub.c().equalsIgnoreCase(str) && (str2 == null || ub.d().equalsIgnoreCase(str2)))) {
                            return new G2(file2.getName(), ub.c(), ub.d(), ub.e());
                        }
                    } catch (Exception unused) {
                        continue;
                    }
                } else {
                    Be.d(file2);
                }
            }
        }
        return null;
    }

    public static G2 q(File file) {
        Ub ub = new Ub(new File(file, "/converted.dex.conf"), false);
        G2 g2 = new G2(file.getName(), ub.c(), ub.d(), ub.e());
        if (new File(file, "/icon.png").exists()) {
            g2.c("/icon.png");
        } else {
            String str = "/res/" + ub.a();
            if (new File(file, str).exists()) {
                g2.c(str);
            }
        }
        return g2;
    }

    public static Drawable s(Context context, int i2) {
        return Xq.d().f(context, i2);
    }

    public static int t(int i2, int i3, boolean z) {
        int i4 = z ? ((i3 - i2) + BuildConfig.GAME_SCREEN_HEIGHT) % BuildConfig.GAME_SCREEN_HEIGHT : (i3 + i2) % BuildConfig.GAME_SCREEN_HEIGHT;
        if (C0622pk.d("CameraOrientationUtil")) {
            C0622pk.a("CameraOrientationUtil");
        }
        return i4;
    }

    public static void v(AtomicLong atomicLong, long j2) {
        long j3;
        long j4;
        do {
            j3 = atomicLong.get();
            if (j3 == StopTimeControl.RESET) {
                return;
            }
            j4 = j3 - j2;
            if (j4 < 0) {
                C0916xr.b(new IllegalStateException("More produced than requested: " + j4));
                j4 = 0L;
            }
        } while (!atomicLong.compareAndSet(j3, j4));
    }

    public static void w(Ga ga, Object obj) {
        if (!(ga instanceof C0614pc)) {
            ga.d(obj);
            return;
        }
        C0614pc c0614pc = (C0614pc) ga;
        Throwable thA = C0271fr.a(obj);
        Object f9 = thA == null ? obj : new F9(thA);
        Na na = c0614pc.e;
        Ga<T> ga2 = c0614pc.f;
        ga2.c();
        if (na.K()) {
            c0614pc.g = f9;
            c0614pc.d = 1;
            c0614pc.e.J(ga2.c(), c0614pc);
            return;
        }
        ThreadLocal<Dd> threadLocal = Lv.a;
        Dd f4 = threadLocal.get();
        if (f4 == null) {
            f4 = new F4(Thread.currentThread());
            threadLocal.set(f4);
        }
        long j2 = f4.c;
        if (j2 >= 4294967296L) {
            c0614pc.g = f9;
            c0614pc.d = 1;
            f4.M(c0614pc);
            return;
        }
        f4.c = 4294967296L + j2;
        try {
            Mi mi = (Mi) ga2.c().get(Mi.b.b);
            if (mi == null || mi.a()) {
                Object obj2 = c0614pc.h;
                Ma maC = ga2.c();
                Object objB = Kv.b(maC, obj2);
                C0135bx c0135bxO = objB != Kv.a ? C0505mb.O(ga2, maC) : null;
                try {
                    ga2.d(obj);
                    if (c0135bxO != null) {
                        throw null;
                    }
                    Kv.a(maC, objB);
                } catch (Throwable th) {
                    if (c0135bxO != null) {
                        throw null;
                    }
                    Kv.a(maC, objB);
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionX = mi.x();
                c0614pc.a(f9, cancellationExceptionX);
                c0614pc.d(C0509mf.n(cancellationExceptionX));
            }
            while (f4.N()) {
            }
        } catch (Throwable th2) {
            try {
                c0614pc.h(th2, null);
            } finally {
                f4.L();
            }
        }
    }

    public static int x(int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 == 1) {
            return 90;
        }
        if (i2 == 2) {
            return 180;
        }
        if (i2 == 3) {
            return 270;
        }
        throw new IllegalArgumentException(Yt.c(i2, "Unsupported surface rotation: "));
    }

    @Override // defpackage.Ga
    public Ma c() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // defpackage.Ga
    public void d(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // defpackage.InterfaceC0804un
    public Object k() {
        switch (this.b) {
            case 21:
                return new ConcurrentHashMap();
            case 22:
                return new LinkedHashMap();
            case 23:
                return new TreeSet();
            case 24:
                return new LinkedHashSet();
            default:
                return new ArrayList();
        }
    }

    public int n(String str, String str2, Throwable th) {
        Bi.e("tag", str);
        Bi.e("msg", str2);
        Bi.e("tr", th);
        return Log.e(str, str2, th);
    }

    public void r(C0989zs c0989zs, float f2, float f3) {
        throw null;
    }

    public String toString() {
        switch (this.b) {
            case 4:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    public int u(String str, String str2) {
        Bi.e("tag", str);
        Bi.e("msg", str2);
        return Log.i(str, str2);
    }

    public int y(String str, String str2) {
        Bi.e("tag", str);
        Bi.e("msg", str2);
        return Log.w(str, str2);
    }

    public int z(String str, String str2, Throwable th) {
        Bi.e("tag", str);
        Bi.e("msg", str2);
        return Log.w(str, str2, th);
    }
}
