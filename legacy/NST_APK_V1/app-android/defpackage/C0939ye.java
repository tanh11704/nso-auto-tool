package defpackage;

import android.net.Uri;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.fragment.app.i;
import java.io.File;

/* JADX INFO: renamed from: ye, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FilePickerFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0939ye extends AbstractC0708s<File> {
    public File o0 = null;

    public static int n0(File file, File file2) {
        if (file.isDirectory() && !file2.isDirectory()) {
            return -1;
        }
        if (!file2.isDirectory() || file.isDirectory()) {
            return file.getName().compareToIgnoreCase(file2.getName());
        }
        return 1;
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void E(int i, String[] strArr, int[] iArr) {
        if (strArr.length == 0) {
            AbstractC0708s.h hVar = this.f0;
            if (hVar != null) {
                hVar.c();
                return;
            }
            return;
        }
        if (iArr[0] == 0) {
            File file = this.o0;
            if (file != null) {
                m0(file);
                return;
            }
            return;
        }
        Toast.makeText(i(), 2131820905, 0).show();
        AbstractC0708s.h hVar2 = this.f0;
        if (hVar2 != null) {
            hVar2.c();
        }
    }

    @Override // defpackage.AbstractC0708s
    public final void h0(File file) {
        this.o0 = file;
        String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
        if (this.t == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        i iVarL = l();
        if (iVarL.x == null) {
            iVarL.p.getClass();
        } else {
            iVarL.y.addLast(new i.k(this.f, 1));
            iVarL.x.a(strArr);
        }
    }

    @Override // defpackage.AbstractC0708s
    public final boolean i0(File file) {
        return Da.a(i(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    public boolean o0(File file) {
        int i;
        if (file.isHidden()) {
            return false;
        }
        return file.isDirectory() || (i = this.Z) == 0 || i == 2 || (i == 3 && this.d0);
    }

    public final Uri p0(Object obj) {
        return FileProvider.a(i(), i().getApplicationContext().getPackageName() + ".provider").b((File) obj);
    }
}
