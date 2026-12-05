package defpackage;

import android.content.ActivityNotFoundException;
import android.os.Environment;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import java.io.File;
import javax.microedition.lcdui.CustomItem;
import ru.playsoftware.j2meloader.config.b;

/* JADX INFO: renamed from: c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class ViewOnClickListenerC0140c3 implements View.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ViewOnClickListenerC0140c3(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.b) {
            case 0:
                C0211e3 c0211e3 = (C0211e3) this.c;
                String string = c0211e3.i0.getString("pref_last_path", null);
                if (string == null) {
                    File externalStorageDirectory = Environment.getExternalStorageDirectory();
                    if (externalStorageDirectory.canRead()) {
                        string = externalStorageDirectory.getAbsolutePath();
                    }
                }
                try {
                    c0211e3.m0.a(string);
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(c0211e3.i(), 2131820738, 0).show();
                    e.printStackTrace();
                    return;
                }
                break;
            case 1:
                C0182d9 c0182d9 = (C0182d9) this.c;
                EditText editText = c0182d9.i;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                    c0182d9.q();
                    break;
                }
                break;
            case 2:
                ((CustomItem) this.c).lambda$getItemContentView$0(view);
                break;
            case 3:
                ((Mc) this.c).u();
                break;
            case 4:
                b bVar = (b) this.c;
                EditText editText2 = bVar.q0.b;
                String strReplaceAll = editText2.getText().toString().trim().replaceAll("[/\\\\:*?\"<>|]", "");
                if (strReplaceAll.isEmpty()) {
                    editText2.setText(strReplaceAll);
                    editText2.requestFocus();
                    editText2.setSelection(strReplaceAll.length());
                    Toast.makeText(bVar.W(), 2131820736, 0).show();
                } else if (!new File(X9.e, strReplaceAll.concat("/config.json")).exists()) {
                    b.a aVar = bVar.n0;
                    if (aVar != null) {
                        aVar.a(bVar.p0, strReplaceAll);
                    }
                    bVar.f0(false, false);
                } else {
                    editText2.setText(strReplaceAll);
                    editText2.requestFocus();
                    editText2.setSelection(strReplaceAll.length());
                    Toast toastMakeText = Toast.makeText(bVar.W(), 2131820908, 0);
                    toastMakeText.setGravity(49, 0, 50);
                    toastMakeText.show();
                }
                break;
            default:
                ((Fr) this.c).f0(false, false);
                break;
        }
    }
}
