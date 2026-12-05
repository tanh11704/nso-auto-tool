package defpackage;

import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.emoji2.text.a;
import androidx.emoji2.text.c;
import androidx.emoji2.text.d;
import androidx.emoji2.text.f;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import ru.playsoftware.j2meloader.GameBootActivity;

/* JADX INFO: renamed from: ed, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0221ed implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ RunnableC0221ed(Object obj, Object obj2, Object obj3, int i) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                EmojiCompatInitializer.b bVar = (EmojiCompatInitializer.b) this.c;
                c.h hVar = (c.h) this.d;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.e;
                bVar.getClass();
                try {
                    f fVarA = a.a(bVar.a);
                    if (fVarA == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    f.b bVar2 = (f.b) fVarA.a;
                    synchronized (bVar2.d) {
                        bVar2.f = threadPoolExecutor;
                        break;
                    }
                    fVarA.a.a(new d(hVar, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    hVar.a(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 1:
                int i = GameBootActivity.c;
                GameBootActivity gameBootActivity = (GameBootActivity) this.c;
                gameBootActivity.getClass();
                X9.d(gameBootActivity, (String) this.d, ((File) this.e).getAbsolutePath(), false, null);
                gameBootActivity.finish();
                gameBootActivity.overridePendingTransition(0, 0);
                return;
            case 2:
                C0690rh.d dVar = (C0690rh.d) this.e;
                ((C0690rh) this.c).H((ExecutorService) ((Executor) this.d), dVar);
                return;
            case 3:
                Em<Yj.b<T>> em = ((Yj) this.c).a;
                Yj.a aVar = (Yj.a) this.d;
                if (aVar != null) {
                    em.i(aVar);
                }
                em.f((Yj.a) this.e);
                return;
            default:
                ((Du) this.c).a((C0955yu) this.d, (Map.Entry) this.e);
                return;
        }
    }
}
