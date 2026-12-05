package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayMap.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0461l3 extends Kk {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ C0461l3(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.Kk
    public final void a() {
        switch (this.d) {
            case 0:
                ((C0497m3) this.e).clear();
                break;
            default:
                ((C0605p3) this.e).clear();
                break;
        }
    }

    @Override // defpackage.Kk
    public final Object b(int i, int i2) {
        switch (this.d) {
            case 0:
                return ((C0497m3) this.e).c[(i << 1) + i2];
            default:
                return ((C0605p3) this.e).c[i];
        }
    }

    @Override // defpackage.Kk
    public final Map c() {
        switch (this.d) {
            case 0:
                return (C0497m3) this.e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // defpackage.Kk
    public final int d() {
        switch (this.d) {
            case 0:
                return ((C0497m3) this.e).d;
            default:
                return ((C0605p3) this.e).d;
        }
    }

    @Override // defpackage.Kk
    public final int e(Object obj) {
        switch (this.d) {
            case 0:
                return ((C0497m3) this.e).g(obj);
            default:
                return ((C0605p3) this.e).indexOf(obj);
        }
    }

    @Override // defpackage.Kk
    public final int f(Object obj) {
        switch (this.d) {
            case 0:
                return ((C0497m3) this.e).i(obj);
            default:
                return ((C0605p3) this.e).indexOf(obj);
        }
    }

    @Override // defpackage.Kk
    public final void g(Object obj, Object obj2) {
        switch (this.d) {
            case 0:
                ((C0497m3) this.e).put(obj, obj2);
                break;
            default:
                ((C0605p3) this.e).add(obj);
                break;
        }
    }

    @Override // defpackage.Kk
    public final void h(int i) {
        switch (this.d) {
            case 0:
                ((C0497m3) this.e).k(i);
                break;
            default:
                ((C0605p3) this.e).f(i);
                break;
        }
    }

    @Override // defpackage.Kk
    public final Object i(int i, Object obj) {
        switch (this.d) {
            case 0:
                int i2 = (i << 1) + 1;
                Object[] objArr = ((C0497m3) this.e).c;
                Object obj2 = objArr[i2];
                objArr[i2] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
