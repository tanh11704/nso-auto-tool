package defpackage;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: ZipStandardSplitInputStream.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class tz extends AbstractC0667qt {
    public final int g;

    public tz(File file, boolean z, int i) {
        super(file, z, i);
        this.g = i;
    }

    @Override // defpackage.AbstractC0667qt
    public final File a(int i) throws IOException {
        int i2 = this.g;
        File file = this.c;
        if (i == i2) {
            return file;
        }
        String canonicalPath = file.getCanonicalPath();
        return new File(canonicalPath.substring(0, canonicalPath.lastIndexOf(".")) + (i >= 9 ? ".z" : ".z0") + (i + 1));
    }
}
