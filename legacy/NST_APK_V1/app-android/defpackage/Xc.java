package defpackage;

import android.R;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.appcompat.app.d;
import java.io.File;
import javax.microedition.lcdui.ImageItem;
import javax.microedition.lcdui.StringItem;
import javax.microedition.lcdui.commands.ScreenSoftBar;
import ru.playsoftware.j2meloader.config.b;
import ru.playsoftware.j2meloader.config.c;
import ru.playsoftware.j2meloader.config.e;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Xc implements View.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ Xc(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.c;
        switch (this.b) {
            case 0:
                ((b) obj).f0(false, false);
                break;
            case 1:
                ((ImageItem) obj).lambda$getItemContentView$0(view);
                break;
            case 2:
                C0697ro c0697ro = (C0697ro) obj;
                EditText editText = c0697ro.f;
                if (editText != null) {
                    int selectionEnd = editText.getSelectionEnd();
                    EditText editText2 = c0697ro.f;
                    if (editText2 == null || !(editText2.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        c0697ro.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    } else {
                        c0697ro.f.setTransformationMethod(null);
                    }
                    if (selectionEnd >= 0) {
                        c0697ro.f.setSelection(selectionEnd);
                    }
                    c0697ro.q();
                    break;
                }
                break;
            case 3:
                Fr fr = (Fr) obj;
                String strReplaceAll = fr.o0.e.getText().toString().trim().replaceAll("[/\\\\:*?\"<>|]", "");
                if (strReplaceAll.isEmpty()) {
                    fr.o0.e.requestFocus();
                    Toast.makeText(fr.W(), 2131820736, 0).show();
                } else if (new File(X9.e, strReplaceAll.concat("/config.json")).exists()) {
                    d.a aVar = new d.a(fr.Y());
                    aVar.a.g = fr.o(2131820648, strReplaceAll);
                    aVar.f(R.string.ok, new W4(fr, 7, strReplaceAll));
                    aVar.d(R.string.cancel, new DialogInterfaceOnClickListenerC0105b3(fr, 11, strReplaceAll));
                    aVar.j();
                } else {
                    fr.i0(strReplaceAll);
                }
                break;
            case 4:
                ((ScreenSoftBar) obj).onClick(view);
                break;
            case 5:
                float[] fArr = new float[4];
                e eVar = (e) obj;
                SeekBar[] seekBarArr = eVar.o0;
                int length = seekBarArr.length;
                for (int i = 0; i < length; i++) {
                    SeekBar seekBar = seekBarArr[i];
                    if (seekBar != null) {
                        c.b bVar = eVar.n0.i[i];
                        fArr[i] = (seekBar.getProgress() * bVar.f) + bVar.d;
                    }
                }
                eVar.p0.e(fArr);
                eVar.f0(false, false);
                break;
            default:
                ((StringItem) obj).lambda$getItemContentView$0(view);
                break;
        }
    }
}
