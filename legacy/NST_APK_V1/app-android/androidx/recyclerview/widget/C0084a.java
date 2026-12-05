package androidx.recyclerview.widget;

import defpackage.C0321h5;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdapterHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0084a implements p.a {
    public final InterfaceC0036a d;
    public final C0321h5 a = new C0321h5(30, 1);
    public final ArrayList<b> b = new ArrayList<>();
    public final ArrayList<b> c = new ArrayList<>();
    public int f = 0;
    public final p e = new p(this);

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdapterHelper.java */
    public interface InterfaceC0036a {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$b */
    /* JADX INFO: compiled from: AdapterHelper.java */
    public static class b {
        public int a;
        public int b;
        public Object c;
        public int d;

        public b(Object obj, int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.d = i3;
            this.c = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i = this.a;
            if (i != bVar.a) {
                return false;
            }
            if (i == 8 && Math.abs(this.d - this.b) == 1 && this.d == bVar.b && this.b == bVar.d) {
                return true;
            }
            if (this.d != bVar.d || this.b != bVar.b) {
                return false;
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.c)) {
                    return false;
                }
            } else if (bVar.c != null) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.d;
        }

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i = this.a;
            if (i == 1) {
                str = "add";
            } else if (i == 2) {
                str = "rm";
            } else if (i != 4) {
                str = i != 8 ? "??" : "mv";
            } else {
                str = "up";
            }
            sb.append(str);
            sb.append(",s:");
            sb.append(this.b);
            sb.append("c:");
            sb.append(this.d);
            sb.append(",p:");
            sb.append(this.c);
            sb.append("]");
            return sb.toString();
        }
    }

    public C0084a(w wVar) {
        this.d = wVar;
    }

    public final boolean a(int i) {
        ArrayList<b> arrayList = this.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = arrayList.get(i2);
            int i3 = bVar.a;
            if (i3 == 8) {
                if (f(bVar.d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = bVar.b;
                int i5 = bVar.d + i4;
                while (i4 < i5) {
                    if (f(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        ArrayList<b> arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((w) this.d).a(arrayList.get(i));
        }
        k(arrayList);
        this.f = 0;
    }

    public final void c() {
        b();
        ArrayList<b> arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            b bVar = arrayList.get(i);
            int i2 = bVar.a;
            InterfaceC0036a interfaceC0036a = this.d;
            if (i2 == 1) {
                w wVar = (w) interfaceC0036a;
                wVar.a(bVar);
                wVar.d(bVar.b, bVar.d);
            } else if (i2 == 2) {
                w wVar2 = (w) interfaceC0036a;
                wVar2.a(bVar);
                int i3 = bVar.b;
                int i4 = bVar.d;
                RecyclerView recyclerView = wVar2.a;
                recyclerView.O(i3, i4, true);
                recyclerView.i0 = true;
                recyclerView.f0.c += i4;
            } else if (i2 == 4) {
                w wVar3 = (w) interfaceC0036a;
                wVar3.a(bVar);
                wVar3.c(bVar.b, bVar.d, bVar.c);
            } else if (i2 == 8) {
                w wVar4 = (w) interfaceC0036a;
                wVar4.a(bVar);
                wVar4.e(bVar.b, bVar.d);
            }
        }
        k(arrayList);
        this.f = 0;
    }

    public final void d(b bVar) {
        int i;
        C0321h5 c0321h5;
        int i2 = bVar.a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iL = l(bVar.b, i2);
        int i3 = bVar.b;
        int i4 = bVar.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i = 1;
        }
        int i5 = 1;
        int i6 = 1;
        while (true) {
            int i7 = bVar.d;
            c0321h5 = this.a;
            if (i5 >= i7) {
                break;
            }
            int iL2 = l((i * i5) + bVar.b, bVar.a);
            int i8 = bVar.a;
            if (i8 == 2 ? iL2 != iL : !(i8 == 4 && iL2 == iL + 1)) {
                b bVarH = h(bVar.c, i8, iL, i6);
                e(bVarH, i3);
                bVarH.c = null;
                c0321h5.l(bVarH);
                if (bVar.a == 4) {
                    i3 += i6;
                }
                iL = iL2;
                i6 = 1;
            } else {
                i6++;
            }
            i5++;
        }
        Object obj = bVar.c;
        bVar.c = null;
        c0321h5.l(bVar);
        if (i6 > 0) {
            b bVarH2 = h(obj, bVar.a, iL, i6);
            e(bVarH2, i3);
            bVarH2.c = null;
            c0321h5.l(bVarH2);
        }
    }

    public final void e(b bVar, int i) {
        w wVar = (w) this.d;
        wVar.a(bVar);
        int i2 = bVar.a;
        if (i2 != 2) {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            wVar.c(i, bVar.d, bVar.c);
        } else {
            int i3 = bVar.d;
            RecyclerView recyclerView = wVar.a;
            recyclerView.O(i, i3, true);
            recyclerView.i0 = true;
            recyclerView.f0.c += i3;
        }
    }

    public final int f(int i, int i2) {
        ArrayList<b> arrayList = this.c;
        int size = arrayList.size();
        while (i2 < size) {
            b bVar = arrayList.get(i2);
            int i3 = bVar.a;
            if (i3 == 8) {
                int i4 = bVar.b;
                if (i4 == i) {
                    i = bVar.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (bVar.d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = bVar.b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = bVar.d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += bVar.d;
                }
            }
            i2++;
        }
        return i;
    }

    public final boolean g() {
        return this.b.size() > 0;
    }

    public final b h(Object obj, int i, int i2, int i3) {
        b bVar = (b) this.a.a();
        if (bVar == null) {
            return new b(obj, i, i2, i3);
        }
        bVar.a = i;
        bVar.b = i2;
        bVar.d = i3;
        bVar.c = obj;
        return bVar;
    }

    public final void i(b bVar) {
        this.c.add(bVar);
        int i = bVar.a;
        InterfaceC0036a interfaceC0036a = this.d;
        if (i == 1) {
            ((w) interfaceC0036a).d(bVar.b, bVar.d);
            return;
        }
        if (i == 2) {
            int i2 = bVar.b;
            int i3 = bVar.d;
            RecyclerView recyclerView = ((w) interfaceC0036a).a;
            recyclerView.O(i2, i3, false);
            recyclerView.i0 = true;
            return;
        }
        if (i == 4) {
            ((w) interfaceC0036a).c(bVar.b, bVar.d, bVar.c);
        } else if (i == 8) {
            ((w) interfaceC0036a).e(bVar.b, bVar.d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0192  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:187:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:77:0x013a  */
    /* JADX WARN: Code duplicated, block: B:78:0x013c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0142  */
    /* JADX WARN: Code duplicated, block: B:83:0x014d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0158  */
    /* JADX WARN: Code duplicated, block: B:89:0x0163  */
    /* JADX WARN: Code duplicated, block: B:90:0x0169  */
    /* JADX WARN: Code duplicated, block: B:91:0x016b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0171  */
    /* JADX WARN: Code duplicated, block: B:96:0x017c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0187  */
    public final void j() {
        int i;
        int i2;
        boolean z;
        byte b2;
        b bVarH;
        int i3;
        int i4;
        int i5;
        b bVarH2;
        boolean z2;
        boolean z3;
        b bVarH3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        ArrayList<b> arrayList = this.b;
        p pVar = this.e;
        pVar.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                i = 8;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (arrayList.get(size).a != 8) {
                    z4 = true;
                } else if (z4) {
                    break;
                }
                size--;
            }
            i2 = 2;
            if (size == -1) {
                break;
            }
            int i14 = size + 1;
            b bVar = arrayList.get(size);
            b bVar2 = arrayList.get(i14);
            int i15 = bVar2.a;
            if (i15 != 1) {
                p.a aVar = pVar.a;
                if (i15 == 2) {
                    int i16 = bVar.b;
                    int i17 = bVar.d;
                    if (i16 < i17) {
                        z2 = bVar2.b == i16 && bVar2.d == i17 - i16;
                        z3 = false;
                    } else {
                        z2 = bVar2.b == i17 + 1 && bVar2.d == i16 - i17;
                        z3 = true;
                    }
                    int i18 = bVar2.b;
                    if (i17 < i18) {
                        bVar2.b = i18 - 1;
                    } else {
                        int i19 = bVar2.d;
                        if (i17 < i18 + i19) {
                            bVar2.d = i19 - 1;
                            bVar.a = 2;
                            bVar.d = 1;
                            if (bVar2.d == 0) {
                                arrayList.remove(i14);
                                C0084a c0084a = (C0084a) aVar;
                                c0084a.getClass();
                                bVar2.c = null;
                                c0084a.a.l(bVar2);
                            }
                        }
                    }
                    int i20 = bVar.b;
                    int i21 = bVar2.b;
                    if (i20 <= i21) {
                        bVar2.b = i21 + 1;
                    } else {
                        int i22 = i21 + bVar2.d;
                        if (i20 < i22) {
                            bVarH3 = ((C0084a) aVar).h(null, 2, i20 + 1, i22 - i20);
                            bVar2.d = bVar.b - bVar2.b;
                        }
                        if (z2) {
                            arrayList.set(size, bVar2);
                            arrayList.remove(i14);
                            C0084a c0084a2 = (C0084a) aVar;
                            c0084a2.getClass();
                            bVar.c = null;
                            c0084a2.a.l(bVar);
                        } else {
                            if (z3) {
                                if (bVarH3 != null) {
                                    i12 = bVar.b;
                                    if (i12 > bVarH3.b) {
                                        bVar.b = i12 - bVarH3.d;
                                    }
                                    i13 = bVar.d;
                                    if (i13 > bVarH3.b) {
                                        bVar.d = i13 - bVarH3.d;
                                    }
                                }
                                i10 = bVar.b;
                                if (i10 > bVar2.b) {
                                    bVar.b = i10 - bVar2.d;
                                }
                                i11 = bVar.d;
                                if (i11 > bVar2.b) {
                                    bVar.d = i11 - bVar2.d;
                                }
                            } else {
                                if (bVarH3 != null) {
                                    i8 = bVar.b;
                                    if (i8 >= bVarH3.b) {
                                        bVar.b = i8 - bVarH3.d;
                                    }
                                    i9 = bVar.d;
                                    if (i9 >= bVarH3.b) {
                                        bVar.d = i9 - bVarH3.d;
                                    }
                                }
                                i6 = bVar.b;
                                if (i6 >= bVar2.b) {
                                    bVar.b = i6 - bVar2.d;
                                }
                                i7 = bVar.d;
                                if (i7 >= bVar2.b) {
                                    bVar.d = i7 - bVar2.d;
                                }
                            }
                            arrayList.set(size, bVar2);
                            if (bVar.b != bVar.d) {
                                arrayList.set(i14, bVar);
                            } else {
                                arrayList.remove(i14);
                            }
                            if (bVarH3 != null) {
                                arrayList.add(size, bVarH3);
                            }
                        }
                    }
                    bVarH3 = null;
                    if (z2) {
                        arrayList.set(size, bVar2);
                        arrayList.remove(i14);
                        C0084a c0084a3 = (C0084a) aVar;
                        c0084a3.getClass();
                        bVar.c = null;
                        c0084a3.a.l(bVar);
                    } else {
                        if (z3) {
                            if (bVarH3 != null) {
                                i12 = bVar.b;
                                if (i12 > bVarH3.b) {
                                    bVar.b = i12 - bVarH3.d;
                                }
                                i13 = bVar.d;
                                if (i13 > bVarH3.b) {
                                    bVar.d = i13 - bVarH3.d;
                                }
                            }
                            i10 = bVar.b;
                            if (i10 > bVar2.b) {
                                bVar.b = i10 - bVar2.d;
                            }
                            i11 = bVar.d;
                            if (i11 > bVar2.b) {
                                bVar.d = i11 - bVar2.d;
                            }
                        } else {
                            if (bVarH3 != null) {
                                i8 = bVar.b;
                                if (i8 >= bVarH3.b) {
                                    bVar.b = i8 - bVarH3.d;
                                }
                                i9 = bVar.d;
                                if (i9 >= bVarH3.b) {
                                    bVar.d = i9 - bVarH3.d;
                                }
                            }
                            i6 = bVar.b;
                            if (i6 >= bVar2.b) {
                                bVar.b = i6 - bVar2.d;
                            }
                            i7 = bVar.d;
                            if (i7 >= bVar2.b) {
                                bVar.d = i7 - bVar2.d;
                            }
                        }
                        arrayList.set(size, bVar2);
                        if (bVar.b != bVar.d) {
                            arrayList.set(i14, bVar);
                        } else {
                            arrayList.remove(i14);
                        }
                        if (bVarH3 != null) {
                            arrayList.add(size, bVarH3);
                        }
                    }
                } else if (i15 == 4) {
                    int i23 = bVar.d;
                    int i24 = bVar2.b;
                    if (i23 < i24) {
                        bVar2.b = i24 - 1;
                    } else {
                        int i25 = bVar2.d;
                        if (i23 < i24 + i25) {
                            bVar2.d = i25 - 1;
                            bVarH = ((C0084a) aVar).h(bVar2.c, 4, bVar.b, 1);
                        }
                        i3 = bVar.b;
                        i4 = bVar2.b;
                        if (i3 <= i4) {
                            bVar2.b = i4 + 1;
                        } else {
                            i5 = i4 + bVar2.d;
                            if (i3 < i5) {
                                int i26 = i5 - i3;
                                bVarH2 = ((C0084a) aVar).h(bVar2.c, 4, i3 + 1, i26);
                                bVar2.d -= i26;
                            }
                            arrayList.set(i14, bVar);
                            if (bVar2.d > 0) {
                                arrayList.set(size, bVar2);
                            } else {
                                arrayList.remove(size);
                                C0084a c0084a4 = (C0084a) aVar;
                                c0084a4.getClass();
                                bVar2.c = null;
                                c0084a4.a.l(bVar2);
                            }
                            if (bVarH != null) {
                                arrayList.add(size, bVarH);
                            }
                            if (bVarH2 != null) {
                                arrayList.add(size, bVarH2);
                            }
                        }
                        bVarH2 = null;
                        arrayList.set(i14, bVar);
                        if (bVar2.d > 0) {
                            arrayList.set(size, bVar2);
                        } else {
                            arrayList.remove(size);
                            C0084a c0084a5 = (C0084a) aVar;
                            c0084a5.getClass();
                            bVar2.c = null;
                            c0084a5.a.l(bVar2);
                        }
                        if (bVarH != null) {
                            arrayList.add(size, bVarH);
                        }
                        if (bVarH2 != null) {
                            arrayList.add(size, bVarH2);
                        }
                    }
                    bVarH = null;
                    i3 = bVar.b;
                    i4 = bVar2.b;
                    if (i3 <= i4) {
                        bVar2.b = i4 + 1;
                    } else {
                        i5 = i4 + bVar2.d;
                        if (i3 < i5) {
                            int i27 = i5 - i3;
                            bVarH2 = ((C0084a) aVar).h(bVar2.c, 4, i3 + 1, i27);
                            bVar2.d -= i27;
                        }
                        arrayList.set(i14, bVar);
                        if (bVar2.d > 0) {
                            arrayList.set(size, bVar2);
                        } else {
                            arrayList.remove(size);
                            C0084a c0084a6 = (C0084a) aVar;
                            c0084a6.getClass();
                            bVar2.c = null;
                            c0084a6.a.l(bVar2);
                        }
                        if (bVarH != null) {
                            arrayList.add(size, bVarH);
                        }
                        if (bVarH2 != null) {
                            arrayList.add(size, bVarH2);
                        }
                    }
                    bVarH2 = null;
                    arrayList.set(i14, bVar);
                    if (bVar2.d > 0) {
                        arrayList.set(size, bVar2);
                    } else {
                        arrayList.remove(size);
                        C0084a c0084a7 = (C0084a) aVar;
                        c0084a7.getClass();
                        bVar2.c = null;
                        c0084a7.a.l(bVar2);
                    }
                    if (bVarH != null) {
                        arrayList.add(size, bVarH);
                    }
                    if (bVarH2 != null) {
                        arrayList.add(size, bVarH2);
                    }
                }
            } else {
                int i28 = bVar.d;
                int i29 = bVar2.b;
                int i30 = i28 < i29 ? -1 : 0;
                int i31 = bVar.b;
                if (i31 < i29) {
                    i30++;
                }
                if (i29 <= i31) {
                    bVar.b = i31 + bVar2.d;
                }
                int i32 = bVar2.b;
                if (i32 <= i28) {
                    bVar.d = i28 + bVar2.d;
                }
                bVar2.b = i32 + i30;
                arrayList.set(size, bVar2);
                arrayList.set(i14, bVar);
            }
        }
        int size2 = arrayList.size();
        int i33 = 0;
        while (i33 < size2) {
            b bVarH4 = arrayList.get(i33);
            int i34 = bVarH4.a;
            if (i34 != 1) {
                C0321h5 c0321h5 = this.a;
                InterfaceC0036a interfaceC0036a = this.d;
                if (i34 == i2) {
                    int i35 = bVarH4.b;
                    int i36 = bVarH4.d + i35;
                    int i37 = i35;
                    int i38 = 0;
                    byte b3 = -1;
                    while (i37 < i36) {
                        if (((w) interfaceC0036a).b(i37) != null || a(i37)) {
                            if (b3 == 0) {
                                d(h(null, 2, i35, i38));
                                z = true;
                            } else {
                                z = false;
                            }
                            b2 = 1;
                        } else {
                            if (b3 == 1) {
                                i(h(null, 2, i35, i38));
                                z = true;
                            } else {
                                z = false;
                            }
                            b2 = 0;
                        }
                        if (z) {
                            i37 -= i38;
                            i36 -= i38;
                            i38 = 1;
                        } else {
                            i38++;
                        }
                        i37++;
                        b3 = b2;
                    }
                    if (i38 != bVarH4.d) {
                        bVarH4.c = null;
                        c0321h5.l(bVarH4);
                        bVarH4 = h(null, 2, i35, i38);
                    }
                    if (b3 == 0) {
                        d(bVarH4);
                    } else {
                        i(bVarH4);
                    }
                } else if (i34 == 4) {
                    int i39 = bVarH4.b;
                    int i40 = bVarH4.d + i39;
                    int i41 = i39;
                    int i42 = 0;
                    byte b4 = -1;
                    while (i39 < i40) {
                        if (((w) interfaceC0036a).b(i39) != null || a(i39)) {
                            if (b4 == 0) {
                                d(h(bVarH4.c, 4, i41, i42));
                                i41 = i39;
                                i42 = 0;
                            }
                            b4 = 1;
                        } else {
                            if (b4 == 1) {
                                i(h(bVarH4.c, 4, i41, i42));
                                i41 = i39;
                                i42 = 0;
                            }
                            b4 = 0;
                        }
                        i42++;
                        i39++;
                    }
                    if (i42 != bVarH4.d) {
                        Object obj = bVarH4.c;
                        bVarH4.c = null;
                        c0321h5.l(bVarH4);
                        bVarH4 = h(obj, 4, i41, i42);
                    }
                    if (b4 == 0) {
                        d(bVarH4);
                    } else {
                        i(bVarH4);
                    }
                } else if (i34 == i) {
                    i(bVarH4);
                }
            } else {
                i(bVarH4);
            }
            i33++;
            i = 8;
            i2 = 2;
        }
        arrayList.clear();
    }

    public final void k(List<b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            b bVar = list.get(i);
            bVar.c = null;
            this.a.l(bVar);
        }
        list.clear();
    }

    public final int l(int i, int i2) {
        int i3;
        int i4;
        ArrayList<b> arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            b bVar = arrayList.get(size);
            int i5 = bVar.a;
            if (i5 == 8) {
                int i6 = bVar.b;
                int i7 = bVar.d;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            bVar.b = i6 + 1;
                            bVar.d = i7 + 1;
                        } else if (i2 == 2) {
                            bVar.b = i6 - 1;
                            bVar.d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        bVar.d = i7 + 1;
                    } else if (i2 == 2) {
                        bVar.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        bVar.b = i6 + 1;
                    } else if (i2 == 2) {
                        bVar.b = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = bVar.b;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= bVar.d;
                    } else if (i5 == 2) {
                        i += bVar.d;
                    }
                } else if (i2 == 1) {
                    bVar.b = i8 + 1;
                } else if (i2 == 2) {
                    bVar.b = i8 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            b bVar2 = arrayList.get(size2);
            int i9 = bVar2.a;
            C0321h5 c0321h5 = this.a;
            if (i9 == 8) {
                int i10 = bVar2.d;
                if (i10 == bVar2.b || i10 < 0) {
                    arrayList.remove(size2);
                    bVar2.c = null;
                    c0321h5.l(bVar2);
                }
            } else if (bVar2.d <= 0) {
                arrayList.remove(size2);
                bVar2.c = null;
                c0321h5.l(bVar2);
            }
        }
        return i;
    }
}
