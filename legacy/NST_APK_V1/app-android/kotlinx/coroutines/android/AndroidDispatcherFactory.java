package kotlinx.coroutines.android;

import android.os.Looper;
import defpackage.Ak;
import defpackage.Bk;
import defpackage.Gg;
import defpackage.Ig;
import java.util.List;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class AndroidDispatcherFactory implements Bk {
    @Override // defpackage.Bk
    public Ak createDispatcher(List<? extends Bk> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new Gg(Ig.a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // defpackage.Bk
    public int getLoadPriority() {
        return 1073741823;
    }

    @Override // defpackage.Bk
    public String hintOnError() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }
}
