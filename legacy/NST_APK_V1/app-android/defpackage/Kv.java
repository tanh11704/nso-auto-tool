package defpackage;

/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Kv {
    public static final C0755ta a = new C0755ta("NO_THREAD_ELEMENTS", 2);

    /* JADX INFO: compiled from: ThreadContext.kt */
    public static final class a extends AbstractC0657qj implements InterfaceC0367ig<Object, Ma.b, Object> {
        public static final a b = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.InterfaceC0367ig
        public final Object a(Object obj, Ma.b bVar) {
            Ma.b bVar2 = bVar;
            if (!(bVar2 instanceof Jv)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num == null ? 1 : num.intValue();
            return iIntValue == 0 ? bVar2 : Integer.valueOf(iIntValue + 1);
        }
    }

    /* JADX INFO: compiled from: ThreadContext.kt */
    public static final class b extends AbstractC0657qj implements InterfaceC0367ig<Jv<?>, Ma.b, Jv<?>> {
        public static final b b = new b();

        public b() {
            super(2);
        }

        @Override // defpackage.InterfaceC0367ig
        public final Jv<?> a(Jv<?> jv, Ma.b bVar) {
            Jv<?> jv2 = jv;
            Ma.b bVar2 = bVar;
            if (jv2 != null) {
                return jv2;
            }
            if (bVar2 instanceof Jv) {
                return (Jv) bVar2;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ThreadContext.kt */
    public static final class c extends AbstractC0657qj implements InterfaceC0367ig<Ov, Ma.b, Ov> {
        public static final c b = new c();

        public c() {
            super(2);
        }

        @Override // defpackage.InterfaceC0367ig
        public final Ov a(Ov ov, Ma.b bVar) {
            Ov ov2 = ov;
            Ma.b bVar2 = bVar;
            if (bVar2 instanceof Jv) {
                Jv<Object> jv = (Jv) bVar2;
                String strE = jv.E(ov2.a);
                int i = ov2.d;
                ov2.b[i] = strE;
                ov2.d = i + 1;
                ov2.c[i] = jv;
            }
            return ov2;
        }
    }

    public static final void a(Ma ma, Object obj) {
        if (obj == a) {
            return;
        }
        if (!(obj instanceof Ov)) {
            Object objFold = ma.fold(null, b.b);
            if (objFold == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            }
            ((Jv) objFold).u(obj);
            return;
        }
        Ov ov = (Ov) obj;
        Jv<Object>[] jvArr = ov.c;
        int length = jvArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            Jv<Object> jv = jvArr[length];
            Bi.b(jv);
            jv.u(ov.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    public static final Object b(Ma ma, Object obj) {
        if (obj == null) {
            obj = ma.fold(0, a.b);
            Bi.b(obj);
        }
        if (obj == 0) {
            return a;
        }
        return obj instanceof Integer ? ma.fold(new Ov(ma, ((Number) obj).intValue()), c.b) : ((Jv) obj).E(ma);
    }
}
