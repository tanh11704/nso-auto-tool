package defpackage;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Dd extends Na {
    public long c;
    public boolean d;
    public C0533n3<AbstractC0685rc<?>> e;

    public final void L() {
        long j = this.c - 4294967296L;
        this.c = j;
        if (j <= 0 && this.d) {
            shutdown();
        }
    }

    public final void M(AbstractC0685rc<?> abstractC0685rc) {
        C0533n3<AbstractC0685rc<?>> c0533n3 = this.e;
        if (c0533n3 == null) {
            c0533n3 = new C0533n3<>();
            this.e = c0533n3;
        }
        Object[] objArr = c0533n3.a;
        int i = c0533n3.c;
        objArr[i] = abstractC0685rc;
        int length = (objArr.length - 1) & (i + 1);
        c0533n3.c = length;
        int i2 = c0533n3.b;
        if (length == i2) {
            int length2 = objArr.length;
            Object[] objArr2 = new Object[length2 << 1];
            C0641q3.B(0, i2, objArr, objArr.length, objArr2);
            Object[] objArr3 = c0533n3.a;
            int length3 = objArr3.length;
            int i3 = c0533n3.b;
            C0641q3.B(length3 - i3, 0, objArr3, i3, objArr2);
            c0533n3.a = objArr2;
            c0533n3.b = 0;
            c0533n3.c = length2;
        }
    }

    public final boolean N() {
        C0533n3<AbstractC0685rc<?>> c0533n3 = this.e;
        if (c0533n3 == null) {
            return false;
        }
        int i = c0533n3.b;
        Object obj = null;
        if (i != c0533n3.c) {
            Object[] objArr = c0533n3.a;
            Object obj2 = objArr[i];
            objArr[i] = null;
            c0533n3.b = (i + 1) & (objArr.length - 1);
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
            }
            obj = obj2;
        }
        AbstractC0685rc abstractC0685rc = (AbstractC0685rc) obj;
        if (abstractC0685rc == null) {
            return false;
        }
        abstractC0685rc.run();
        return true;
    }

    public void shutdown() {
    }
}
