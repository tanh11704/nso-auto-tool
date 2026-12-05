package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: renamed from: y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0928y3 {
    public abstract List<InterfaceC0563nx.b> a();

    public abstract Nc b();

    public abstract int c();

    public abstract W9 d();

    public abstract Size e();

    public abstract AbstractC0811uu f();

    public abstract Range<Integer> g();

    public final C0248f4 h(C0322h6 c0322h6) {
        Size sizeE = e();
        Range<Integer> range = Lt.a;
        if (sizeE == null) {
            throw new NullPointerException("Null resolution");
        }
        Range<Integer> rangeG = Lt.a;
        if (rangeG == null) {
            throw new NullPointerException("Null expectedFrameRateRange");
        }
        Nc ncB = b();
        if (ncB == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        if (g() == null || (rangeG = g()) != null) {
            return new C0248f4(sizeE, ncB, rangeG, c0322h6);
        }
        throw new NullPointerException("Null expectedFrameRateRange");
    }
}
