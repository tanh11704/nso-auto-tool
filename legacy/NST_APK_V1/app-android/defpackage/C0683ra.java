package defpackage;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import javax.microedition.m3g.AnimationTrack;

/* JADX INFO: renamed from: ra, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstraintWidgetContainer.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0683ra extends Iy {
    public int A0;
    public int v0;
    public int z0;
    public final C0965z4 t0 = new C0965z4(this);
    public final Rb u0 = new Rb(this);
    public C0965z4.b w0 = null;
    public boolean x0 = false;
    public final Gj y0 = new Gj();
    public int B0 = 0;
    public int C0 = 0;
    public C0681r8[] D0 = new C0681r8[4];
    public C0681r8[] E0 = new C0681r8[4];
    public int F0 = AnimationTrack.AMBIENT_COLOR;
    public boolean G0 = false;
    public boolean H0 = false;
    public WeakReference<C0540na> I0 = null;
    public WeakReference<C0540na> J0 = null;
    public WeakReference<C0540na> K0 = null;
    public WeakReference<C0540na> L0 = null;
    public final HashSet<C0648qa> M0 = new HashSet<>();
    public final C0965z4.a N0 = new C0965z4.a();

    public static void V(C0648qa c0648qa, C0965z4.b bVar, C0965z4.a aVar) {
        int i;
        int i2;
        if (bVar == null) {
            return;
        }
        if (c0648qa.i0 == 8 || (c0648qa instanceof Bg) || (c0648qa instanceof C0606p4)) {
            aVar.e = 0;
            aVar.f = 0;
            return;
        }
        int[] iArr = c0648qa.r0;
        aVar.a = iArr[0];
        aVar.b = iArr[1];
        aVar.c = c0648qa.q();
        aVar.d = c0648qa.k();
        aVar.i = false;
        aVar.j = 0;
        boolean z = aVar.a == 3;
        boolean z2 = aVar.b == 3;
        boolean z3 = z && c0648qa.Y > 0.0f;
        boolean z4 = z2 && c0648qa.Y > 0.0f;
        if (z && c0648qa.t(0) && c0648qa.s == 0 && !z3) {
            aVar.a = 2;
            if (z2 && c0648qa.t == 0) {
                aVar.a = 1;
            }
            z = false;
        }
        if (z2 && c0648qa.t(1) && c0648qa.t == 0 && !z4) {
            aVar.b = 2;
            if (z && c0648qa.s == 0) {
                aVar.b = 1;
            }
            z2 = false;
        }
        if (c0648qa.A()) {
            aVar.a = 1;
            z = false;
        }
        if (c0648qa.B()) {
            aVar.b = 1;
            z2 = false;
        }
        int[] iArr2 = c0648qa.u;
        if (z3) {
            if (iArr2[0] == 4) {
                aVar.a = 1;
            } else if (!z2) {
                if (aVar.b == 1) {
                    i2 = aVar.d;
                } else {
                    aVar.a = 2;
                    ((ConstraintLayout.b) bVar).b(c0648qa, aVar);
                    i2 = aVar.f;
                }
                aVar.a = 1;
                aVar.c = (int) (c0648qa.Y * i2);
            }
        }
        if (z4) {
            if (iArr2[1] == 4) {
                aVar.b = 1;
            } else if (!z) {
                if (aVar.a == 1) {
                    i = aVar.c;
                } else {
                    aVar.b = 2;
                    ((ConstraintLayout.b) bVar).b(c0648qa, aVar);
                    i = aVar.e;
                }
                aVar.b = 1;
                if (c0648qa.Z == -1) {
                    aVar.d = (int) (i / c0648qa.Y);
                } else {
                    aVar.d = (int) (c0648qa.Y * i);
                }
            }
        }
        ((ConstraintLayout.b) bVar).b(c0648qa, aVar);
        c0648qa.O(aVar.e);
        c0648qa.L(aVar.f);
        c0648qa.F = aVar.h;
        c0648qa.I(aVar.g);
        aVar.j = 0;
    }

    @Override // defpackage.Iy, defpackage.C0648qa
    public final void C() {
        this.y0.t();
        this.z0 = 0;
        this.A0 = 0;
        super.C();
    }

    @Override // defpackage.C0648qa
    public final void P(boolean z, boolean z2) {
        super.P(z, z2);
        int size = this.s0.size();
        for (int i = 0; i < size; i++) {
            this.s0.get(i).P(z, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:349:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:352:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:360:0x0601  */
    /* JADX WARN: Code duplicated, block: B:361:0x0608  */
    /* JADX WARN: Code duplicated, block: B:367:0x061c  */
    /* JADX WARN: Code duplicated, block: B:373:0x0635  */
    /* JADX WARN: Code duplicated, block: B:376:0x063b  */
    /* JADX WARN: Code duplicated, block: B:378:0x0643 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:381:0x0651  */
    /* JADX WARN: Code duplicated, block: B:387:0x0661  */
    /* JADX WARN: Code duplicated, block: B:391:0x066c  */
    /* JADX WARN: Code duplicated, block: B:394:0x0677 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:396:0x067d  */
    /* JADX WARN: Code duplicated, block: B:399:0x0685  */
    /* JADX WARN: Code duplicated, block: B:403:0x068c  */
    /* JADX WARN: Code duplicated, block: B:406:0x0696  */
    /* JADX WARN: Code duplicated, block: B:408:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:412:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:415:0x06c4 A[Catch: Exception -> 0x06d2, LOOP:12: B:414:0x06c2->B:415:0x06c4, LOOP_END, TryCatch #7 {Exception -> 0x06d2, blocks: (B:413:0x06b6, B:415:0x06c4, B:419:0x06d9), top: B:555:0x06b6 }] */
    /* JADX WARN: Code duplicated, block: B:424:0x06e6 A[Catch: Exception -> 0x0711, TRY_LEAVE, TryCatch #9 {Exception -> 0x0711, blocks: (B:422:0x06e0, B:424:0x06e6), top: B:559:0x06e0 }] */
    /* JADX WARN: Code duplicated, block: B:436:0x0715  */
    /* JADX WARN: Code duplicated, block: B:439:0x071b A[Catch: Exception -> 0x0707, TRY_ENTER, TryCatch #3 {Exception -> 0x0707, blocks: (B:428:0x0700, B:439:0x071b, B:441:0x0721, B:444:0x0741, B:446:0x0747, B:450:0x075f), top: B:547:0x0700 }] */
    /* JADX WARN: Code duplicated, block: B:444:0x0741 A[Catch: Exception -> 0x0707, TRY_ENTER, TryCatch #3 {Exception -> 0x0707, blocks: (B:428:0x0700, B:439:0x071b, B:441:0x0721, B:444:0x0741, B:446:0x0747, B:450:0x075f), top: B:547:0x0700 }] */
    /* JADX WARN: Code duplicated, block: B:456:0x076e A[Catch: Exception -> 0x0799, TryCatch #1 {Exception -> 0x0799, blocks: (B:437:0x0717, B:442:0x073d, B:454:0x076a, B:456:0x076e, B:458:0x0774), top: B:543:0x0717 }] */
    /* JADX WARN: Code duplicated, block: B:472:0x079d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:480:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:482:0x07da  */
    /* JADX WARN: Code duplicated, block: B:484:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:486:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:489:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:491:0x0806 A[LOOP:15: B:490:0x0804->B:491:0x0806, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:495:0x081a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:500:0x0826 A[LOOP:14: B:499:0x0824->B:500:0x0826, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:503:0x085a  */
    /* JADX WARN: Code duplicated, block: B:507:0x086c  */
    /* JADX WARN: Code duplicated, block: B:512:0x088c  */
    /* JADX WARN: Code duplicated, block: B:513:0x0898  */
    /* JADX WARN: Code duplicated, block: B:516:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:517:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:519:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:521:0x08be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:527:0x08d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:532:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:534:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:538:0x0900  */
    /* JADX WARN: Code duplicated, block: B:559:0x06e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x06a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0122  */
    /* JADX WARN: Code duplicated, block: B:611:0x08f4 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.Iy
    public final void R() {
        int i;
        Object[] objArr;
        Object obj;
        int i2;
        int i3;
        C0540na c0540na;
        int i4;
        Gj gj;
        int i5;
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        int i6;
        int i7;
        boolean zW;
        boolean z4;
        int i8;
        boolean z5;
        boolean z6;
        int i9;
        boolean z7;
        boolean[] zArr;
        int i10;
        boolean z8;
        int iMax;
        ?? r6;
        boolean z9;
        int iMax2;
        boolean z10;
        boolean z11;
        int i11;
        int i12;
        int iMax3;
        int iMax4;
        int iMax5;
        int iMax6;
        boolean zW2;
        int size;
        int i13;
        C0648qa c0648qa;
        int i14;
        WeakReference<C0540na> weakReference;
        C0540na c0540na2;
        WeakReference<C0540na> weakReference2;
        WeakReference<C0540na> weakReference3;
        WeakReference<C0540na> weakReference4;
        Object obj2;
        C0648qa c0648qa2;
        int i15;
        int i16;
        int i17;
        char c2;
        Jy jy;
        Jy jy2;
        int i18;
        int iQ;
        int i19;
        int iK;
        int i20;
        int iB;
        Jy jy3;
        Jy jy4;
        int[] iArr;
        this.a0 = 0;
        this.b0 = 0;
        this.G0 = false;
        this.H0 = false;
        int size2 = this.s0.size();
        int iMax7 = Math.max(0, q());
        int iMax8 = Math.max(0, k());
        int[] iArr2 = this.r0;
        int i21 = iArr2[1];
        int i22 = iArr2[0];
        int i23 = this.v0;
        C0540na c0540na3 = this.L;
        C0540na c0540na4 = this.K;
        if (i23 == 0 && C0548ni.o(this.F0, 1)) {
            C0965z4.b bVar = this.w0;
            int i24 = iArr2[0];
            int i25 = iArr2[1];
            E();
            ArrayList<C0648qa> arrayList = this.s0;
            int size3 = arrayList.size();
            for (int i26 = 0; i26 < size3; i26++) {
                arrayList.get(i26).E();
            }
            boolean z12 = this.x0;
            if (i24 == 1) {
                J(0, q());
            } else {
                c0540na4.l(0);
                this.a0 = 0;
            }
            int i27 = 0;
            boolean z13 = false;
            boolean z14 = false;
            while (i27 < size3) {
                C0540na c0540na5 = c0540na4;
                C0648qa c0648qa3 = arrayList.get(i27);
                int i28 = iMax8;
                if (c0648qa3 instanceof Bg) {
                    Bg bg = (Bg) c0648qa3;
                    iArr = iArr2;
                    if (bg.w0 == 1) {
                        int i29 = bg.t0;
                        if (i29 != -1) {
                            bg.R(i29);
                        } else if (bg.u0 != -1 && A()) {
                            bg.R(q() - bg.u0);
                        } else if (A()) {
                            bg.R((int) ((bg.s0 * q()) + 0.5f));
                        }
                        z13 = true;
                    }
                } else {
                    iArr = iArr2;
                    if ((c0648qa3 instanceof C0606p4) && ((C0606p4) c0648qa3).U() == 0) {
                        z14 = true;
                    }
                }
                i27++;
                iMax8 = i28;
                c0540na4 = c0540na5;
                iArr2 = iArr;
            }
            i = iMax8;
            objArr = iArr2;
            obj = c0540na4;
            if (z13) {
                for (int i30 = 0; i30 < size3; i30++) {
                    C0648qa c0648qa4 = arrayList.get(i30);
                    if (c0648qa4 instanceof Bg) {
                        Bg bg2 = (Bg) c0648qa4;
                        if (bg2.w0 == 1) {
                            C0434kc.b(0, bVar, bg2, z12);
                        }
                    }
                }
            }
            C0434kc.b(0, bVar, this, z12);
            if (z14) {
                for (int i31 = 0; i31 < size3; i31++) {
                    C0648qa c0648qa5 = arrayList.get(i31);
                    if (c0648qa5 instanceof C0606p4) {
                        C0606p4 c0606p4 = (C0606p4) c0648qa5;
                        if (c0606p4.U() == 0 && c0606p4.T()) {
                            C0434kc.b(1, bVar, c0606p4, z12);
                        }
                    }
                }
            }
            if (i25 == 1) {
                K(0, k());
            } else {
                c0540na3.l(0);
                this.b0 = 0;
            }
            boolean z15 = false;
            boolean z16 = false;
            for (int i32 = 0; i32 < size3; i32++) {
                C0648qa c0648qa6 = arrayList.get(i32);
                if (c0648qa6 instanceof Bg) {
                    Bg bg3 = (Bg) c0648qa6;
                    if (bg3.w0 == 0) {
                        int i33 = bg3.t0;
                        if (i33 != -1) {
                            bg3.R(i33);
                        } else if (bg3.u0 != -1 && B()) {
                            bg3.R(k() - bg3.u0);
                        } else if (B()) {
                            bg3.R((int) ((bg3.s0 * k()) + 0.5f));
                        }
                        z15 = true;
                    }
                } else if ((c0648qa6 instanceof C0606p4) && ((C0606p4) c0648qa6).U() == 1) {
                    z16 = true;
                }
            }
            if (z15) {
                for (int i34 = 0; i34 < size3; i34++) {
                    C0648qa c0648qa7 = arrayList.get(i34);
                    if (c0648qa7 instanceof Bg) {
                        Bg bg4 = (Bg) c0648qa7;
                        if (bg4.w0 == 0) {
                            C0434kc.g(1, bVar, bg4);
                        }
                    }
                }
            }
            C0434kc.g(0, bVar, this);
            if (z16) {
                for (int i35 = 0; i35 < size3; i35++) {
                    C0648qa c0648qa8 = arrayList.get(i35);
                    if (c0648qa8 instanceof C0606p4) {
                        C0606p4 c0606p5 = (C0606p4) c0648qa8;
                        if (c0606p5.U() == 1 && c0606p5.T()) {
                            C0434kc.g(1, bVar, c0606p5);
                        }
                    }
                }
            }
            for (int i36 = 0; i36 < size3; i36++) {
                C0648qa c0648qa9 = arrayList.get(i36);
                if (c0648qa9.z() && C0434kc.a(c0648qa9)) {
                    V(c0648qa9, bVar, C0434kc.a);
                    if (!(c0648qa9 instanceof Bg)) {
                        C0434kc.b(0, bVar, c0648qa9, z12);
                        C0434kc.g(0, bVar, c0648qa9);
                    } else if (((Bg) c0648qa9).w0 == 0) {
                        C0434kc.g(0, bVar, c0648qa9);
                    } else {
                        C0434kc.b(0, bVar, c0648qa9, z12);
                    }
                }
            }
            for (int i37 = 0; i37 < size2; i37++) {
                C0648qa c0648qa10 = this.s0.get(i37);
                if (c0648qa10.z() && !(c0648qa10 instanceof Bg) && !(c0648qa10 instanceof C0606p4) && !(c0648qa10 instanceof C0923xy) && !c0648qa10.H) {
                    int iJ = c0648qa10.j(0);
                    int iJ2 = c0648qa10.j(1);
                    if (iJ != 3 || c0648qa10.s == 1 || iJ2 != 3 || c0648qa10.t == 1) {
                        V(c0648qa10, this.w0, new C0965z4.a());
                    }
                }
            }
        } else {
            i = iMax8;
            objArr = iArr2;
            obj = c0540na4;
        }
        Gj gj2 = this.y0;
        if (size2 <= 2 || !((i22 == 2 || i21 == 2) && C0548ni.o(this.F0, 1024))) {
            i2 = size2;
            i3 = i21;
            c0540na = c0540na3;
            i4 = iMax7;
            gj = gj2;
            i5 = i22;
        } else {
            C0965z4.b bVar2 = this.w0;
            ArrayList<C0648qa> arrayList2 = this.s0;
            int size4 = arrayList2.size();
            int i38 = 0;
            while (true) {
                if (i38 < size4) {
                    C0648qa c0648qa11 = arrayList2.get(i38);
                    char c3 = objArr[0];
                    char c4 = objArr[1];
                    int[] iArr3 = c0648qa11.r0;
                    c0540na = c0540na3;
                    if (C0977zg.b(c3, c4, iArr3[0], iArr3[1]) && !(c0648qa11 instanceof Ke)) {
                        i38++;
                        c0540na3 = c0540na;
                    } else {
                        i15 = iMax7;
                        i2 = size2;
                        i16 = i21;
                        i17 = i22;
                        gj = gj2;
                    }
                } else {
                    c0540na = c0540na3;
                    int i39 = 0;
                    ArrayList arrayList3 = null;
                    ArrayList<Sg> arrayList4 = null;
                    ArrayList arrayList5 = null;
                    ArrayList<Sg> arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    while (i39 < size4) {
                        int i40 = size2;
                        C0648qa c0648qa12 = arrayList2.get(i39);
                        int i41 = i21;
                        char c5 = objArr[0];
                        int i42 = iMax7;
                        char c6 = objArr[1];
                        int i43 = i22;
                        int[] iArr4 = c0648qa12.r0;
                        Gj gj3 = gj2;
                        if (!C0977zg.b(c5, c6, iArr4[0], iArr4[1])) {
                            V(c0648qa12, bVar2, this.N0);
                        }
                        boolean z17 = c0648qa12 instanceof Bg;
                        if (z17) {
                            Bg bg5 = (Bg) c0648qa12;
                            if (bg5.w0 == 0) {
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(bg5);
                            }
                            if (bg5.w0 == 1) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(bg5);
                            }
                        }
                        if (c0648qa12 instanceof Sg) {
                            if (c0648qa12 instanceof C0606p4) {
                                C0606p4 c0606p6 = (C0606p4) c0648qa12;
                                if (c0606p6.U() == 0) {
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                    }
                                    arrayList4.add(c0606p6);
                                }
                                if (c0606p6.U() == 1) {
                                    if (arrayList6 == null) {
                                        arrayList6 = new ArrayList();
                                    }
                                    arrayList6.add(c0606p6);
                                }
                            } else {
                                Sg sg = (Sg) c0648qa12;
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList4.add(sg);
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(sg);
                            }
                        }
                        if (c0648qa12.K.f == null && c0648qa12.M.f == null && !z17 && !(c0648qa12 instanceof C0606p4)) {
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                            }
                            arrayList7.add(c0648qa12);
                        }
                        if (c0648qa12.L.f == null && c0648qa12.N.f == null && c0648qa12.O.f == null && !z17 && !(c0648qa12 instanceof C0606p4)) {
                            if (arrayList8 == null) {
                                arrayList8 = new ArrayList();
                            }
                            arrayList8.add(c0648qa12);
                        }
                        i39++;
                        i21 = i41;
                        size2 = i40;
                        iMax7 = i42;
                        i22 = i43;
                        gj2 = gj3;
                    }
                    i15 = iMax7;
                    Gj gj4 = gj2;
                    i2 = size2;
                    i16 = i21;
                    i17 = i22;
                    ArrayList<Jy> arrayList9 = new ArrayList<>();
                    if (arrayList3 != null) {
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            C0977zg.a((Bg) it.next(), 0, arrayList9, null);
                        }
                    }
                    int i44 = 0;
                    Jy jy5 = null;
                    if (arrayList4 != null) {
                        for (Sg sg2 : arrayList4) {
                            Jy jyA = C0977zg.a(sg2, i44, arrayList9, jy5);
                            sg2.R(i44, jyA, arrayList9);
                            jyA.a(arrayList9);
                            i44 = 0;
                            jy5 = null;
                        }
                    }
                    HashSet<C0540na> hashSet = i(2).a;
                    if (hashSet != null) {
                        Iterator<C0540na> it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            C0977zg.a(it2.next().d, 0, arrayList9, null);
                        }
                    }
                    HashSet<C0540na> hashSet2 = i(4).a;
                    if (hashSet2 != null) {
                        Iterator<C0540na> it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            C0977zg.a(it3.next().d, 0, arrayList9, null);
                        }
                    }
                    HashSet<C0540na> hashSet3 = i(7).a;
                    if (hashSet3 != null) {
                        Iterator<C0540na> it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            C0977zg.a(it4.next().d, 0, arrayList9, null);
                        }
                    }
                    Jy jy6 = null;
                    if (arrayList7 != null) {
                        Iterator it5 = arrayList7.iterator();
                        while (it5.hasNext()) {
                            C0977zg.a((C0648qa) it5.next(), 0, arrayList9, null);
                        }
                    }
                    if (arrayList5 != null) {
                        Iterator it6 = arrayList5.iterator();
                        while (it6.hasNext()) {
                            C0977zg.a((Bg) it6.next(), 1, arrayList9, null);
                        }
                    }
                    int i45 = 1;
                    if (arrayList6 != null) {
                        for (Sg sg3 : arrayList6) {
                            Jy jyA2 = C0977zg.a(sg3, i45, arrayList9, jy6);
                            sg3.R(i45, jyA2, arrayList9);
                            jyA2.a(arrayList9);
                            i45 = 1;
                            jy6 = null;
                        }
                    }
                    HashSet<C0540na> hashSet4 = i(3).a;
                    if (hashSet4 != null) {
                        Iterator<C0540na> it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            C0977zg.a(it7.next().d, 1, arrayList9, null);
                        }
                    }
                    HashSet<C0540na> hashSet5 = i(6).a;
                    if (hashSet5 != null) {
                        Iterator<C0540na> it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            C0977zg.a(it8.next().d, 1, arrayList9, null);
                        }
                    }
                    HashSet<C0540na> hashSet6 = i(5).a;
                    if (hashSet6 != null) {
                        Iterator<C0540na> it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            C0977zg.a(it9.next().d, 1, arrayList9, null);
                        }
                    }
                    HashSet<C0540na> hashSet7 = i(7).a;
                    if (hashSet7 != null) {
                        Iterator<C0540na> it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            C0977zg.a(it10.next().d, 1, arrayList9, null);
                        }
                    }
                    if (arrayList8 != null) {
                        Iterator it11 = arrayList8.iterator();
                        while (it11.hasNext()) {
                            C0977zg.a((C0648qa) it11.next(), 1, arrayList9, null);
                        }
                    }
                    for (int i46 = 0; i46 < size4; i46++) {
                        C0648qa c0648qa13 = arrayList2.get(i46);
                        int[] iArr5 = c0648qa13.r0;
                        if (iArr5[0] == 3 && iArr5[1] == 3) {
                            int i47 = c0648qa13.p0;
                            int size5 = arrayList9.size();
                            int i48 = 0;
                            while (true) {
                                if (i48 >= size5) {
                                    jy3 = null;
                                    break;
                                }
                                jy3 = arrayList9.get(i48);
                                if (i47 == jy3.b) {
                                    break;
                                } else {
                                    i48++;
                                }
                            }
                            int i49 = c0648qa13.q0;
                            int size6 = arrayList9.size();
                            int i50 = 0;
                            while (true) {
                                if (i50 >= size6) {
                                    jy4 = null;
                                    break;
                                }
                                jy4 = arrayList9.get(i50);
                                if (i49 == jy4.b) {
                                    break;
                                } else {
                                    i50++;
                                }
                            }
                            if (jy3 != null && jy4 != null) {
                                jy3.c(0, jy4);
                                jy4.c = 2;
                                arrayList9.remove(jy3);
                            }
                        }
                    }
                    if (arrayList9.size() > 1) {
                        if (objArr[0] == 2) {
                            int i51 = 0;
                            jy = null;
                            for (Jy jy7 : arrayList9) {
                                if (jy7.c != 1) {
                                    Gj gj5 = gj4;
                                    int iB2 = jy7.b(gj5, 0);
                                    if (iB2 > i51) {
                                        jy = jy7;
                                        i51 = iB2;
                                    }
                                    gj4 = gj5;
                                }
                            }
                            gj = gj4;
                            c2 = 1;
                            if (jy != null) {
                                M(1);
                                O(i51);
                            }
                            if (objArr[c2] == 2) {
                                i20 = 0;
                                jy2 = null;
                                for (Jy jy8 : arrayList9) {
                                    if (jy8.c != 0 && (iB = jy8.b(gj, 1)) > i20) {
                                        jy2 = jy8;
                                        i20 = iB;
                                    }
                                }
                                if (jy2 != null) {
                                    N(1);
                                    L(i20);
                                } else {
                                    jy2 = null;
                                }
                            } else {
                                jy2 = null;
                            }
                            if (jy == null || jy2 != null) {
                                i5 = i17;
                                if (i5 == 2) {
                                    i18 = i15;
                                    if (i18 < q() || i18 <= 0) {
                                        iQ = q();
                                    } else {
                                        O(i18);
                                        this.G0 = true;
                                    }
                                    i3 = i16;
                                    if (i3 == 2) {
                                        i19 = i;
                                        if (i19 < k() || i19 <= 0) {
                                            iK = k();
                                        } else {
                                            L(i19);
                                            this.H0 = true;
                                        }
                                        i = iK;
                                        i4 = iQ;
                                        z = true;
                                    } else {
                                        i19 = i;
                                    }
                                    iK = i19;
                                    i = iK;
                                    i4 = iQ;
                                    z = true;
                                } else {
                                    i18 = i15;
                                }
                                iQ = i18;
                                i3 = i16;
                                if (i3 == 2) {
                                    i19 = i;
                                    if (i19 < k()) {
                                    }
                                    iK = k();
                                    i = iK;
                                    i4 = iQ;
                                    z = true;
                                } else {
                                    i19 = i;
                                }
                                iK = i19;
                                i = iK;
                                i4 = iQ;
                                z = true;
                            }
                            if (!W(64) || W(128)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            gj.getClass();
                            gj.g = false;
                            if (this.F0 == 0 && z2) {
                                c = 1;
                                gj.g = true;
                            } else {
                                c = 1;
                            }
                            ArrayList<C0648qa> arrayList10 = this.s0;
                            if (objArr[0] != 2 || objArr[c] == 2) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            this.B0 = 0;
                            this.C0 = 0;
                            i6 = i2;
                            for (i7 = 0; i7 < i6; i7++) {
                                c0648qa2 = this.s0.get(i7);
                                if (c0648qa2 instanceof Iy) {
                                    ((Iy) c0648qa2).R();
                                }
                            }
                            zW = W(64);
                            z4 = z;
                            i8 = 0;
                            z5 = true;
                            while (z5) {
                                i9 = i8 + 1;
                                try {
                                    gj.t();
                                    this.B0 = 0;
                                    this.C0 = 0;
                                    g(gj);
                                    for (i14 = 0; i14 < i6; i14++) {
                                        this.s0.get(i14).g(gj);
                                    }
                                    T(gj);
                                    try {
                                        weakReference = this.I0;
                                        if (weakReference != null) {
                                            try {
                                                if (weakReference.get() != null) {
                                                    C0540na c0540na6 = this.I0.get();
                                                    c0540na2 = c0540na;
                                                    try {
                                                        C0487lt c0487ltK = gj.k(c0540na2);
                                                        Gj gj6 = this.y0;
                                                        z7 = z4;
                                                        c0540na = c0540na2;
                                                        try {
                                                            gj6.f(gj6.k(c0540na6), c0487ltK, 0, 5);
                                                            this.I0 = null;
                                                        } catch (Exception e) {
                                                            e = e;
                                                            z5 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            zArr = C0548ni.l;
                                                            if (z5) {
                                                                zArr[2] = false;
                                                                zW2 = W(64);
                                                                Q(gj, zW2);
                                                                size = this.s0.size();
                                                                i13 = 0;
                                                                z8 = false;
                                                                while (i13 < size) {
                                                                    c0648qa = this.s0.get(i13);
                                                                    c0648qa.Q(gj, zW2);
                                                                    boolean z18 = zW2;
                                                                    int i52 = size;
                                                                    if (c0648qa.i == -1) {
                                                                        z8 = true;
                                                                    } else {
                                                                        z8 = true;
                                                                    }
                                                                    i13++;
                                                                    zW2 = z18;
                                                                    size = i52;
                                                                }
                                                            } else {
                                                                Q(gj, zW);
                                                                for (i10 = 0; i10 < i6; i10++) {
                                                                    this.s0.get(i10).Q(gj, zW);
                                                                }
                                                                z8 = false;
                                                            }
                                                            if (z3) {
                                                                iMax3 = 0;
                                                                iMax4 = 0;
                                                                for (i12 = 0; i12 < i6; i12++) {
                                                                    C0648qa c0648qa14 = this.s0.get(i12);
                                                                    iMax3 = Math.max(iMax3, c0648qa14.q() + c0648qa14.a0);
                                                                    iMax4 = Math.max(iMax4, c0648qa14.k() + c0648qa14.b0);
                                                                }
                                                                iMax5 = Math.max(this.d0, iMax3);
                                                                iMax6 = Math.max(this.e0, iMax4);
                                                                if (i5 == 2) {
                                                                    O(iMax5);
                                                                    objArr[0] = 2;
                                                                    z8 = true;
                                                                    z7 = true;
                                                                }
                                                                if (i3 == 2) {
                                                                    L(iMax6);
                                                                    objArr[1] = 2;
                                                                    z8 = true;
                                                                    z7 = true;
                                                                }
                                                            }
                                                            iMax = Math.max(this.d0, q());
                                                            if (iMax > q()) {
                                                                O(iMax);
                                                                r6 = 1;
                                                                objArr[0] = 1;
                                                                z8 = true;
                                                                z9 = true;
                                                            } else {
                                                                r6 = 1;
                                                                z9 = z7;
                                                            }
                                                            iMax2 = Math.max(this.e0, k());
                                                            if (iMax2 > k()) {
                                                                L(iMax2);
                                                                objArr[r6] = r6;
                                                                z10 = true;
                                                                z8 = true;
                                                            } else {
                                                                z10 = z9;
                                                            }
                                                            if (z10) {
                                                                if (objArr[0] == 2) {
                                                                    this.G0 = r6;
                                                                    objArr[0] = r6;
                                                                    O(i4);
                                                                    z10 = true;
                                                                    z8 = true;
                                                                }
                                                                if (objArr[r6] != 2) {
                                                                }
                                                                if (i9 > i11) {
                                                                    z11 = false;
                                                                }
                                                                z5 = z11;
                                                                i8 = i9;
                                                            }
                                                            z4 = z10;
                                                            z11 = z8;
                                                            i11 = 8;
                                                            if (i9 > i11) {
                                                                z11 = false;
                                                            }
                                                            z5 = z11;
                                                            i8 = i9;
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        z7 = z4;
                                                        c0540na = c0540na2;
                                                    }
                                                } else {
                                                    z7 = z4;
                                                }
                                                try {
                                                    weakReference2 = this.K0;
                                                    if (weakReference2 != null && weakReference2.get() != null) {
                                                        C0540na c0540na7 = this.K0.get();
                                                        C0487lt c0487ltK2 = gj.k(this.N);
                                                        Gj gj7 = this.y0;
                                                        gj7.f(c0487ltK2, gj7.k(c0540na7), 0, 5);
                                                        this.K0 = null;
                                                    }
                                                    weakReference3 = this.J0;
                                                    if (weakReference3 != null && weakReference3.get() != null) {
                                                        C0540na c0540na8 = this.J0.get();
                                                        obj2 = obj;
                                                        try {
                                                            C0487lt c0487ltK3 = gj.k(obj2);
                                                            Gj gj8 = this.y0;
                                                            obj = obj2;
                                                            gj8.f(gj8.k(c0540na8), c0487ltK3, 0, 5);
                                                            this.J0 = null;
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            obj = obj2;
                                                            z5 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                        }
                                                    }
                                                    weakReference4 = this.L0;
                                                    if (weakReference4 == null && weakReference4.get() != null) {
                                                        C0540na c0540na9 = this.L0.get();
                                                        C0487lt c0487ltK4 = gj.k(this.M);
                                                        try {
                                                            Gj gj9 = this.y0;
                                                            try {
                                                                gj9.f(c0487ltK4, gj9.k(c0540na9), 0, 5);
                                                                try {
                                                                    this.L0 = null;
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                    z5 = true;
                                                                    e.printStackTrace();
                                                                    System.out.println("EXCEPTION : " + e);
                                                                }
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            z5 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            zArr = C0548ni.l;
                                                            if (z5) {
                                                                zArr[2] = false;
                                                                zW2 = W(64);
                                                                Q(gj, zW2);
                                                                size = this.s0.size();
                                                                i13 = 0;
                                                                z8 = false;
                                                                while (i13 < size) {
                                                                    c0648qa = this.s0.get(i13);
                                                                    c0648qa.Q(gj, zW2);
                                                                    boolean z19 = zW2;
                                                                    int i53 = size;
                                                                    if (c0648qa.i == -1) {
                                                                        z8 = true;
                                                                    } else {
                                                                        z8 = true;
                                                                    }
                                                                    i13++;
                                                                    zW2 = z19;
                                                                    size = i53;
                                                                }
                                                            } else {
                                                                Q(gj, zW);
                                                                while (i10 < i6) {
                                                                    this.s0.get(i10).Q(gj, zW);
                                                                }
                                                                z8 = false;
                                                            }
                                                            if (z3) {
                                                                iMax3 = 0;
                                                                iMax4 = 0;
                                                                while (i12 < i6) {
                                                                    C0648qa c0648qa15 = this.s0.get(i12);
                                                                    iMax3 = Math.max(iMax3, c0648qa15.q() + c0648qa15.a0);
                                                                    iMax4 = Math.max(iMax4, c0648qa15.k() + c0648qa15.b0);
                                                                }
                                                                iMax5 = Math.max(this.d0, iMax3);
                                                                iMax6 = Math.max(this.e0, iMax4);
                                                                if (i5 == 2) {
                                                                    O(iMax5);
                                                                    objArr[0] = 2;
                                                                    z8 = true;
                                                                    z7 = true;
                                                                }
                                                                if (i3 == 2) {
                                                                    L(iMax6);
                                                                    objArr[1] = 2;
                                                                    z8 = true;
                                                                    z7 = true;
                                                                }
                                                            }
                                                            iMax = Math.max(this.d0, q());
                                                            if (iMax > q()) {
                                                                O(iMax);
                                                                r6 = 1;
                                                                objArr[0] = 1;
                                                                z8 = true;
                                                                z9 = true;
                                                            } else {
                                                                r6 = 1;
                                                                z9 = z7;
                                                            }
                                                            iMax2 = Math.max(this.e0, k());
                                                            if (iMax2 > k()) {
                                                                L(iMax2);
                                                                objArr[r6] = r6;
                                                                z10 = true;
                                                                z8 = true;
                                                            } else {
                                                                z10 = z9;
                                                            }
                                                            if (z10) {
                                                                if (objArr[0] == 2) {
                                                                    this.G0 = r6;
                                                                    objArr[0] = r6;
                                                                    O(i4);
                                                                    z10 = true;
                                                                    z8 = true;
                                                                }
                                                                if (objArr[r6] != 2) {
                                                                }
                                                                if (i9 > i11) {
                                                                    z11 = false;
                                                                }
                                                                z5 = z11;
                                                                i8 = i9;
                                                            }
                                                            z4 = z10;
                                                            z11 = z8;
                                                            i11 = 8;
                                                            if (i9 > i11) {
                                                                z11 = false;
                                                            }
                                                            z5 = z11;
                                                            i8 = i9;
                                                        }
                                                    }
                                                    gj.p();
                                                    z5 = true;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                                z7 = z4;
                                            }
                                        } else {
                                            z7 = z4;
                                            weakReference2 = this.K0;
                                            if (weakReference2 != null) {
                                                C0540na c0540na10 = this.K0.get();
                                                C0487lt c0487ltK5 = gj.k(this.N);
                                                Gj gj10 = this.y0;
                                                gj10.f(c0487ltK5, gj10.k(c0540na10), 0, 5);
                                                this.K0 = null;
                                            }
                                            weakReference3 = this.J0;
                                            if (weakReference3 != null) {
                                                C0540na c0540na11 = this.J0.get();
                                                obj2 = obj;
                                                C0487lt c0487ltK6 = gj.k(obj2);
                                                Gj gj11 = this.y0;
                                                obj = obj2;
                                                gj11.f(gj11.k(c0540na11), c0487ltK6, 0, 5);
                                                this.J0 = null;
                                            }
                                            weakReference4 = this.L0;
                                            if (weakReference4 == null) {
                                            }
                                            gj.p();
                                            z5 = true;
                                        }
                                    } catch (Exception e9) {
                                        e = e9;
                                        z7 = z4;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    z7 = z4;
                                }
                                zArr = C0548ni.l;
                                if (z5) {
                                    zArr[2] = false;
                                    zW2 = W(64);
                                    Q(gj, zW2);
                                    size = this.s0.size();
                                    i13 = 0;
                                    z8 = false;
                                    while (i13 < size) {
                                        c0648qa = this.s0.get(i13);
                                        c0648qa.Q(gj, zW2);
                                        boolean z110 = zW2;
                                        int i54 = size;
                                        if (c0648qa.i == -1 || c0648qa.j != -1) {
                                            z8 = true;
                                        }
                                        i13++;
                                        zW2 = z110;
                                        size = i54;
                                    }
                                } else {
                                    Q(gj, zW);
                                    while (i10 < i6) {
                                        this.s0.get(i10).Q(gj, zW);
                                    }
                                    z8 = false;
                                }
                                if (z3 && i9 < 8 && zArr[2]) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    while (i12 < i6) {
                                        C0648qa c0648qa16 = this.s0.get(i12);
                                        iMax3 = Math.max(iMax3, c0648qa16.q() + c0648qa16.a0);
                                        iMax4 = Math.max(iMax4, c0648qa16.k() + c0648qa16.b0);
                                    }
                                    iMax5 = Math.max(this.d0, iMax3);
                                    iMax6 = Math.max(this.e0, iMax4);
                                    if (i5 == 2 && q() < iMax5) {
                                        O(iMax5);
                                        objArr[0] = 2;
                                        z8 = true;
                                        z7 = true;
                                    }
                                    if (i3 == 2 && k() < iMax6) {
                                        L(iMax6);
                                        objArr[1] = 2;
                                        z8 = true;
                                        z7 = true;
                                    }
                                }
                                iMax = Math.max(this.d0, q());
                                if (iMax > q()) {
                                    O(iMax);
                                    r6 = 1;
                                    objArr[0] = 1;
                                    z8 = true;
                                    z9 = true;
                                } else {
                                    r6 = 1;
                                    z9 = z7;
                                }
                                iMax2 = Math.max(this.e0, k());
                                if (iMax2 > k()) {
                                    L(iMax2);
                                    objArr[r6] = r6;
                                    z10 = true;
                                    z8 = true;
                                } else {
                                    z10 = z9;
                                }
                                if (z10) {
                                    if (objArr[0] == 2 && i4 > 0 && q() > i4) {
                                        this.G0 = r6;
                                        objArr[0] = r6;
                                        O(i4);
                                        z10 = true;
                                        z8 = true;
                                    }
                                    if (objArr[r6] != 2 && i > 0 && k() > i) {
                                        this.H0 = r6;
                                        objArr[r6] = r6;
                                        L(i);
                                        i11 = 8;
                                        z11 = true;
                                        z4 = true;
                                    }
                                    if (i9 > i11) {
                                        z11 = false;
                                    }
                                    z5 = z11;
                                    i8 = i9;
                                }
                                z4 = z10;
                                z11 = z8;
                                i11 = 8;
                                if (i9 > i11) {
                                    z11 = false;
                                }
                                z5 = z11;
                                i8 = i9;
                            }
                            z6 = z4;
                            this.s0 = arrayList10;
                            if (z6) {
                                objArr[0] = i5;
                                objArr[1] = i3;
                            }
                            F(gj.l);
                        }
                        gj = gj4;
                        c2 = 1;
                        jy = null;
                        if (objArr[c2] == 2) {
                            i20 = 0;
                            jy2 = null;
                            while (r0.hasNext()) {
                                if (jy8.c != 0) {
                                    jy2 = jy8;
                                    i20 = iB;
                                }
                            }
                            if (jy2 != null) {
                                N(1);
                                L(i20);
                            } else {
                                jy2 = null;
                            }
                        } else {
                            jy2 = null;
                        }
                        if (jy == null) {
                        }
                        i5 = i17;
                        if (i5 == 2) {
                            i18 = i15;
                            if (i18 < q()) {
                            }
                            iQ = q();
                            i3 = i16;
                            if (i3 == 2) {
                                i19 = i;
                                if (i19 < k()) {
                                }
                                iK = k();
                                i = iK;
                                i4 = iQ;
                                z = true;
                                if (W(64)) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                gj.getClass();
                                gj.g = false;
                                if (this.F0 == 0) {
                                    c = 1;
                                } else {
                                    c = 1;
                                }
                                ArrayList<C0648qa> arrayList11 = this.s0;
                                if (objArr[0] != 2) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                this.B0 = 0;
                                this.C0 = 0;
                                i6 = i2;
                                while (i7 < i6) {
                                    c0648qa2 = this.s0.get(i7);
                                    if (c0648qa2 instanceof Iy) {
                                        ((Iy) c0648qa2).R();
                                    }
                                }
                                zW = W(64);
                                z4 = z;
                                i8 = 0;
                                z5 = true;
                                while (z5) {
                                    i9 = i8 + 1;
                                    gj.t();
                                    this.B0 = 0;
                                    this.C0 = 0;
                                    g(gj);
                                    while (i14 < i6) {
                                        this.s0.get(i14).g(gj);
                                    }
                                    T(gj);
                                    weakReference = this.I0;
                                    if (weakReference != null) {
                                        if (weakReference.get() != null) {
                                            C0540na c0540na12 = this.I0.get();
                                            c0540na2 = c0540na;
                                            C0487lt c0487ltK7 = gj.k(c0540na2);
                                            Gj gj12 = this.y0;
                                            z7 = z4;
                                            c0540na = c0540na2;
                                            gj12.f(gj12.k(c0540na12), c0487ltK7, 0, 5);
                                            this.I0 = null;
                                        } else {
                                            z7 = z4;
                                        }
                                        weakReference2 = this.K0;
                                        if (weakReference2 != null) {
                                            C0540na c0540na13 = this.K0.get();
                                            C0487lt c0487ltK8 = gj.k(this.N);
                                            Gj gj13 = this.y0;
                                            gj13.f(c0487ltK8, gj13.k(c0540na13), 0, 5);
                                            this.K0 = null;
                                        }
                                        weakReference3 = this.J0;
                                        if (weakReference3 != null) {
                                            C0540na c0540na14 = this.J0.get();
                                            obj2 = obj;
                                            C0487lt c0487ltK9 = gj.k(obj2);
                                            Gj gj14 = this.y0;
                                            obj = obj2;
                                            gj14.f(gj14.k(c0540na14), c0487ltK9, 0, 5);
                                            this.J0 = null;
                                        }
                                        weakReference4 = this.L0;
                                        if (weakReference4 == null) {
                                        }
                                        gj.p();
                                        z5 = true;
                                    } else {
                                        z7 = z4;
                                        weakReference2 = this.K0;
                                        if (weakReference2 != null) {
                                            C0540na c0540na15 = this.K0.get();
                                            C0487lt c0487ltK10 = gj.k(this.N);
                                            Gj gj15 = this.y0;
                                            gj15.f(c0487ltK10, gj15.k(c0540na15), 0, 5);
                                            this.K0 = null;
                                        }
                                        weakReference3 = this.J0;
                                        if (weakReference3 != null) {
                                            C0540na c0540na16 = this.J0.get();
                                            obj2 = obj;
                                            C0487lt c0487ltK11 = gj.k(obj2);
                                            Gj gj16 = this.y0;
                                            obj = obj2;
                                            gj16.f(gj16.k(c0540na16), c0487ltK11, 0, 5);
                                            this.J0 = null;
                                        }
                                        weakReference4 = this.L0;
                                        if (weakReference4 == null) {
                                        }
                                        gj.p();
                                        z5 = true;
                                    }
                                    zArr = C0548ni.l;
                                    if (z5) {
                                        zArr[2] = false;
                                        zW2 = W(64);
                                        Q(gj, zW2);
                                        size = this.s0.size();
                                        i13 = 0;
                                        z8 = false;
                                        while (i13 < size) {
                                            c0648qa = this.s0.get(i13);
                                            c0648qa.Q(gj, zW2);
                                            boolean z111 = zW2;
                                            int i55 = size;
                                            if (c0648qa.i == -1) {
                                                z8 = true;
                                            } else {
                                                z8 = true;
                                            }
                                            i13++;
                                            zW2 = z111;
                                            size = i55;
                                        }
                                    } else {
                                        Q(gj, zW);
                                        while (i10 < i6) {
                                            this.s0.get(i10).Q(gj, zW);
                                        }
                                        z8 = false;
                                    }
                                    if (z3) {
                                        iMax3 = 0;
                                        iMax4 = 0;
                                        while (i12 < i6) {
                                            C0648qa c0648qa17 = this.s0.get(i12);
                                            iMax3 = Math.max(iMax3, c0648qa17.q() + c0648qa17.a0);
                                            iMax4 = Math.max(iMax4, c0648qa17.k() + c0648qa17.b0);
                                        }
                                        iMax5 = Math.max(this.d0, iMax3);
                                        iMax6 = Math.max(this.e0, iMax4);
                                        if (i5 == 2) {
                                            O(iMax5);
                                            objArr[0] = 2;
                                            z8 = true;
                                            z7 = true;
                                        }
                                        if (i3 == 2) {
                                            L(iMax6);
                                            objArr[1] = 2;
                                            z8 = true;
                                            z7 = true;
                                        }
                                    }
                                    iMax = Math.max(this.d0, q());
                                    if (iMax > q()) {
                                        O(iMax);
                                        r6 = 1;
                                        objArr[0] = 1;
                                        z8 = true;
                                        z9 = true;
                                    } else {
                                        r6 = 1;
                                        z9 = z7;
                                    }
                                    iMax2 = Math.max(this.e0, k());
                                    if (iMax2 > k()) {
                                        L(iMax2);
                                        objArr[r6] = r6;
                                        z10 = true;
                                        z8 = true;
                                    } else {
                                        z10 = z9;
                                    }
                                    if (z10) {
                                        if (objArr[0] == 2) {
                                            this.G0 = r6;
                                            objArr[0] = r6;
                                            O(i4);
                                            z10 = true;
                                            z8 = true;
                                        }
                                        if (objArr[r6] != 2) {
                                        }
                                        if (i9 > i11) {
                                            z11 = false;
                                        }
                                        z5 = z11;
                                        i8 = i9;
                                    }
                                    z4 = z10;
                                    z11 = z8;
                                    i11 = 8;
                                    if (i9 > i11) {
                                        z11 = false;
                                    }
                                    z5 = z11;
                                    i8 = i9;
                                }
                                z6 = z4;
                                this.s0 = arrayList11;
                                if (z6) {
                                    objArr[0] = i5;
                                    objArr[1] = i3;
                                }
                                F(gj.l);
                            }
                            i19 = i;
                            iK = i19;
                            i = iK;
                            i4 = iQ;
                            z = true;
                            if (W(64)) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            gj.getClass();
                            gj.g = false;
                            if (this.F0 == 0) {
                                c = 1;
                            } else {
                                c = 1;
                            }
                            ArrayList<C0648qa> arrayList12 = this.s0;
                            if (objArr[0] != 2) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            this.B0 = 0;
                            this.C0 = 0;
                            i6 = i2;
                            while (i7 < i6) {
                                c0648qa2 = this.s0.get(i7);
                                if (c0648qa2 instanceof Iy) {
                                    ((Iy) c0648qa2).R();
                                }
                            }
                            zW = W(64);
                            z4 = z;
                            i8 = 0;
                            z5 = true;
                            while (z5) {
                                i9 = i8 + 1;
                                gj.t();
                                this.B0 = 0;
                                this.C0 = 0;
                                g(gj);
                                while (i14 < i6) {
                                    this.s0.get(i14).g(gj);
                                }
                                T(gj);
                                weakReference = this.I0;
                                if (weakReference != null) {
                                    if (weakReference.get() != null) {
                                        C0540na c0540na17 = this.I0.get();
                                        c0540na2 = c0540na;
                                        C0487lt c0487ltK12 = gj.k(c0540na2);
                                        Gj gj17 = this.y0;
                                        z7 = z4;
                                        c0540na = c0540na2;
                                        gj17.f(gj17.k(c0540na17), c0487ltK12, 0, 5);
                                        this.I0 = null;
                                    } else {
                                        z7 = z4;
                                    }
                                    weakReference2 = this.K0;
                                    if (weakReference2 != null) {
                                        C0540na c0540na18 = this.K0.get();
                                        C0487lt c0487ltK13 = gj.k(this.N);
                                        Gj gj18 = this.y0;
                                        gj18.f(c0487ltK13, gj18.k(c0540na18), 0, 5);
                                        this.K0 = null;
                                    }
                                    weakReference3 = this.J0;
                                    if (weakReference3 != null) {
                                        C0540na c0540na19 = this.J0.get();
                                        obj2 = obj;
                                        C0487lt c0487ltK14 = gj.k(obj2);
                                        Gj gj19 = this.y0;
                                        obj = obj2;
                                        gj19.f(gj19.k(c0540na19), c0487ltK14, 0, 5);
                                        this.J0 = null;
                                    }
                                    weakReference4 = this.L0;
                                    if (weakReference4 == null) {
                                    }
                                    gj.p();
                                    z5 = true;
                                } else {
                                    z7 = z4;
                                    weakReference2 = this.K0;
                                    if (weakReference2 != null) {
                                        C0540na c0540na110 = this.K0.get();
                                        C0487lt c0487ltK15 = gj.k(this.N);
                                        Gj gj110 = this.y0;
                                        gj110.f(c0487ltK15, gj110.k(c0540na110), 0, 5);
                                        this.K0 = null;
                                    }
                                    weakReference3 = this.J0;
                                    if (weakReference3 != null) {
                                        C0540na c0540na111 = this.J0.get();
                                        obj2 = obj;
                                        C0487lt c0487ltK16 = gj.k(obj2);
                                        Gj gj111 = this.y0;
                                        obj = obj2;
                                        gj111.f(gj111.k(c0540na111), c0487ltK16, 0, 5);
                                        this.J0 = null;
                                    }
                                    weakReference4 = this.L0;
                                    if (weakReference4 == null) {
                                    }
                                    gj.p();
                                    z5 = true;
                                }
                                zArr = C0548ni.l;
                                if (z5) {
                                    zArr[2] = false;
                                    zW2 = W(64);
                                    Q(gj, zW2);
                                    size = this.s0.size();
                                    i13 = 0;
                                    z8 = false;
                                    while (i13 < size) {
                                        c0648qa = this.s0.get(i13);
                                        c0648qa.Q(gj, zW2);
                                        boolean z112 = zW2;
                                        int i56 = size;
                                        if (c0648qa.i == -1) {
                                            z8 = true;
                                        } else {
                                            z8 = true;
                                        }
                                        i13++;
                                        zW2 = z112;
                                        size = i56;
                                    }
                                } else {
                                    Q(gj, zW);
                                    while (i10 < i6) {
                                        this.s0.get(i10).Q(gj, zW);
                                    }
                                    z8 = false;
                                }
                                if (z3) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    while (i12 < i6) {
                                        C0648qa c0648qa18 = this.s0.get(i12);
                                        iMax3 = Math.max(iMax3, c0648qa18.q() + c0648qa18.a0);
                                        iMax4 = Math.max(iMax4, c0648qa18.k() + c0648qa18.b0);
                                    }
                                    iMax5 = Math.max(this.d0, iMax3);
                                    iMax6 = Math.max(this.e0, iMax4);
                                    if (i5 == 2) {
                                        O(iMax5);
                                        objArr[0] = 2;
                                        z8 = true;
                                        z7 = true;
                                    }
                                    if (i3 == 2) {
                                        L(iMax6);
                                        objArr[1] = 2;
                                        z8 = true;
                                        z7 = true;
                                    }
                                }
                                iMax = Math.max(this.d0, q());
                                if (iMax > q()) {
                                    O(iMax);
                                    r6 = 1;
                                    objArr[0] = 1;
                                    z8 = true;
                                    z9 = true;
                                } else {
                                    r6 = 1;
                                    z9 = z7;
                                }
                                iMax2 = Math.max(this.e0, k());
                                if (iMax2 > k()) {
                                    L(iMax2);
                                    objArr[r6] = r6;
                                    z10 = true;
                                    z8 = true;
                                } else {
                                    z10 = z9;
                                }
                                if (z10) {
                                    if (objArr[0] == 2) {
                                        this.G0 = r6;
                                        objArr[0] = r6;
                                        O(i4);
                                        z10 = true;
                                        z8 = true;
                                    }
                                    if (objArr[r6] != 2) {
                                    }
                                    if (i9 > i11) {
                                        z11 = false;
                                    }
                                    z5 = z11;
                                    i8 = i9;
                                }
                                z4 = z10;
                                z11 = z8;
                                i11 = 8;
                                if (i9 > i11) {
                                    z11 = false;
                                }
                                z5 = z11;
                                i8 = i9;
                            }
                            z6 = z4;
                            this.s0 = arrayList12;
                            if (z6) {
                                objArr[0] = i5;
                                objArr[1] = i3;
                            }
                            F(gj.l);
                        }
                        i18 = i15;
                        iQ = i18;
                        i3 = i16;
                        if (i3 == 2) {
                            i19 = i;
                            if (i19 < k()) {
                            }
                            iK = k();
                            i = iK;
                            i4 = iQ;
                            z = true;
                            if (W(64)) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            gj.getClass();
                            gj.g = false;
                            if (this.F0 == 0) {
                                c = 1;
                            } else {
                                c = 1;
                            }
                            ArrayList<C0648qa> arrayList13 = this.s0;
                            if (objArr[0] != 2) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            this.B0 = 0;
                            this.C0 = 0;
                            i6 = i2;
                            while (i7 < i6) {
                                c0648qa2 = this.s0.get(i7);
                                if (c0648qa2 instanceof Iy) {
                                    ((Iy) c0648qa2).R();
                                }
                            }
                            zW = W(64);
                            z4 = z;
                            i8 = 0;
                            z5 = true;
                            while (z5) {
                                i9 = i8 + 1;
                                gj.t();
                                this.B0 = 0;
                                this.C0 = 0;
                                g(gj);
                                while (i14 < i6) {
                                    this.s0.get(i14).g(gj);
                                }
                                T(gj);
                                weakReference = this.I0;
                                if (weakReference != null) {
                                    if (weakReference.get() != null) {
                                        C0540na c0540na112 = this.I0.get();
                                        c0540na2 = c0540na;
                                        C0487lt c0487ltK17 = gj.k(c0540na2);
                                        Gj gj112 = this.y0;
                                        z7 = z4;
                                        c0540na = c0540na2;
                                        gj112.f(gj112.k(c0540na112), c0487ltK17, 0, 5);
                                        this.I0 = null;
                                    } else {
                                        z7 = z4;
                                    }
                                    weakReference2 = this.K0;
                                    if (weakReference2 != null) {
                                        C0540na c0540na113 = this.K0.get();
                                        C0487lt c0487ltK18 = gj.k(this.N);
                                        Gj gj113 = this.y0;
                                        gj113.f(c0487ltK18, gj113.k(c0540na113), 0, 5);
                                        this.K0 = null;
                                    }
                                    weakReference3 = this.J0;
                                    if (weakReference3 != null) {
                                        C0540na c0540na114 = this.J0.get();
                                        obj2 = obj;
                                        C0487lt c0487ltK19 = gj.k(obj2);
                                        Gj gj114 = this.y0;
                                        obj = obj2;
                                        gj114.f(gj114.k(c0540na114), c0487ltK19, 0, 5);
                                        this.J0 = null;
                                    }
                                    weakReference4 = this.L0;
                                    if (weakReference4 == null) {
                                    }
                                    gj.p();
                                    z5 = true;
                                } else {
                                    z7 = z4;
                                    weakReference2 = this.K0;
                                    if (weakReference2 != null) {
                                        C0540na c0540na115 = this.K0.get();
                                        C0487lt c0487ltK110 = gj.k(this.N);
                                        Gj gj115 = this.y0;
                                        gj115.f(c0487ltK110, gj115.k(c0540na115), 0, 5);
                                        this.K0 = null;
                                    }
                                    weakReference3 = this.J0;
                                    if (weakReference3 != null) {
                                        C0540na c0540na116 = this.J0.get();
                                        obj2 = obj;
                                        C0487lt c0487ltK111 = gj.k(obj2);
                                        Gj gj116 = this.y0;
                                        obj = obj2;
                                        gj116.f(gj116.k(c0540na116), c0487ltK111, 0, 5);
                                        this.J0 = null;
                                    }
                                    weakReference4 = this.L0;
                                    if (weakReference4 == null) {
                                    }
                                    gj.p();
                                    z5 = true;
                                }
                                zArr = C0548ni.l;
                                if (z5) {
                                    zArr[2] = false;
                                    zW2 = W(64);
                                    Q(gj, zW2);
                                    size = this.s0.size();
                                    i13 = 0;
                                    z8 = false;
                                    while (i13 < size) {
                                        c0648qa = this.s0.get(i13);
                                        c0648qa.Q(gj, zW2);
                                        boolean z113 = zW2;
                                        int i57 = size;
                                        if (c0648qa.i == -1) {
                                            z8 = true;
                                        } else {
                                            z8 = true;
                                        }
                                        i13++;
                                        zW2 = z113;
                                        size = i57;
                                    }
                                } else {
                                    Q(gj, zW);
                                    while (i10 < i6) {
                                        this.s0.get(i10).Q(gj, zW);
                                    }
                                    z8 = false;
                                }
                                if (z3) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    while (i12 < i6) {
                                        C0648qa c0648qa19 = this.s0.get(i12);
                                        iMax3 = Math.max(iMax3, c0648qa19.q() + c0648qa19.a0);
                                        iMax4 = Math.max(iMax4, c0648qa19.k() + c0648qa19.b0);
                                    }
                                    iMax5 = Math.max(this.d0, iMax3);
                                    iMax6 = Math.max(this.e0, iMax4);
                                    if (i5 == 2) {
                                        O(iMax5);
                                        objArr[0] = 2;
                                        z8 = true;
                                        z7 = true;
                                    }
                                    if (i3 == 2) {
                                        L(iMax6);
                                        objArr[1] = 2;
                                        z8 = true;
                                        z7 = true;
                                    }
                                }
                                iMax = Math.max(this.d0, q());
                                if (iMax > q()) {
                                    O(iMax);
                                    r6 = 1;
                                    objArr[0] = 1;
                                    z8 = true;
                                    z9 = true;
                                } else {
                                    r6 = 1;
                                    z9 = z7;
                                }
                                iMax2 = Math.max(this.e0, k());
                                if (iMax2 > k()) {
                                    L(iMax2);
                                    objArr[r6] = r6;
                                    z10 = true;
                                    z8 = true;
                                } else {
                                    z10 = z9;
                                }
                                if (z10) {
                                    if (objArr[0] == 2) {
                                        this.G0 = r6;
                                        objArr[0] = r6;
                                        O(i4);
                                        z10 = true;
                                        z8 = true;
                                    }
                                    if (objArr[r6] != 2) {
                                    }
                                    if (i9 > i11) {
                                        z11 = false;
                                    }
                                    z5 = z11;
                                    i8 = i9;
                                }
                                z4 = z10;
                                z11 = z8;
                                i11 = 8;
                                if (i9 > i11) {
                                    z11 = false;
                                }
                                z5 = z11;
                                i8 = i9;
                            }
                            z6 = z4;
                            this.s0 = arrayList13;
                            if (z6) {
                                objArr[0] = i5;
                                objArr[1] = i3;
                            }
                            F(gj.l);
                        }
                        i19 = i;
                        iK = i19;
                        i = iK;
                        i4 = iQ;
                        z = true;
                        if (W(64)) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        gj.getClass();
                        gj.g = false;
                        if (this.F0 == 0) {
                            c = 1;
                        } else {
                            c = 1;
                        }
                        ArrayList<C0648qa> arrayList14 = this.s0;
                        if (objArr[0] != 2) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        this.B0 = 0;
                        this.C0 = 0;
                        i6 = i2;
                        while (i7 < i6) {
                            c0648qa2 = this.s0.get(i7);
                            if (c0648qa2 instanceof Iy) {
                                ((Iy) c0648qa2).R();
                            }
                        }
                        zW = W(64);
                        z4 = z;
                        i8 = 0;
                        z5 = true;
                        while (z5) {
                            i9 = i8 + 1;
                            gj.t();
                            this.B0 = 0;
                            this.C0 = 0;
                            g(gj);
                            while (i14 < i6) {
                                this.s0.get(i14).g(gj);
                            }
                            T(gj);
                            weakReference = this.I0;
                            if (weakReference != null) {
                                if (weakReference.get() != null) {
                                    C0540na c0540na117 = this.I0.get();
                                    c0540na2 = c0540na;
                                    C0487lt c0487ltK112 = gj.k(c0540na2);
                                    Gj gj117 = this.y0;
                                    z7 = z4;
                                    c0540na = c0540na2;
                                    gj117.f(gj117.k(c0540na117), c0487ltK112, 0, 5);
                                    this.I0 = null;
                                } else {
                                    z7 = z4;
                                }
                                weakReference2 = this.K0;
                                if (weakReference2 != null) {
                                    C0540na c0540na118 = this.K0.get();
                                    C0487lt c0487ltK113 = gj.k(this.N);
                                    Gj gj118 = this.y0;
                                    gj118.f(c0487ltK113, gj118.k(c0540na118), 0, 5);
                                    this.K0 = null;
                                }
                                weakReference3 = this.J0;
                                if (weakReference3 != null) {
                                    C0540na c0540na119 = this.J0.get();
                                    obj2 = obj;
                                    C0487lt c0487ltK114 = gj.k(obj2);
                                    Gj gj119 = this.y0;
                                    obj = obj2;
                                    gj119.f(gj119.k(c0540na119), c0487ltK114, 0, 5);
                                    this.J0 = null;
                                }
                                weakReference4 = this.L0;
                                if (weakReference4 == null) {
                                }
                                gj.p();
                                z5 = true;
                            } else {
                                z7 = z4;
                                weakReference2 = this.K0;
                                if (weakReference2 != null) {
                                    C0540na c0540na1110 = this.K0.get();
                                    C0487lt c0487ltK115 = gj.k(this.N);
                                    Gj gj1110 = this.y0;
                                    gj1110.f(c0487ltK115, gj1110.k(c0540na1110), 0, 5);
                                    this.K0 = null;
                                }
                                weakReference3 = this.J0;
                                if (weakReference3 != null) {
                                    C0540na c0540na1111 = this.J0.get();
                                    obj2 = obj;
                                    C0487lt c0487ltK116 = gj.k(obj2);
                                    Gj gj1111 = this.y0;
                                    obj = obj2;
                                    gj1111.f(gj1111.k(c0540na1111), c0487ltK116, 0, 5);
                                    this.J0 = null;
                                }
                                weakReference4 = this.L0;
                                if (weakReference4 == null) {
                                }
                                gj.p();
                                z5 = true;
                            }
                            zArr = C0548ni.l;
                            if (z5) {
                                zArr[2] = false;
                                zW2 = W(64);
                                Q(gj, zW2);
                                size = this.s0.size();
                                i13 = 0;
                                z8 = false;
                                while (i13 < size) {
                                    c0648qa = this.s0.get(i13);
                                    c0648qa.Q(gj, zW2);
                                    boolean z114 = zW2;
                                    int i58 = size;
                                    if (c0648qa.i == -1) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                    }
                                    i13++;
                                    zW2 = z114;
                                    size = i58;
                                }
                            } else {
                                Q(gj, zW);
                                while (i10 < i6) {
                                    this.s0.get(i10).Q(gj, zW);
                                }
                                z8 = false;
                            }
                            if (z3) {
                                iMax3 = 0;
                                iMax4 = 0;
                                while (i12 < i6) {
                                    C0648qa c0648qa110 = this.s0.get(i12);
                                    iMax3 = Math.max(iMax3, c0648qa110.q() + c0648qa110.a0);
                                    iMax4 = Math.max(iMax4, c0648qa110.k() + c0648qa110.b0);
                                }
                                iMax5 = Math.max(this.d0, iMax3);
                                iMax6 = Math.max(this.e0, iMax4);
                                if (i5 == 2) {
                                    O(iMax5);
                                    objArr[0] = 2;
                                    z8 = true;
                                    z7 = true;
                                }
                                if (i3 == 2) {
                                    L(iMax6);
                                    objArr[1] = 2;
                                    z8 = true;
                                    z7 = true;
                                }
                            }
                            iMax = Math.max(this.d0, q());
                            if (iMax > q()) {
                                O(iMax);
                                r6 = 1;
                                objArr[0] = 1;
                                z8 = true;
                                z9 = true;
                            } else {
                                r6 = 1;
                                z9 = z7;
                            }
                            iMax2 = Math.max(this.e0, k());
                            if (iMax2 > k()) {
                                L(iMax2);
                                objArr[r6] = r6;
                                z10 = true;
                                z8 = true;
                            } else {
                                z10 = z9;
                            }
                            if (z10) {
                                if (objArr[0] == 2) {
                                    this.G0 = r6;
                                    objArr[0] = r6;
                                    O(i4);
                                    z10 = true;
                                    z8 = true;
                                }
                                if (objArr[r6] != 2) {
                                }
                                if (i9 > i11) {
                                    z11 = false;
                                }
                                z5 = z11;
                                i8 = i9;
                            }
                            z4 = z10;
                            z11 = z8;
                            i11 = 8;
                            if (i9 > i11) {
                                z11 = false;
                            }
                            z5 = z11;
                            i8 = i9;
                        }
                        z6 = z4;
                        this.s0 = arrayList14;
                        if (z6) {
                            objArr[0] = i5;
                            objArr[1] = i3;
                        }
                        F(gj.l);
                    }
                    gj = gj4;
                }
                i3 = i16;
                i4 = i15;
                i5 = i17;
            }
        }
        z = false;
        if (W(64)) {
            z2 = true;
        } else {
            z2 = true;
        }
        gj.getClass();
        gj.g = false;
        if (this.F0 == 0) {
            c = 1;
        } else {
            c = 1;
        }
        ArrayList<C0648qa> arrayList15 = this.s0;
        if (objArr[0] != 2) {
            z3 = true;
        } else {
            z3 = true;
        }
        this.B0 = 0;
        this.C0 = 0;
        i6 = i2;
        while (i7 < i6) {
            c0648qa2 = this.s0.get(i7);
            if (c0648qa2 instanceof Iy) {
                ((Iy) c0648qa2).R();
            }
        }
        zW = W(64);
        z4 = z;
        i8 = 0;
        z5 = true;
        while (z5) {
            i9 = i8 + 1;
            gj.t();
            this.B0 = 0;
            this.C0 = 0;
            g(gj);
            while (i14 < i6) {
                this.s0.get(i14).g(gj);
            }
            T(gj);
            weakReference = this.I0;
            if (weakReference != null) {
                if (weakReference.get() != null) {
                    C0540na c0540na1112 = this.I0.get();
                    c0540na2 = c0540na;
                    C0487lt c0487ltK117 = gj.k(c0540na2);
                    Gj gj1112 = this.y0;
                    z7 = z4;
                    c0540na = c0540na2;
                    gj1112.f(gj1112.k(c0540na1112), c0487ltK117, 0, 5);
                    this.I0 = null;
                } else {
                    z7 = z4;
                }
                weakReference2 = this.K0;
                if (weakReference2 != null) {
                    C0540na c0540na1113 = this.K0.get();
                    C0487lt c0487ltK118 = gj.k(this.N);
                    Gj gj1113 = this.y0;
                    gj1113.f(c0487ltK118, gj1113.k(c0540na1113), 0, 5);
                    this.K0 = null;
                }
                weakReference3 = this.J0;
                if (weakReference3 != null) {
                    C0540na c0540na1114 = this.J0.get();
                    obj2 = obj;
                    C0487lt c0487ltK119 = gj.k(obj2);
                    Gj gj1114 = this.y0;
                    obj = obj2;
                    gj1114.f(gj1114.k(c0540na1114), c0487ltK119, 0, 5);
                    this.J0 = null;
                }
                weakReference4 = this.L0;
                if (weakReference4 == null) {
                }
                gj.p();
                z5 = true;
            } else {
                z7 = z4;
                weakReference2 = this.K0;
                if (weakReference2 != null) {
                    C0540na c0540na1115 = this.K0.get();
                    C0487lt c0487ltK1110 = gj.k(this.N);
                    Gj gj1115 = this.y0;
                    gj1115.f(c0487ltK1110, gj1115.k(c0540na1115), 0, 5);
                    this.K0 = null;
                }
                weakReference3 = this.J0;
                if (weakReference3 != null) {
                    C0540na c0540na1116 = this.J0.get();
                    obj2 = obj;
                    C0487lt c0487ltK1111 = gj.k(obj2);
                    Gj gj1116 = this.y0;
                    obj = obj2;
                    gj1116.f(gj1116.k(c0540na1116), c0487ltK1111, 0, 5);
                    this.J0 = null;
                }
                weakReference4 = this.L0;
                if (weakReference4 == null) {
                }
                gj.p();
                z5 = true;
            }
            zArr = C0548ni.l;
            if (z5) {
                zArr[2] = false;
                zW2 = W(64);
                Q(gj, zW2);
                size = this.s0.size();
                i13 = 0;
                z8 = false;
                while (i13 < size) {
                    c0648qa = this.s0.get(i13);
                    c0648qa.Q(gj, zW2);
                    boolean z115 = zW2;
                    int i59 = size;
                    if (c0648qa.i == -1) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    i13++;
                    zW2 = z115;
                    size = i59;
                }
            } else {
                Q(gj, zW);
                while (i10 < i6) {
                    this.s0.get(i10).Q(gj, zW);
                }
                z8 = false;
            }
            if (z3) {
                iMax3 = 0;
                iMax4 = 0;
                while (i12 < i6) {
                    C0648qa c0648qa111 = this.s0.get(i12);
                    iMax3 = Math.max(iMax3, c0648qa111.q() + c0648qa111.a0);
                    iMax4 = Math.max(iMax4, c0648qa111.k() + c0648qa111.b0);
                }
                iMax5 = Math.max(this.d0, iMax3);
                iMax6 = Math.max(this.e0, iMax4);
                if (i5 == 2) {
                    O(iMax5);
                    objArr[0] = 2;
                    z8 = true;
                    z7 = true;
                }
                if (i3 == 2) {
                    L(iMax6);
                    objArr[1] = 2;
                    z8 = true;
                    z7 = true;
                }
            }
            iMax = Math.max(this.d0, q());
            if (iMax > q()) {
                O(iMax);
                r6 = 1;
                objArr[0] = 1;
                z8 = true;
                z9 = true;
            } else {
                r6 = 1;
                z9 = z7;
            }
            iMax2 = Math.max(this.e0, k());
            if (iMax2 > k()) {
                L(iMax2);
                objArr[r6] = r6;
                z10 = true;
                z8 = true;
            } else {
                z10 = z9;
            }
            if (z10) {
                if (objArr[0] == 2) {
                    this.G0 = r6;
                    objArr[0] = r6;
                    O(i4);
                    z10 = true;
                    z8 = true;
                }
                if (objArr[r6] != 2) {
                }
                if (i9 > i11) {
                    z11 = false;
                }
                z5 = z11;
                i8 = i9;
            }
            z4 = z10;
            z11 = z8;
            i11 = 8;
            if (i9 > i11) {
                z11 = false;
            }
            z5 = z11;
            i8 = i9;
        }
        z6 = z4;
        this.s0 = arrayList15;
        if (z6) {
            objArr[0] = i5;
            objArr[1] = i3;
        }
        F(gj.l);
    }

    public final void S(C0648qa c0648qa, int i) {
        if (i == 0) {
            int i2 = this.B0 + 1;
            C0681r8[] c0681r8Arr = this.E0;
            if (i2 >= c0681r8Arr.length) {
                this.E0 = (C0681r8[]) Arrays.copyOf(c0681r8Arr, c0681r8Arr.length * 2);
            }
            C0681r8[] c0681r8Arr2 = this.E0;
            int i3 = this.B0;
            c0681r8Arr2[i3] = new C0681r8(c0648qa, 0, this.x0);
            this.B0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.C0 + 1;
            C0681r8[] c0681r8Arr3 = this.D0;
            if (i4 >= c0681r8Arr3.length) {
                this.D0 = (C0681r8[]) Arrays.copyOf(c0681r8Arr3, c0681r8Arr3.length * 2);
            }
            C0681r8[] c0681r8Arr4 = this.D0;
            int i5 = this.C0;
            c0681r8Arr4[i5] = new C0681r8(c0648qa, 1, this.x0);
            this.C0 = i5 + 1;
        }
    }

    public final void T(Gj gj) {
        boolean zW = W(64);
        b(gj, zW);
        int size = this.s0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            C0648qa c0648qa = this.s0.get(i);
            boolean[] zArr = c0648qa.U;
            zArr[0] = false;
            zArr[1] = false;
            if (c0648qa instanceof C0606p4) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                C0648qa c0648qa2 = this.s0.get(i2);
                if (c0648qa2 instanceof C0606p4) {
                    C0606p4 c0606p4 = (C0606p4) c0648qa2;
                    for (int i3 = 0; i3 < c0606p4.t0; i3++) {
                        C0648qa c0648qa3 = c0606p4.s0[i3];
                        if (c0606p4.v0 || c0648qa3.c()) {
                            int i4 = c0606p4.u0;
                            if (i4 == 0 || i4 == 1) {
                                c0648qa3.U[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                c0648qa3.U[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet<C0648qa> hashSet = this.M0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            C0648qa c0648qa4 = this.s0.get(i5);
            c0648qa4.getClass();
            boolean z2 = c0648qa4 instanceof C0923xy;
            if (z2 || (c0648qa4 instanceof Bg)) {
                if (z2) {
                    hashSet.add(c0648qa4);
                } else {
                    c0648qa4.b(gj, zW);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator<C0648qa> it = hashSet.iterator();
            while (it.hasNext()) {
                C0923xy c0923xy = (C0923xy) it.next();
                for (int i6 = 0; i6 < c0923xy.t0; i6++) {
                    if (hashSet.contains(c0923xy.s0[i6])) {
                        c0923xy.b(gj, zW);
                        hashSet.remove(c0923xy);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator<C0648qa> it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    it2.next().b(gj, zW);
                }
                hashSet.clear();
            }
        }
        if (Gj.p) {
            HashSet<C0648qa> hashSet2 = new HashSet<>();
            for (int i7 = 0; i7 < size; i7++) {
                C0648qa c0648qa5 = this.s0.get(i7);
                c0648qa5.getClass();
                if (!(c0648qa5 instanceof C0923xy) && !(c0648qa5 instanceof Bg)) {
                    hashSet2.add(c0648qa5);
                }
            }
            a(this, gj, hashSet2, this.r0[0] == 2 ? 0 : 1, false);
            for (C0648qa c0648qa6 : hashSet2) {
                C0548ni.j(this, gj, c0648qa6);
                c0648qa6.b(gj, zW);
            }
        } else {
            for (int i8 = 0; i8 < size; i8++) {
                C0648qa c0648qa7 = this.s0.get(i8);
                if (c0648qa7 instanceof C0683ra) {
                    int[] iArr = c0648qa7.r0;
                    int i9 = iArr[0];
                    int i10 = iArr[1];
                    if (i9 == 2) {
                        c0648qa7.M(1);
                    }
                    if (i10 == 2) {
                        c0648qa7.N(1);
                    }
                    c0648qa7.b(gj, zW);
                    if (i9 == 2) {
                        c0648qa7.M(i9);
                    }
                    if (i10 == 2) {
                        c0648qa7.N(i10);
                    }
                } else {
                    C0548ni.j(this, gj, c0648qa7);
                    if (!(c0648qa7 instanceof C0923xy) && !(c0648qa7 instanceof Bg)) {
                        c0648qa7.b(gj, zW);
                    }
                }
            }
        }
        if (this.B0 > 0) {
            C0548ni.e(this, gj, null, 0);
        }
        if (this.C0 > 0) {
            C0548ni.e(this, gj, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    public final boolean U(int i, boolean z) {
        boolean z2;
        Rb rb = this.u0;
        C0683ra c0683ra = rb.a;
        boolean z3 = false;
        int iJ = c0683ra.j(0);
        int iJ2 = c0683ra.j(1);
        int iR = c0683ra.r();
        int iS = c0683ra.s();
        ArrayList<Ky> arrayList = rb.e;
        if (z && (iJ == 2 || iJ2 == 2)) {
            for (Ky ky : arrayList) {
                if (ky.f == i && !ky.k()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && iJ == 2) {
                    c0683ra.M(1);
                    c0683ra.O(rb.d(c0683ra, 0));
                    c0683ra.d.e.d(c0683ra.q());
                }
            } else if (z && iJ2 == 2) {
                c0683ra.N(1);
                c0683ra.L(rb.d(c0683ra, 1));
                c0683ra.e.e.d(c0683ra.k());
            }
        }
        int[] iArr = c0683ra.r0;
        if (i == 0) {
            int i2 = iArr[0];
            if (i2 == 1 || i2 == 4) {
                int iQ = c0683ra.q() + iR;
                c0683ra.d.i.d(iQ);
                c0683ra.d.e.d(iQ - iR);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            int i3 = iArr[1];
            if (i3 == 1 || i3 == 4) {
                int iK = c0683ra.k() + iS;
                c0683ra.e.i.d(iK);
                c0683ra.e.e.d(iK - iS);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        rb.g();
        for (Ky ky2 : arrayList) {
            if (ky2.f == i && (ky2.b != c0683ra || ky2.g)) {
                ky2.e();
            }
        }
        for (Ky ky3 : arrayList) {
            if (ky3.f == i && (z2 || ky3.b != c0683ra)) {
                if (!ky3.h.j || !ky3.i.j || (!(ky3 instanceof C0717s8) && !ky3.e.j)) {
                    c0683ra.M(iJ);
                    c0683ra.N(iJ2);
                    return z3;
                }
            }
        }
        z3 = true;
        c0683ra.M(iJ);
        c0683ra.N(iJ2);
        return z3;
    }

    public final boolean W(int i) {
        return (this.F0 & i) == i;
    }

    @Override // defpackage.C0648qa
    public final void n(StringBuilder sb) {
        sb.append(this.k + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.W);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.X);
        sb.append("\n");
        Iterator<C0648qa> it = this.s0.iterator();
        while (it.hasNext()) {
            it.next().n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
