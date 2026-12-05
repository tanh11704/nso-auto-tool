package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: nr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RoomSQLiteQuery.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0557nr implements InterfaceC0524mu, InterfaceC0488lu {
    public static final TreeMap<Integer, C0557nr> j = new TreeMap<>();
    public final int b;
    public volatile String c;
    public final long[] d;
    public final double[] e;
    public final String[] f;
    public final byte[][] g;
    public final int[] h;
    public int i;

    public C0557nr(int i) {
        this.b = i;
        int i2 = i + 1;
        this.h = new int[i2];
        this.d = new long[i2];
        this.e = new double[i2];
        this.f = new String[i2];
        this.g = new byte[i2][];
    }

    public static final C0557nr q(int i, String str) {
        TreeMap<Integer, C0557nr> treeMap = j;
        synchronized (treeMap) {
            Map.Entry<Integer, C0557nr> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (entryCeilingEntry == null) {
                C0557nr c0557nr = new C0557nr(i);
                c0557nr.c = str;
                c0557nr.i = i;
                return c0557nr;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            C0557nr value = entryCeilingEntry.getValue();
            value.c = str;
            value.i = i;
            return value;
        }
    }

    @Override // defpackage.InterfaceC0488lu
    public final void F(int i, byte[] bArr) {
        this.h[i] = 5;
        this.g[i] = bArr;
    }

    @Override // defpackage.InterfaceC0524mu
    public final String a() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // defpackage.InterfaceC0488lu
    public final void j(int i, String str) {
        Bi.e("value", str);
        this.h[i] = 4;
        this.f[i] = str;
    }

    @Override // defpackage.InterfaceC0488lu
    public final void l(double d, int i) {
        this.h[i] = 3;
        this.e[i] = d;
    }

    @Override // defpackage.InterfaceC0524mu
    public final void o(InterfaceC0488lu interfaceC0488lu) {
        int i = this.i;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.h[i2];
            if (i3 == 1) {
                interfaceC0488lu.p(i2);
            } else if (i3 == 2) {
                interfaceC0488lu.z(i2, this.d[i2]);
            } else if (i3 == 3) {
                interfaceC0488lu.l(this.e[i2], i2);
            } else if (i3 == 4) {
                String str = this.f[i2];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                interfaceC0488lu.j(i2, str);
            } else if (i3 == 5) {
                byte[] bArr = this.g[i2];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                interfaceC0488lu.F(i2, bArr);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.InterfaceC0488lu
    public final void p(int i) {
        this.h[i] = 1;
    }

    public final void t() {
        TreeMap<Integer, C0557nr> treeMap = j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.b), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it = treeMap.descendingKeySet().iterator();
                Bi.d("queryPool.descendingKeySet().iterator()", it);
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }

    @Override // defpackage.InterfaceC0488lu
    public final void z(int i, long j2) {
        this.h[i] = 2;
        this.d[i] = j2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
