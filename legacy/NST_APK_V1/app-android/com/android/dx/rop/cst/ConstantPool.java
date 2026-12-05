package com.android.dx.rop.cst;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ConstantPool {
    Constant get(int i);

    Constant get0Ok(int i);

    Constant getOrNull(int i);

    int size();
}
