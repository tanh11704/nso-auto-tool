package defpackage;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Ma {

    /* JADX INFO: compiled from: CoroutineContext.kt */
    public static final class a {

        /* JADX INFO: renamed from: Ma$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoroutineContext.kt */
        public final class C0003a extends AbstractC0657qj implements InterfaceC0367ig<Ma, b, Ma> {
            public static final C0003a b = new C0003a();

            public C0003a() {
                super(2);
            }

            @Override // defpackage.InterfaceC0367ig
            public final Ma a(Ma ma, b bVar) {
                C0862w9 c0862w9;
                Ma ma2 = ma;
                b bVar2 = bVar;
                Bi.e("acc", ma2);
                Bi.e("element", bVar2);
                Ma maMinusKey = ma2.minusKey(bVar2.getKey());
                C0722sd c0722sd = C0722sd.b;
                if (maMinusKey == c0722sd) {
                    return bVar2;
                }
                Ia.a aVar = Ia.a.b;
                Ia ia = (Ia) maMinusKey.get(aVar);
                if (ia == null) {
                    c0862w9 = new C0862w9(maMinusKey, bVar2);
                } else {
                    Ma maMinusKey2 = maMinusKey.minusKey(aVar);
                    if (maMinusKey2 == c0722sd) {
                        return new C0862w9(bVar2, ia);
                    }
                    c0862w9 = new C0862w9(new C0862w9(maMinusKey2, bVar2), ia);
                }
                return c0862w9;
            }
        }
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    public interface b extends Ma {

        /* JADX INFO: compiled from: CoroutineContext.kt */
        public static final class a {
            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends b> E a(b bVar, c<E> cVar) {
                Bi.e("key", cVar);
                if (Bi.a(bVar.getKey(), cVar)) {
                    return bVar;
                }
                return null;
            }

            public static Ma b(b bVar, c<?> cVar) {
                Bi.e("key", cVar);
                return Bi.a(bVar.getKey(), cVar) ? C0722sd.b : bVar;
            }
        }

        c<?> getKey();
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    public interface c<E extends b> {
    }

    <R> R fold(R r, InterfaceC0367ig<? super R, ? super b, ? extends R> interfaceC0367ig);

    <E extends b> E get(c<E> cVar);

    Ma minusKey(c<?> cVar);
}
