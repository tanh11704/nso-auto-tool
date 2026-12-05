package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: fx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UnsafeAllocator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0277fx extends AbstractC0713s4 {
    public final /* synthetic */ Method c;
    public final /* synthetic */ Object d;

    public C0277fx(Method method, Object obj) {
        this.c = method;
        this.d = obj;
    }

    @Override // defpackage.AbstractC0713s4
    public final <T> T e(Class<T> cls) {
        AbstractC0713s4.b(cls);
        return (T) this.c.invoke(this.d, cls);
    }
}
