package defpackage;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.d;
import androidx.preference.e;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: SaveProfileDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Fr extends DialogInterfaceOnCancelListenerC0256fc {
    public String n0;
    public C0328hc o0;

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc
    public final Dialog g0() {
        this.n0 = X().getString("configPath");
        View viewInflate = LayoutInflater.from(i()).inflate(2131492920, (ViewGroup) null, false);
        int i = 2131296431;
        CheckBox checkBox = (CheckBox) Vi.f(2131296431, viewInflate);
        if (checkBox != null) {
            i = 2131296432;
            CheckBox checkBox2 = (CheckBox) Vi.f(2131296432, viewInflate);
            if (checkBox2 != null) {
                i = 2131296433;
                CheckBox checkBox3 = (CheckBox) Vi.f(2131296433, viewInflate);
                if (checkBox3 != null) {
                    i = 2131296508;
                    EditText editText = (EditText) Vi.f(2131296508, viewInflate);
                    if (editText != null) {
                        i = 2131296691;
                        Button button = (Button) Vi.f(2131296691, viewInflate);
                        if (button != null) {
                            i = 2131296738;
                            Button button2 = (Button) Vi.f(2131296738, viewInflate);
                            if (button2 != null) {
                                this.o0 = new C0328hc((LinearLayout) viewInflate, checkBox, checkBox2, checkBox3, editText, button, button2);
                                d.a aVar = new d.a(W());
                                aVar.h(2131821010);
                                aVar.i(this.o0.a);
                                d dVarA = aVar.a();
                                this.o0.f.setOnClickListener(new ViewOnClickListenerC0140c3(5, this));
                                this.o0.g.setOnClickListener(new Xc(3, this));
                                return dVarA;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @SuppressLint({"StringFormatInvalid"})
    public final void i0(String str) {
        try {
            String str2 = this.n0;
            boolean zIsChecked = this.o0.b.isChecked();
            boolean zIsChecked2 = this.o0.d.isChecked();
            Gson gson = Lp.a;
            if (zIsChecked || zIsChecked2) {
                new File(X9.e, str).mkdirs();
                File file = new File(str2, "/config.json");
                File file2 = new File(str2, "/VirtualKeyboardLayout");
                if (zIsChecked) {
                    try {
                        Be.b(file, new File(X9.e, str.concat("/config.json")));
                    } catch (FileNotFoundException e) {
                        e.printStackTrace();
                    }
                }
                if (zIsChecked2) {
                    Be.b(file2, new File(X9.e, str.concat("/VirtualKeyboardLayout")));
                }
            }
            if (this.o0.c.isChecked()) {
                Context contextY = Y();
                contextY.getSharedPreferences(e.b(contextY), 0).edit().putString("default_profile", str).apply();
            }
            Toast.makeText(Y(), o(2131821011, str), 0).show();
            f0(false, false);
        } catch (IOException e2) {
            e2.printStackTrace();
            Toast.makeText(W(), 2131820732, 0).show();
        }
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void z() {
        super.z();
        this.o0 = null;
    }
}
