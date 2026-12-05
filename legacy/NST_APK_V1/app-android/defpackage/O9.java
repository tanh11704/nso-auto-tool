package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: CompositeDisposable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class O9 implements InterfaceC0865wc, InterfaceC0901xc {
    public final /* synthetic */ int b;
    public volatile boolean c;
    public Object d;

    public /* synthetic */ O9(int i) {
        this.b = i;
    }

    private final boolean e(InterfaceC0865wc interfaceC0865wc) {
        C0840vn.b("disposable is null", interfaceC0865wc);
        if (!this.c) {
            synchronized (this) {
                try {
                    if (!this.c) {
                        Yn yn = (Yn) this.d;
                        if (yn == null) {
                            yn = new Yn();
                            this.d = yn;
                        }
                        yn.a(interfaceC0865wc);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        interfaceC0865wc.c();
        return false;
    }

    private final boolean g(InterfaceC0865wc interfaceC0865wc) {
        Object obj;
        C0840vn.b("disposables is null", interfaceC0865wc);
        if (this.c) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.c) {
                    return false;
                }
                Yn yn = (Yn) this.d;
                if (yn != null) {
                    Object[] objArr = (Object[]) yn.d;
                    int i = yn.a;
                    int iHashCode = interfaceC0865wc.hashCode() * (-1640531527);
                    int i2 = (iHashCode ^ (iHashCode >>> 16)) & i;
                    Object obj2 = objArr[i2];
                    if (obj2 != null) {
                        if (obj2.equals(interfaceC0865wc)) {
                            yn.c(i2, i, objArr);
                        } else {
                            do {
                                i2 = (i2 + 1) & i;
                                obj = objArr[i2];
                                if (obj == null) {
                                }
                            } while (!obj.equals(interfaceC0865wc));
                            yn.c(i2, i, objArr);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void h(Yn yn) {
        if (yn == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : (Object[]) yn.d) {
            if (obj instanceof InterfaceC0865wc) {
                try {
                    ((InterfaceC0865wc) obj).c();
                } catch (Throwable th) {
                    C0505mb.J(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new P9(arrayList);
            }
            throw Gd.a((Throwable) arrayList.get(0));
        }
    }

    private final void i() {
        if (this.c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                Yn yn = (Yn) this.d;
                this.d = null;
                h(yn);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC0901xc
    public final boolean a(InterfaceC0865wc interfaceC0865wc) {
        switch (this.b) {
            case 0:
                return e(interfaceC0865wc);
            default:
                if (!this.c) {
                    synchronized (this) {
                        try {
                            if (!this.c) {
                                LinkedList linkedList = (LinkedList) this.d;
                                if (linkedList == null) {
                                    linkedList = new LinkedList();
                                    this.d = linkedList;
                                }
                                linkedList.add(interfaceC0865wc);
                                return true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                interfaceC0865wc.c();
                return false;
        }
    }

    @Override // defpackage.InterfaceC0901xc
    public final boolean b(InterfaceC0865wc interfaceC0865wc) {
        switch (this.b) {
            case 0:
                return g(interfaceC0865wc);
            default:
                C0840vn.b("Disposable item is null", interfaceC0865wc);
                boolean z = false;
                if (!this.c) {
                    synchronized (this) {
                        try {
                            if (!this.c) {
                                LinkedList linkedList = (LinkedList) this.d;
                                if (linkedList != null && linkedList.remove(interfaceC0865wc)) {
                                    z = true;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    break;
                }
                return z;
        }
    }

    @Override // defpackage.InterfaceC0865wc
    public final void c() {
        switch (this.b) {
            case 0:
                i();
                return;
            default:
                if (this.c) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (!this.c) {
                            this.c = true;
                            LinkedList linkedList = (LinkedList) this.d;
                            ArrayList arrayList = null;
                            this.d = null;
                            if (linkedList != null) {
                                Iterator it = linkedList.iterator();
                                while (it.hasNext()) {
                                    try {
                                        ((InterfaceC0865wc) it.next()).c();
                                    } catch (Throwable th) {
                                        C0505mb.J(th);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(th);
                                    }
                                }
                                if (arrayList != null) {
                                    if (arrayList.size() != 1) {
                                        throw new P9(arrayList);
                                    }
                                    throw Gd.a((Throwable) arrayList.get(0));
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }

    @Override // defpackage.InterfaceC0901xc
    public final boolean d(InterfaceC0865wc interfaceC0865wc) {
        switch (this.b) {
            case 0:
                if (!b(interfaceC0865wc)) {
                    return false;
                }
                interfaceC0865wc.c();
                return true;
            default:
                if (!b(interfaceC0865wc)) {
                    return false;
                }
                ((Rr) interfaceC0865wc).c();
                return true;
        }
    }

    public void f() {
        if (this.c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.c) {
                    return;
                }
                Yn yn = (Yn) this.d;
                this.d = null;
                h(yn);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
