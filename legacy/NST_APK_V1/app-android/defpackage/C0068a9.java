package defpackage;

import com.android.dx.cf.attrib.AttAnnotationDefault;
import com.android.dx.cf.attrib.AttCode;
import com.android.dx.cf.attrib.AttConstantValue;
import com.android.dx.cf.attrib.AttDeprecated;
import com.android.dx.cf.attrib.AttEnclosingMethod;
import com.android.dx.cf.attrib.AttExceptions;
import com.android.dx.cf.attrib.AttInnerClasses;
import com.android.dx.cf.attrib.AttLineNumberTable;
import com.android.dx.cf.attrib.AttLocalVariableTable;
import com.android.dx.cf.attrib.AttLocalVariableTypeTable;
import com.android.dx.cf.attrib.AttRuntimeInvisibleAnnotations;
import com.android.dx.cf.attrib.AttRuntimeInvisibleParameterAnnotations;
import com.android.dx.cf.attrib.AttRuntimeVisibleAnnotations;
import com.android.dx.cf.attrib.AttRuntimeVisibleParameterAnnotations;
import com.android.dx.cf.attrib.AttSignature;
import com.android.dx.cf.attrib.AttSourceDebugExtension;
import com.android.dx.cf.attrib.AttSourceFile;
import com.android.dx.cf.attrib.AttSynthetic;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: renamed from: a9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassWriter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0068a9 extends Z8 {
    public int A;
    public C0321h5 B;
    public C0843vq C;
    public C0843vq D;
    public C0964z3 E;
    public int F;
    public int a;
    public final Tu b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int[] g;
    public C0652qe h;
    public C0652qe i;
    public Vl j;
    public Vl k;
    public int l;
    public C0321h5 m;
    public int n;
    public int o;
    public int p;
    public int q;
    public C0321h5 r;
    public B1 s;
    public B1 t;
    public B1 u;
    public B1 v;
    public C0624pm w;
    public int x;
    public int y;
    public C0321h5 z;

    public C0068a9() {
        super(589824);
        this.b = new Tu(this);
        this.F = 1;
    }

    public final byte[] a(byte[] bArr, boolean z) {
        C0964z3.a aVar = new C0964z3.a();
        aVar.a(this.E);
        for (C0652qe c0652qe = this.h; c0652qe != null; c0652qe = (C0652qe) c0652qe.a) {
            aVar.a(c0652qe.l);
        }
        for (Vl vl = this.j; vl != null; vl = (Vl) vl.mv) {
            aVar.a(vl.J);
            aVar.a(null);
        }
        for (C0843vq c0843vq = this.C; c0843vq != null; c0843vq = (C0843vq) c0843vq.a) {
            aVar.a(c0843vq.j);
        }
        int i = aVar.a;
        C0964z3[] c0964z3Arr = new C0964z3[i];
        System.arraycopy(aVar.b, 0, c0964z3Arr, 0, i);
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = 0;
        this.y = 0;
        this.z = null;
        this.A = 0;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = z ? 3 : 0;
        new W8(bArr, false).a(this, c0964z3Arr, (z ? 8 : 0) | 256);
        return b();
    }

    public final byte[] b() {
        String str;
        int iE;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str2;
        String str3;
        String str4;
        String str5;
        Tu tu;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        Tu tu2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iE2;
        int i13;
        int i14;
        C0068a9 c0068a9 = this;
        int i15 = (c0068a9.f * 2) + 24;
        C0652qe c0652qe = c0068a9.h;
        int i16 = 0;
        while (true) {
            str = AttConstantValue.ATTRIBUTE_NAME;
            if (c0652qe == null) {
                break;
            }
            i16++;
            int i17 = c0652qe.g;
            Tu tu3 = c0652qe.b;
            if (i17 != 0) {
                tu3.i(AttConstantValue.ATTRIBUTE_NAME);
                i14 = 16;
            } else {
                i14 = 8;
            }
            int iD = B1.d(c0652qe.h, c0652qe.i, c0652qe.j, c0652qe.k) + C0964z3.a(tu3, c0652qe.c, c0652qe.f) + i14;
            C0964z3 c0964z3 = c0652qe.l;
            if (c0964z3 != null) {
                C0068a9 c0068a10 = tu3.a;
                int i18 = 0;
                while (c0964z3 != null) {
                    tu3.i(c0964z3.a);
                    C0321h5 c0321h5 = c0964z3.b;
                    if (c0321h5 == null) {
                        c0964z3.b = c0321h5;
                    }
                    i18 += c0964z3.b.a + 6;
                    c0964z3 = c0964z3.c;
                }
                iD += i18;
            }
            i15 += iD;
            c0652qe = (C0652qe) c0652qe.a;
        }
        Vl vl = c0068a9.j;
        int i19 = 0;
        while (true) {
            String str12 = AttRuntimeInvisibleParameterAnnotations.ATTRIBUTE_NAME;
            String str13 = AttRuntimeVisibleParameterAnnotations.ATTRIBUTE_NAME;
            String str14 = AttExceptions.ATTRIBUTE_NAME;
            String str15 = AttLocalVariableTypeTable.ATTRIBUTE_NAME;
            String str16 = AttLocalVariableTable.ATTRIBUTE_NAME;
            String str17 = AttCode.ATTRIBUTE_NAME;
            String str18 = str;
            int i20 = i16;
            if (vl == null) {
                int i21 = i15;
                C0321h5 c0321h6 = c0068a9.m;
                Tu tu4 = c0068a9.b;
                if (c0321h6 != null) {
                    iE = c0321h6.a + 8 + i21;
                    tu4.i(AttInnerClasses.ATTRIBUTE_NAME);
                    i = 1;
                } else {
                    iE = i21;
                    i = 0;
                }
                String str19 = "MethodParameters";
                if (c0068a9.n != 0) {
                    i++;
                    iE += 10;
                    tu4.i(AttEnclosingMethod.ATTRIBUTE_NAME);
                }
                int i22 = c0068a9.c & 4096;
                String str20 = AttAnnotationDefault.ATTRIBUTE_NAME;
                if (i22 != 0 && (c0068a9.a & 65535) < 49) {
                    i++;
                    iE += 6;
                    tu4.i(AttSynthetic.ATTRIBUTE_NAME);
                }
                if (c0068a9.p != 0) {
                    i++;
                    iE += 8;
                    tu4.i(AttSignature.ATTRIBUTE_NAME);
                }
                if (c0068a9.q != 0) {
                    i++;
                    iE += 8;
                    tu4.i(AttSourceFile.ATTRIBUTE_NAME);
                }
                C0321h5 c0321h7 = c0068a9.r;
                if (c0321h7 != null) {
                    i++;
                    iE += c0321h7.a + 6;
                    tu4.i(AttSourceDebugExtension.ATTRIBUTE_NAME);
                }
                if ((c0068a9.c & 131072) != 0) {
                    i++;
                    iE += 6;
                    tu4.i(AttDeprecated.ATTRIBUTE_NAME);
                }
                B1 b1 = c0068a9.s;
                if (b1 != null) {
                    i++;
                    iE += b1.e(AttRuntimeVisibleAnnotations.ATTRIBUTE_NAME);
                }
                B1 b2 = c0068a9.t;
                if (b2 != null) {
                    i++;
                    iE += b2.e(AttRuntimeInvisibleAnnotations.ATTRIBUTE_NAME);
                }
                B1 b3 = c0068a9.u;
                if (b3 != null) {
                    i++;
                    iE += b3.e("RuntimeVisibleTypeAnnotations");
                }
                B1 b4 = c0068a9.v;
                if (b4 != null) {
                    i++;
                    iE += b4.e("RuntimeInvisibleTypeAnnotations");
                }
                if (tu4.j != null) {
                    tu4.i("BootstrapMethods");
                    i2 = tu4.j.a + 8;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    i++;
                    if (tu4.j != null) {
                        tu4.i("BootstrapMethods");
                        i10 = tu4.j.a + 8;
                    } else {
                        i10 = 0;
                    }
                    iE += i10;
                }
                C0624pm c0624pm = c0068a9.w;
                String str21 = "ModulePackages";
                if (c0624pm != null) {
                    i = (c0624pm.o > 0 ? 1 : 0) + 1 + (c0624pm.q > 0 ? 1 : 0) + i;
                    Tu tu5 = c0624pm.a;
                    tu5.i("Module");
                    int i23 = c0624pm.f.a + 22 + c0624pm.h.a + c0624pm.j.a + c0624pm.l.a + c0624pm.n.a;
                    if (c0624pm.o > 0) {
                        tu5.i("ModulePackages");
                        i23 += c0624pm.p.a + 8;
                    }
                    if (c0624pm.q > 0) {
                        tu5.i("ModuleMainClass");
                        i23 += 8;
                    }
                    iE += i23;
                }
                if (c0068a9.x != 0) {
                    i++;
                    iE += 8;
                    tu4.i("NestHost");
                }
                C0321h5 c0321h8 = c0068a9.z;
                if (c0321h8 != null) {
                    i++;
                    i3 = 8;
                    iE += c0321h8.a + 8;
                    tu4.i("NestMembers");
                } else {
                    i3 = 8;
                }
                C0321h5 c0321h9 = c0068a9.B;
                if (c0321h9 != null) {
                    i++;
                    iE += c0321h9.a + i3;
                    tu4.i("PermittedSubclasses");
                }
                if ((c0068a9.c & 65536) == 0 && c0068a9.C == null) {
                    str2 = AttLocalVariableTable.ATTRIBUTE_NAME;
                    str3 = "ModulePackages";
                    str4 = AttExceptions.ATTRIBUTE_NAME;
                    str5 = AttLocalVariableTypeTable.ATTRIBUTE_NAME;
                    i4 = 0;
                    i5 = 0;
                } else {
                    C0843vq c0843vq = c0068a9.C;
                    i4 = 0;
                    i5 = 0;
                    while (c0843vq != null) {
                        int i24 = i5 + 1;
                        int i25 = c0843vq.e;
                        Tu tu6 = c0843vq.b;
                        String str22 = str21;
                        String str23 = str14;
                        String str24 = str15;
                        String str25 = str16;
                        int iD2 = B1.d(c0843vq.f, c0843vq.g, c0843vq.h, c0843vq.i) + C0964z3.a(tu6, 0, i25) + 6;
                        C0964z3 c0964z4 = c0843vq.j;
                        if (c0964z4 != null) {
                            C0068a9 c0068a11 = tu6.a;
                            int i26 = 0;
                            while (c0964z4 != null) {
                                tu6.i(c0964z4.a);
                                C0321h5 c0321h10 = c0964z4.b;
                                if (c0321h10 == null) {
                                    c0964z4.b = c0321h10;
                                }
                                i26 += c0964z4.b.a + 6;
                                c0964z4 = c0964z4.c;
                            }
                            iD2 += i26;
                        }
                        i4 += iD2;
                        c0843vq = (C0843vq) c0843vq.a;
                        i5 = i24;
                        str21 = str22;
                        str14 = str23;
                        str15 = str24;
                        str16 = str25;
                    }
                    str2 = str16;
                    str3 = str21;
                    str4 = str14;
                    str5 = str15;
                    i++;
                    iE += i4 + 8;
                    tu4.i("Record");
                }
                C0964z3 c0964z5 = c0068a9.E;
                if (c0964z5 != null) {
                    int i27 = 0;
                    while (c0964z5 != null) {
                        i27++;
                        c0964z5 = c0964z5.c;
                    }
                    i = i27 + i;
                    C0964z3 c0964z6 = c0068a9.E;
                    c0964z6.getClass();
                    int i28 = 0;
                    while (c0964z6 != null) {
                        tu4.i(c0964z6.a);
                        C0321h5 c0321h11 = c0964z6.b;
                        if (c0321h11 == null) {
                            c0964z6.b = c0321h11;
                        }
                        i28 += c0964z6.b.a + 6;
                        c0964z6 = c0964z6.c;
                    }
                    iE += i28;
                }
                int i29 = i;
                int i30 = iE + tu4.h.a;
                if (tu4.g > 65535) {
                    throw new Y8(tu4.d);
                }
                C0321h5 c0321h12 = new C0321h5(i30, 0);
                c0321h12.j(-889275714);
                c0321h12.j(c0068a9.a);
                c0321h12.k(tu4.g);
                C0321h5 c0321h13 = tu4.h;
                c0321h12.i(0, c0321h13.a, (byte[]) c0321h13.b);
                c0321h12.k((((c0068a9.a & 65535) < 49 ? 4096 : 0) ^ (-1)) & c0068a9.c);
                c0321h12.k(c0068a9.d);
                c0321h12.k(c0068a9.e);
                c0321h12.k(c0068a9.f);
                for (int i31 = 0; i31 < c0068a9.f; i31++) {
                    c0321h12.k(c0068a9.g[i31]);
                }
                c0321h12.k(i20);
                C0652qe c0652qe2 = c0068a9.h;
                while (c0652qe2 != null) {
                    Tu tu7 = c0652qe2.b;
                    boolean z3 = tu7.c < 49;
                    int i32 = z3 ? 4096 : 0;
                    int i33 = c0652qe2.c;
                    c0321h12.k((i32 ^ (-1)) & i33);
                    c0321h12.k(c0652qe2.d);
                    c0321h12.k(c0652qe2.e);
                    int i34 = c0652qe2.g;
                    int i35 = i34 != 0 ? 1 : 0;
                    int i36 = i5;
                    if ((i33 & 4096) != 0 && z3) {
                        i35++;
                    }
                    int i37 = c0652qe2.f;
                    if (i37 != 0) {
                        i35++;
                    }
                    if ((i33 & 131072) != 0) {
                        i35++;
                    }
                    if (c0652qe2.h != null) {
                        i35++;
                    }
                    if (c0652qe2.i != null) {
                        i35++;
                    }
                    if (c0652qe2.j != null) {
                        i35++;
                    }
                    if (c0652qe2.k != null) {
                        i35++;
                    }
                    C0964z3 c0964z7 = c0652qe2.l;
                    if (c0964z7 != null) {
                        int i38 = 0;
                        while (c0964z7 != null) {
                            i38++;
                            c0964z7 = c0964z7.c;
                        }
                        i35 = i38 + i35;
                    }
                    c0321h12.k(i35);
                    String str26 = str18;
                    int i39 = i4;
                    if (i34 != 0) {
                        c0321h12.k(tu7.i(str26));
                        c0321h12.j(2);
                        c0321h12.k(i34);
                    }
                    C0964z3.b(tu7, i33, i37, c0321h12);
                    B1.j(c0652qe2.b, c0652qe2.h, c0652qe2.i, c0652qe2.j, c0652qe2.k, c0321h12);
                    C0964z3 c0964z8 = c0652qe2.l;
                    if (c0964z8 != null) {
                        while (c0964z8 != null) {
                            C0321h5 c0321h14 = c0964z8.b;
                            if (c0321h14 == null) {
                                c0964z8.b = c0321h14;
                            }
                            C0321h5 c0321h15 = c0964z8.b;
                            c0321h12.k(tu7.i(c0964z8.a));
                            c0321h12.j(c0321h15.a);
                            c0321h12.i(0, c0321h15.a, (byte[]) c0321h15.b);
                            c0964z8 = c0964z8.c;
                        }
                    }
                    c0652qe2 = (C0652qe) c0652qe2.a;
                    i4 = i39;
                    str18 = str26;
                    i5 = i36;
                }
                int i40 = i4;
                int i41 = i5;
                c0321h12.k(i19);
                Vl vl2 = c0068a9.j;
                boolean z4 = false;
                boolean z5 = false;
                while (vl2 != null) {
                    boolean z6 = z5 | (vl2.r > 0);
                    boolean z7 = z4 | vl2.V;
                    Tu tu8 = vl2.a;
                    boolean z8 = tu8.c < 49;
                    int i42 = z8 ? 4096 : 0;
                    int i43 = vl2.b;
                    c0321h12.k((i42 ^ (-1)) & i43);
                    c0321h12.k(vl2.c);
                    c0321h12.k(vl2.e);
                    int i44 = vl2.X;
                    if (i44 != 0) {
                        c0321h12.i(i44, vl2.Y, tu8.b.b);
                        tu2 = tu4;
                        z = z7;
                        z2 = z6;
                        str11 = str19;
                        str10 = str20;
                        str9 = str12;
                        str8 = str4;
                        str6 = str5;
                    } else {
                        C0321h5 c0321h16 = vl2.i;
                        z = z7;
                        int i45 = c0321h16.a > 0 ? 1 : 0;
                        int i46 = vl2.v;
                        if (i46 > 0) {
                            i45++;
                        }
                        z2 = z6;
                        if ((i43 & 4096) != 0 && z8) {
                            i45++;
                        }
                        int i47 = vl2.x;
                        if (i47 != 0) {
                            i45++;
                        }
                        if ((i43 & 131072) != 0) {
                            i45++;
                        }
                        if (vl2.y != null) {
                            i45++;
                        }
                        if (vl2.z != null) {
                            i45++;
                        }
                        if (vl2.B != null) {
                            i45++;
                        }
                        if (vl2.D != null) {
                            i45++;
                        }
                        if (vl2.E != null) {
                            i45++;
                        }
                        if (vl2.F != null) {
                            i45++;
                        }
                        if (vl2.G != null) {
                            i45++;
                        }
                        if (vl2.I != null) {
                            i45++;
                        }
                        C0964z3 c0964z9 = vl2.J;
                        if (c0964z9 != null) {
                            int i48 = 0;
                            while (c0964z9 != null) {
                                i48++;
                                c0964z9 = c0964z9.c;
                            }
                            i45 = i48 + i45;
                        }
                        c0321h12.k(i45);
                        int i49 = c0321h16.a;
                        if (i49 > 0) {
                            int i50 = i49 + 10;
                            tu2 = tu4;
                            int i51 = 0;
                            for (Eg eg = vl2.j; eg != null; eg = eg.f) {
                                i51++;
                            }
                            int iM = V0.m(i51, 8, 2, i50);
                            C0321h5 c0321h17 = vl2.s;
                            if (c0321h17 != null) {
                                i8 = 8;
                                iM += c0321h17.a + 8;
                                i9 = 1;
                            } else {
                                i8 = 8;
                                i9 = 0;
                            }
                            C0321h5 c0321h18 = vl2.m;
                            if (c0321h18 != null) {
                                iM += c0321h18.a + i8;
                                i9++;
                            }
                            C0321h5 c0321h19 = vl2.o;
                            if (c0321h19 != null) {
                                iM += c0321h19.a + i8;
                                i9++;
                            }
                            C0321h5 c0321h20 = vl2.q;
                            if (c0321h20 != null) {
                                iM += c0321h20.a + i8;
                                i9++;
                            }
                            B1 b5 = vl2.t;
                            if (b5 != null) {
                                iM += b5.e("RuntimeVisibleTypeAnnotations");
                                i9++;
                            }
                            B1 b6 = vl2.u;
                            if (b6 != null) {
                                iM += b6.e("RuntimeInvisibleTypeAnnotations");
                                i9++;
                            }
                            c0321h12.k(tu8.i(str17));
                            c0321h12.j(iM);
                            c0321h12.k(vl2.g);
                            c0321h12.k(vl2.h);
                            c0321h12.j(c0321h16.a);
                            c0321h12.i(0, c0321h16.a, (byte[]) c0321h16.b);
                            Eg eg2 = vl2.j;
                            int i52 = 0;
                            for (Eg eg3 = eg2; eg3 != null; eg3 = eg3.f) {
                                i52++;
                            }
                            c0321h12.k(i52);
                            while (eg2 != null) {
                                c0321h12.k(eg2.a.d);
                                c0321h12.k(eg2.b.d);
                                c0321h12.k(eg2.c.d);
                                c0321h12.k(eg2.d);
                                eg2 = eg2.f;
                            }
                            c0321h12.k(i9);
                            if (vl2.s != null) {
                                c0321h12.k(tu8.i(tu8.c >= 50 ? "StackMapTable" : "StackMap"));
                                c0321h12.j(vl2.s.a + 2);
                                c0321h12.k(vl2.r);
                                C0321h5 c0321h21 = vl2.s;
                                c0321h12.i(0, c0321h21.a, (byte[]) c0321h21.b);
                            }
                            if (vl2.m != null) {
                                c0321h12.k(tu8.i(AttLineNumberTable.ATTRIBUTE_NAME));
                                c0321h12.j(vl2.m.a + 2);
                                c0321h12.k(vl2.l);
                                C0321h5 c0321h22 = vl2.m;
                                c0321h12.i(0, c0321h22.a, (byte[]) c0321h22.b);
                            }
                            if (vl2.o != null) {
                                str7 = str2;
                                c0321h12.k(tu8.i(str7));
                                c0321h12.j(vl2.o.a + 2);
                                c0321h12.k(vl2.n);
                                C0321h5 c0321h23 = vl2.o;
                                c0321h12.i(0, c0321h23.a, (byte[]) c0321h23.b);
                            } else {
                                str7 = str2;
                            }
                            if (vl2.q != null) {
                                str6 = str5;
                                c0321h12.k(tu8.i(str6));
                                c0321h12.j(vl2.q.a + 2);
                                c0321h12.k(vl2.p);
                                C0321h5 c0321h24 = vl2.q;
                                c0321h12.i(0, c0321h24.a, (byte[]) c0321h24.b);
                            } else {
                                str6 = str5;
                            }
                            B1 b7 = vl2.t;
                            if (b7 != null) {
                                b7.i(tu8.i("RuntimeVisibleTypeAnnotations"), c0321h12);
                            }
                            B1 b8 = vl2.u;
                            if (b8 != null) {
                                b8.i(tu8.i("RuntimeInvisibleTypeAnnotations"), c0321h12);
                            }
                        } else {
                            tu2 = tu4;
                            str6 = str5;
                            str7 = str2;
                        }
                        if (i46 > 0) {
                            str8 = str4;
                            c0321h12.k(tu8.i(str8));
                            c0321h12.j((i46 * 2) + 2);
                            c0321h12.k(i46);
                            int[] iArr = vl2.w;
                            int length = iArr.length;
                            int i53 = 0;
                            while (true) {
                                str2 = str7;
                                if (i53 >= length) {
                                    break;
                                }
                                c0321h12.k(iArr[i53]);
                                i53++;
                                str7 = str2;
                            }
                        } else {
                            str2 = str7;
                            str8 = str4;
                        }
                        C0964z3.b(tu8, i43, i47, c0321h12);
                        B1.j(vl2.a, vl2.y, vl2.z, vl2.E, vl2.F, c0321h12);
                        if (vl2.B != null) {
                            str13 = str13;
                            int i54 = tu8.i(str13);
                            B1[] b1Arr = vl2.B;
                            int length2 = vl2.A;
                            if (length2 == 0) {
                                length2 = b1Arr.length;
                            }
                            B1.k(i54, b1Arr, length2, c0321h12);
                        } else {
                            str13 = str13;
                        }
                        str9 = str12;
                        if (vl2.D != null) {
                            int i55 = tu8.i(str9);
                            B1[] b1Arr2 = vl2.D;
                            int length3 = vl2.C;
                            if (length3 == 0) {
                                length3 = b1Arr2.length;
                            }
                            B1.k(i55, b1Arr2, length3, c0321h12);
                        }
                        str10 = str20;
                        if (vl2.G != null) {
                            c0321h12.k(tu8.i(str10));
                            c0321h12.j(vl2.G.a);
                            C0321h5 c0321h25 = vl2.G;
                            c0321h12.i(0, c0321h25.a, (byte[]) c0321h25.b);
                        }
                        if (vl2.I != null) {
                            str11 = str19;
                            c0321h12.k(tu8.i(str11));
                            c0321h12.j(vl2.I.a + 1);
                            c0321h12.h(vl2.H);
                            C0321h5 c0321h26 = vl2.I;
                            c0321h12.i(0, c0321h26.a, (byte[]) c0321h26.b);
                        } else {
                            str11 = str19;
                        }
                        C0964z3 c0964z10 = vl2.J;
                        if (c0964z10 != null) {
                            while (c0964z10 != null) {
                                C0321h5 c0321h27 = c0964z10.b;
                                if (c0321h27 == null) {
                                    c0964z10.b = c0321h27;
                                }
                                C0321h5 c0321h28 = c0964z10.b;
                                c0321h12.k(tu8.i(c0964z10.a));
                                c0321h12.j(c0321h28.a);
                                c0321h12.i(0, c0321h28.a, (byte[]) c0321h28.b);
                                c0964z10 = c0964z10.c;
                                str17 = str17;
                            }
                        }
                    }
                    String str27 = str17;
                    vl2 = (Vl) vl2.mv;
                    str5 = str6;
                    str4 = str8;
                    str12 = str9;
                    str20 = str10;
                    z4 = z;
                    str17 = str27;
                    z5 = z2;
                    tu4 = tu2;
                    str19 = str11;
                }
                Tu tu9 = tu4;
                c0321h12.k(i29);
                if (this.m != null) {
                    tu = tu9;
                    c0321h12.k(tu.i(AttInnerClasses.ATTRIBUTE_NAME));
                    c0321h12.j(this.m.a + 2);
                    c0321h12.k(this.l);
                    C0321h5 c0321h29 = this.m;
                    c0321h12.i(0, c0321h29.a, (byte[]) c0321h29.b);
                } else {
                    tu = tu9;
                }
                if (this.n != 0) {
                    c0321h12.k(tu.i(AttEnclosingMethod.ATTRIBUTE_NAME));
                    c0321h12.j(4);
                    c0321h12.k(this.n);
                    c0321h12.k(this.o);
                }
                if ((this.c & 4096) != 0 && (this.a & 65535) < 49) {
                    c0321h12.k(tu.i(AttSynthetic.ATTRIBUTE_NAME));
                    c0321h12.j(0);
                }
                if (this.p != 0) {
                    c0321h12.k(tu.i(AttSignature.ATTRIBUTE_NAME));
                    i6 = 2;
                    c0321h12.j(2);
                    c0321h12.k(this.p);
                } else {
                    i6 = 2;
                }
                if (this.q != 0) {
                    c0321h12.k(tu.i(AttSourceFile.ATTRIBUTE_NAME));
                    c0321h12.j(i6);
                    c0321h12.k(this.q);
                }
                C0321h5 c0321h30 = this.r;
                if (c0321h30 != null) {
                    int i56 = c0321h30.a;
                    c0321h12.k(tu.i(AttSourceDebugExtension.ATTRIBUTE_NAME));
                    c0321h12.j(i56);
                    i7 = 0;
                    c0321h12.i(0, i56, (byte[]) this.r.b);
                } else {
                    i7 = 0;
                }
                if ((this.c & 131072) != 0) {
                    c0321h12.k(tu.i(AttDeprecated.ATTRIBUTE_NAME));
                    c0321h12.j(i7);
                }
                B1.j(this.b, this.s, this.t, this.u, this.v, c0321h12);
                if (tu.j != null) {
                    c0321h12.k(tu.i("BootstrapMethods"));
                    c0321h12.j(tu.j.a + 2);
                    c0321h12.k(tu.i);
                    C0321h5 c0321h31 = tu.j;
                    c0321h12.i(0, c0321h31.a, (byte[]) c0321h31.b);
                }
                C0624pm c0624pm2 = this.w;
                if (c0624pm2 != null) {
                    C0321h5 c0321h32 = c0624pm2.f;
                    int i57 = c0321h32.a + 16;
                    C0321h5 c0321h33 = c0624pm2.h;
                    int i58 = i57 + c0321h33.a;
                    C0321h5 c0321h34 = c0624pm2.j;
                    int i59 = i58 + c0321h34.a;
                    C0321h5 c0321h35 = c0624pm2.l;
                    int i60 = i59 + c0321h35.a;
                    C0321h5 c0321h36 = c0624pm2.n;
                    int i61 = i60 + c0321h36.a;
                    Tu tu10 = c0624pm2.a;
                    c0321h12.k(tu10.i("Module"));
                    c0321h12.j(i61);
                    c0321h12.k(c0624pm2.b);
                    c0321h12.k(c0624pm2.c);
                    c0321h12.k(c0624pm2.d);
                    c0321h12.k(c0624pm2.e);
                    c0321h12.i(0, c0321h32.a, (byte[]) c0321h32.b);
                    c0321h12.k(c0624pm2.g);
                    c0321h12.i(0, c0321h33.a, (byte[]) c0321h33.b);
                    c0321h12.k(c0624pm2.i);
                    c0321h12.i(0, c0321h34.a, (byte[]) c0321h34.b);
                    c0321h12.k(c0624pm2.k);
                    c0321h12.i(0, c0321h35.a, (byte[]) c0321h35.b);
                    c0321h12.k(c0624pm2.m);
                    c0321h12.i(0, c0321h36.a, (byte[]) c0321h36.b);
                    if (c0624pm2.o > 0) {
                        c0321h12.k(tu10.i(str3));
                        C0321h5 c0321h37 = c0624pm2.p;
                        c0321h12.j(c0321h37.a + 2);
                        c0321h12.k(c0624pm2.o);
                        c0321h12.i(0, c0321h37.a, (byte[]) c0321h37.b);
                    }
                    if (c0624pm2.q > 0) {
                        c0321h12.k(tu10.i("ModuleMainClass"));
                        c0321h12.j(2);
                        c0321h12.k(c0624pm2.q);
                    }
                }
                if (this.x != 0) {
                    c0321h12.k(tu.i("NestHost"));
                    c0321h12.j(2);
                    c0321h12.k(this.x);
                }
                if (this.z != null) {
                    c0321h12.k(tu.i("NestMembers"));
                    c0321h12.j(this.z.a + 2);
                    c0321h12.k(this.y);
                    C0321h5 c0321h38 = this.z;
                    c0321h12.i(0, c0321h38.a, (byte[]) c0321h38.b);
                }
                if (this.B != null) {
                    c0321h12.k(tu.i("PermittedSubclasses"));
                    c0321h12.j(this.B.a + 2);
                    c0321h12.k(this.A);
                    C0321h5 c0321h39 = this.B;
                    c0321h12.i(0, c0321h39.a, (byte[]) c0321h39.b);
                }
                if ((this.c & 65536) != 0 || this.C != null) {
                    c0321h12.k(tu.i("Record"));
                    c0321h12.j(i40 + 2);
                    c0321h12.k(i41);
                    for (C0843vq c0843vq2 = this.C; c0843vq2 != null; c0843vq2 = (C0843vq) c0843vq2.a) {
                        c0321h12.k(c0843vq2.c);
                        c0321h12.k(c0843vq2.d);
                        int i62 = c0843vq2.e;
                        int i63 = i62 != 0 ? 1 : 0;
                        if (c0843vq2.f != null) {
                            i63++;
                        }
                        if (c0843vq2.g != null) {
                            i63++;
                        }
                        if (c0843vq2.h != null) {
                            i63++;
                        }
                        if (c0843vq2.i != null) {
                            i63++;
                        }
                        C0964z3 c0964z11 = c0843vq2.j;
                        if (c0964z11 != null) {
                            int i64 = 0;
                            while (c0964z11 != null) {
                                i64++;
                                c0964z11 = c0964z11.c;
                            }
                            i63 += i64;
                        }
                        c0321h12.k(i63);
                        Tu tu11 = c0843vq2.b;
                        C0964z3.b(tu11, 0, i62, c0321h12);
                        B1.j(c0843vq2.b, c0843vq2.f, c0843vq2.g, c0843vq2.h, c0843vq2.i, c0321h12);
                        C0964z3 c0964z12 = c0843vq2.j;
                        if (c0964z12 != null) {
                            C0068a9 c0068a12 = tu11.a;
                            while (c0964z12 != null) {
                                C0321h5 c0321h40 = c0964z12.b;
                                if (c0321h40 == null) {
                                    c0964z12.b = c0321h40;
                                }
                                C0321h5 c0321h41 = c0964z12.b;
                                c0321h12.k(tu11.i(c0964z12.a));
                                c0321h12.j(c0321h41.a);
                                c0321h12.i(0, c0321h41.a, (byte[]) c0321h41.b);
                                c0964z12 = c0964z12.c;
                            }
                        }
                    }
                }
                C0964z3 c0964z13 = this.E;
                if (c0964z13 != null) {
                    while (c0964z13 != null) {
                        C0321h5 c0321h42 = c0964z13.b;
                        if (c0321h42 == null) {
                            c0964z13.b = c0321h42;
                        }
                        C0321h5 c0321h43 = c0964z13.b;
                        c0321h12.k(tu.i(c0964z13.a));
                        c0321h12.j(c0321h43.a);
                        c0321h12.i(0, c0321h43.a, (byte[]) c0321h43.b);
                        c0964z13 = c0964z13.c;
                    }
                }
                return z4 ? a((byte[]) c0321h12.b, z5) : (byte[]) c0321h12.b;
            }
            int i65 = i19 + 1;
            if (vl.X != 0) {
                i13 = vl.Y + 6;
                i12 = i15;
                i11 = i65;
            } else {
                C0321h5 c0321h44 = vl.i;
                i11 = i65;
                int i66 = c0321h44.a;
                Tu tu12 = vl.a;
                i12 = i15;
                if (i66 <= 0) {
                    iE2 = 8;
                } else {
                    if (i66 > 65535) {
                        throw new Tl(tu12.d, vl.d, vl.f);
                    }
                    tu12.i(AttCode.ATTRIBUTE_NAME);
                    int i67 = c0321h44.a + 16;
                    int i68 = 0;
                    for (Eg eg4 = vl.j; eg4 != null; eg4 = eg4.f) {
                        i68++;
                    }
                    int iE3 = (i68 * 8) + 2 + i67 + 8;
                    if (vl.s != null) {
                        tu12.i(tu12.c >= 50 ? "StackMapTable" : "StackMap");
                        iE3 += vl.s.a + 8;
                    }
                    if (vl.m != null) {
                        tu12.i(AttLineNumberTable.ATTRIBUTE_NAME);
                        iE3 += vl.m.a + 8;
                    }
                    if (vl.o != null) {
                        tu12.i(AttLocalVariableTable.ATTRIBUTE_NAME);
                        iE3 += vl.o.a + 8;
                    }
                    if (vl.q != null) {
                        tu12.i(AttLocalVariableTypeTable.ATTRIBUTE_NAME);
                        iE3 += vl.q.a + 8;
                    }
                    B1 b9 = vl.t;
                    if (b9 != null) {
                        iE3 += b9.e("RuntimeVisibleTypeAnnotations");
                    }
                    B1 b10 = vl.u;
                    iE2 = b10 != null ? b10.e("RuntimeInvisibleTypeAnnotations") + iE3 : iE3;
                }
                int i69 = vl.v;
                if (i69 > 0) {
                    tu12.i(AttExceptions.ATTRIBUTE_NAME);
                    iE2 += (i69 * 2) + 8;
                }
                int iD3 = B1.d(vl.y, vl.z, vl.E, vl.F) + C0964z3.a(tu12, vl.b, vl.x) + iE2;
                B1[] b1Arr3 = vl.B;
                if (b1Arr3 != null) {
                    int length4 = vl.A;
                    if (length4 == 0) {
                        length4 = b1Arr3.length;
                    }
                    iD3 += B1.f(AttRuntimeVisibleParameterAnnotations.ATTRIBUTE_NAME, b1Arr3, length4);
                }
                B1[] b1Arr4 = vl.D;
                if (b1Arr4 != null) {
                    int length5 = vl.C;
                    if (length5 == 0) {
                        length5 = b1Arr4.length;
                    }
                    iD3 += B1.f(AttRuntimeInvisibleParameterAnnotations.ATTRIBUTE_NAME, b1Arr4, length5);
                }
                if (vl.G != null) {
                    tu12.i(AttAnnotationDefault.ATTRIBUTE_NAME);
                    iD3 += vl.G.a + 6;
                }
                if (vl.I != null) {
                    tu12.i("MethodParameters");
                    iD3 += vl.I.a + 7;
                }
                C0964z3 c0964z14 = vl.J;
                if (c0964z14 != null) {
                    C0068a9 c0068a13 = tu12.a;
                    int i70 = 0;
                    while (c0964z14 != null) {
                        tu12.i(c0964z14.a);
                        C0321h5 c0321h45 = c0964z14.b;
                        if (c0321h45 == null) {
                            c0964z14.b = c0321h45;
                        }
                        i70 += c0964z14.b.a + 6;
                        c0964z14 = c0964z14.c;
                    }
                    i13 = i70 + iD3;
                } else {
                    i13 = iD3;
                }
            }
            i15 = i12 + i13;
            vl = (Vl) vl.mv;
            c0068a9 = this;
            str = str18;
            i16 = i20;
            i19 = i11;
        }
    }

    @Override // defpackage.Z8
    public final void visit(int i, int i2, String str, String str2, String str3, String[] strArr) {
        this.a = i;
        this.c = i2;
        int i3 = i & 65535;
        Tu tu = this.b;
        tu.c = i3;
        tu.d = str;
        this.d = tu.j(7, str).a;
        if (str2 != null) {
            this.p = tu.i(str2);
        }
        this.e = str3 == null ? 0 : tu.j(7, str3).a;
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            this.f = length;
            this.g = new int[length];
            for (int i4 = 0; i4 < this.f; i4++) {
                this.g[i4] = tu.j(7, strArr[i4]).a;
            }
        }
        if (this.F != 1 || i3 < 51) {
            return;
        }
        this.F = 2;
    }

    @Override // defpackage.Z8
    public final A1 visitAnnotation(String str, boolean z) {
        Tu tu = this.b;
        if (z) {
            B1 b1H = B1.h(tu, str, this.s);
            this.s = b1H;
            return b1H;
        }
        B1 b1H2 = B1.h(tu, str, this.t);
        this.t = b1H2;
        return b1H2;
    }

    @Override // defpackage.Z8
    public final void visitAttribute(C0964z3 c0964z3) {
        c0964z3.c = this.E;
        this.E = c0964z3;
    }

    @Override // defpackage.Z8
    public final AbstractC0616pe visitField(int i, String str, String str2, String str3, Object obj) {
        C0652qe c0652qe = new C0652qe(this.b, i, str, str2, str3, obj);
        if (this.h == null) {
            this.h = c0652qe;
        } else {
            this.i.a = c0652qe;
        }
        this.i = c0652qe;
        return c0652qe;
    }

    @Override // defpackage.Z8
    public final void visitInnerClass(String str, String str2, String str3, int i) {
        if (this.m == null) {
            this.m = new C0321h5();
        }
        Tu tu = this.b;
        Tu.a aVarJ = tu.j(7, str);
        if (aVarJ.g == 0) {
            this.l++;
            this.m.k(aVarJ.a);
            this.m.k(str2 == null ? 0 : tu.j(7, str2).a);
            this.m.k(str3 != null ? tu.i(str3) : 0);
            this.m.k(i);
            aVarJ.g = this.l;
        }
    }

    @Override // defpackage.Z8
    public final Ul visitMethod(int i, String str, String str2, String str3, String[] strArr) {
        Vl vl = new Vl(this.b, i, str, str2, str3, strArr, this.F);
        if (this.j == null) {
            this.j = vl;
        } else {
            this.k.mv = vl;
        }
        this.k = vl;
        return vl;
    }

    @Override // defpackage.Z8
    public final AbstractC0588om visitModule(String str, int i, String str2) {
        Tu tu = this.b;
        C0624pm c0624pm = new C0624pm(tu, tu.j(19, str).a, i, str2 == null ? 0 : tu.i(str2));
        this.w = c0624pm;
        return c0624pm;
    }

    @Override // defpackage.Z8
    public final void visitNestHost(String str) {
        this.x = this.b.j(7, str).a;
    }

    @Override // defpackage.Z8
    public final void visitNestMember(String str) {
        if (this.z == null) {
            this.z = new C0321h5();
        }
        this.y++;
        this.z.k(this.b.j(7, str).a);
    }

    @Override // defpackage.Z8
    public final void visitOuterClass(String str, String str2, String str3) {
        Tu tu = this.b;
        this.n = tu.j(7, str).a;
        if (str2 == null || str3 == null) {
            return;
        }
        this.o = tu.h(str2, str3);
    }

    @Override // defpackage.Z8
    public final void visitPermittedSubclass(String str) {
        if (this.B == null) {
            this.B = new C0321h5();
        }
        this.A++;
        this.B.k(this.b.j(7, str).a);
    }

    @Override // defpackage.Z8
    public final AbstractC0807uq visitRecordComponent(String str, String str2, String str3) {
        C0843vq c0843vq = new C0843vq(this.b, str, str2, str3);
        if (this.C == null) {
            this.C = c0843vq;
        } else {
            this.D.a = c0843vq;
        }
        this.D = c0843vq;
        return c0843vq;
    }

    @Override // defpackage.Z8
    public final void visitSource(String str, String str2) {
        if (str != null) {
            this.q = this.b.i(str);
        }
        if (str2 != null) {
            C0321h5 c0321h5 = new C0321h5();
            c0321h5.b(str2, 0, ReverbSourceControl.DISCONNECT);
            this.r = c0321h5;
        }
    }

    @Override // defpackage.Z8
    public final A1 visitTypeAnnotation(int i, Mw mw, String str, boolean z) {
        Tu tu = this.b;
        if (z) {
            B1 b1G = B1.g(tu, i, mw, str, this.u);
            this.u = b1G;
            return b1G;
        }
        B1 b1G2 = B1.g(tu, i, mw, str, this.v);
        this.v = b1G2;
        return b1G2;
    }

    @Override // defpackage.Z8
    public final void visitEnd() {
    }
}
