package defpackage;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ae implements FilenameFilter {
    public final /* synthetic */ String a;

    public Ae(String str) {
        this.a = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith(this.a + ".");
    }
}
