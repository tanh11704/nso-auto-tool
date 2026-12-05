package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: TransitionValues.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ew {
    public final View b;
    public final HashMap a = new HashMap();
    public final ArrayList<AbstractC0921xw> c = new ArrayList<>();

    @Deprecated
    public Ew() {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Ew)) {
            return false;
        }
        Ew ew = (Ew) obj;
        return this.b == ew.b && this.a.equals(ew.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbI = Wn.i("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbI.append(this.b);
        sbI.append("\n");
        String strQ = V0.q(sbI.toString(), "    values:");
        HashMap map = this.a;
        for (String str : map.keySet()) {
            strQ = strQ + "    " + str + ": " + map.get(str) + "\n";
        }
        return strQ;
    }

    public Ew(View view) {
        this.b = view;
    }
}
