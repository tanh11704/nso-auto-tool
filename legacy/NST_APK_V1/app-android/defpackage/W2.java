package defpackage;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.preference.e;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import ru.playsoftware.j2meloader.appsdb.AppDatabase;

/* JADX INFO: compiled from: AppRepository.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class W2 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final String[] b;
    public final Application c;
    public final Em<List<G2>> d = new Em<>();
    public final Em<Throwable> e;
    public final O9 f;
    public final a g;
    public AppDatabase h;
    public H2 i;
    public int j;

    public W2(L2 l2) {
        Em<Throwable> em = new Em<>();
        this.e = em;
        this.f = new O9(0);
        this.g = new a(em);
        if (l2.e != null) {
            throw new IllegalStateException("You must get instance from 'AppListModel'");
        }
        Application application = l2.d;
        this.c = application;
        this.b = application.getResources().getStringArray(2130903060);
        SharedPreferences sharedPreferences = application.getSharedPreferences(e.b(application), 0);
        try {
            this.j = sharedPreferences.getInt("pref_app_sort", 0);
        } catch (Exception unused) {
            this.j = !sharedPreferences.getString("pref_app_sort", "name").equals("name") ? 1 : 0;
            sharedPreferences.edit().putInt("pref_app_sort", this.j).apply();
        }
        sharedPreferences.registerOnSharedPreferenceChangeListener(this);
        String str = X9.b;
        File file = new File(str);
        if (file.isDirectory() && file.canWrite()) {
            a(str);
        }
    }

    public final void a(String str) {
        AppDatabase appDatabase;
        Application application = this.c;
        synchronized (AppDatabase.class) {
            appDatabase = (AppDatabase) Vi.d(application.getApplicationContext(), str + "/J2ME-apps.db").a();
        }
        this.h = appDatabase;
        H2 h2P = appDatabase.p();
        this.i = h2P;
        Qe qeE = h2P.e(new b(this, this.b));
        Sr sr = Wr.c;
        C0840vn.b("scheduler is null", sr);
        Ve ve = new Ve(qeE, sr, !false);
        int i = Me.a;
        C0840vn.c(i, "bufferSize");
        AtomicReference atomicReference = new AtomicReference();
        Ue ue = new Ue(new Ue.a(atomicReference, i), ve, atomicReference, i);
        O9 o9 = this.f;
        Oe oe = new Oe(ue);
        R2 r2 = new R2(1, this);
        Em<Throwable> em = this.e;
        em.getClass();
        C0766tl c0766tl = new C0766tl(r2, new S2(0, em));
        oe.a(c0766tl);
        o9.a(c0766tl);
        O9 o10 = this.f;
        Em<List<G2>> em2 = this.d;
        em2.getClass();
        R2 r3 = new R2(0, em2);
        Em<Throwable> em3 = this.e;
        em3.getClass();
        C0728sj c0728sj = new C0728sj(r3, new S2(0, em3));
        ue.b(c0728sj);
        o10.a(c0728sj);
        O9 o11 = this.f;
        V1 v1 = new V1(3);
        ue.d(v1);
        o11.a((InterfaceC0865wc) v1.c);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        String parent;
        boolean zEquals = "pref_app_sort".equals(str);
        O9 o9 = this.f;
        if (zEquals) {
            int i = sharedPreferences.getInt("pref_app_sort", 0);
            if (this.j == i) {
                i |= Graphics3D.COMMAND_END;
            }
            this.j = i;
            Zs zsD = this.i.h(new b(this, this.b)).d(Wr.c);
            Em<List<G2>> em = this.d;
            em.getClass();
            R2 r2 = new R2(0, em);
            Em<Throwable> em2 = this.e;
            em2.getClass();
            C0899xa c0899xa = new C0899xa(r2, new S2(0, em2));
            zsD.b(c0899xa);
            o9.a(c0899xa);
            return;
        }
        if ("emulator_dir".equals(str)) {
            String string = sharedPreferences.getString(str, null);
            AppDatabase appDatabase = this.h;
            if (appDatabase != null) {
                String databaseName = appDatabase.h().getDatabaseName();
                if (databaseName != null && (parent = new File(databaseName).getParent()) != null && parent.equals(string)) {
                    return;
                }
                this.h.d();
                o9.f();
            }
            a(string);
        }
    }

    /* JADX INFO: compiled from: AppRepository.java */
    public static class a implements C9 {
        public final Em<Throwable> b;

        public a(Em<Throwable> em) {
            this.b = em;
        }

        @Override // defpackage.C9
        public final void onError(Throwable th) {
            this.b.k(th);
        }

        @Override // defpackage.C9
        public final void a() {
        }

        @Override // defpackage.C9
        public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
        }
    }

    /* JADX INFO: compiled from: AppRepository.java */
    public static class b implements InterfaceC0524mu {
        public final W2 b;
        public final String[] c;

        public b(W2 w2, String[] strArr) {
            this.b = w2;
            this.c = strArr;
        }

        @Override // defpackage.InterfaceC0524mu
        public final String a() {
            int i = this.b.j;
            return "SELECT * FROM apps ORDER BY ".concat(String.format(this.c[i & ReverbSourceControl.DISCONNECT], i >= 0 ? " ASC" : " DESC"));
        }

        @Override // defpackage.InterfaceC0524mu
        public final void o(InterfaceC0488lu interfaceC0488lu) {
        }
    }
}
