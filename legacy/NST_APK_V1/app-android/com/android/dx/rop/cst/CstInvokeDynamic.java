package com.android.dx.rop.cst;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class CstInvokeDynamic extends Constant {
    private final int bootstrapMethodIndex;
    private final CstNat nat;

    private CstInvokeDynamic(int i, CstNat cstNat) {
        this.bootstrapMethodIndex = i;
        this.nat = cstNat;
    }

    public static CstInvokeDynamic make(int i, CstNat cstNat) {
        return new CstInvokeDynamic(i, cstNat);
    }

    @Override // com.android.dx.rop.cst.Constant
    public int compareTo0(Constant constant) {
        CstInvokeDynamic cstInvokeDynamic = (CstInvokeDynamic) constant;
        if (this.bootstrapMethodIndex == cstInvokeDynamic.getBootstrapMethodIndex()) {
            return this.nat.compareTo((Constant) cstInvokeDynamic.getNat());
        }
        int i = this.bootstrapMethodIndex;
        int bootstrapMethodIndex = cstInvokeDynamic.getBootstrapMethodIndex();
        if (i == bootstrapMethodIndex) {
            return 0;
        }
        return i < bootstrapMethodIndex ? -1 : 1;
    }

    public int getBootstrapMethodIndex() {
        return this.bootstrapMethodIndex;
    }

    public CstNat getNat() {
        return this.nat;
    }

    @Override // com.android.dx.rop.cst.Constant
    public boolean isCategory2() {
        return false;
    }

    @Override // com.android.dx.util.ToHuman
    public String toHuman() {
        return "InvokeDynamic(" + this.bootstrapMethodIndex + ", " + this.nat.toHuman() + ")";
    }

    public String toString() {
        return toHuman();
    }

    @Override // com.android.dx.rop.cst.Constant
    public String typeName() {
        return "InvokeDynamic";
    }
}
