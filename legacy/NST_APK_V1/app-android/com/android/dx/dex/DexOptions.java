package com.android.dx.dex;

import com.android.dex.DexFormat;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DexOptions {
    public static final boolean ALIGN_64BIT_REGS_SUPPORT = true;
    public boolean ALIGN_64BIT_REGS_IN_OUTPUT_FINISHER = true;
    public int minSdkVersion = 13;
    public boolean forceJumbo = false;

    public boolean canUseDefaultInterfaceMethods() {
        return this.minSdkVersion >= 24;
    }

    public boolean canUseInvokePolymorphic() {
        return this.minSdkVersion >= 26;
    }

    public String getMagic() {
        return DexFormat.apiToMagic(this.minSdkVersion);
    }
}
