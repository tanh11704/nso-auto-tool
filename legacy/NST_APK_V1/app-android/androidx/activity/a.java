package androidx.activity;

import defpackage.J0;
import defpackage.K0;

/* JADX INFO: compiled from: ComponentActivity.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class a implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ K0.a c;
    public final /* synthetic */ ComponentActivity.b d;

    public a(ComponentActivity.b bVar, int i, K0.a aVar) {
        this.d = bVar;
        this.b = i;
        this.c = aVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        J0<O> j0;
        Object obj = this.c.a;
        ComponentActivity.b bVar = this.d;
        String str = (String) bVar.b.get(Integer.valueOf(this.b));
        if (str == null) {
            return;
        }
        androidx.activity.result.a.C0014a c0014a = (androidx.activity.result.a.C0014a) bVar.f.get(str);
        if (c0014a == null || (j0 = c0014a.a) == 0) {
            bVar.h.remove(str);
            bVar.g.put(str, obj);
        } else if (bVar.e.remove(str)) {
            j0.b(obj);
        }
    }
}
