package defpackage;

import android.os.Bundle;
import android.os.Looper;
import android.widget.TextView;
import androidx.recyclerview.widget.B;
import java.io.File;
import java.io.PrintWriter;

/* JADX INFO: renamed from: ck, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LoaderManagerImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0157ck extends AbstractC0122bk {
    public final Cj a;
    public final c b;

    /* JADX INFO: renamed from: ck$a */
    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class a<D> extends Em<D> implements C0079ak.a<D> {
        public final int l = 0;
        public final Bundle m = null;
        public final C0079ak<D> n;
        public Cj o;
        public b<D> p;
        public C0079ak<D> q;

        public a(C0903xe c0903xe, C0079ak c0079ak) {
            this.n = c0903xe;
            this.q = c0079ak;
            if (c0903xe.b != null) {
                throw new IllegalStateException("There is already a listener registered");
            }
            c0903xe.b = this;
            c0903xe.a = 0;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.io.File] */
        @Override // androidx.lifecycle.LiveData
        public final void g() {
            C0079ak<D> c0079ak = this.n;
            c0079ak.c = true;
            c0079ak.e = false;
            c0079ak.d = false;
            C0903xe c0903xe = (C0903xe) c0079ak;
            C0939ye c0939ye = c0903xe.k;
            Object obj = c0939ye.a0;
            if (obj == null || !((File) obj).isDirectory()) {
                c0939ye.a0 = new File("/");
            }
            FileObserverC0867we fileObserverC0867we = new FileObserverC0867we(c0903xe, ((File) c0939ye.a0).getPath());
            c0903xe.j = fileObserverC0867we;
            fileObserverC0867we.startWatching();
            c0903xe.a();
            c0903xe.h = new AbstractC0820v3.a();
            c0903xe.b();
        }

        @Override // androidx.lifecycle.LiveData
        public final void h() {
            this.n.c = false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public final void i(Gn<? super D> gn) {
            super.i(gn);
            this.o = null;
            this.p = null;
        }

        @Override // defpackage.Em, androidx.lifecycle.LiveData
        public final void j(D d) {
            super.j(d);
            C0079ak<D> c0079ak = this.q;
            if (c0079ak != null) {
                C0903xe c0903xe = (C0903xe) c0079ak;
                FileObserverC0867we fileObserverC0867we = c0903xe.j;
                if (fileObserverC0867we != null) {
                    fileObserverC0867we.stopWatching();
                    c0903xe.j = null;
                }
                c0079ak.e = true;
                c0079ak.c = false;
                c0079ak.d = false;
                c0079ak.f = false;
                this.q = null;
            }
        }

        public final C0079ak<D> l(boolean z) {
            C0079ak<D> c0079ak = this.n;
            c0079ak.a();
            c0079ak.d = true;
            b<D> bVar = this.p;
            if (bVar != null) {
                i(bVar);
                if (z && bVar.c) {
                    ((AbstractC0708s) bVar.b).l0 = false;
                }
            }
            C0079ak.a<D> aVar = c0079ak.b;
            if (aVar == null) {
                throw new IllegalStateException("No listener register");
            }
            if (aVar != this) {
                throw new IllegalArgumentException("Attempting to unregister the wrong listener");
            }
            c0079ak.b = null;
            if ((bVar == null || bVar.c) && !z) {
                return c0079ak;
            }
            C0903xe c0903xe = (C0903xe) c0079ak;
            FileObserverC0867we fileObserverC0867we = c0903xe.j;
            if (fileObserverC0867we != null) {
                fileObserverC0867we.stopWatching();
                c0903xe.j = null;
            }
            c0079ak.e = true;
            c0079ak.c = false;
            c0079ak.d = false;
            c0079ak.f = false;
            return this.q;
        }

        public final void m() {
            Cj cj = this.o;
            b<D> bVar = this.p;
            if (cj == null || bVar == null) {
                return;
            }
            super.i(bVar);
            e(cj, bVar);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.l);
            sb.append(" : ");
            C0548ni.h(this.n, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: ck$b */
    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class b<D> implements Gn<D> {
        public final AbstractC0122bk.a<D> b;
        public boolean c = false;

        public b(C0903xe c0903xe, AbstractC0122bk.a aVar) {
            this.b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.Gn
        public final void a(D d) {
            AbstractC0708s abstractC0708s = (AbstractC0708s) this.b;
            abstractC0708s.getClass();
            abstractC0708s.l0 = false;
            abstractC0708s.X.clear();
            abstractC0708s.Y.clear();
            C0795ue<T> c0795ue = abstractC0708s.g0;
            c0795ue.d = (B) d;
            c0795ue.a.b();
            TextView textView = abstractC0708s.h0;
            if (textView != null) {
                textView.setText(((File) abstractC0708s.a0).getPath());
            }
            c cVar = AbstractC0122bk.a(abstractC0708s).b;
            if (cVar.e) {
                throw new IllegalStateException("Called while creating a loader");
            }
            if (Looper.getMainLooper() != Looper.myLooper()) {
                throw new IllegalStateException("destroyLoader must be called on the main thread");
            }
            a aVar = (a) cVar.d.d(0, null);
            if (aVar != null) {
                aVar.l(true);
                C0595ot<a> c0595ot = cVar.d;
                int iF = C0548ni.f(c0595ot.c, c0595ot.e, 0);
                if (iF >= 0) {
                    Object[] objArr = c0595ot.d;
                    Object obj = objArr[iF];
                    Object obj2 = C0595ot.f;
                    if (obj != obj2) {
                        objArr[iF] = obj2;
                        c0595ot.b = true;
                    }
                }
            }
            this.c = true;
        }

        public final String toString() {
            return this.b.toString();
        }
    }

    /* JADX INFO: renamed from: ck$c */
    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class c extends Ox {
        public static final a f = new a();
        public final C0595ot<a> d = new C0595ot<>();
        public boolean e = false;

        /* JADX INFO: renamed from: ck$c$a */
        /* JADX INFO: compiled from: LoaderManagerImpl.java */
        public static class a implements Rx.b {
            @Override // Rx.b
            public final <T extends Ox> T a(Class<T> cls) {
                return new c();
            }

            @Override // Rx.b
            public final Ox c(Class cls, Dm dm) {
                return a(cls);
            }
        }

        @Override // defpackage.Ox
        public final void b() {
            C0595ot<a> c0595ot = this.d;
            int iF = c0595ot.f();
            for (int i = 0; i < iF; i++) {
                c0595ot.g(i).l(true);
            }
            int i2 = c0595ot.e;
            Object[] objArr = c0595ot.d;
            for (int i3 = 0; i3 < i2; i3++) {
                objArr[i3] = null;
            }
            c0595ot.e = 0;
            c0595ot.b = false;
        }
    }

    public C0157ck(Cj cj, Tx tx) {
        this.a = cj;
        this.b = (c) new Rx(tx, c.f).a(c.class);
    }

    @Deprecated
    public final void b(PrintWriter printWriter, String str) {
        c cVar = this.b;
        if (cVar.d.f() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i = 0; i < cVar.d.f(); i++) {
                a aVarG = cVar.d.g(i);
                printWriter.print(str);
                printWriter.print("  #");
                C0595ot<a> c0595ot = cVar.d;
                if (c0595ot.b) {
                    c0595ot.c();
                }
                printWriter.print(c0595ot.c[i]);
                printWriter.print(": ");
                printWriter.println(aVarG.toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(aVarG.l);
                printWriter.print(" mArgs=");
                printWriter.println(aVarG.m);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                printWriter.println(aVarG.n);
                Object obj = aVarG.n;
                String strQ = V0.q(str2, "  ");
                AbstractC0820v3 abstractC0820v3 = (AbstractC0820v3) obj;
                abstractC0820v3.getClass();
                printWriter.print(strQ);
                printWriter.print("mId=");
                printWriter.print(abstractC0820v3.a);
                printWriter.print(" mListener=");
                printWriter.println(abstractC0820v3.b);
                if (abstractC0820v3.c || abstractC0820v3.f) {
                    printWriter.print(strQ);
                    printWriter.print("mStarted=");
                    printWriter.print(abstractC0820v3.c);
                    printWriter.print(" mContentChanged=");
                    printWriter.print(abstractC0820v3.f);
                    printWriter.print(" mProcessingChange=");
                    printWriter.println(false);
                }
                if (abstractC0820v3.d || abstractC0820v3.e) {
                    printWriter.print(strQ);
                    printWriter.print("mAbandoned=");
                    printWriter.print(abstractC0820v3.d);
                    printWriter.print(" mReset=");
                    printWriter.println(abstractC0820v3.e);
                }
                if (abstractC0820v3.h != null) {
                    printWriter.print(strQ);
                    printWriter.print("mTask=");
                    printWriter.print(abstractC0820v3.h);
                    printWriter.print(" waiting=");
                    abstractC0820v3.h.getClass();
                    printWriter.println(false);
                }
                if (abstractC0820v3.i != null) {
                    printWriter.print(strQ);
                    printWriter.print("mCancellingTask=");
                    printWriter.print(abstractC0820v3.i);
                    printWriter.print(" waiting=");
                    abstractC0820v3.i.getClass();
                    printWriter.println(false);
                }
                if (aVarG.p != null) {
                    printWriter.print(str2);
                    printWriter.print("mCallbacks=");
                    printWriter.println(aVarG.p);
                    b<D> bVar = aVarG.p;
                    bVar.getClass();
                    printWriter.print(str2 + "  ");
                    printWriter.print("mDeliveredData=");
                    printWriter.println(bVar.c);
                }
                printWriter.print(str2);
                printWriter.print("mData=");
                Object obj2 = aVarG.n;
                Object objD = aVarG.d();
                obj2.getClass();
                StringBuilder sb = new StringBuilder(64);
                C0548ni.h(objD, sb);
                sb.append("}");
                printWriter.println(sb.toString());
                printWriter.print(str2);
                printWriter.print("mStarted=");
                printWriter.println(aVarG.c > 0);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C0548ni.h(this.a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
