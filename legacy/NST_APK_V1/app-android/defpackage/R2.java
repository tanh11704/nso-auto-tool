package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.database.sqlite.SQLiteDiskIOException;
import android.hardware.camera2.CaptureRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import android.widget.Toast;
import androidx.camera.core.c;
import androidx.camera.lifecycle.b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import javax.microedition.lcdui.Canvas;
import javax.microedition.shell.MicroActivity;
import javax.microedition.shell.SlotCell;
import org.microemu.cldc.socket.proxy.ProxyInfo;
import ru.playsoftware.j2meloader.MainActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class R2 implements InterfaceC0827va, Gn, C0607p5.c, InterfaceC0784u3, Xs, C0536n6.a, J0, SlotCell.OnEmptyTap, InterfaceC0654qg, Nh.a {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ R2(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.Gn
    public void a(Object obj) {
        Object obj2 = this.c;
        switch (this.b) {
            case 2:
                Throwable th = (Throwable) obj;
                ActivityC0868wf activityC0868wfG = ((C0211e3) obj2).g();
                if (activityC0868wfG == null) {
                    Log.e("e3", "Db error detected", th);
                } else if (!(th instanceof SQLiteDiskIOException)) {
                    Toast.makeText(activityC0868wfG, activityC0868wfG.getString(2131820732) + ": " + th.getMessage(), 0).show();
                } else {
                    Toast.makeText(activityC0868wfG, 2131820734, 0).show();
                }
                break;
            default:
                ((S5.a) obj2).j(obj);
                break;
        }
    }

    @Override // defpackage.InterfaceC0827va
    public void accept(Object obj) {
        int i = 0;
        Object obj2 = this.c;
        switch (this.b) {
            case 0:
                ((Em) obj2).k((List) obj);
                break;
            default:
                W2 w2 = (W2) obj2;
                w2.getClass();
                ArrayList arrayList = new ArrayList((List) obj);
                int i2 = C0548ni.m;
                File file = new File(X9.f, ".tmp");
                if (file.exists()) {
                    Be.d(file);
                }
                String[] list = new File(X9.f).list();
                W2.a aVar = w2.g;
                if (list != null && list.length != 0) {
                    ArrayList arrayList2 = new ArrayList(Arrays.asList(list));
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (listIterator.hasPrevious()) {
                        if (arrayList2.remove(((G2) listIterator.previous()).f)) {
                            listIterator.remove();
                        }
                    }
                    if (arrayList.size() > 0) {
                        new B9(new T2(w2, arrayList, i)).n(Wr.c).j(aVar);
                    }
                    if (arrayList2.size() > 0) {
                        ArrayList arrayList3 = new ArrayList();
                        File file2 = new File(X9.f);
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            File file3 = new File(file2, (String) it.next());
                            if (file3.isDirectory()) {
                                if (new File(file3, "/converted.dex").isFile()) {
                                    try {
                                        arrayList3.add(C0548ni.q(file3));
                                    } catch (Exception e) {
                                        Log.w("ni", "getAppsList: ", e);
                                        Be.d(file3);
                                    }
                                } else {
                                    Be.d(file3);
                                }
                            } else if (!file3.delete()) {
                                Log.e("ni", "getAppsList() failed delete file: " + file3);
                            }
                        }
                        new B9(new T2(w2, arrayList3, 1)).n(Wr.c).j(new C0686rd(i));
                    }
                } else if (arrayList.size() != 0) {
                    final H2 h2 = w2.i;
                    h2.getClass();
                    new B9(new InterfaceC0673r0() { // from class: U2
                        @Override // defpackage.InterfaceC0673r0
                        public final void run() {
                            h2.deleteAll();
                        }
                    }).n(Wr.c).j(aVar);
                }
                break;
        }
    }

    @Override // defpackage.InterfaceC0784u3
    public Xj apply(Object obj) {
        Object obj2 = this.c;
        switch (this.b) {
            case 7:
                P5 p5 = new P5(11);
                long j = W5.f.e;
                F5 f5 = ((W5.f) obj2).a;
                Set<EnumC0679r6> set = W5.h;
                W5.e eVar = new W5.e(j, p5);
                f5.h(eVar);
                return eVar.b;
            default:
                return ((I7) obj2).j;
        }
    }

    @Override // defpackage.J0
    public void b(Object obj) {
        Uri uri = (Uri) obj;
        String[] strArr = MainActivity.g;
        MainActivity mainActivity = (MainActivity) this.c;
        if (uri == null) {
            mainActivity.j();
        } else {
            mainActivity.getClass();
            mainActivity.i(Vi.j(uri));
        }
    }

    public void c() {
        C0216e8 c0216e8 = (C0216e8) this.c;
        synchronized (c0216e8.a) {
            try {
                if (c0216e8.l == 5) {
                    c0216e8.n(c0216e8.g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean d(C0404ji c0404ji, int i, Bundle bundle) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                c0404ji.a.c();
                InputContentInfo inputContentInfoA = Zc.a(c0404ji.a.a());
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfoA);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        ClipDescription description = c0404ji.a.getDescription();
        C0404ji.c cVar = c0404ji.a;
        ClipData clipData = new ClipData(description, new ClipData.Item(cVar.b()));
        Aa.b aVar = i2 >= 31 ? new Aa.a(clipData, 2) : new Aa.c(clipData, 2);
        aVar.b(cVar.d());
        aVar.a(bundle);
        return Fx.x((View) this.c, aVar.build()) == null;
    }

    @Override // defpackage.C0607p5.c
    public Object e(C0607p5.a aVar) {
        switch (this.b) {
            case 3:
                C0930y5 c0930y5 = (C0930y5) this.c;
                c0930y5.getClass();
                c0930y5.d.execute(new RunnableC0459l1(c0930y5, 1, aVar));
                return "addCaptureRequestOptions";
            case 4:
                O5 o5 = (O5) this.c;
                o5.getClass();
                try {
                    o5.c.execute(new RunnableC0459l1(o5, 4, aVar));
                    return "isMeteringRepeatingAttached";
                } catch (RejectedExecutionException unused) {
                    aVar.b(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
                    return "isMeteringRepeatingAttached";
                }
            case 6:
                W5.a aVar2 = (W5.a) this.c;
                C0117bf c0117bf = aVar2.a.h;
                if (c0117bf.b) {
                    W7.a aVar3 = new W7.a();
                    aVar3.c = c0117bf.c;
                    aVar3.f = true;
                    Hm hmL = Hm.L();
                    hmL.O(C0322h6.K(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 1);
                    aVar3.c(new C0322h6(Zn.K(hmL)));
                    aVar3.b(new C0074af(aVar));
                    c0117bf.a.p(Collections.singletonList(aVar3.d()));
                } else {
                    aVar.b(new Q6("Camera is not active."));
                }
                aVar2.b.b = true;
                return "AePreCapture";
            case 10:
                ExecutorC0470lc executorC0470lcP = C0505mb.p();
                Xj xj = (Xj) this.c;
                C0797ug.e(false, xj, aVar, executorC0470lcP);
                return "nonCancellationPropagating[" + xj + "]";
            case 18:
                ((Sq) this.c).f = aVar;
                return "RequestCompleteFuture";
            default:
                Fy fy = (Fy) this.c;
                fy.d = aVar;
                return "WaitForRepeatingRequestStart[" + fy + "]";
        }
    }

    @Override // Nh.a
    public void f(Nh nh) {
        xz xzVar = (xz) this.c;
        xzVar.getClass();
        try {
            c cVarE = nh.e();
            if (cVarE != null) {
                xzVar.b.b(cVarE);
            }
        } catch (IllegalStateException e) {
            C0622pk.b("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:99:0x01ba A[PHI: r6 r13
      0x01ba: PHI (r6v9 java.net.HttpURLConnection) = (r6v7 java.net.HttpURLConnection), (r6v8 java.net.HttpURLConnection), (r6v10 java.net.HttpURLConnection) binds: [B:98:0x01b8, B:102:0x01c1, B:100:0x01be] A[DONT_GENERATE, DONT_INLINE]
      0x01ba: PHI (r13v10 'e' java.io.IOException) = (r13v8 'e' java.io.IOException), (r13v9 'e' java.io.IOException), (r13v12 'e' java.io.IOException) binds: [B:98:0x01b8, B:102:0x01c1, B:100:0x01be] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.Xs
    public void g(Ss.a aVar) throws Throwable {
        Object obj = this.c;
        int i = 1;
        switch (this.b) {
            case 8:
                ((Canvas) obj).lambda$getScreenShot$1(aVar);
                return;
            default:
                F2 f2 = (F2) obj;
                File file = f2.d;
                if (!file.exists() && !file.mkdirs()) {
                    throw new Q6("Can't create cache dir");
                }
                File file2 = new File(f2.i.getParent(), ".tmp");
                f2.k = file2;
                if (!file2.isDirectory() && !f2.k.mkdirs()) {
                    throw new Q6("Can't create directory: '" + f2.i + "'");
                }
                String str = null;
                httpURLConnection = null;
                httpURLConnection = null;
                HttpURLConnection httpURLConnection = null;
                HttpURLConnection httpURLConnection2 = null;
                if (f2.j == null) {
                    f2.j = new File(file, "tmp.jar");
                    Uri uriBuild = Uri.parse((String) f2.g.b.get("MIDlet-Jar-URL"));
                    if (uriBuild.getScheme() == null) {
                        Uri uri = f2.e;
                        String scheme = uri.getScheme();
                        if (ProxyInfo.TYPE_HTTP.equals(scheme) || "https".equals(scheme)) {
                            List<String> pathSegments = uri.getPathSegments();
                            StringBuilder sb = new StringBuilder(pathSegments.get(0));
                            for (int i2 = 1; i2 < pathSegments.size() - 1; i2++) {
                                sb.append('/');
                                sb.append(pathSegments.get(i2));
                            }
                            sb.append('/');
                            sb.append(uriBuild.getPath());
                            uriBuild = uri.buildUpon().path(sb.toString()).build();
                        } else {
                            uriBuild = uriBuild.buildUpon().scheme(ProxyInfo.TYPE_HTTP).build();
                        }
                    }
                    try {
                        HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL(uriBuild.toString()).openConnection();
                        try {
                            httpURLConnection3.setInstanceFollowRedirects(true);
                            httpURLConnection3.setReadTimeout(180000);
                            httpURLConnection3.setConnectTimeout(15000);
                            int responseCode = httpURLConnection3.getResponseCode();
                            if (responseCode == 301 || responseCode == 302) {
                                String headerField = httpURLConnection3.getHeaderField("Location");
                                httpURLConnection3.disconnect();
                                HttpURLConnection httpURLConnection4 = (HttpURLConnection) new URL(headerField).openConnection();
                                try {
                                    httpURLConnection4.setInstanceFollowRedirects(true);
                                    httpURLConnection4.setReadTimeout(180000);
                                    httpURLConnection4.setConnectTimeout(15000);
                                    httpURLConnection3 = httpURLConnection4;
                                } catch (FileNotFoundException e) {
                                    e = e;
                                    httpURLConnection = httpURLConnection4;
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    f2.b();
                                    throw new Q6("Can't download jar", e);
                                } catch (MalformedURLException e2) {
                                    e = e2;
                                    httpURLConnection = httpURLConnection4;
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    f2.b();
                                    throw new Q6("Can't download jar", e);
                                } catch (IOException e3) {
                                    e = e3;
                                    httpURLConnection = httpURLConnection4;
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    f2.b();
                                    throw new Q6("Can't download jar", e);
                                } catch (Throwable th) {
                                    th = th;
                                    httpURLConnection2 = httpURLConnection4;
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    throw th;
                                }
                            }
                            InputStream inputStream = httpURLConnection3.getInputStream();
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(f2.j);
                                try {
                                    byte[] bArr = new byte[2048];
                                    while (true) {
                                        int i3 = inputStream.read(bArr);
                                        if (i3 > 0) {
                                            fileOutputStream.write(bArr, 0, i3);
                                        } else {
                                            fileOutputStream.close();
                                            inputStream.close();
                                            httpURLConnection3.disconnect();
                                            httpURLConnection3.disconnect();
                                            Ub ubD = F2.d(f2.j);
                                            f2.f = ubD;
                                            if (!ubD.equals(f2.g)) {
                                                aVar.a(3);
                                                return;
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        fileOutputStream.close();
                                        break;
                                    } catch (Throwable th3) {
                                        try {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                            break;
                                        } catch (Exception unused) {
                                        }
                                    }
                                    throw th2;
                                }
                            } catch (Throwable th4) {
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th5) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th4, th5);
                                    }
                                    break;
                                }
                                throw th4;
                            }
                        } catch (FileNotFoundException e4) {
                            e = e4;
                            httpURLConnection = httpURLConnection3;
                        } catch (MalformedURLException e5) {
                            e = e5;
                            httpURLConnection = httpURLConnection3;
                        } catch (IOException e6) {
                            e = e6;
                            httpURLConnection = httpURLConnection3;
                        } catch (Throwable th6) {
                            th = th6;
                            httpURLConnection2 = httpURLConnection3;
                        }
                    } catch (FileNotFoundException e7) {
                        e = e7;
                    } catch (MalformedURLException e8) {
                        e = e8;
                    } catch (IOException e9) {
                        e = e9;
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
                try {
                    C0509mf.l(f2.j, new File(f2.k + "/converted.dex"));
                    Ub ub = f2.f;
                    if (ub != null) {
                        ub.b.putAll(f2.g.b);
                        f2.g = f2.f;
                    }
                    File file3 = new File(f2.k, "/res.jar");
                    Be.b(f2.j, file3);
                    String strA = f2.g.a();
                    File file4 = new File(f2.k, "/icon.png");
                    if (strA != null) {
                        try {
                            C0509mf.I(file3, file4, strA);
                        } catch (IOException e10) {
                            Log.w("F2", "Can't unzip icon: ".concat(strA), e10);
                            file4.delete();
                        }
                        break;
                    }
                    str = strA;
                    f2.g.i(new File(f2.k, "/converted.dex.conf"));
                    Be.d(f2.i);
                    if (!f2.k.renameTo(f2.i)) {
                        throw new Q6("Can't move '" + f2.k + "' to '" + f2.i + "'");
                    }
                    G2 g2 = new G2(f2.h, f2.g.c(), f2.g.d(), f2.g.e());
                    if (str != null) {
                        g2.c("/icon.png");
                    }
                    G2 g3 = f2.l;
                    if (g3 != null) {
                        g2.a = g3.a;
                        g2.c = g3.c;
                        String str2 = f2.h;
                        String str3 = g3.f;
                        if (!str3.equals(str2)) {
                            File file5 = new File(X9.c, str3);
                            if (file5.exists()) {
                                File file6 = new File(X9.c, f2.h);
                                Be.d(file6);
                                file5.renameTo(file6);
                            }
                            File file7 = new File(X9.d, str3);
                            if (file7.exists()) {
                                File file8 = new File(X9.d, f2.h);
                                Be.d(file8);
                                file7.renameTo(file8);
                            }
                            Be.d(new File(X9.f, str3));
                        }
                    }
                    f2.l = g2;
                    W2 w2 = f2.c;
                    w2.getClass();
                    new B9(new V2(w2, g2, i)).n(Wr.c).j(w2.g);
                    Be.d(f2.d);
                    f2.b();
                    aVar.a(5);
                    return;
                } catch (IOException e11) {
                    throw new Q6(e11.getMessage(), e11);
                }
        }
    }

    @Override // javax.microedition.shell.SlotCell.OnEmptyTap
    public void onEmptyCell(int i) {
        ((MicroActivity) this.c).showSlotGamePicker(i);
    }

    @Override // defpackage.InterfaceC0654qg
    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public Object mo0apply(Object obj) {
        switch (this.b) {
            case 15:
                ((C0770tp) this.c).a(C0914xp.f.STREAMING);
                return null;
            default:
                b bVar = b.f;
                bVar.e = (I7) obj;
                Fa.a((Context) this.c);
                bVar.getClass();
                return bVar;
        }
    }
}
