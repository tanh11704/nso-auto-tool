package defpackage;

import android.os.FileObserver;

/* JADX INFO: renamed from: we, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FilePickerFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class FileObserverC0867we extends FileObserver {
    public final /* synthetic */ C0903xe a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileObserverC0867we(C0903xe c0903xe, String str) {
        super(str, 960);
        this.a = c0903xe;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        C0903xe c0903xe = this.a;
        if (!c0903xe.c) {
            c0903xe.f = true;
            return;
        }
        c0903xe.a();
        c0903xe.h = new AbstractC0820v3.a();
        c0903xe.b();
    }
}
