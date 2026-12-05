package defpackage;

import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: rn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NumberedSplitInputStream.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0696rn extends AbstractC0667qt {
    public C0696rn(File file, int i) {
        super(file, true, i);
    }

    @Override // defpackage.AbstractC0667qt
    public final File a(int i) throws IOException {
        String str;
        String canonicalPath = this.c.getCanonicalPath();
        String strSubstring = canonicalPath.substring(0, canonicalPath.lastIndexOf("."));
        StringBuilder sb = new StringBuilder();
        sb.append(strSubstring);
        StringBuilder sb2 = new StringBuilder(".");
        if (i < 9) {
            str = "00";
        } else {
            str = i < 99 ? "0" : "";
        }
        sb2.append(str);
        sb2.append(i + 1);
        sb.append(sb2.toString());
        return new File(sb.toString());
    }
}
