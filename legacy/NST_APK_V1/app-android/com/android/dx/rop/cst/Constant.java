package com.android.dx.rop.cst;

import com.android.dx.util.ToHuman;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Constant implements ToHuman, Comparable<Constant> {
    public abstract int compareTo0(Constant constant);

    public abstract boolean isCategory2();

    public abstract String typeName();

    @Override // java.lang.Comparable
    public final int compareTo(Constant constant) {
        Class<?> cls = getClass();
        Class<?> cls2 = constant.getClass();
        return cls != cls2 ? cls.getName().compareTo(cls2.getName()) : compareTo0(constant);
    }
}
