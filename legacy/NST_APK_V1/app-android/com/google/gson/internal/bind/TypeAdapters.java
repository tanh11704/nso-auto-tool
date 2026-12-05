package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.C0078aj;
import defpackage.C0121bj;
import defpackage.C0156cj;
import defpackage.C0192dj;
import defpackage.C0227ej;
import defpackage.C0299gj;
import defpackage.C0370ij;
import defpackage.C0872wj;
import defpackage.Hj;
import defpackage.InterfaceC0308gs;
import defpackage.Lw;
import defpackage.P5;
import defpackage.Xi;
import defpackage.Zi;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import javax.microedition.media.control.MetaDataControl;
import ru.playsoftware.j2meloader.util.SparseIntArrayAdapter;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class TypeAdapters {
    public static final Lw A;
    public static final Lw B;
    public static final Lw a = new AnonymousClass31(Class.class, new TypeAdapter<Class>() { // from class: com.google.gson.internal.bind.TypeAdapters.1
        @Override // com.google.gson.TypeAdapter
        public final Class read(C0227ej c0227ej) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(C0370ij c0370ij, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }.nullSafe());
    public static final Lw b = new AnonymousClass31(BitSet.class, new TypeAdapter<BitSet>() { // from class: com.google.gson.internal.bind.TypeAdapters.2
        @Override // com.google.gson.TypeAdapter
        public final BitSet read(C0227ej c0227ej) {
            boolean zM;
            BitSet bitSet = new BitSet();
            c0227ej.a();
            int iW = c0227ej.W();
            int i2 = 0;
            while (iW != 2) {
                int iS = P5.s(iW);
                if (iS == 5 || iS == 6) {
                    int iO = c0227ej.O();
                    if (iO == 0) {
                        zM = false;
                    } else {
                        if (iO != 1) {
                            throw new C0078aj("Invalid bitset value " + iO + ", expected 0 or 1; at path " + c0227ej.G());
                        }
                        zM = true;
                    }
                } else {
                    if (iS != 7) {
                        throw new C0078aj("Invalid bitset value type: " + P5.t(iW) + "; at path " + c0227ej.D());
                    }
                    zM = c0227ej.M();
                }
                if (zM) {
                    bitSet.set(i2);
                }
                i2++;
                iW = c0227ej.W();
            }
            c0227ej.u();
            return bitSet;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(C0370ij c0370ij, BitSet bitSet) throws IOException {
            BitSet bitSet2 = bitSet;
            c0370ij.o();
            int length = bitSet2.length();
            for (int i2 = 0; i2 < length; i2++) {
                c0370ij.K(bitSet2.get(i2) ? 1L : 0L);
            }
            c0370ij.u();
        }
    }.nullSafe());
    public static final TypeAdapter<Boolean> c;
    public static final Lw d;
    public static final Lw e;
    public static final Lw f;
    public static final Lw g;
    public static final Lw h;
    public static final Lw i;
    public static final Lw j;
    public static final TypeAdapter<Number> k;
    public static final Lw l;
    public static final TypeAdapter<BigDecimal> m;
    public static final TypeAdapter<BigInteger> n;
    public static final TypeAdapter<C0872wj> o;
    public static final Lw p;
    public static final Lw q;
    public static final Lw r;
    public static final Lw s;
    public static final Lw t;
    public static final Lw u;
    public static final Lw v;
    public static final Lw w;
    public static final Lw x;
    public static final Lw y;
    public static final TypeAdapter<Zi> z;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$28, reason: invalid class name */
    public class AnonymousClass28 extends TypeAdapter<Zi> {
        public static Zi a(C0227ej c0227ej) {
            if (c0227ej instanceof C0299gj) {
                C0299gj c0299gj = (C0299gj) c0227ej;
                int iW = c0299gj.W();
                if (iW != 5 && iW != 2 && iW != 4 && iW != 10) {
                    Zi zi = (Zi) c0299gj.g0();
                    c0299gj.b0();
                    return zi;
                }
                throw new IllegalStateException("Unexpected " + P5.t(iW) + " when reading a JsonElement.");
            }
            int iS = P5.s(c0227ej.W());
            if (iS == 0) {
                Xi xi = new Xi();
                c0227ej.a();
                while (c0227ej.J()) {
                    Object objA = a(c0227ej);
                    if (objA == null) {
                        objA = C0121bj.b;
                    }
                    xi.b.add(objA);
                }
                c0227ej.u();
                return xi;
            }
            if (iS != 2) {
                if (iS == 5) {
                    return new C0192dj(c0227ej.U());
                }
                if (iS == 6) {
                    return new C0192dj(new C0872wj(c0227ej.U()));
                }
                if (iS == 7) {
                    return new C0192dj(Boolean.valueOf(c0227ej.M()));
                }
                if (iS != 8) {
                    throw new IllegalArgumentException();
                }
                c0227ej.S();
                return C0121bj.b;
            }
            C0156cj c0156cj = new C0156cj();
            c0227ej.o();
            while (c0227ej.J()) {
                String strQ = c0227ej.Q();
                Zi ziA = a(c0227ej);
                if (ziA == null) {
                    ziA = C0121bj.b;
                }
                c0156cj.b.put(strQ, ziA);
            }
            c0227ej.v();
            return c0156cj;
        }

        public static void b(Zi zi, C0370ij c0370ij) throws IOException {
            if (zi == null || (zi instanceof C0121bj)) {
                c0370ij.E();
                return;
            }
            boolean z = zi instanceof C0192dj;
            if (z) {
                if (!z) {
                    throw new IllegalStateException("Not a JSON Primitive: " + zi);
                }
                C0192dj c0192dj = (C0192dj) zi;
                Serializable serializable = c0192dj.b;
                if (serializable instanceof Number) {
                    c0370ij.M(c0192dj.c());
                    return;
                } else if (serializable instanceof Boolean) {
                    c0370ij.O(c0192dj.b());
                    return;
                } else {
                    c0370ij.N(c0192dj.d());
                    return;
                }
            }
            boolean z2 = zi instanceof Xi;
            if (z2) {
                c0370ij.o();
                if (!z2) {
                    throw new IllegalStateException("Not a JSON Array: " + zi);
                }
                Iterator it = ((Xi) zi).b.iterator();
                while (it.hasNext()) {
                    b((Zi) it.next(), c0370ij);
                }
                c0370ij.u();
                return;
            }
            boolean z3 = zi instanceof C0156cj;
            if (!z3) {
                throw new IllegalArgumentException("Couldn't write " + zi.getClass());
            }
            c0370ij.q();
            if (!z3) {
                throw new IllegalStateException("Not a JSON Object: " + zi);
            }
            Hj hj = Hj.this;
            Hj.e eVar = hj.f.e;
            int i = hj.e;
            while (true) {
                Hj.e eVar2 = hj.f;
                if (eVar == eVar2) {
                    c0370ij.v();
                    return;
                }
                if (eVar == eVar2) {
                    throw new NoSuchElementException();
                }
                if (hj.e != i) {
                    throw new ConcurrentModificationException();
                }
                Hj.e eVar3 = eVar.e;
                c0370ij.x((String) eVar.g);
                b((Zi) eVar.h, c0370ij);
                eVar = eVar3;
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final /* bridge */ /* synthetic */ Zi read(C0227ej c0227ej) {
            return a(c0227ej);
        }

        @Override // com.google.gson.TypeAdapter
        public final /* bridge */ /* synthetic */ void write(C0370ij c0370ij, Zi zi) throws IOException {
            b(zi, c0370ij);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$31, reason: invalid class name */
    public class AnonymousClass31 implements Lw {
        public final /* synthetic */ Class b;
        public final /* synthetic */ TypeAdapter c;

        public AnonymousClass31(Class cls, TypeAdapter typeAdapter) {
            this.b = cls;
            this.c = typeAdapter;
        }

        @Override // defpackage.Lw
        public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == this.b) {
                return this.c;
            }
            return null;
        }

        public final String toString() {
            return "Factory[type=" + this.b.getName() + ",adapter=" + this.c + "]";
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$32, reason: invalid class name */
    public class AnonymousClass32 implements Lw {
        public final /* synthetic */ Class b;
        public final /* synthetic */ Class c;
        public final /* synthetic */ TypeAdapter d;

        public AnonymousClass32(Class cls, Class cls2, TypeAdapter typeAdapter) {
            this.b = cls;
            this.c = cls2;
            this.d = typeAdapter;
        }

        @Override // defpackage.Lw
        public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
            Class<? super T> rawType = typeToken.getRawType();
            if (rawType == this.b || rawType == this.c) {
                return this.d;
            }
            return null;
        }

        public final String toString() {
            return "Factory[type=" + this.c.getName() + "+" + this.b.getName() + ",adapter=" + this.d + "]";
        }
    }

    public static final class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {
        public final HashMap a = new HashMap();
        public final HashMap b = new HashMap();

        public class a implements PrivilegedAction<Field[]> {
            public final /* synthetic */ Class a;

            public a(Class cls) {
                this.a = cls;
            }

            @Override // java.security.PrivilegedAction
            public final Field[] run() {
                Field[] declaredFields = this.a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        public EnumTypeAdapter(Class<T> cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r4 = (Enum) field.get(null);
                    String strName = r4.name();
                    InterfaceC0308gs interfaceC0308gs = (InterfaceC0308gs) field.getAnnotation(InterfaceC0308gs.class);
                    if (interfaceC0308gs != null) {
                        strName = interfaceC0308gs.value();
                        for (String str : interfaceC0308gs.alternate()) {
                            this.a.put(str, r4);
                        }
                    }
                    this.a.put(strName, r4);
                    this.b.put(r4, strName);
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final Object read(C0227ej c0227ej) {
            if (c0227ej.W() != 9) {
                return (Enum) this.a.get(c0227ej.U());
            }
            c0227ej.S();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(C0370ij c0370ij, Object obj) throws IOException {
            Enum r3 = (Enum) obj;
            c0370ij.N(r3 == null ? null : (String) this.b.get(r3));
        }
    }

    static {
        TypeAdapter<Boolean> typeAdapter = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.3
            @Override // com.google.gson.TypeAdapter
            public final Boolean read(C0227ej c0227ej) {
                int iW = c0227ej.W();
                if (iW != 9) {
                    return iW == 6 ? Boolean.valueOf(Boolean.parseBoolean(c0227ej.U())) : Boolean.valueOf(c0227ej.M());
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Boolean bool) throws IOException {
                c0370ij.L(bool);
            }
        };
        c = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.4
            @Override // com.google.gson.TypeAdapter
            public final Boolean read(C0227ej c0227ej) {
                if (c0227ej.W() != 9) {
                    return Boolean.valueOf(c0227ej.U());
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Boolean bool) throws IOException {
                Boolean bool2 = bool;
                c0370ij.N(bool2 == null ? "null" : bool2.toString());
            }
        };
        d = new AnonymousClass32(Boolean.TYPE, Boolean.class, typeAdapter);
        e = new AnonymousClass32(Byte.TYPE, Byte.class, new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.5
            @Override // com.google.gson.TypeAdapter
            public final Number read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                try {
                    int iO = c0227ej.O();
                    if (iO <= 255 && iO >= -128) {
                        return Byte.valueOf((byte) iO);
                    }
                    throw new C0078aj("Lossy conversion from " + iO + " to byte; at path " + c0227ej.G());
                } catch (NumberFormatException e2) {
                    throw new C0078aj(e2);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Number number) throws IOException {
                c0370ij.M(number);
            }
        });
        f = new AnonymousClass32(Short.TYPE, Short.class, new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.6
            @Override // com.google.gson.TypeAdapter
            public final Number read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                try {
                    int iO = c0227ej.O();
                    if (iO <= 65535 && iO >= -32768) {
                        return Short.valueOf((short) iO);
                    }
                    throw new C0078aj("Lossy conversion from " + iO + " to short; at path " + c0227ej.G());
                } catch (NumberFormatException e2) {
                    throw new C0078aj(e2);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Number number) throws IOException {
                c0370ij.M(number);
            }
        });
        g = new AnonymousClass32(Integer.TYPE, Integer.class, new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.7
            @Override // com.google.gson.TypeAdapter
            public final Number read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                try {
                    return Integer.valueOf(c0227ej.O());
                } catch (NumberFormatException e2) {
                    throw new C0078aj(e2);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Number number) throws IOException {
                c0370ij.M(number);
            }
        });
        h = new AnonymousClass31(AtomicInteger.class, new TypeAdapter<AtomicInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.8
            @Override // com.google.gson.TypeAdapter
            public final AtomicInteger read(C0227ej c0227ej) {
                try {
                    return new AtomicInteger(c0227ej.O());
                } catch (NumberFormatException e2) {
                    throw new C0078aj(e2);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, AtomicInteger atomicInteger) throws IOException {
                c0370ij.K(atomicInteger.get());
            }
        }.nullSafe());
        i = new AnonymousClass31(AtomicBoolean.class, new TypeAdapter<AtomicBoolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.9
            @Override // com.google.gson.TypeAdapter
            public final AtomicBoolean read(C0227ej c0227ej) {
                return new AtomicBoolean(c0227ej.M());
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, AtomicBoolean atomicBoolean) throws IOException {
                c0370ij.O(atomicBoolean.get());
            }
        }.nullSafe());
        j = new AnonymousClass31(AtomicIntegerArray.class, new TypeAdapter<AtomicIntegerArray>() { // from class: com.google.gson.internal.bind.TypeAdapters.10
            @Override // com.google.gson.TypeAdapter
            public final AtomicIntegerArray read(C0227ej c0227ej) {
                ArrayList arrayList = new ArrayList();
                c0227ej.a();
                while (c0227ej.J()) {
                    try {
                        arrayList.add(Integer.valueOf(c0227ej.O()));
                    } catch (NumberFormatException e2) {
                        throw new C0078aj(e2);
                    }
                }
                c0227ej.u();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i2 = 0; i2 < size; i2++) {
                    atomicIntegerArray.set(i2, ((Integer) arrayList.get(i2)).intValue());
                }
                return atomicIntegerArray;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, AtomicIntegerArray atomicIntegerArray) throws IOException {
                AtomicIntegerArray atomicIntegerArray2 = atomicIntegerArray;
                c0370ij.o();
                int length = atomicIntegerArray2.length();
                for (int i2 = 0; i2 < length; i2++) {
                    c0370ij.K(atomicIntegerArray2.get(i2));
                }
                c0370ij.u();
            }
        }.nullSafe());
        k = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.11
            @Override // com.google.gson.TypeAdapter
            public final Number read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                try {
                    return Long.valueOf(c0227ej.P());
                } catch (NumberFormatException e2) {
                    throw new C0078aj(e2);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Number number) throws IOException {
                c0370ij.M(number);
            }
        };
        new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.12
            @Override // com.google.gson.TypeAdapter
            public final Number read(C0227ej c0227ej) {
                if (c0227ej.W() != 9) {
                    return Float.valueOf((float) c0227ej.N());
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Number number) throws IOException {
                c0370ij.M(number);
            }
        };
        new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.13
            @Override // com.google.gson.TypeAdapter
            public final Number read(C0227ej c0227ej) {
                if (c0227ej.W() != 9) {
                    return Double.valueOf(c0227ej.N());
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Number number) throws IOException {
                c0370ij.M(number);
            }
        };
        l = new AnonymousClass32(Character.TYPE, Character.class, new TypeAdapter<Character>() { // from class: com.google.gson.internal.bind.TypeAdapters.14
            @Override // com.google.gson.TypeAdapter
            public final Character read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                String strU = c0227ej.U();
                if (strU.length() == 1) {
                    return Character.valueOf(strU.charAt(0));
                }
                StringBuilder sbN = P5.n("Expecting character, got: ", strU, "; at ");
                sbN.append(c0227ej.G());
                throw new C0078aj(sbN.toString());
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Character ch) throws IOException {
                Character ch2 = ch;
                c0370ij.N(ch2 == null ? null : String.valueOf(ch2));
            }
        });
        TypeAdapter<String> typeAdapter2 = new TypeAdapter<String>() { // from class: com.google.gson.internal.bind.TypeAdapters.15
            @Override // com.google.gson.TypeAdapter
            public final String read(C0227ej c0227ej) {
                int iW = c0227ej.W();
                if (iW != 9) {
                    return iW == 8 ? Boolean.toString(c0227ej.M()) : c0227ej.U();
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, String str) throws IOException {
                c0370ij.N(str);
            }
        };
        m = new TypeAdapter<BigDecimal>() { // from class: com.google.gson.internal.bind.TypeAdapters.16
            @Override // com.google.gson.TypeAdapter
            public final BigDecimal read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                String strU = c0227ej.U();
                try {
                    return new BigDecimal(strU);
                } catch (NumberFormatException e2) {
                    StringBuilder sbN = P5.n("Failed parsing '", strU, "' as BigDecimal; at path ");
                    sbN.append(c0227ej.G());
                    throw new C0078aj(sbN.toString(), e2);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, BigDecimal bigDecimal) throws IOException {
                c0370ij.M(bigDecimal);
            }
        };
        n = new TypeAdapter<BigInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.17
            @Override // com.google.gson.TypeAdapter
            public final BigInteger read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                String strU = c0227ej.U();
                try {
                    return new BigInteger(strU);
                } catch (NumberFormatException e2) {
                    StringBuilder sbN = P5.n("Failed parsing '", strU, "' as BigInteger; at path ");
                    sbN.append(c0227ej.G());
                    throw new C0078aj(sbN.toString(), e2);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, BigInteger bigInteger) throws IOException {
                c0370ij.M(bigInteger);
            }
        };
        o = new TypeAdapter<C0872wj>() { // from class: com.google.gson.internal.bind.TypeAdapters.18
            @Override // com.google.gson.TypeAdapter
            public final C0872wj read(C0227ej c0227ej) {
                if (c0227ej.W() != 9) {
                    return new C0872wj(c0227ej.U());
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, C0872wj c0872wj) throws IOException {
                c0370ij.M(c0872wj);
            }
        };
        p = new AnonymousClass31(String.class, typeAdapter2);
        q = new AnonymousClass31(StringBuilder.class, new TypeAdapter<StringBuilder>() { // from class: com.google.gson.internal.bind.TypeAdapters.19
            @Override // com.google.gson.TypeAdapter
            public final StringBuilder read(C0227ej c0227ej) {
                if (c0227ej.W() != 9) {
                    return new StringBuilder(c0227ej.U());
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, StringBuilder sb) throws IOException {
                StringBuilder sb2 = sb;
                c0370ij.N(sb2 == null ? null : sb2.toString());
            }
        });
        r = new AnonymousClass31(StringBuffer.class, new TypeAdapter<StringBuffer>() { // from class: com.google.gson.internal.bind.TypeAdapters.20
            @Override // com.google.gson.TypeAdapter
            public final StringBuffer read(C0227ej c0227ej) {
                if (c0227ej.W() != 9) {
                    return new StringBuffer(c0227ej.U());
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, StringBuffer stringBuffer) throws IOException {
                StringBuffer stringBuffer2 = stringBuffer;
                c0370ij.N(stringBuffer2 == null ? null : stringBuffer2.toString());
            }
        });
        s = new AnonymousClass31(URL.class, new TypeAdapter<URL>() { // from class: com.google.gson.internal.bind.TypeAdapters.21
            @Override // com.google.gson.TypeAdapter
            public final URL read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                String strU = c0227ej.U();
                if ("null".equals(strU)) {
                    return null;
                }
                return new URL(strU);
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, URL url) throws IOException {
                URL url2 = url;
                c0370ij.N(url2 == null ? null : url2.toExternalForm());
            }
        });
        t = new AnonymousClass31(URI.class, new TypeAdapter<URI>() { // from class: com.google.gson.internal.bind.TypeAdapters.22
            @Override // com.google.gson.TypeAdapter
            public final URI read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                try {
                    String strU = c0227ej.U();
                    if ("null".equals(strU)) {
                        return null;
                    }
                    return new URI(strU);
                } catch (URISyntaxException e2) {
                    throw new C0078aj(e2);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, URI uri) throws IOException {
                URI uri2 = uri;
                c0370ij.N(uri2 == null ? null : uri2.toASCIIString());
            }
        });
        final TypeAdapter<InetAddress> typeAdapter3 = new TypeAdapter<InetAddress>() { // from class: com.google.gson.internal.bind.TypeAdapters.23
            @Override // com.google.gson.TypeAdapter
            public final InetAddress read(C0227ej c0227ej) {
                if (c0227ej.W() != 9) {
                    return InetAddress.getByName(c0227ej.U());
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, InetAddress inetAddress) throws IOException {
                InetAddress inetAddress2 = inetAddress;
                c0370ij.N(inetAddress2 == null ? null : inetAddress2.getHostAddress());
            }
        };
        final Class<InetAddress> cls = InetAddress.class;
        u = new Lw() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            @Override // defpackage.Lw
            public final <T2> TypeAdapter<T2> a(Gson gson, TypeToken<T2> typeToken) {
                final Class<? super T2> rawType = typeToken.getRawType();
                if (cls.isAssignableFrom(rawType)) {
                    return (TypeAdapter<T2>) new TypeAdapter<Object>() { // from class: com.google.gson.internal.bind.TypeAdapters.34.1
                        @Override // com.google.gson.TypeAdapter
                        public final Object read(C0227ej c0227ej) {
                            Object obj = typeAdapter3.read(c0227ej);
                            if (obj != null) {
                                Class cls2 = rawType;
                                if (!cls2.isInstance(obj)) {
                                    throw new C0078aj("Expected a " + cls2.getName() + " but was " + obj.getClass().getName() + "; at path " + c0227ej.G());
                                }
                            }
                            return obj;
                        }

                        @Override // com.google.gson.TypeAdapter
                        public final void write(C0370ij c0370ij, Object obj) {
                            typeAdapter3.write(c0370ij, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + typeAdapter3 + "]";
            }
        };
        v = new AnonymousClass31(UUID.class, new TypeAdapter<UUID>() { // from class: com.google.gson.internal.bind.TypeAdapters.24
            @Override // com.google.gson.TypeAdapter
            public final UUID read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                String strU = c0227ej.U();
                try {
                    return UUID.fromString(strU);
                } catch (IllegalArgumentException e2) {
                    StringBuilder sbN = P5.n("Failed parsing '", strU, "' as UUID; at path ");
                    sbN.append(c0227ej.G());
                    throw new C0078aj(sbN.toString(), e2);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, UUID uuid) throws IOException {
                UUID uuid2 = uuid;
                c0370ij.N(uuid2 == null ? null : uuid2.toString());
            }
        });
        w = new AnonymousClass31(Currency.class, new TypeAdapter<Currency>() { // from class: com.google.gson.internal.bind.TypeAdapters.25
            @Override // com.google.gson.TypeAdapter
            public final Currency read(C0227ej c0227ej) {
                String strU = c0227ej.U();
                try {
                    return Currency.getInstance(strU);
                } catch (IllegalArgumentException e2) {
                    StringBuilder sbN = P5.n("Failed parsing '", strU, "' as Currency; at path ");
                    sbN.append(c0227ej.G());
                    throw new C0078aj(sbN.toString(), e2);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Currency currency) throws IOException {
                c0370ij.N(currency.getCurrencyCode());
            }
        }.nullSafe());
        final TypeAdapter<Calendar> typeAdapter4 = new TypeAdapter<Calendar>() { // from class: com.google.gson.internal.bind.TypeAdapters.26
            @Override // com.google.gson.TypeAdapter
            public final Calendar read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                c0227ej.o();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (c0227ej.W() != 4) {
                    String strQ = c0227ej.Q();
                    int iO = c0227ej.O();
                    if (MetaDataControl.YEAR_KEY.equals(strQ)) {
                        i2 = iO;
                    } else if ("month".equals(strQ)) {
                        i3 = iO;
                    } else if ("dayOfMonth".equals(strQ)) {
                        i4 = iO;
                    } else if ("hourOfDay".equals(strQ)) {
                        i5 = iO;
                    } else if ("minute".equals(strQ)) {
                        i6 = iO;
                    } else if ("second".equals(strQ)) {
                        i7 = iO;
                    }
                }
                c0227ej.v();
                return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Calendar calendar) throws IOException {
                Calendar calendar2 = calendar;
                if (calendar2 == null) {
                    c0370ij.E();
                    return;
                }
                c0370ij.q();
                c0370ij.x(MetaDataControl.YEAR_KEY);
                c0370ij.K(calendar2.get(1));
                c0370ij.x("month");
                c0370ij.K(calendar2.get(2));
                c0370ij.x("dayOfMonth");
                c0370ij.K(calendar2.get(5));
                c0370ij.x("hourOfDay");
                c0370ij.K(calendar2.get(11));
                c0370ij.x("minute");
                c0370ij.K(calendar2.get(12));
                c0370ij.x("second");
                c0370ij.K(calendar2.get(13));
                c0370ij.v();
            }
        };
        x = new Lw() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            public final /* synthetic */ Class b = Calendar.class;
            public final /* synthetic */ Class c = GregorianCalendar.class;

            @Override // defpackage.Lw
            public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
                Class<? super T> rawType = typeToken.getRawType();
                if (rawType == this.b || rawType == this.c) {
                    return typeAdapter4;
                }
                return null;
            }

            public final String toString() {
                return "Factory[type=" + this.b.getName() + "+" + this.c.getName() + ",adapter=" + typeAdapter4 + "]";
            }
        };
        y = new AnonymousClass31(Locale.class, new TypeAdapter<Locale>() { // from class: com.google.gson.internal.bind.TypeAdapters.27
            @Override // com.google.gson.TypeAdapter
            public final Locale read(C0227ej c0227ej) {
                if (c0227ej.W() == 9) {
                    c0227ej.S();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(c0227ej.U(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (strNextToken2 == null && strNextToken3 == null) {
                    return new Locale(strNextToken);
                }
                return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Locale locale) throws IOException {
                Locale locale2 = locale;
                c0370ij.N(locale2 == null ? null : locale2.toString());
            }
        });
        final AnonymousClass28 anonymousClass28 = new AnonymousClass28();
        z = anonymousClass28;
        final Class<Zi> cls2 = Zi.class;
        A = new Lw() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            @Override // defpackage.Lw
            public final <T2> TypeAdapter<T2> a(Gson gson, TypeToken<T2> typeToken) {
                final Class rawType = typeToken.getRawType();
                if (cls2.isAssignableFrom(rawType)) {
                    return (TypeAdapter<T2>) new TypeAdapter<Object>() { // from class: com.google.gson.internal.bind.TypeAdapters.34.1
                        @Override // com.google.gson.TypeAdapter
                        public final Object read(C0227ej c0227ej) {
                            Object obj = anonymousClass28.read(c0227ej);
                            if (obj != null) {
                                Class cls3 = rawType;
                                if (!cls3.isInstance(obj)) {
                                    throw new C0078aj("Expected a " + cls3.getName() + " but was " + obj.getClass().getName() + "; at path " + c0227ej.G());
                                }
                            }
                            return obj;
                        }

                        @Override // com.google.gson.TypeAdapter
                        public final void write(C0370ij c0370ij, Object obj) {
                            anonymousClass28.write(c0370ij, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls2.getName() + ",adapter=" + anonymousClass28 + "]";
            }
        };
        B = new Lw() { // from class: com.google.gson.internal.bind.TypeAdapters.29
            @Override // defpackage.Lw
            public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
                Class<? super T> rawType = typeToken.getRawType();
                if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                    return null;
                }
                if (!rawType.isEnum()) {
                    rawType = rawType.getSuperclass();
                }
                return new EnumTypeAdapter(rawType);
            }
        };
    }

    public static Lw a(final TypeToken typeToken, final SparseIntArrayAdapter sparseIntArrayAdapter) {
        return new Lw() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // defpackage.Lw
            public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken2) {
                if (typeToken2.equals(typeToken)) {
                    return sparseIntArrayAdapter;
                }
                return null;
            }
        };
    }

    public static <TT> Lw b(Class<TT> cls, TypeAdapter<TT> typeAdapter) {
        return new AnonymousClass31(cls, typeAdapter);
    }

    public static <TT> Lw c(Class<TT> cls, Class<TT> cls2, TypeAdapter<? super TT> typeAdapter) {
        return new AnonymousClass32(cls, cls2, typeAdapter);
    }
}
