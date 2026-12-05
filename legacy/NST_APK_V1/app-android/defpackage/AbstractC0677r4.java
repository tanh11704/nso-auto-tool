package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0677r4 implements Ga<Object>, Sa, Serializable {
    public final StackTraceElement a() {
        int iIntValue;
        String strC;
        InterfaceC0469lb interfaceC0469lb = (InterfaceC0469lb) getClass().getAnnotation(InterfaceC0469lb.class);
        String str = null;
        if (interfaceC0469lb == null) {
            return null;
        }
        int iV = interfaceC0469lb.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? interfaceC0469lb.l()[iIntValue] : -1;
        C0552nm.a aVar = C0552nm.b;
        C0552nm.a aVar2 = C0552nm.a;
        if (aVar == null) {
            try {
                C0552nm.a aVar3 = new C0552nm.a(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                C0552nm.b = aVar3;
                aVar = aVar3;
            } catch (Exception unused2) {
                C0552nm.b = aVar2;
                aVar = aVar2;
            }
        }
        if (aVar != aVar2) {
            Method method = aVar.a;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = aVar.b;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = aVar.c;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = interfaceC0469lb.c();
        } else {
            strC = str + '/' + interfaceC0469lb.c();
        }
        return new StackTraceElement(strC, interfaceC0469lb.m(), interfaceC0469lb.f(), i);
    }

    @Override // defpackage.Sa
    public final Sa b() {
        return null;
    }

    @Override // defpackage.Ga
    public final void d(Object obj) {
        Bi.b(null);
        try {
            if (e(obj) == Ra.COROUTINE_SUSPENDED) {
                return;
            }
        } catch (Throwable th) {
            C0509mf.n(th);
        }
        f();
        throw null;
    }

    public abstract Object e(Object obj);

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objA = a();
        if (objA == null) {
            objA = getClass().getName();
        }
        sb.append(objA);
        return sb.toString();
    }

    public void f() {
    }
}
