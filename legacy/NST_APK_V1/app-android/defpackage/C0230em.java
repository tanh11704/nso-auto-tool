package defpackage;

import java.io.File;
import java.util.Comparator;
import javax.microedition.shell.MicroActivity;

/* JADX INFO: renamed from: em, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0230em implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ C0230em(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return MicroActivity.lambda$listInstalledApps$6((File) obj, (File) obj2);
            default:
                return ((W9.a) obj).b().compareTo(((W9.a) obj2).b());
        }
    }
}
