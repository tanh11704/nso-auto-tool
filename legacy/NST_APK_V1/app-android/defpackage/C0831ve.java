package defpackage;

import androidx.recyclerview.widget.C;
import java.io.File;

/* JADX INFO: renamed from: ve, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FilePickerFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0831ve extends C<File> {
    public final /* synthetic */ C0903xe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0831ve(C0903xe c0903xe, C0795ue c0795ue) {
        super(c0795ue);
        this.b = c0903xe;
    }

    @Override // androidx.recyclerview.widget.B.b, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.b.k.getClass();
        return C0939ye.n0((File) obj, (File) obj2);
    }

    @Override // androidx.recyclerview.widget.B.b
    public final boolean d(Object obj, File file) {
        File file2 = (File) obj;
        return file2.getAbsolutePath().equals(file.getAbsolutePath()) && file2.isFile() == file.isFile();
    }

    @Override // androidx.recyclerview.widget.B.b
    public final boolean e(Object obj, File file) {
        File file2 = (File) obj;
        return file2.getAbsolutePath().equals(file.getAbsolutePath()) && file2.isFile() == file.isFile();
    }
}
