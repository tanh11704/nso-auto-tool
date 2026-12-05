package defpackage;

import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.d;
import java.io.File;

/* JADX INFO: compiled from: NewItemFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ym implements DialogInterface.OnShowListener {
    public final /* synthetic */ Zm a;

    /* JADX INFO: compiled from: NewItemFragment.java */
    public class a implements View.OnClickListener {
        public final /* synthetic */ d b;

        public a(d dVar) {
            this.b = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.cancel();
        }
    }

    /* JADX INFO: compiled from: NewItemFragment.java */
    public class b implements View.OnClickListener {
        public final /* synthetic */ EditText b;
        public final /* synthetic */ d c;

        public b(EditText editText, d dVar) {
            this.b = editText;
            this.c = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String string = this.b.getText().toString();
            Ym ym = Ym.this;
            if (ym.a.i0(string)) {
                Zm.a aVar = ym.a.n0;
                if (aVar != null) {
                    C0939ye c0939ye = (C0939ye) aVar;
                    c0939ye.getClass();
                    File file = new File((File) c0939ye.a0, string);
                    if (file.mkdir()) {
                        c0939ye.m0(file);
                    } else {
                        Toast.makeText(c0939ye.g(), 2131820896, 0).show();
                    }
                }
                this.c.dismiss();
            }
        }
    }

    public Ym(Zm zm) {
        this.a = zm;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        d dVar = (d) dialogInterface;
        EditText editText = (EditText) dVar.findViewById(2131296510);
        if (editText == null) {
            throw new NullPointerException("Could not find an edit text in the dialog");
        }
        dVar.e(-2).setOnClickListener(new a(dVar));
        Button buttonE = dVar.e(-1);
        buttonE.setEnabled(false);
        buttonE.setOnClickListener(new b(editText, dVar));
        editText.addTextChangedListener(new c(buttonE));
    }

    /* JADX INFO: compiled from: NewItemFragment.java */
    public class c implements TextWatcher {
        public final /* synthetic */ Button b;

        public c(Button button) {
            this.b = button;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            this.b.setEnabled(Ym.this.a.i0(editable.toString()));
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
