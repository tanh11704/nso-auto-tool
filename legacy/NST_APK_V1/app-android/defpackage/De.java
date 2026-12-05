package defpackage;

import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

/* JADX INFO: compiled from: FilteredFilePickerFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class De extends C0939ye {
    public static final List<String> p0 = Arrays.asList(".jad", ".jar", ".kjx");
    public static final Stack<File> q0 = new Stack<>();
    public static File r0 = Environment.getExternalStorageDirectory();

    @Override // defpackage.AbstractC0708s, defpackage.InterfaceC0658qk
    public final RecyclerView.A b(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterJ = j();
        if (i != 0) {
            return i != 2 ? new AbstractC0708s.f(layoutInflaterJ.inflate(2131492929, viewGroup, false)) : new AbstractC0708s.e(layoutInflaterJ.inflate(2131492928, viewGroup, false));
        }
        return new AbstractC0708s.g(layoutInflaterJ.inflate(2131492929, viewGroup, false));
    }

    @Override // defpackage.AbstractC0708s, defpackage.InterfaceC0658qk
    public final void c(AbstractC0708s<File>.g gVar) {
        int iN0 = C0939ye.n0(r0, new File("/"));
        View view = gVar.b;
        if (iN0 == 0) {
            view.setEnabled(false);
        } else {
            view.setEnabled(true);
            gVar.u.setText("..");
        }
    }

    @Override // defpackage.AbstractC0708s
    public final void g0(File file) {
        File file2 = file;
        q0.add(r0);
        r0 = file2;
        super.g0(file2);
    }

    @Override // defpackage.C0939ye
    public final boolean o0(File file) {
        int i;
        if (file.isDirectory() || !((i = this.Z) == 0 || i == 2)) {
            return file.isDirectory();
        }
        String path = file.getPath();
        int iLastIndexOf = path.lastIndexOf(".");
        String strSubstring = iLastIndexOf < 0 ? null : path.substring(iLastIndexOf);
        return strSubstring != null && p0.contains(strSubstring.toLowerCase());
    }

    public final void q0() {
        File filePop = q0.pop();
        r0 = filePop;
        super.g0(filePop);
    }
}
