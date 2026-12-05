package defpackage;

/* JADX INFO: compiled from: ClassVisitor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Z8 {
    protected final int api;
    protected Z8 cv;

    public Z8(int i) {
        this(i, null);
    }

    private static /* synthetic */ String stringConcat$0(int i) {
        return Yt.c(i, "Unsupported api ");
    }

    public Z8 getDelegate() {
        return this.cv;
    }

    public void visit(int i, int i2, String str, String str2, String str3, String[] strArr) {
        if (this.api < 524288 && (65536 & i2) != 0) {
            throw new UnsupportedOperationException("Records requires ASM8");
        }
        Z8 z8 = this.cv;
        if (z8 != null) {
            z8.visit(i, i2, str, str2, str3, strArr);
        }
    }

    public A1 visitAnnotation(String str, boolean z) {
        Z8 z8 = this.cv;
        if (z8 != null) {
            return z8.visitAnnotation(str, z);
        }
        return null;
    }

    public void visitAttribute(C0964z3 c0964z3) {
        Z8 z8 = this.cv;
        if (z8 != null) {
            z8.visitAttribute(c0964z3);
        }
    }

    public void visitEnd() {
        Z8 z8 = this.cv;
        if (z8 != null) {
            z8.visitEnd();
        }
    }

    public AbstractC0616pe visitField(int i, String str, String str2, String str3, Object obj) {
        Z8 z8 = this.cv;
        if (z8 != null) {
            return z8.visitField(i, str, str2, str3, obj);
        }
        return null;
    }

    public void visitInnerClass(String str, String str2, String str3, int i) {
        Z8 z8 = this.cv;
        if (z8 != null) {
            z8.visitInnerClass(str, str2, str3, i);
        }
    }

    public Ul visitMethod(int i, String str, String str2, String str3, String[] strArr) {
        Z8 z8 = this.cv;
        if (z8 != null) {
            return z8.visitMethod(i, str, str2, str3, strArr);
        }
        return null;
    }

    public AbstractC0588om visitModule(String str, int i, String str2) {
        if (this.api < 393216) {
            throw new UnsupportedOperationException("Module requires ASM6");
        }
        Z8 z8 = this.cv;
        if (z8 != null) {
            return z8.visitModule(str, i, str2);
        }
        return null;
    }

    public void visitNestHost(String str) {
        if (this.api < 458752) {
            throw new UnsupportedOperationException("NestHost requires ASM7");
        }
        Z8 z8 = this.cv;
        if (z8 != null) {
            z8.visitNestHost(str);
        }
    }

    public void visitNestMember(String str) {
        if (this.api < 458752) {
            throw new UnsupportedOperationException("NestMember requires ASM7");
        }
        Z8 z8 = this.cv;
        if (z8 != null) {
            z8.visitNestMember(str);
        }
    }

    public void visitOuterClass(String str, String str2, String str3) {
        Z8 z8 = this.cv;
        if (z8 != null) {
            z8.visitOuterClass(str, str2, str3);
        }
    }

    public void visitPermittedSubclass(String str) {
        if (this.api < 589824) {
            throw new UnsupportedOperationException("PermittedSubclasses requires ASM9");
        }
        Z8 z8 = this.cv;
        if (z8 != null) {
            z8.visitPermittedSubclass(str);
        }
    }

    public AbstractC0807uq visitRecordComponent(String str, String str2, String str3) {
        if (this.api < 524288) {
            throw new UnsupportedOperationException("Record requires ASM8");
        }
        Z8 z8 = this.cv;
        if (z8 != null) {
            return z8.visitRecordComponent(str, str2, str3);
        }
        return null;
    }

    public void visitSource(String str, String str2) {
        Z8 z8 = this.cv;
        if (z8 != null) {
            z8.visitSource(str, str2);
        }
    }

    public A1 visitTypeAnnotation(int i, Mw mw, String str, boolean z) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException("TypeAnnotation requires ASM5");
        }
        Z8 z8 = this.cv;
        if (z8 != null) {
            return z8.visitTypeAnnotation(i, mw, str, z);
        }
        return null;
    }

    public Z8(int i, Z8 z8) {
        if (i != 589824 && i != 524288 && i != 458752 && i != 393216 && i != 327680 && i != 262144 && i != 17432576) {
            throw new IllegalArgumentException(stringConcat$0(i));
        }
        if (i == 17432576) {
            C0468la.a(this);
        }
        this.api = i;
        this.cv = z8;
    }
}
