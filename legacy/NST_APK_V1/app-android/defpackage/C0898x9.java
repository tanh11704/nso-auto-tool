package defpackage;

import android.util.Size;
import java.util.Comparator;

/* JADX INFO: renamed from: x9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompareSizesByArea.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0898x9 implements Comparator<Size> {
    public final boolean a;

    public C0898x9(boolean z) {
        this.a = z;
    }

    @Override // java.util.Comparator
    public final int compare(Size size, Size size2) {
        Size sizeJ = C0946yl.j(size);
        Size sizeJ2 = C0946yl.j(size2);
        int iSignum = Long.signum((((long) sizeJ.getWidth()) * ((long) sizeJ.getHeight())) - (((long) sizeJ2.getWidth()) * ((long) sizeJ2.getHeight())));
        return this.a ? iSignum * (-1) : iSignum;
    }
}
