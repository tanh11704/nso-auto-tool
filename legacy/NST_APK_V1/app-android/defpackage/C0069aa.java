package defpackage;

import java.io.File;
import java.io.FileFilter;
import ru.playsoftware.j2meloader.config.ConfigActivity;

/* JADX INFO: renamed from: aa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0069aa implements FileFilter {
    public final /* synthetic */ int a;

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.a) {
            case 0:
                int i = ConfigActivity.q;
                return file.isFile() && file.getName().toLowerCase().endsWith(".ini");
            default:
                return file.isDirectory();
        }
    }
}
