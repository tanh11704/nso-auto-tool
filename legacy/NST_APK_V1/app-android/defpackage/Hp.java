package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ProcessingRequest.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Hp {
    public final Rect a;
    public final int b;
    public final int c;
    public final Matrix d;
    public final InterfaceC0417jv e;
    public final String f;
    public final ArrayList g = new ArrayList();
    public final Xj<Void> h;

    public Hp(R7 r7, C0690rh.f fVar, Rect rect, int i, int i2, Matrix matrix, Sq sq, C0607p5.d dVar) {
        this.c = i2;
        this.b = i;
        this.a = rect;
        this.d = matrix;
        this.e = sq;
        this.f = String.valueOf(r7.hashCode());
        List<InterfaceC0430k8> listA = r7.a();
        listA.getClass();
        for (InterfaceC0430k8 interfaceC0430k8 : listA) {
            ArrayList arrayList = this.g;
            interfaceC0430k8.getClass();
            arrayList.add(0);
        }
        this.h = dVar;
    }
}
