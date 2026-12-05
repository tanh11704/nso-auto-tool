package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: DependencyNode.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Sb implements Qb {
    public final Ky d;
    public int f;
    public int g;
    public Ky a = null;
    public boolean b = false;
    public boolean c = false;
    public int e = 1;
    public int h = 1;
    public C0398jc i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public Sb(Ky ky) {
        this.d = ky;
    }

    @Override // defpackage.Qb
    public final void a(Qb qb) {
        ArrayList<Sb> arrayList = this.l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((Sb) it.next()).j) {
                return;
            }
        }
        this.c = true;
        Ky ky = this.a;
        if (ky != null) {
            ky.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        Sb sb = null;
        int i = 0;
        for (Sb sb2 : arrayList) {
            if (!(sb2 instanceof C0398jc)) {
                i++;
                sb = sb2;
            }
        }
        if (sb != null && i == 1 && sb.j) {
            C0398jc c0398jc = this.i;
            if (c0398jc != null) {
                if (!c0398jc.j) {
                    return;
                } else {
                    this.f = this.h * c0398jc.g;
                }
            }
            d(sb.g + this.f);
        }
        Ky ky2 = this.a;
        if (ky2 != null) {
            ky2.a(this);
        }
    }

    public final void b(Qb qb) {
        this.k.add(qb);
        if (this.j) {
            qb.a(qb);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (Qb qb : this.k) {
            qb.a(qb);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.j0);
        sb.append(":");
        switch (this.e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
