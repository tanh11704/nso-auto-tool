package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: lc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DirectExecutor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ExecutorC0470lc implements Executor {
    public static volatile ExecutorC0470lc b;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
