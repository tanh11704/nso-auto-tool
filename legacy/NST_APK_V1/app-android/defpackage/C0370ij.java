package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: ij, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JsonWriter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0370ij implements Closeable, Flushable {
    public static final Pattern k = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] l = new String[128];
    public static final String[] m;
    public final Writer b;
    public int[] c;
    public int d;
    public String e;
    public String f;
    public boolean g;
    public boolean h;
    public String i;
    public boolean j;

    static {
        for (int i = 0; i <= 31; i++) {
            l[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = l;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        m = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C0370ij(Writer writer) {
        int[] iArr = new int[32];
        this.c = iArr;
        this.d = 0;
        if (iArr.length == 0) {
            this.c = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.c;
        int i = this.d;
        this.d = i + 1;
        iArr2[i] = 6;
        this.f = ":";
        this.j = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.b = writer;
    }

    public final void D() throws IOException {
        if (this.e == null) {
            return;
        }
        Writer writer = this.b;
        writer.write(10);
        int i = this.d;
        for (int i2 = 1; i2 < i; i2++) {
            writer.write(this.e);
        }
    }

    public C0370ij E() throws IOException {
        if (this.i != null) {
            if (!this.j) {
                this.i = null;
                return this;
            }
            P();
        }
        a();
        this.b.write("null");
        return this;
    }

    public final int G() {
        int i = this.d;
        if (i != 0) {
            return this.c[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void J(String str) throws IOException {
        String str2;
        String[] strArr = this.h ? m : l;
        Writer writer = this.b;
        writer.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        writer.write(str, i, i2 - i);
                    }
                    writer.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    writer.write(str, i, i2 - i);
                }
                writer.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
        writer.write(34);
    }

    public void K(long j) throws IOException {
        P();
        a();
        this.b.write(Long.toString(j));
    }

    public void L(Boolean bool) throws IOException {
        if (bool == null) {
            E();
            return;
        }
        P();
        a();
        this.b.write(bool.booleanValue() ? "true" : "false");
    }

    public void M(Number number) throws IOException {
        if (number == null) {
            E();
            return;
        }
        P();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !k.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.g) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
        }
        a();
        this.b.append((CharSequence) string);
    }

    public void N(String str) throws IOException {
        if (str == null) {
            E();
            return;
        }
        P();
        a();
        J(str);
    }

    public void O(boolean z) throws IOException {
        P();
        a();
        this.b.write(z ? "true" : "false");
    }

    public final void P() throws IOException {
        if (this.i != null) {
            int iG = G();
            if (iG == 5) {
                this.b.write(44);
            } else if (iG != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            D();
            this.c[this.d - 1] = 4;
            J(this.i);
            this.i = null;
        }
    }

    public final void a() throws IOException {
        int iG = G();
        if (iG == 1) {
            this.c[this.d - 1] = 2;
            D();
            return;
        }
        Writer writer = this.b;
        if (iG == 2) {
            writer.append(',');
            D();
        } else {
            if (iG == 4) {
                writer.append((CharSequence) this.f);
                this.c[this.d - 1] = 5;
                return;
            }
            if (iG != 6) {
                if (iG != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.g) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.c[this.d - 1] = 7;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
        int i = this.d;
        if (i > 1 || (i == 1 && this.c[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.d = 0;
    }

    public void flush() throws IOException {
        if (this.d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.b.flush();
    }

    public void o() throws IOException {
        P();
        a();
        int i = this.d;
        int[] iArr = this.c;
        if (i == iArr.length) {
            this.c = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.c;
        int i2 = this.d;
        this.d = i2 + 1;
        iArr2[i2] = 1;
        this.b.write(91);
    }

    public void q() throws IOException {
        P();
        a();
        int i = this.d;
        int[] iArr = this.c;
        if (i == iArr.length) {
            this.c = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.c;
        int i2 = this.d;
        this.d = i2 + 1;
        iArr2[i2] = 3;
        this.b.write(123);
    }

    public final void t(int i, int i2, char c) throws IOException {
        int iG = G();
        if (iG != i2 && iG != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.i != null) {
            throw new IllegalStateException("Dangling name: " + this.i);
        }
        this.d--;
        if (iG == i2) {
            D();
        }
        this.b.write(c);
    }

    public void u() throws IOException {
        t(1, 2, ']');
    }

    public void v() throws IOException {
        t(3, 5, '}');
    }

    public C0370ij x(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.i != null) {
            throw new IllegalStateException();
        }
        if (this.d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.i = str;
        return this;
    }
}
