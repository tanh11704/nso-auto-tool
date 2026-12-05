package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: AppItemDao_Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class J2 implements Callable<List<G2>> {
    public final /* synthetic */ InterfaceC0524mu b;
    public final /* synthetic */ I2 c;

    public J2(I2 i2, W2.b bVar) {
        this.c = i2;
        this.b = bVar;
    }

    @Override // java.util.concurrent.Callable
    public final List<G2> call() {
        I2 i2 = this.c;
        Cursor cursorH = C0505mb.H(i2.a, this.b);
        try {
            ArrayList arrayList = new ArrayList(cursorH.getCount());
            while (cursorH.moveToNext()) {
                arrayList.add(I2.i(i2, cursorH));
            }
            cursorH.close();
            return arrayList;
        } catch (Throwable th) {
            cursorH.close();
            throw th;
        }
    }
}
