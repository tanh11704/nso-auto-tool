package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ys, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0953ys extends C0989zs.f {
    public final /* synthetic */ List c;
    public final /* synthetic */ Matrix d;

    public C0953ys(ArrayList arrayList, Matrix matrix) {
        this.c = arrayList;
        this.d = matrix;
    }

    @Override // defpackage.C0989zs.f
    public final void a(Matrix matrix, C0773ts c0773ts, int i, Canvas canvas) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((C0989zs.f) it.next()).a(this.d, c0773ts, i, canvas);
        }
    }
}
