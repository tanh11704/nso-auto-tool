package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.widget.EditText;
import ru.playsoftware.j2meloader.config.ConfigActivity;

/* JADX INFO: renamed from: h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AmbilWarnaDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class DialogInterfaceOnClickListenerC0317h1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ C0387j1 b;

    public DialogInterfaceOnClickListenerC0317h1(C0387j1 c0387j1) {
        this.b = c0387j1;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C0387j1 c0387j1 = this.b;
        C0387j1.a aVar = c0387j1.b;
        if (aVar != null) {
            int iA = C0387j1.a(c0387j1);
            ConfigActivity.d dVar = (ConfigActivity.d) aVar;
            dVar.getClass();
            String str = String.format("%06X", Integer.valueOf(16777215 & iA));
            EditText editText = dVar.a;
            editText.setText(str);
            ((ColorDrawable) C0992zv.a(editText)[2]).setColor(iA);
        }
    }
}
