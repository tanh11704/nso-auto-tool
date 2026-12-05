package defpackage;

import android.view.View;
import android.widget.AdapterView;
import javax.microedition.lcdui.commands.AbstractSoftKeysBar;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class G implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ G(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        switch (this.b) {
            case 0:
                ((AbstractSoftKeysBar) this.c).onMenuItemClick(adapterView, view, i, j);
                break;
            default:
                ((Zj) this.c).i0(i);
                break;
        }
    }
}
