package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: hx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UnsafeAllocator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0349hx extends AbstractC0713s4 {
    public final /* synthetic */ Method c;

    public C0349hx(Method method) {
        this.c = method;
    }

    @Override // defpackage.AbstractC0713s4
    public final <T> T e(Class<T> cls) {
        AbstractC0713s4.b(cls);
        return (T) this.c.invoke(null, cls, Object.class);
    }
}
