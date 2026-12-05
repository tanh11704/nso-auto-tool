package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0390j4 extends Du.b {
    public final C0955yu a;
    public final List<Du.d> b;

    public C0390j4(C0955yu c0955yu, ArrayList arrayList) {
        if (c0955yu == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.a = c0955yu;
        this.b = arrayList;
    }

    @Override // Du.b
    public final List<Du.d> a() {
        return this.b;
    }

    @Override // Du.b
    public final C0955yu b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Du.b)) {
            return false;
        }
        Du.b bVar = (Du.b) obj;
        return this.a.equals(bVar.b()) && this.b.equals(bVar.a());
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "In{surfaceEdge=" + this.a + ", outConfigs=" + this.b + "}";
    }
}
