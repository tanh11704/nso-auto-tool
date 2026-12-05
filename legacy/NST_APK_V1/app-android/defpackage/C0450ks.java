package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ks, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SessionConfigurationCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0450ks {
    public final c a;

    /* JADX INFO: renamed from: ks$a */
    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    public static final class a implements c {
        public final SessionConfiguration a;
        public final List<C0089ao> b;

        public a(ArrayList arrayList, Executor executor, Yu yu) {
            SessionConfiguration sessionConfiguration = new SessionConfiguration(0, C0450ks.a(arrayList), executor, yu);
            this.a = sessionConfiguration;
            List<OutputConfiguration> outputConfigurations = sessionConfiguration.getOutputConfigurations();
            ArrayList arrayList2 = new ArrayList(outputConfigurations.size());
            for (OutputConfiguration outputConfiguration : outputConfigurations) {
                C0089ao c0089ao = null;
                if (outputConfiguration != null) {
                    int i = Build.VERSION.SDK_INT;
                    C0126bo c0268fo = i >= 33 ? new C0268fo(outputConfiguration) : i >= 28 ? new C0232eo(new C0232eo.a(outputConfiguration)) : i >= 26 ? new C0161co(new C0161co.a(outputConfiguration)) : i >= 24 ? new C0126bo(new C0126bo.a(outputConfiguration)) : null;
                    if (c0268fo != null) {
                        c0089ao = new C0089ao(c0268fo);
                    }
                }
                arrayList2.add(c0089ao);
            }
            this.b = Collections.unmodifiableList(arrayList2);
        }

        @Override // defpackage.C0450ks.c
        public final CameraCaptureSession.StateCallback a() {
            return this.a.getStateCallback();
        }

        @Override // defpackage.C0450ks.c
        public final C0298gi b() {
            return C0298gi.a(this.a.getInputConfiguration());
        }

        @Override // defpackage.C0450ks.c
        public final Object c() {
            return this.a;
        }

        @Override // defpackage.C0450ks.c
        public final int d() {
            return this.a.getSessionType();
        }

        @Override // defpackage.C0450ks.c
        public final List<C0089ao> e() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            SessionConfiguration sessionConfiguration = this.a;
            SessionConfiguration sessionConfiguration2 = ((a) obj).a;
            return sessionConfiguration == sessionConfiguration2 || (sessionConfiguration != null && sessionConfiguration.equals(sessionConfiguration2));
        }

        @Override // defpackage.C0450ks.c
        public final Executor f() {
            return this.a.getExecutor();
        }

        @Override // defpackage.C0450ks.c
        public final void g(CaptureRequest captureRequest) {
            this.a.setSessionParameters(captureRequest);
        }

        @Override // defpackage.C0450ks.c
        public final void h(C0298gi c0298gi) {
            this.a.setInputConfiguration((InputConfiguration) c0298gi.a.b());
        }

        public final int hashCode() {
            return this.a.hashCode();
        }
    }

    /* JADX INFO: renamed from: ks$c */
    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    public interface c {
        CameraCaptureSession.StateCallback a();

        C0298gi b();

        Object c();

        int d();

        List<C0089ao> e();

        Executor f();

        void g(CaptureRequest captureRequest);

        void h(C0298gi c0298gi);
    }

    public C0450ks(ArrayList arrayList, Executor executor, Yu yu) {
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new b(arrayList, executor, yu);
        } else {
            this.a = new a(arrayList, executor, yu);
        }
    }

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C0780u.c(((C0089ao) it.next()).a.g()));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0450ks)) {
            return false;
        }
        return this.a.equals(((C0450ks) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX INFO: renamed from: ks$b */
    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    public static final class b implements c {
        public final List<C0089ao> a;
        public final CameraCaptureSession.StateCallback b;
        public final Executor c;
        public C0298gi e = null;
        public final int d = 0;

        public b(ArrayList arrayList, Executor executor, Yu yu) {
            this.a = Collections.unmodifiableList(new ArrayList(arrayList));
            this.b = yu;
            this.c = executor;
        }

        @Override // defpackage.C0450ks.c
        public final CameraCaptureSession.StateCallback a() {
            return this.b;
        }

        @Override // defpackage.C0450ks.c
        public final C0298gi b() {
            return this.e;
        }

        @Override // defpackage.C0450ks.c
        public final Object c() {
            return null;
        }

        @Override // defpackage.C0450ks.c
        public final int d() {
            return this.d;
        }

        @Override // defpackage.C0450ks.c
        public final List<C0089ao> e() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            b bVar;
            C0298gi c0298gi;
            C0298gi c0298gi2;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && (((c0298gi = this.e) == (c0298gi2 = (bVar = (b) obj).e) || (c0298gi != null && c0298gi.equals(c0298gi2))) && this.d == bVar.d)) {
                List<C0089ao> list = this.a;
                int size = list.size();
                List<C0089ao> list2 = bVar.a;
                if (size == list2.size()) {
                    for (int i = 0; i < list.size(); i++) {
                        if (!list.get(i).equals(list2.get(i))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.C0450ks.c
        public final Executor f() {
            return this.c;
        }

        @Override // defpackage.C0450ks.c
        public final void h(C0298gi c0298gi) {
            if (this.d == 1) {
                throw new UnsupportedOperationException("Method not supported for high speed session types");
            }
            this.e = c0298gi;
        }

        public final int hashCode() {
            int iHashCode = this.a.hashCode() ^ 31;
            int i = (iHashCode << 5) - iHashCode;
            C0298gi c0298gi = this.e;
            int iHashCode2 = (c0298gi == null ? 0 : c0298gi.a.hashCode()) ^ i;
            return this.d ^ ((iHashCode2 << 5) - iHashCode2);
        }

        @Override // defpackage.C0450ks.c
        public final void g(CaptureRequest captureRequest) {
        }
    }
}
