package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: ej, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0227ej implements Closeable {
    public final Reader b;
    public long j;
    public int k;
    public String l;
    public int[] m;
    public String[] o;
    public int[] p;
    public boolean c = false;
    public final char[] d = new char[1024];
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public int n = 1;

    /* JADX INFO: renamed from: ej$a */
    /* JADX INFO: compiled from: JsonReader.java */
    public class a extends AbstractC0713s4 {
        public final void o(C0227ej c0227ej) throws IOException {
            if (c0227ej instanceof C0299gj) {
                C0299gj c0299gj = (C0299gj) c0227ej;
                c0299gj.d0(5);
                Map.Entry entry = (Map.Entry) ((Iterator) c0299gj.g0()).next();
                c0299gj.i0(entry.getValue());
                c0299gj.i0(new C0192dj((String) entry.getKey()));
                return;
            }
            int iT = c0227ej.i;
            if (iT == 0) {
                iT = c0227ej.t();
            }
            if (iT == 13) {
                c0227ej.i = 9;
                return;
            }
            if (iT == 12) {
                c0227ej.i = 8;
            } else {
                if (iT == 14) {
                    c0227ej.i = 10;
                    return;
                }
                throw new IllegalStateException("Expected a name but was " + P5.t(c0227ej.W()) + c0227ej.L());
            }
        }
    }

    static {
        AbstractC0713s4.b = new a();
    }

    public C0227ej(Reader reader) {
        int[] iArr = new int[32];
        this.m = iArr;
        iArr[0] = 6;
        this.o = new String[32];
        this.p = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.b = reader;
    }

    public String D() {
        return E(false);
    }

    public final String E(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.n;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.m[i];
            if (i3 == 1 || i3 == 2) {
                int i4 = this.p[i];
                if (z && i4 > 0 && i == i2 - 1) {
                    i4--;
                }
                sb.append('[');
                sb.append(i4);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.o[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    public String G() {
        return E(true);
    }

    public boolean J() throws IOException {
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        return (iT == 2 || iT == 4 || iT == 17) ? false : true;
    }

    public final boolean K(char c) throws Fk {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        q();
        return false;
    }

    final String L() {
        return " at line " + (this.g + 1) + " column " + ((this.e - this.h) + 1) + " path " + D();
    }

    public boolean M() {
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 5) {
            this.i = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iT != 6) {
            throw new IllegalStateException("Expected a boolean but was " + P5.t(W()) + L());
        }
        this.i = 0;
        int[] iArr2 = this.p;
        int i2 = this.n - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public double N() throws IOException {
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 15) {
            this.i = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iT == 16) {
            this.l = new String(this.d, this.e, this.k);
            this.e += this.k;
        } else if (iT == 8 || iT == 9) {
            this.l = T(iT == 8 ? '\'' : '\"');
        } else if (iT == 10) {
            this.l = V();
        } else if (iT != 11) {
            throw new IllegalStateException("Expected a double but was " + P5.t(W()) + L());
        }
        this.i = 11;
        double d = Double.parseDouble(this.l);
        if (!this.c && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new Fk("JSON forbids NaN and infinities: " + d + L());
        }
        this.l = null;
        this.i = 0;
        int[] iArr2 = this.p;
        int i2 = this.n - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public int O() {
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 15) {
            long j = this.j;
            int i = (int) j;
            if (j != i) {
                throw new NumberFormatException("Expected an int but was " + this.j + L());
            }
            this.i = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iT == 16) {
            this.l = new String(this.d, this.e, this.k);
            this.e += this.k;
        } else {
            if (iT != 8 && iT != 9 && iT != 10) {
                throw new IllegalStateException("Expected an int but was " + P5.t(W()) + L());
            }
            if (iT == 10) {
                this.l = V();
            } else {
                this.l = T(iT == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.l);
                this.i = 0;
                int[] iArr2 = this.p;
                int i4 = this.n - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.i = 11;
        double d = Double.parseDouble(this.l);
        int i5 = (int) d;
        if (i5 != d) {
            throw new NumberFormatException("Expected an int but was " + this.l + L());
        }
        this.l = null;
        this.i = 0;
        int[] iArr3 = this.p;
        int i6 = this.n - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public long P() throws IOException {
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 15) {
            this.i = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iT == 16) {
            this.l = new String(this.d, this.e, this.k);
            this.e += this.k;
        } else {
            if (iT != 8 && iT != 9 && iT != 10) {
                throw new IllegalStateException("Expected a long but was " + P5.t(W()) + L());
            }
            if (iT == 10) {
                this.l = V();
            } else {
                this.l = T(iT == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.l);
                this.i = 0;
                int[] iArr2 = this.p;
                int i2 = this.n - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.i = 11;
        double d = Double.parseDouble(this.l);
        long j2 = (long) d;
        if (j2 != d) {
            throw new NumberFormatException("Expected a long but was " + this.l + L());
        }
        this.l = null;
        this.i = 0;
        int[] iArr3 = this.p;
        int i3 = this.n - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public String Q() {
        String strT;
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 14) {
            strT = V();
        } else if (iT == 12) {
            strT = T('\'');
        } else {
            if (iT != 13) {
                throw new IllegalStateException("Expected a name but was " + P5.t(W()) + L());
            }
            strT = T('\"');
        }
        this.i = 0;
        this.o[this.n - 1] = strT;
        return strT;
    }

    public final int R(boolean z) throws IOException {
        int i = this.e;
        int i2 = this.f;
        while (true) {
            if (i == i2) {
                this.e = i;
                if (!x(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + L());
                }
                i = this.e;
                i2 = this.f;
            }
            int i3 = i + 1;
            char[] cArr = this.d;
            char c = cArr[i];
            if (c == '\n') {
                this.g++;
                this.h = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.e = i3;
                    if (i3 == i2) {
                        this.e = i;
                        boolean zX = x(2);
                        this.e++;
                        if (!zX) {
                            return c;
                        }
                    }
                    q();
                    int i4 = this.e;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.e = i4 + 1;
                        while (true) {
                            if (this.e + 2 > this.f && !x(2)) {
                                c0("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.e;
                            if (cArr[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= 2) {
                                        i = this.e + 2;
                                        i2 = this.f;
                                        break;
                                    }
                                    if (cArr[this.e + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.g++;
                                this.h = i5 + 1;
                            }
                            this.e++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.e = i4 + 1;
                        a0();
                        i = this.e;
                        i2 = this.f;
                    }
                } else {
                    if (c != '#') {
                        this.e = i3;
                        return c;
                    }
                    this.e = i3;
                    q();
                    a0();
                    i = this.e;
                    i2 = this.f;
                }
            }
            i = i3;
        }
    }

    public void S() {
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        if (iT != 7) {
            throw new IllegalStateException("Expected null but was " + P5.t(W()) + L());
        }
        this.i = 0;
        int[] iArr = this.p;
        int i = this.n - 1;
        iArr[i] = iArr[i] + 1;
    }

    public final String T(char c) throws Fk {
        int i;
        char[] cArr;
        StringBuilder sb = null;
        do {
            int i2 = this.e;
            int i3 = this.f;
            while (true) {
                int i4 = i3;
                i = i2;
                while (true) {
                    cArr = this.d;
                    if (i2 < i4) {
                        int i5 = i2 + 1;
                        char c2 = cArr[i2];
                        if (c2 == c) {
                            this.e = i5;
                            int i6 = (i5 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i6);
                            }
                            sb.append(cArr, i, i6);
                            return sb.toString();
                        }
                        if (c2 == '\\') {
                            this.e = i5;
                            int i7 = i5 - i;
                            int i8 = i7 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i7 * 2, 16));
                            }
                            sb.append(cArr, i, i8);
                            sb.append(Y());
                            i2 = this.e;
                            i3 = this.f;
                        } else {
                            if (c2 == '\n') {
                                this.g++;
                                this.h = i5;
                            }
                            i2 = i5;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i2 - i) * 2, 16));
            }
            sb.append(cArr, i, i2 - i);
            this.e = i2;
        } while (x(1));
        c0("Unterminated string");
        throw null;
    }

    public String U() {
        String str;
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 10) {
            str = V();
        } else if (iT == 8) {
            str = T('\'');
        } else if (iT == 9) {
            str = T('\"');
        } else if (iT == 11) {
            str = this.l;
            this.l = null;
        } else if (iT == 15) {
            str = Long.toString(this.j);
        } else {
            if (iT != 16) {
                throw new IllegalStateException("Expected a string but was " + P5.t(W()) + L());
            }
            str = new String(this.d, this.e, this.k);
            this.e += this.k;
        }
        this.i = 0;
        int[] iArr = this.p;
        int i = this.n - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    public final String V() throws Fk {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.e;
                int i4 = i3 + i2;
                int i5 = this.f;
                char[] cArr = this.d;
                if (i4 < i5) {
                    char c = cArr[i3 + i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        q();
                    }
                    i = i2;
                } else if (i2 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(cArr, this.e, i2);
                    this.e += i2;
                    if (!x(1)) {
                    }
                } else if (!x(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(cArr, this.e, i);
                } else {
                    sb.append(cArr, this.e, i);
                    string = sb.toString();
                }
                this.e += i;
                return string;
            }
        }
    }

    public int W() {
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        switch (iT) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final void X(int i) {
        int i2 = this.n;
        int[] iArr = this.m;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.m = Arrays.copyOf(iArr, i3);
            this.p = Arrays.copyOf(this.p, i3);
            this.o = (String[]) Arrays.copyOf(this.o, i3);
        }
        int[] iArr2 = this.m;
        int i4 = this.n;
        this.n = i4 + 1;
        iArr2[i4] = i;
    }

    public final char Y() throws Fk {
        int i;
        if (this.e == this.f && !x(1)) {
            c0("Unterminated escape sequence");
            throw null;
        }
        int i2 = this.e;
        int i3 = i2 + 1;
        this.e = i3;
        char[] cArr = this.d;
        char c = cArr[i2];
        if (c == '\n') {
            this.g++;
            this.h = i3;
        } else if (c != '\"' && c != '\'' && c != '/' && c != '\\') {
            if (c == 'b') {
                return '\b';
            }
            if (c == 'f') {
                return '\f';
            }
            if (c == 'n') {
                return '\n';
            }
            if (c == 'r') {
                return '\r';
            }
            if (c == 't') {
                return '\t';
            }
            if (c != 'u') {
                c0("Invalid escape sequence");
                throw null;
            }
            if (i2 + 5 > this.f && !x(4)) {
                c0("Unterminated escape sequence");
                throw null;
            }
            int i4 = this.e;
            int i5 = i4 + 4;
            char c2 = 0;
            while (i4 < i5) {
                char c3 = cArr[i4];
                char c4 = (char) (c2 << 4);
                if (c3 >= '0' && c3 <= '9') {
                    i = c3 - '0';
                } else if (c3 >= 'a' && c3 <= 'f') {
                    i = c3 - 'W';
                } else {
                    if (c3 < 'A' || c3 > 'F') {
                        throw new NumberFormatException("\\u".concat(new String(cArr, this.e, 4)));
                    }
                    i = c3 - '7';
                }
                c2 = (char) (i + c4);
                i4++;
            }
            this.e += 4;
            return c2;
        }
        return c;
    }

    public final void Z(char c) throws Fk {
        do {
            int i = this.e;
            int i2 = this.f;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = this.d[i];
                if (c2 == c) {
                    this.e = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.e = i3;
                    Y();
                    i = this.e;
                    i2 = this.f;
                } else {
                    if (c2 == '\n') {
                        this.g++;
                        this.h = i3;
                    }
                    i = i3;
                }
            }
            this.e = i;
        } while (x(1));
        c0("Unterminated string");
        throw null;
    }

    public void a() {
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 3) {
            X(1);
            this.p[this.n - 1] = 0;
            this.i = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + P5.t(W()) + L());
        }
    }

    public final void a0() {
        char c;
        do {
            if (this.e >= this.f && !x(1)) {
                return;
            }
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            c = this.d[i];
            if (c == '\n') {
                this.g++;
                this.h = i2;
                return;
            }
        } while (c != '\r');
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x009b. Please report as an issue. */
    public void b0() throws IOException {
        int i = 0;
        do {
            int iT = this.i;
            if (iT == 0) {
                iT = t();
            }
            if (iT == 3) {
                X(1);
            } else {
                if (iT == 1) {
                    X(3);
                } else if (iT == 4 || iT == 2) {
                    this.n--;
                    i--;
                } else if (iT == 14 || iT == 10) {
                    while (true) {
                        int i2 = 0;
                        while (true) {
                            int i3 = this.e + i2;
                            if (i3 < this.f) {
                                char c = this.d[i3];
                                if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                                    if (c != '#') {
                                        if (c != ',') {
                                            if (c != '/' && c != '=') {
                                                if (c != '{' && c != '}' && c != ':') {
                                                    if (c != ';') {
                                                        switch (c) {
                                                            case '[':
                                                            case ']':
                                                                break;
                                                            case '\\':
                                                                break;
                                                            default:
                                                                i2++;
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    q();
                                }
                                this.e += i2;
                            } else {
                                this.e = i3;
                                if (!x(1)) {
                                }
                            }
                        }
                    }
                } else if (iT == 8 || iT == 12) {
                    Z('\'');
                } else if (iT == 9 || iT == 13) {
                    Z('\"');
                } else if (iT == 16) {
                    this.e += this.k;
                }
                this.i = 0;
            }
            i++;
            this.i = 0;
        } while (i != 0);
        int[] iArr = this.p;
        int i4 = this.n;
        int i5 = i4 - 1;
        iArr[i5] = iArr[i5] + 1;
        this.o[i4 - 1] = "null";
    }

    public final void c0(String str) throws Fk {
        throw new Fk(str + L());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i = 0;
        this.m[0] = 8;
        this.n = 1;
        this.b.close();
    }

    public void o() {
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 1) {
            X(3);
            this.i = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + P5.t(W()) + L());
        }
    }

    public final void q() throws Fk {
        if (this.c) {
            return;
        }
        c0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x017b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x017c  */
    /* JADX WARN: Code duplicated, block: B:119:0x018c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0192  */
    /* JADX WARN: Code duplicated, block: B:125:0x019d  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a3 A[PHI: r2 r4
      0x01a3: PHI (r2v49 int) = (r2v48 int), (r2v51 int) binds: [B:118:0x018a, B:125:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r4v10 int) = (r4v9 int), (r4v12 int) binds: [B:118:0x018a, B:125:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:130:0x01af  */
    /* JADX WARN: Code duplicated, block: B:171:0x021c  */
    /* JADX WARN: Code duplicated, block: B:172:0x021e  */
    /* JADX WARN: Code duplicated, block: B:184:0x023f A[DONT_INVERT, PHI: r1
      0x023f: PHI (r1v65 char) = (r1v64 char), (r1v68 char) binds: [B:170:0x021a, B:176:0x0227] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:185:0x0241  */
    /* JADX WARN: Code duplicated, block: B:198:0x0264  */
    /* JADX WARN: Code duplicated, block: B:200:0x026a  */
    /* JADX WARN: Code duplicated, block: B:203:0x026f  */
    /* JADX WARN: Code duplicated, block: B:208:0x027f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x0280  */
    /* JADX WARN: Code duplicated, block: B:211:0x028a  */
    /* JADX WARN: Code duplicated, block: B:213:0x0292  */
    /* JADX WARN: Code duplicated, block: B:223:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:232:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:234:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:276:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e8  */
    public final int t() throws IOException {
        int iR;
        int iR2;
        int i;
        String str;
        String str2;
        int i2;
        char c;
        int i3;
        int i4;
        char c2;
        int i5;
        boolean z;
        char c3;
        int i6;
        int i7;
        char c4;
        int[] iArr = this.m;
        boolean z2 = true;
        int i8 = this.n - 1;
        int i9 = iArr[i8];
        char[] cArr = this.d;
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int iR3 = R(true);
            if (iR3 != 44) {
                if (iR3 != 59) {
                    if (iR3 == 93) {
                        this.i = 4;
                        return 4;
                    }
                    c0("Unterminated array");
                    throw null;
                }
                q();
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8] = 4;
                if (i9 == 5 && (iR = R(true)) != 44) {
                    if (iR != 59) {
                        if (iR == 125) {
                            this.i = 2;
                            return 2;
                        }
                        c0("Unterminated object");
                        throw null;
                    }
                    q();
                }
                int iR4 = R(true);
                if (iR4 == 34) {
                    this.i = 13;
                    return 13;
                }
                if (iR4 == 39) {
                    q();
                    this.i = 12;
                    return 12;
                }
                if (iR4 == 125) {
                    if (i9 != 5) {
                        this.i = 2;
                        return 2;
                    }
                    c0("Expected name");
                    throw null;
                }
                q();
                this.e--;
                if (K((char) iR4)) {
                    this.i = 14;
                    return 14;
                }
                c0("Expected name");
                throw null;
            }
            if (i9 != 4) {
                if (i9 == 6) {
                    if (this.c) {
                        R(true);
                        int i10 = this.e;
                        this.e = i10 - 1;
                        if (i10 + 4 <= this.f || x(5)) {
                            int i11 = this.e;
                            if (cArr[i11] == ')' && cArr[i11 + 1] == ']' && cArr[i11 + 2] == '}' && cArr[i11 + 3] == '\'' && cArr[i11 + 4] == '\n') {
                                this.e = i11 + 5;
                            }
                        }
                    }
                    this.m[this.n - 1] = 7;
                } else if (i9 == 7) {
                    if (R(false) == -1) {
                        this.i = 17;
                        return 17;
                    }
                    q();
                    this.e--;
                } else if (i9 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                iR2 = R(true);
                if (iR2 != 34) {
                    this.i = 9;
                    return 9;
                }
                if (iR2 != 39) {
                    q();
                    this.i = 8;
                    return 8;
                }
                if (iR2 != 44 || iR2 == 59) {
                    i = 1;
                } else {
                    if (iR2 == 91) {
                        this.i = 3;
                        return 3;
                    }
                    if (iR2 != 93) {
                        if (iR2 == 123) {
                            this.i = 1;
                            return 1;
                        }
                        int i12 = this.e - 1;
                        this.e = i12;
                        char c5 = cArr[i12];
                        if (c5 == 't' || c5 == 'T') {
                            str = "true";
                            str2 = "TRUE";
                            i2 = 5;
                        } else {
                            if (c5 != 'f' && c5 != 'F') {
                                if (c5 != 'n' && c5 != 'N') {
                                    i2 = 0;
                                    break;
                                }
                                str = "null";
                                str2 = "NULL";
                                i2 = 7;
                                if (i2 != 0) {
                                    return i2;
                                }
                                i3 = this.e;
                                i4 = this.f;
                                long j = 0;
                                c2 = 0;
                                i5 = 0;
                                z = true;
                                boolean z3 = false;
                                while (true) {
                                    if (i3 + i5 != i4) {
                                        c3 = cArr[i3 + i5];
                                        if (c3 != '+') {
                                            if (c3 != 'E' || c3 == 'e') {
                                                i6 = i4;
                                                if (c2 != 2 || c2 == 4) {
                                                    c2 = 5;
                                                    i5++;
                                                    i4 = i6;
                                                    z2 = true;
                                                }
                                            } else if (c3 == '-') {
                                                i6 = i4;
                                                if (c2 == 0) {
                                                    c2 = 1;
                                                    z3 = true;
                                                } else {
                                                    if (c2 != 5) {
                                                    }
                                                    c2 = 6;
                                                }
                                                i5++;
                                                i4 = i6;
                                                z2 = true;
                                            } else if (c3 == '.') {
                                                i6 = i4;
                                                if (c2 == 2) {
                                                    c2 = 3;
                                                    i5++;
                                                    i4 = i6;
                                                    z2 = true;
                                                }
                                            } else if (c3 >= '0' && c3 <= '9') {
                                                if (c2 == z2 || c2 == 0) {
                                                    i6 = i4;
                                                    j = -(c3 - '0');
                                                    c2 = 2;
                                                } else if (c2 != 2) {
                                                    i6 = i4;
                                                    if (c2 == 3) {
                                                        c2 = 4;
                                                    } else if (c2 == 5 || c2 == 6) {
                                                        c2 = 7;
                                                    }
                                                } else if (j != 0) {
                                                    i6 = i4;
                                                    long j2 = (10 * j) - ((long) (c3 - '0'));
                                                    z &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                                    j = j2;
                                                }
                                                i5++;
                                                i4 = i6;
                                                z2 = true;
                                            } else if (!K(c3)) {
                                                c4 = 2;
                                                if (c2 != 2) {
                                                    if (c2 != c4 || c2 == 4 || c2 == 7) {
                                                        this.k = i5;
                                                        i7 = 16;
                                                        this.i = 16;
                                                    }
                                                } else if (z || ((j == Long.MIN_VALUE && !z3) || (j == 0 && z3))) {
                                                    c4 = 2;
                                                    if (c2 != c4) {
                                                    }
                                                    this.k = i5;
                                                    i7 = 16;
                                                    this.i = 16;
                                                } else {
                                                    if (!z3) {
                                                        j = -j;
                                                    }
                                                    this.j = j;
                                                    this.e += i5;
                                                    i7 = 15;
                                                    this.i = 15;
                                                }
                                            }
                                            if (i7 != 0) {
                                                return i7;
                                            }
                                            if (K(cArr[this.e])) {
                                                c0("Expected value");
                                                throw null;
                                            }
                                            q();
                                            this.i = 10;
                                            return 10;
                                        }
                                        i6 = i4;
                                        if (c2 != 5) {
                                        }
                                        c2 = 6;
                                        i5++;
                                        i4 = i6;
                                        z2 = true;
                                    } else if (i5 != cArr.length) {
                                        if (!x(i5 + 1)) {
                                            int i13 = this.e;
                                            i4 = this.f;
                                            i3 = i13;
                                            c3 = cArr[i3 + i5];
                                            if (c3 != '+') {
                                                if (c3 != 'E') {
                                                    i6 = i4;
                                                    if (c2 != 2) {
                                                    }
                                                    c2 = 5;
                                                    i5++;
                                                    i4 = i6;
                                                    z2 = true;
                                                } else {
                                                    i6 = i4;
                                                    if (c2 != 2) {
                                                    }
                                                    c2 = 5;
                                                    i5++;
                                                    i4 = i6;
                                                    z2 = true;
                                                }
                                                if (i7 != 0) {
                                                    return i7;
                                                }
                                                if (K(cArr[this.e])) {
                                                    c0("Expected value");
                                                    throw null;
                                                }
                                                q();
                                                this.i = 10;
                                                return 10;
                                            }
                                            i6 = i4;
                                            if (c2 != 5) {
                                            }
                                            c2 = 6;
                                            i5++;
                                            i4 = i6;
                                            z2 = true;
                                        }
                                        c4 = 2;
                                        if (c2 != 2) {
                                            if (c2 != c4) {
                                            }
                                            this.k = i5;
                                            i7 = 16;
                                            this.i = 16;
                                        } else {
                                            if (z) {
                                            }
                                            c4 = 2;
                                            if (c2 != c4) {
                                            }
                                            this.k = i5;
                                            i7 = 16;
                                            this.i = 16;
                                        }
                                        if (i7 != 0) {
                                            return i7;
                                        }
                                        if (K(cArr[this.e])) {
                                            c0("Expected value");
                                            throw null;
                                        }
                                        q();
                                        this.i = 10;
                                        return 10;
                                    }
                                    i7 = 0;
                                    if (i7 != 0) {
                                        return i7;
                                    }
                                    if (K(cArr[this.e])) {
                                        c0("Expected value");
                                        throw null;
                                    }
                                    q();
                                    this.i = 10;
                                    return 10;
                                }
                            }
                            str = "false";
                            str2 = "FALSE";
                            i2 = 6;
                        }
                        int length = str.length();
                        int i14 = 1;
                        while (true) {
                            if (i14 >= length) {
                                if ((this.e + length >= this.f && !x(length + 1)) || !K(cArr[this.e + length])) {
                                    this.e += length;
                                    this.i = i2;
                                    break;
                                }
                                break;
                            }
                            if ((this.e + i14 < this.f || x(i14 + 1)) && ((c = cArr[this.e + i14]) == str.charAt(i14) || c == str2.charAt(i14))) {
                                i14++;
                            }
                            i2 = 0;
                            break;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        i3 = this.e;
                        i4 = this.f;
                        long j3 = 0;
                        c2 = 0;
                        i5 = 0;
                        z = true;
                        boolean z4 = false;
                        while (true) {
                            if (i3 + i5 != i4) {
                                c3 = cArr[i3 + i5];
                                if (c3 != '+') {
                                    if (c3 != 'E') {
                                        i6 = i4;
                                        if (c2 != 2) {
                                        }
                                        c2 = 5;
                                        i5++;
                                        i4 = i6;
                                        z2 = true;
                                    } else {
                                        i6 = i4;
                                        if (c2 != 2) {
                                        }
                                        c2 = 5;
                                        i5++;
                                        i4 = i6;
                                        z2 = true;
                                    }
                                    if (i7 != 0) {
                                        return i7;
                                    }
                                    if (K(cArr[this.e])) {
                                        c0("Expected value");
                                        throw null;
                                    }
                                    q();
                                    this.i = 10;
                                    return 10;
                                }
                                i6 = i4;
                                if (c2 != 5) {
                                }
                                c2 = 6;
                                i5++;
                                i4 = i6;
                                z2 = true;
                            } else if (i5 != cArr.length) {
                                if (!x(i5 + 1)) {
                                    int i15 = this.e;
                                    i4 = this.f;
                                    i3 = i15;
                                    c3 = cArr[i3 + i5];
                                    if (c3 != '+') {
                                        if (c3 != 'E') {
                                            i6 = i4;
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i5++;
                                            i4 = i6;
                                            z2 = true;
                                        } else {
                                            i6 = i4;
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i5++;
                                            i4 = i6;
                                            z2 = true;
                                        }
                                        if (i7 != 0) {
                                            return i7;
                                        }
                                        if (K(cArr[this.e])) {
                                            c0("Expected value");
                                            throw null;
                                        }
                                        q();
                                        this.i = 10;
                                        return 10;
                                    }
                                    i6 = i4;
                                    if (c2 != 5) {
                                    }
                                    c2 = 6;
                                    i5++;
                                    i4 = i6;
                                    z2 = true;
                                }
                                c4 = 2;
                                if (c2 != 2) {
                                    if (c2 != c4) {
                                    }
                                    this.k = i5;
                                    i7 = 16;
                                    this.i = 16;
                                } else {
                                    if (z) {
                                    }
                                    c4 = 2;
                                    if (c2 != c4) {
                                    }
                                    this.k = i5;
                                    i7 = 16;
                                    this.i = 16;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (K(cArr[this.e])) {
                                    c0("Expected value");
                                    throw null;
                                }
                                q();
                                this.i = 10;
                                return 10;
                            }
                            i7 = 0;
                            if (i7 != 0) {
                                return i7;
                            }
                            if (K(cArr[this.e])) {
                                c0("Expected value");
                                throw null;
                            }
                            q();
                            this.i = 10;
                            return 10;
                        }
                    }
                    i = 1;
                    if (i9 == 1) {
                        this.i = 4;
                        return 4;
                    }
                }
                if (i9 == i && i9 != 2) {
                    c0("Unexpected value");
                    throw null;
                }
                q();
                this.e -= i;
                this.i = 7;
                return 7;
            }
            iArr[i8] = 5;
            int iR5 = R(true);
            if (iR5 != 58) {
                if (iR5 != 61) {
                    c0("Expected ':'");
                    throw null;
                }
                q();
                if (this.e < this.f || x(1)) {
                    int i16 = this.e;
                    if (cArr[i16] == '>') {
                        this.e = i16 + 1;
                    }
                }
            }
        }
        iR2 = R(true);
        if (iR2 != 34) {
            this.i = 9;
            return 9;
        }
        if (iR2 != 39) {
            q();
            this.i = 8;
            return 8;
        }
        if (iR2 != 44) {
            i = 1;
        } else {
            i = 1;
        }
        if (i9 == i) {
        }
        q();
        this.e -= i;
        this.i = 7;
        return 7;
    }

    public String toString() {
        return getClass().getSimpleName() + L();
    }

    public void u() {
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        if (iT != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + P5.t(W()) + L());
        }
        int i = this.n;
        this.n = i - 1;
        int[] iArr = this.p;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.i = 0;
    }

    public void v() {
        int iT = this.i;
        if (iT == 0) {
            iT = t();
        }
        if (iT != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + P5.t(W()) + L());
        }
        int i = this.n;
        int i2 = i - 1;
        this.n = i2;
        this.o[i2] = null;
        int[] iArr = this.p;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.i = 0;
    }

    public final boolean x(int i) throws IOException {
        int i2;
        int i3;
        int i4 = this.h;
        int i5 = this.e;
        this.h = i4 - i5;
        int i6 = this.f;
        char[] cArr = this.d;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.f = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.f = 0;
        }
        this.e = 0;
        do {
            int i8 = this.f;
            int i9 = this.b.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.f + i9;
            this.f = i2;
            if (this.g == 0 && (i3 = this.h) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.e++;
                this.h = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }
}
