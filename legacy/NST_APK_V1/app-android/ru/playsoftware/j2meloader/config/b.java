package ru.playsoftware.j2meloader.config;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import defpackage.C0149cc;
import defpackage.DialogInterfaceOnCancelListenerC0256fc;
import defpackage.Vi;
import defpackage.ViewOnClickListenerC0140c3;
import defpackage.Xc;
import javax.microedition.media.control.MetaDataControl;

/* JADX INFO: compiled from: EditNameDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class b extends DialogInterfaceOnCancelListenerC0256fc {
    public a n0;
    public String o0;
    public int p0;
    public C0149cc q0;

    /* JADX INFO: compiled from: EditNameDialog.java */
    public interface a {
        void a(int i, String str);
    }

    public static b i0(String str, int i, String str2) {
        b bVar = new b();
        Bundle bundle = new Bundle();
        bundle.putString(MetaDataControl.TITLE_KEY, str);
        bundle.putInt("id", i);
        bundle.putString("oldName", str2);
        bVar.c0(bundle);
        return bVar;
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc
    public final Dialog g0() {
        View viewInflate = LayoutInflater.from(i()).inflate(2131492917, (ViewGroup) null, false);
        int i = 2131296508;
        EditText editText = (EditText) Vi.f(2131296508, viewInflate);
        if (editText != null) {
            i = 2131296691;
            Button button = (Button) Vi.f(2131296691, viewInflate);
            if (button != null) {
                i = 2131296738;
                Button button2 = (Button) Vi.f(2131296738, viewInflate);
                if (button2 != null) {
                    this.q0 = new C0149cc((LinearLayout) viewInflate, editText, button, button2);
                    androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(W());
                    aVar.a.e = this.o0;
                    aVar.i(this.q0.a);
                    androidx.appcompat.app.d dVarA = aVar.a();
                    if (TextUtils.isEmpty(null)) {
                        this.q0.c.setOnClickListener(new Xc(0, this));
                        this.q0.d.setOnClickListener(new ViewOnClickListenerC0140c3(4, this));
                        return dVarA;
                    }
                    this.q0.b.setText((CharSequence) null);
                    EditText editText2 = this.q0.b;
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void t(Context context) {
        super.t(context);
        if (context instanceof a) {
            this.n0 = (a) context;
        }
        Bundle bundle = this.g;
        if (bundle != null) {
            this.o0 = bundle.getString(MetaDataControl.TITLE_KEY);
            this.p0 = bundle.getInt("id");
        }
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void z() {
        super.z();
        this.q0 = null;
    }
}
