package defpackage;

/* JADX INFO: compiled from: MethodVisitor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Ul {
    private static final String REQUIRES_ASM5 = "This feature requires ASM5";
    protected final int api;
    protected Ul mv;

    public Ul(int i) {
        this(i, null);
    }

    private static /* synthetic */ String stringConcat$0(int i) {
        return Yt.c(i, "Unsupported api ");
    }

    public Ul getDelegate() {
        return this.mv;
    }

    public void visitAnnotableParameterCount(int i, boolean z) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitAnnotableParameterCount(i, z);
        }
    }

    public A1 visitAnnotation(String str, boolean z) {
        Ul ul = this.mv;
        if (ul != null) {
            return ul.visitAnnotation(str, z);
        }
        return null;
    }

    public A1 visitAnnotationDefault() {
        Ul ul = this.mv;
        if (ul != null) {
            return ul.visitAnnotationDefault();
        }
        return null;
    }

    public void visitAttribute(C0964z3 c0964z3) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitAttribute(c0964z3);
        }
    }

    public void visitCode() {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitCode();
        }
    }

    public void visitEnd() {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitEnd();
        }
    }

    public void visitFieldInsn(int i, String str, String str2, String str3) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitFieldInsn(i, str, str2, str3);
        }
    }

    public void visitFrame(int i, int i2, Object[] objArr, int i3, Object[] objArr2) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitFrame(i, i2, objArr, i3, objArr2);
        }
    }

    public void visitIincInsn(int i, int i2) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitIincInsn(i, i2);
        }
    }

    public void visitInsn(int i) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitInsn(i);
        }
    }

    public A1 visitInsnAnnotation(int i, Mw mw, String str, boolean z) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        Ul ul = this.mv;
        if (ul != null) {
            return ul.visitInsnAnnotation(i, mw, str, z);
        }
        return null;
    }

    public void visitIntInsn(int i, int i2) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitIntInsn(i, i2);
        }
    }

    public void visitInvokeDynamicInsn(String str, String str2, Dg dg, Object... objArr) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitInvokeDynamicInsn(str, str2, dg, objArr);
        }
    }

    public void visitJumpInsn(int i, C0621pj c0621pj) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitJumpInsn(i, c0621pj);
        }
    }

    public void visitLabel(C0621pj c0621pj) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitLabel(c0621pj);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        if (r1 != 11) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void visitLdcInsn(Object obj) {
        int i = this.api;
        if (i < 327680) {
            if (!(obj instanceof Dg)) {
                if (obj instanceof Kw) {
                    int i2 = ((Kw) obj).a;
                    if (i2 == 12) {
                        i2 = 10;
                    }
                }
            }
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        if (i < 458752 && (obj instanceof C0432ka)) {
            throw new UnsupportedOperationException("This feature requires ASM7");
        }
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitLdcInsn(obj);
        }
    }

    public void visitLineNumber(int i, C0621pj c0621pj) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitLineNumber(i, c0621pj);
        }
    }

    public void visitLocalVariable(String str, String str2, String str3, C0621pj c0621pj, C0621pj c0621pj2, int i) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitLocalVariable(str, str2, str3, c0621pj, c0621pj2, i);
        }
    }

    public A1 visitLocalVariableAnnotation(int i, Mw mw, C0621pj[] c0621pjArr, C0621pj[] c0621pjArr2, int[] iArr, String str, boolean z) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        Ul ul = this.mv;
        if (ul != null) {
            return ul.visitLocalVariableAnnotation(i, mw, c0621pjArr, c0621pjArr2, iArr, str, z);
        }
        return null;
    }

    public void visitLookupSwitchInsn(C0621pj c0621pj, int[] iArr, C0621pj[] c0621pjArr) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitLookupSwitchInsn(c0621pj, iArr, c0621pjArr);
        }
    }

    public void visitMaxs(int i, int i2) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitMaxs(i, i2);
        }
    }

    @Deprecated
    public void visitMethodInsn(int i, String str, String str2, String str3) {
        visitMethodInsn(i | (this.api < 327680 ? 256 : 0), str, str2, str3, i == 185);
    }

    public void visitMultiANewArrayInsn(String str, int i) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitMultiANewArrayInsn(str, i);
        }
    }

    public void visitParameter(String str, int i) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitParameter(str, i);
        }
    }

    public A1 visitParameterAnnotation(int i, String str, boolean z) {
        Ul ul = this.mv;
        if (ul != null) {
            return ul.visitParameterAnnotation(i, str, z);
        }
        return null;
    }

    public void visitTableSwitchInsn(int i, int i2, C0621pj c0621pj, C0621pj... c0621pjArr) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitTableSwitchInsn(i, i2, c0621pj, c0621pjArr);
        }
    }

    public A1 visitTryCatchAnnotation(int i, Mw mw, String str, boolean z) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        Ul ul = this.mv;
        if (ul != null) {
            return ul.visitTryCatchAnnotation(i, mw, str, z);
        }
        return null;
    }

    public void visitTryCatchBlock(C0621pj c0621pj, C0621pj c0621pj2, C0621pj c0621pj3, String str) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitTryCatchBlock(c0621pj, c0621pj2, c0621pj3, str);
        }
    }

    public A1 visitTypeAnnotation(int i, Mw mw, String str, boolean z) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        Ul ul = this.mv;
        if (ul != null) {
            return ul.visitTypeAnnotation(i, mw, str, z);
        }
        return null;
    }

    public void visitTypeInsn(int i, String str) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitTypeInsn(i, str);
        }
    }

    public void visitVarInsn(int i, int i2) {
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitVarInsn(i, i2);
        }
    }

    public Ul(int i, Ul ul) {
        if (i != 589824 && i != 524288 && i != 458752 && i != 393216 && i != 327680 && i != 262144 && i != 17432576) {
            throw new IllegalArgumentException(stringConcat$0(i));
        }
        if (i == 17432576) {
            C0468la.a(this);
        }
        this.api = i;
        this.mv = ul;
    }

    public void visitMethodInsn(int i, String str, String str2, String str3, boolean z) {
        if (this.api < 327680 && (i & 256) == 0) {
            if (z == (i == 185)) {
                visitMethodInsn(i, str, str2, str3);
                return;
            }
            throw new UnsupportedOperationException("INVOKESPECIAL/STATIC on interfaces requires ASM5");
        }
        Ul ul = this.mv;
        if (ul != null) {
            ul.visitMethodInsn(i & (-257), str, str2, str3, z);
        }
    }
}
