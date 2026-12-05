package defpackage;

import android.view.ViewGroup;
import androidx.recyclerview.widget.B;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: renamed from: ue, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FileItemAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0795ue<T> extends RecyclerView.e<RecyclerView.A> {
    public final InterfaceC0658qk<T> c;
    public B<T> d = null;

    public C0795ue(InterfaceC0658qk<T> interfaceC0658qk) {
        this.c = interfaceC0658qk;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public final int a() {
        B<T> b = this.d;
        if (b == null) {
            return 0;
        }
        return b.d + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public final int c(int i) {
        if (i == 0) {
            return 0;
        }
        return ((AbstractC0708s) this.c).j0(this.d.a(i - 1)) ? 2 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.e
    public final void d(RecyclerView.A a, int i) {
        InterfaceC0658qk<T> interfaceC0658qk = this.c;
        if (i == 0) {
            interfaceC0658qk.c((AbstractC0708s.g) a);
            return;
        }
        AbstractC0708s.f fVar = (AbstractC0708s.f) a;
        T tA = this.d.a(i - 1);
        AbstractC0708s abstractC0708s = (AbstractC0708s) interfaceC0658qk;
        abstractC0708s.getClass();
        fVar.w = tA;
        File file = (File) tA;
        fVar.u.setVisibility(file.isDirectory() ? 0 : 8);
        fVar.v.setText(file.getName());
        if (abstractC0708s.j0(tA)) {
            boolean zContains = abstractC0708s.X.contains(tA);
            HashSet<AbstractC0708s<T>.e> hashSet = abstractC0708s.Y;
            if (!zContains) {
                hashSet.remove(fVar);
                ((AbstractC0708s.e) fVar).y.setChecked(false);
            } else {
                AbstractC0708s<T>.e eVar = (AbstractC0708s.e) fVar;
                hashSet.add(eVar);
                eVar.y.setChecked(true);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public final RecyclerView.A e(ViewGroup viewGroup, int i) {
        return this.c.b(viewGroup, i);
    }
}
