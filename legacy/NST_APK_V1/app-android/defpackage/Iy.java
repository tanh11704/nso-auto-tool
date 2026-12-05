package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: WidgetContainer.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Iy extends C0648qa {
    public ArrayList<C0648qa> s0 = new ArrayList<>();

    @Override // defpackage.C0648qa
    public void C() {
        this.s0.clear();
        super.C();
    }

    @Override // defpackage.C0648qa
    public final void F(C0391j5 c0391j5) {
        super.F(c0391j5);
        int size = this.s0.size();
        for (int i = 0; i < size; i++) {
            this.s0.get(i).F(c0391j5);
        }
    }

    public void R() {
        ArrayList<C0648qa> arrayList = this.s0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0648qa c0648qa = this.s0.get(i);
            if (c0648qa instanceof Iy) {
                ((Iy) c0648qa).R();
            }
        }
    }
}
