package defpackage;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: renamed from: a4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0063a4 extends AbstractC0375io {
    public final Surface a;
    public final Size b;
    public final int c;

    public C0063a4(Surface surface, Size size, int i) {
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.a = surface;
        this.b = size;
        this.c = i;
    }

    @Override // defpackage.AbstractC0375io
    public final int a() {
        return this.c;
    }

    @Override // defpackage.AbstractC0375io
    public final Size b() {
        return this.b;
    }

    @Override // defpackage.AbstractC0375io
    public final Surface c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0375io)) {
            return false;
        }
        AbstractC0375io abstractC0375io = (AbstractC0375io) obj;
        return this.a.equals(abstractC0375io.c()) && this.b.equals(abstractC0375io.b()) && this.c == abstractC0375io.a();
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputSurface{surface=");
        sb.append(this.a);
        sb.append(", size=");
        sb.append(this.b);
        sb.append(", imageFormat=");
        return P5.m(sb, this.c, "}");
    }
}
