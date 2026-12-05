package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Looper;
import android.util.Log;
import android.widget.ListView;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.emoji2.text.f;
import androidx.emoji2.text.g;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.List;
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.commands.AbstractSoftKeysBar;
import javax.microedition.shell.SlotTabBar;
import ru.playsoftware.j2meloader.BuildConfig;
import ru.playsoftware.j2meloader.GameBootActivity;
import ru.playsoftware.j2meloader.bubble.BubbleService;
import ru.playsoftware.j2meloader.bubble.a;
import ru.playsoftware.j2meloader.bubble.c;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class I implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ I(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iU = 2;
        int i = 1;
        switch (this.b) {
            case 0:
                ((AbstractSoftKeysBar) this.c).onCommandsChanged();
                return;
            case 1:
                c cVar = (c) this.c;
                cVar.o = true;
                cVar.b();
                Context context = cVar.b;
                try {
                    iU = P5.u(R4.c(context).getString("pref_bubble_long_press_action", P5.q(2)));
                    break;
                } catch (Exception unused) {
                }
                P5.e(context, iU);
                a aVar = (a) cVar.f;
                aVar.getClass();
                int i2 = BubbleService.m;
                aVar.a.d();
                return;
            case 2:
                ((F5) this.c).q();
                return;
            case 3:
                ((AbstractC0572o6) this.c).a();
                return;
            case 4:
                ((C0414js.c) this.c).a();
                return;
            case 5:
                O5.e.b bVar = (O5.e.b) this.c;
                if (bVar.c) {
                    return;
                }
                C0509mf.i(null, O5.this.B == 7);
                if (O5.e.this.c()) {
                    O5.this.H(true);
                    return;
                } else {
                    O5.this.I(true);
                    return;
                }
            case 6:
                ((W5.d) this.c).c();
                return;
            case 7:
                G1.a(((C0645q7.a) this.c).b);
                return;
            case 8:
                O5.c cVar2 = (O5.c) ((B7.b) this.c);
                if (O5.this.B == 4) {
                    O5.this.z();
                    return;
                }
                return;
            case 9:
                ((ComponentActivity) this.c).invalidateMenu();
                return;
            case 10:
                N9.a((N9) this.c);
                return;
            case 11:
                Wa wa = (Wa) this.c;
                Bi.e("this$0", wa);
                Context context2 = wa.a;
                Bi.e("context", context2);
                File dir = context2.getDir("ACRA-unapproved", 0);
                Bi.d("context.getDir(UNAPPROVE…ME, Context.MODE_PRIVATE)", dir);
                File[] fileArrListFiles = dir.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                List listD = C0641q3.D(fileArrListFiles, new C0142c5());
                int size = listD.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (!((File) listD.get(i3)).delete()) {
                        C0101b.c.y(C0101b.b, "Could not delete report : " + listD.get(i3));
                    }
                }
                return;
            case 12:
                Cb cb = (Cb) this.c;
                cb.j = true;
                cb.e();
                return;
            case 13:
                ((Xj) this.c).cancel(true);
                return;
            case 14:
                ((Alert) this.c).dismiss();
                return;
            case 15:
                f.b bVar2 = (f.b) this.c;
                synchronized (bVar2.d) {
                    try {
                        if (bVar2.h == null) {
                            return;
                        }
                        try {
                            C0473lf c0473lfD = bVar2.d();
                            int i4 = c0473lfD.e;
                            if (i4 == 2) {
                                synchronized (bVar2.d) {
                                }
                            }
                            if (i4 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i4 + ")");
                            }
                            try {
                                C0670qw.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                f.a aVar2 = bVar2.c;
                                Context context3 = bVar2.a;
                                aVar2.getClass();
                                Typeface typefaceB = Ow.a.b(context3, new C0473lf[]{c0473lfD}, 0);
                                MappedByteBuffer mappedByteBufferE = Xw.e(bVar2.a, c0473lfD.a);
                                if (mappedByteBufferE == null || typefaceB == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    C0670qw.a("EmojiCompat.MetadataRepo.create");
                                    g gVar = new g(typefaceB, C0509mf.x(mappedByteBufferE));
                                    C0670qw.b();
                                    C0670qw.b();
                                    synchronized (bVar2.d) {
                                        try {
                                            androidx.emoji2.text.c.h hVar = bVar2.h;
                                            if (hVar != null) {
                                                hVar.b(gVar);
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                        break;
                                    }
                                    bVar2.b();
                                    return;
                                } catch (Throwable th2) {
                                    C0670qw.b();
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                C0670qw.b();
                                throw th3;
                            }
                            break;
                        } catch (Throwable th4) {
                            synchronized (bVar2.d) {
                                try {
                                    androidx.emoji2.text.c.h hVar2 = bVar2.h;
                                    if (hVar2 != null) {
                                        hVar2.a(th4);
                                    }
                                    bVar2.b();
                                    return;
                                } catch (Throwable th5) {
                                    throw th5;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 16:
                ((Form) this.c).lambda$deleteAll$4();
                return;
            case 17:
                int i5 = GameBootActivity.c;
                GameBootActivity gameBootActivity = (GameBootActivity) this.c;
                gameBootActivity.getClass();
                try {
                    File file = new File(X9.f, BuildConfig.GAME_DIR);
                    File file2 = new File(file, ".embedded_stamp");
                    if (!((file2.isFile() && new File(file, "/converted.dex").isFile()) ? BuildConfig.GAME_STAMP.equals(Be.g(file2.getAbsolutePath()).trim()) : false)) {
                        gameBootActivity.runOnUiThread(new V4(12, gameBootActivity));
                        gameBootActivity.i(file);
                    }
                    gameBootActivity.h();
                    gameBootActivity.runOnUiThread(new RunnableC0221ed(gameBootActivity, new Ub(new File(file, "/converted.dex.conf"), false).c(), file, i));
                    return;
                } catch (Throwable th7) {
                    Log.e("NSTBOOT", "prepareAndStart", th7);
                    gameBootActivity.runOnUiThread(new RunnableC0459l1(gameBootActivity, 11, th7));
                    return;
                }
            case 18:
                ((ListView) this.c).invalidateViews();
                return;
            case 19:
                ((C0301gl) this.c).n.jumpToCurrentState();
                return;
            case 20:
                ((C0519mp) this.c).o();
                return;
            case 21:
                Ep.m.remove((Eb) this.c);
                return;
            case 22:
                ((Ep) this.c).a.k();
                return;
            case 23:
                ((C0699rq) this.c).j();
                return;
            case 24:
                Gq gq = (Gq) this.c;
                Bi.e("this$0", gq);
                Looper.prepare();
                Context context4 = gq.a;
                Bi.e("context", context4);
                try {
                    Toast.makeText(context4, "Warning: Acra may behave differently with a debugger attached", 1).show();
                    break;
                } catch (RuntimeException e) {
                    C0101b.c.z(C0101b.b, "Could not send crash Toast", e);
                }
                Looper.loop();
                return;
            case 25:
                ((SlotTabBar) this.c).scrollFocusedIntoView();
                return;
            case 26:
                C0955yu c0955yu = (C0955yu) this.c;
                c0955yu.getClass();
                C0505mb.E().execute(new V4(19, c0955yu));
                return;
            case 27:
                ((Iu) this.c).d.cancel(true);
                return;
            case 28:
                ((C0181d8) ((AbstractC0950yp.a) this.c)).a();
                return;
            default:
                Xu xu = (Xu) this.c;
                xu.q(xu);
                return;
        }
    }

    public /* synthetic */ I(C0414js.c cVar, C0414js c0414js) {
        this.b = 4;
        this.c = cVar;
    }
}
