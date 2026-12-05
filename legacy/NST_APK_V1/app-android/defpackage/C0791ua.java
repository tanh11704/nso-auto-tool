package defpackage;

import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

/* JADX INFO: renamed from: ua, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstructorConstructor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0791ua {
    public final Map<Type, InterfaceC0799ui<?>> a;
    public final boolean b;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: ua$a */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    public class a<T> implements InterfaceC0804un<T> {
        public final /* synthetic */ InterfaceC0799ui b;

        public a(InterfaceC0799ui interfaceC0799ui, Type type) {
            this.b = interfaceC0799ui;
        }

        @Override // defpackage.InterfaceC0804un
        public final T k() {
            return (T) this.b.a();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: ua$b */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    public class b<T> implements InterfaceC0804un<T> {
        public final /* synthetic */ InterfaceC0799ui b;

        public b(InterfaceC0799ui interfaceC0799ui, Type type) {
            this.b = interfaceC0799ui;
        }

        @Override // defpackage.InterfaceC0804un
        public final T k() {
            return (T) this.b.a();
        }
    }

    public C0791ua(Map<Type, InterfaceC0799ui<?>> map, boolean z) {
        this.a = map;
        this.b = z;
    }

    public final <T> InterfaceC0804un<T> a(TypeToken<T> typeToken) {
        String string;
        InterfaceC0804un<T> tc;
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        Map<Type, InterfaceC0799ui<?>> map = this.a;
        InterfaceC0799ui<?> interfaceC0799ui = map.get(type);
        if (interfaceC0799ui != null) {
            return new a(interfaceC0799ui, type);
        }
        InterfaceC0799ui<?> interfaceC0799ui2 = map.get(rawType);
        if (interfaceC0799ui2 != null) {
            return new b(interfaceC0799ui2, type);
        }
        InterfaceC0804un<T> c0505mb = null;
        if (Modifier.isAbstract(rawType.getModifiers())) {
            tc = null;
        } else {
            try {
                Constructor<? super T> declaredConstructor = rawType.getDeclaredConstructor(null);
                try {
                    declaredConstructor.setAccessible(true);
                    string = null;
                } catch (Exception e) {
                    StringBuilder sb = new StringBuilder("Failed making constructor '");
                    StringBuilder sb2 = new StringBuilder(declaredConstructor.getDeclaringClass().getName());
                    sb2.append('#');
                    sb2.append(declaredConstructor.getDeclaringClass().getSimpleName());
                    sb2.append('(');
                    Class<?>[] parameterTypes = declaredConstructor.getParameterTypes();
                    for (int i = 0; i < parameterTypes.length; i++) {
                        if (i > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(parameterTypes[i].getSimpleName());
                    }
                    sb2.append(')');
                    sb.append(sb2.toString());
                    sb.append("' accessible; either change its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: ");
                    sb.append(e.getMessage());
                    string = sb.toString();
                }
                tc = string != null ? new Tc(string, 1) : new C0646q8(1, declaredConstructor);
            } catch (NoSuchMethodException unused) {
                tc = null;
            }
        }
        if (tc != null) {
            return tc;
        }
        if (Collection.class.isAssignableFrom(rawType)) {
            if (SortedSet.class.isAssignableFrom(rawType)) {
                c0505mb = new C0548ni(23);
            } else if (EnumSet.class.isAssignableFrom(rawType)) {
                c0505mb = new C0646q8(2, type);
            } else if (Set.class.isAssignableFrom(rawType)) {
                c0505mb = new C0548ni(24);
            } else {
                c0505mb = Queue.class.isAssignableFrom(rawType) ? new C0505mb(20) : new C0548ni(25);
            }
        } else if (Map.class.isAssignableFrom(rawType)) {
            if (rawType == EnumMap.class) {
                c0505mb = new V1(4, type);
            } else if (ConcurrentNavigableMap.class.isAssignableFrom(rawType)) {
                c0505mb = new C0505mb(17);
            } else if (ConcurrentMap.class.isAssignableFrom(rawType)) {
                c0505mb = new C0548ni(21);
            } else if (SortedMap.class.isAssignableFrom(rawType)) {
                c0505mb = new C0505mb(18);
            } else {
                c0505mb = (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(TypeToken.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new C0505mb(19) : new C0548ni(22);
            }
        }
        if (c0505mb != null) {
            return c0505mb;
        }
        if (this.b) {
            return new C0282g2(rawType);
        }
        return new C0755ta("Unable to create instance of " + rawType + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.", 0);
    }

    public final String toString() {
        return this.a.toString();
    }
}
