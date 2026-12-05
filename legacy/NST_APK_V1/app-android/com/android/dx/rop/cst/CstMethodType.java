package com.android.dx.rop.cst;

import com.android.dx.rop.type.Prototype;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class CstMethodType extends Constant {
    private final Prototype prototype;

    private CstMethodType(CstString cstString) {
        this.prototype = Prototype.fromDescriptor(cstString.getString());
    }

    public static CstMethodType make(CstString cstString) {
        return new CstMethodType(cstString);
    }

    @Override // com.android.dx.rop.cst.Constant
    public int compareTo0(Constant constant) {
        return this.prototype.getDescriptor().compareTo(((CstMethodType) constant).getValue().getDescriptor());
    }

    public Prototype getValue() {
        return this.prototype;
    }

    @Override // com.android.dx.rop.cst.Constant
    public boolean isCategory2() {
        return false;
    }

    @Override // com.android.dx.util.ToHuman
    public String toHuman() {
        return toString();
    }

    public String toString() {
        return this.prototype.getDescriptor();
    }

    @Override // com.android.dx.rop.cst.Constant
    public String typeName() {
        return "method type";
    }
}
