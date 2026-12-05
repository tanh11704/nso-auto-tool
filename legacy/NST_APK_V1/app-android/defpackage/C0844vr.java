package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: vr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RunGroup.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0844vr {
    public final Ky a;
    public final ArrayList<Ky> b = new ArrayList<>();

    public C0844vr(Ky ky) {
        this.a = null;
        this.a = ky;
    }

    public static long a(Sb sb, long j) {
        Ky ky = sb.d;
        if (ky instanceof Rg) {
            return j;
        }
        ArrayList arrayList = sb.k;
        int size = arrayList.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            Qb qb = (Qb) arrayList.get(i);
            if (qb instanceof Sb) {
                Sb sb2 = (Sb) qb;
                if (sb2.d != ky) {
                    jMin = Math.min(jMin, a(sb2, ((long) sb2.f) + j));
                }
            }
        }
        if (sb != ky.i) {
            return jMin;
        }
        long j2 = ky.j();
        Sb sb3 = ky.h;
        long j3 = j - j2;
        return Math.min(Math.min(jMin, a(sb3, j3)), j3 - ((long) sb3.f));
    }

    public static long b(Sb sb, long j) {
        Ky ky = sb.d;
        if (ky instanceof Rg) {
            return j;
        }
        ArrayList arrayList = sb.k;
        int size = arrayList.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            Qb qb = (Qb) arrayList.get(i);
            if (qb instanceof Sb) {
                Sb sb2 = (Sb) qb;
                if (sb2.d != ky) {
                    jMax = Math.max(jMax, b(sb2, ((long) sb2.f) + j));
                }
            }
        }
        if (sb != ky.h) {
            return jMax;
        }
        long j2 = ky.j();
        Sb sb3 = ky.i;
        long j3 = j + j2;
        return Math.max(Math.max(jMax, b(sb3, j3)), j3 - ((long) sb3.f));
    }
}
