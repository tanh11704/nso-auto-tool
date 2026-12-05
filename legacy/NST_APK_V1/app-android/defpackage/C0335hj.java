package defpackage;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;

/* JADX INFO: renamed from: hj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JsonTreeWriter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0335hj extends C0370ij {
    public static final a q = new a();
    public static final C0192dj r = new C0192dj("closed");
    public final ArrayList n;
    public String o;
    public Zi p;

    /* JADX INFO: renamed from: hj$a */
    /* JADX INFO: compiled from: JsonTreeWriter.java */
    public class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public C0335hj() {
        super(q);
        this.n = new ArrayList();
        this.p = C0121bj.b;
    }

    @Override // defpackage.C0370ij
    public final C0370ij E() {
        S(C0121bj.b);
        return this;
    }

    @Override // defpackage.C0370ij
    public final void K(long j) {
        S(new C0192dj(Long.valueOf(j)));
    }

    @Override // defpackage.C0370ij
    public final void L(Boolean bool) {
        if (bool == null) {
            S(C0121bj.b);
        } else {
            S(new C0192dj(bool));
        }
    }

    @Override // defpackage.C0370ij
    public final void M(Number number) {
        if (number == null) {
            S(C0121bj.b);
            return;
        }
        if (!this.g) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        S(new C0192dj(number));
    }

    @Override // defpackage.C0370ij
    public final void N(String str) {
        if (str == null) {
            S(C0121bj.b);
        } else {
            S(new C0192dj(str));
        }
    }

    @Override // defpackage.C0370ij
    public final void O(boolean z) {
        S(new C0192dj(Boolean.valueOf(z)));
    }

    public final Zi Q() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return this.p;
        }
        throw new IllegalStateException("Expected one JSON element but was " + arrayList);
    }

    public final Zi R() {
        return (Zi) V0.n(this.n, 1);
    }

    public final void S(Zi zi) {
        if (this.o != null) {
            zi.getClass();
            if (!(zi instanceof C0121bj) || this.j) {
                C0156cj c0156cj = (C0156cj) R();
                c0156cj.b.put(this.o, zi);
            }
            this.o = null;
            return;
        }
        if (this.n.isEmpty()) {
            this.p = zi;
            return;
        }
        Zi ziR = R();
        if (!(ziR instanceof Xi)) {
            throw new IllegalStateException();
        }
        Xi xi = (Xi) ziR;
        if (zi == null) {
            xi.getClass();
            zi = C0121bj.b;
        }
        xi.b.add(zi);
    }

    @Override // defpackage.C0370ij, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList.add(r);
    }

    @Override // defpackage.C0370ij
    public final void o() {
        Xi xi = new Xi();
        S(xi);
        this.n.add(xi);
    }

    @Override // defpackage.C0370ij
    public final void q() {
        C0156cj c0156cj = new C0156cj();
        S(c0156cj);
        this.n.add(c0156cj);
    }

    @Override // defpackage.C0370ij
    public final void u() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty() || this.o != null) {
            throw new IllegalStateException();
        }
        if (!(R() instanceof Xi)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // defpackage.C0370ij
    public final void v() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty() || this.o != null) {
            throw new IllegalStateException();
        }
        if (!(R() instanceof C0156cj)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // defpackage.C0370ij
    public final C0370ij x(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.n.isEmpty() || this.o != null) {
            throw new IllegalStateException();
        }
        if (!(R() instanceof C0156cj)) {
            throw new IllegalStateException();
        }
        this.o = str;
        return this;
    }

    @Override // defpackage.C0370ij, java.io.Flushable
    public final void flush() {
    }
}
