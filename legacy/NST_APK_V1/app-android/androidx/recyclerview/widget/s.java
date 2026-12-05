package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import com.mascotcapsule.micro3d.v3.Graphics3D;

/* JADX INFO: compiled from: OrientationHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class s {
    public final RecyclerView.m a;
    public int b = Graphics3D.COMMAND_END;
    public final Rect c = new Rect();

    public s(RecyclerView.m mVar) {
        this.a = mVar;
    }

    public static s a(RecyclerView.m mVar, int i) {
        if (i == 0) {
            return new q(mVar);
        }
        if (i == 1) {
            return new r(mVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public final int m() {
        if (Integer.MIN_VALUE == this.b) {
            return 0;
        }
        return l() - this.b;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i);
}
