package defpackage;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: renamed from: dj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JsonPrimitive.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0192dj extends Zi {
    public final Serializable b;

    public C0192dj(Boolean bool) {
        bool.getClass();
        this.b = bool;
    }

    public static boolean e(C0192dj c0192dj) {
        Serializable serializable = c0192dj.b;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final boolean b() {
        Serializable serializable = this.b;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(d());
    }

    public final Number c() {
        Serializable serializable = this.b;
        return serializable instanceof String ? new C0872wj((String) serializable) : (Number) serializable;
    }

    public final String d() {
        Serializable serializable = this.b;
        if (serializable instanceof Number) {
            return c().toString();
        }
        return serializable instanceof Boolean ? ((Boolean) serializable).toString() : (String) serializable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0192dj.class != obj.getClass()) {
            return false;
        }
        C0192dj c0192dj = (C0192dj) obj;
        Serializable serializable = this.b;
        Serializable serializable2 = c0192dj.b;
        if (serializable == null) {
            return serializable2 == null;
        }
        if (e(this) && e(c0192dj)) {
            return c().longValue() == c0192dj.c().longValue();
        }
        if (!(serializable instanceof Number) || !(serializable2 instanceof Number)) {
            return serializable.equals(serializable2);
        }
        double dDoubleValue = c().doubleValue();
        double dDoubleValue2 = c0192dj.c().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        Serializable serializable = this.b;
        if (serializable == null) {
            return 31;
        }
        if (e(this)) {
            jDoubleToLongBits = c().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(c().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public C0192dj(Number number) {
        number.getClass();
        this.b = number;
    }

    public C0192dj(String str) {
        str.getClass();
        this.b = str;
    }
}
