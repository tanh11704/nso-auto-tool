package defpackage;

import android.util.ArrayMap;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.c;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: gn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NoMetadataImageReader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0303gn implements Nh {
    public final Nh a;
    public Hp b;

    public C0303gn(Nh nh) {
        this.a = nh;
    }

    @Override // defpackage.Nh
    public final Surface a() {
        return this.a.a();
    }

    @Override // defpackage.Nh
    public final int b() {
        return this.a.b();
    }

    @Override // defpackage.Nh
    public final int c() {
        return this.a.c();
    }

    @Override // defpackage.Nh
    public final void close() {
        this.a.close();
    }

    public final C0630ps d(c cVar) {
        if (cVar == null) {
            return null;
        }
        C0509mf.i("Pending request should not be null", this.b != null);
        Hp hp = this.b;
        Pair pair = new Pair(hp.f, hp.g.get(0));
        C0381iv c0381iv = C0381iv.b;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        C0381iv c0381iv2 = new C0381iv(arrayMap);
        this.b = null;
        return new C0630ps(cVar, new Size(cVar.c(), cVar.b()), new C0787u6(new C0815uy(null, c0381iv2, cVar.i().getTimestamp())));
    }

    @Override // defpackage.Nh
    public final c e() {
        return d(this.a.e());
    }

    @Override // defpackage.Nh
    public final int f() {
        return this.a.f();
    }

    @Override // defpackage.Nh
    public final void g() {
        this.a.g();
    }

    @Override // defpackage.Nh
    public final void h(Nh.a aVar, Executor executor) {
        this.a.h(new E2(this, aVar), executor);
    }

    @Override // defpackage.Nh
    public final int i() {
        return this.a.i();
    }

    @Override // defpackage.Nh
    public final c j() {
        return d(this.a.j());
    }
}
