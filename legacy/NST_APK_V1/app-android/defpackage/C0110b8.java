package defpackage;

import android.util.Size;
import androidx.camera.core.e;
import java.util.HashSet;

/* JADX INFO: renamed from: b8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureNode.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0110b8 {
    public final HashSet a = new HashSet();
    public Hp b = null;
    public e c;
    public R3 d;
    public b e;

    /* JADX INFO: renamed from: b8$a */
    /* JADX INFO: compiled from: CaptureNode.java */
    public class a implements InterfaceC0725sg<Void> {
        public final /* synthetic */ Hp b;

        public a(Hp hp) {
            this.b = hp;
        }

        @Override // defpackage.InterfaceC0725sg
        public final void a(Throwable th) {
            Pv.a();
            C0110b8 c0110b8 = C0110b8.this;
            if (this.b == c0110b8.b) {
                c0110b8.b = null;
            }
        }

        @Override // defpackage.InterfaceC0725sg
        public final /* bridge */ /* synthetic */ void onSuccess(Void r1) {
        }
    }

    /* JADX INFO: renamed from: b8$b */
    /* JADX INFO: compiled from: CaptureNode.java */
    public static abstract class b {
        public AbstractC0572o6 a = new a();
        public Uh b;

        /* JADX INFO: renamed from: b8$b$a */
        /* JADX INFO: compiled from: CaptureNode.java */
        public class a extends AbstractC0572o6 {
        }

        public abstract Uc<C0798uh> a();

        public abstract Oh b();

        public abstract int c();

        public abstract int d();

        public abstract Uc<Hp> e();

        public abstract Size f();

        public abstract boolean g();
    }

    /* JADX INFO: renamed from: b8$c */
    /* JADX INFO: compiled from: CaptureNode.java */
    public static abstract class c {
        public abstract Uc<androidx.camera.core.c> a();

        public abstract int b();

        public abstract int c();

        public abstract Uc<Hp> d();
    }

    public final int a() {
        int i;
        Pv.a();
        C0509mf.i("The ImageReader is not initialized.", this.c != null);
        e eVar = this.c;
        synchronized (eVar.a) {
            i = eVar.d.i() - eVar.b;
        }
        return i;
    }

    public final void b(androidx.camera.core.c cVar) {
        Pv.a();
        if (this.b == null) {
            cVar.toString();
            C0622pk.a("CaptureNode");
            cVar.close();
            return;
        }
        Object obj = cVar.i().b().a.get(this.b.f);
        obj.getClass();
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        HashSet hashSet = this.a;
        C0509mf.i("Received an unexpected stage id" + iIntValue, hashSet.contains(num));
        hashSet.remove(num);
        R3 r3 = this.d;
        r3.getClass();
        r3.a.accept(cVar);
        if (hashSet.isEmpty()) {
            Hp hp = this.b;
            this.b = null;
            Sq sq = (Sq) hp.e;
            sq.getClass();
            Pv.a();
            if (sq.g) {
                return;
            }
            sq.e.a(null);
        }
    }

    public final void c(Hp hp) {
        Pv.a();
        C0509mf.i("Too many acquire images. Close image to be able to process next.", a() > 0);
        Hp hp2 = this.b;
        HashSet hashSet = this.a;
        C0509mf.i("The previous request is not complete", hp2 == null || hashSet.isEmpty());
        this.b = hp;
        hashSet.addAll(hp.g);
        R3 r3 = this.d;
        r3.getClass();
        r3.b.accept(hp);
        a aVar = new a(hp);
        ExecutorC0470lc executorC0470lcP = C0505mb.p();
        Xj<Void> xj = hp.h;
        xj.a(new C0797ug.b(xj, aVar), executorC0470lcP);
    }

    public final void d(C0798uh c0798uh) {
        Pv.a();
        Hp hp = this.b;
        if (hp != null) {
            Sq sq = (Sq) hp.e;
            sq.getClass();
            Pv.a();
            if (sq.g) {
                return;
            }
            AbstractC0525mv abstractC0525mv = sq.a;
            abstractC0525mv.getClass();
            Pv.a();
            int i = abstractC0525mv.a;
            if (i > 0) {
                abstractC0525mv.a = i - 1;
                C0489lv c0489lv = (C0489lv) sq.b;
                c0489lv.getClass();
                Pv.a();
                c0489lv.a.addFirst(abstractC0525mv);
            } else {
                Pv.a();
                abstractC0525mv.a().execute(new N2(abstractC0525mv, 16, c0798uh));
            }
            sq.a();
            sq.e.b(c0798uh);
        }
    }
}
