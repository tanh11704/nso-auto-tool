package com.android.dx.rop.cst;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class CstMethodHandle extends Constant {
    public static final int KIND_GETFIELD = 1;
    public static final int KIND_GETSTATIC = 2;
    public static final int KIND_INVOKEINTERFACE = 9;
    public static final int KIND_INVOKESPECIAL = 7;
    public static final int KIND_INVOKESTATIC = 6;
    public static final int KIND_INVOKEVIRTUAL = 5;
    public static final int KIND_NEWINVOKESPECIAL = 8;
    public static final int KIND_PUTFIELD = 3;
    public static final int KIND_PUTSTATIC = 4;
    private int kind;
    private final Constant ref;

    private CstMethodHandle(int i, Constant constant) {
        this.kind = i;
        this.ref = constant;
    }

    public static CstMethodHandle make(int i, Constant constant) {
        return new CstMethodHandle(i, constant);
    }

    @Override // com.android.dx.rop.cst.Constant
    public int compareTo0(Constant constant) {
        CstMethodHandle cstMethodHandle = (CstMethodHandle) constant;
        if (getKind() == cstMethodHandle.getKind()) {
            return getRef().compareTo(cstMethodHandle.getRef());
        }
        int kind = getKind();
        int kind2 = cstMethodHandle.getKind();
        if (kind == kind2) {
            return 0;
        }
        return kind < kind2 ? -1 : 1;
    }

    public int getKind() {
        return this.kind;
    }

    public Constant getRef() {
        return this.ref;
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
        return this.ref.toString();
    }

    @Override // com.android.dx.rop.cst.Constant
    public String typeName() {
        return "method handle";
    }
}
