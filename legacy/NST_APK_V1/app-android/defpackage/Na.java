package defpackage;

/* JADX INFO: compiled from: CoroutineDispatcher.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Na extends AbstractC0529n implements Ia {
    public static final a b = new a();

    /* JADX INFO: compiled from: CoroutineDispatcher.kt */
    public static final class a extends AbstractC0565o<Ia, Na> {

        /* JADX INFO: renamed from: Na$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoroutineDispatcher.kt */
        public static final class C0006a extends AbstractC0657qj implements Uf<Ma.b, Na> {
            public static final C0006a b = new C0006a();

            public C0006a() {
                super(1);
            }

            @Override // defpackage.Uf
            public final Na d(Ma.b bVar) {
                Ma.b bVar2 = bVar;
                if (bVar2 instanceof Na) {
                    return (Na) bVar2;
                }
                return null;
            }
        }

        public a() {
            super(Ia.a.b, C0006a.b);
        }
    }

    public Na() {
        super(Ia.a.b);
    }

    @Override // defpackage.Ia
    public final void G(Ga<?> ga) {
        ((C0614pc) ga).j();
    }

    public abstract void J(Ma ma, Runnable runnable);

    public boolean K() {
        return !(this instanceof C0098ax);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to Na for r3v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // defpackage.AbstractC0529n, defpackage.Ma
    public final <E extends Ma.b> E get(Ma.c<E> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            defpackage.Bi.e(r0, r4)
            boolean r1 = r4 instanceof defpackage.AbstractC0565o
            r2 = 0
            if (r1 == 0) goto L27
            o r4 = (defpackage.AbstractC0565o) r4
            Ma$c r1 = r3.getKey()
            defpackage.Bi.e(r0, r1)
            if (r1 == r4) goto L19
            Ma$c<?> r0 = r4.c
            if (r0 != r1) goto L2c
        L19:
            Uf<Ma$b, E extends B> r4 = r4.b
            java.lang.Object r4 = r4.d(r3)
            Ma$b r4 = (Ma.b) r4
            boolean r0 = r4 instanceof Ma.b
            if (r0 == 0) goto L2c
            r2 = r4
            goto L2c
        L27:
            Ia$a r0 = Ia.a.b
            if (r0 != r4) goto L2c
            r2 = r3
        L2c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Na.get(Ma$c):Ma$b");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to Na for r3v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // defpackage.AbstractC0529n, defpackage.Ma
    public final defpackage.Ma minusKey(Ma.c<?> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            defpackage.Bi.e(r0, r4)
            boolean r1 = r4 instanceof defpackage.AbstractC0565o
            sd r2 = defpackage.C0722sd.b
            if (r1 == 0) goto L27
            o r4 = (defpackage.AbstractC0565o) r4
            Ma$c r1 = r3.getKey()
            defpackage.Bi.e(r0, r1)
            if (r1 == r4) goto L1a
            Ma$c<?> r0 = r4.c
            if (r0 != r1) goto L25
        L1a:
            Uf<Ma$b, E extends B> r4 = r4.b
            java.lang.Object r4 = r4.d(r3)
            Ma$b r4 = (Ma.b) r4
            if (r4 == 0) goto L25
            goto L2b
        L25:
            r2 = r3
            goto L2b
        L27:
            Ia$a r0 = Ia.a.b
            if (r0 != r4) goto L25
        L2b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Na.minusKey(Ma$c):Ma");
    }

    @Override // defpackage.Ia
    public final C0614pc o(Ha ha) {
        return new C0614pc(this, ha);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + C0505mb.u(this);
    }
}
