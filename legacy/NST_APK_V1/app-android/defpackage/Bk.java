package defpackage;

import java.util.List;

/* JADX INFO: compiled from: MainDispatcherFactory.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Bk {
    Ak createDispatcher(List<? extends Bk> list);

    int getLoadPriority();

    String hintOnError();
}
