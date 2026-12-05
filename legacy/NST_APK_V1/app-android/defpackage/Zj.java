package defpackage;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.d;
import androidx.preference.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: LoadProfileDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Zj extends DialogInterfaceOnCancelListenerC0256fc {
    public ArrayList<Ip> n0;
    public C0292gc o0;

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc
    public final Dialog g0() {
        String string = X().getString("configPath");
        View viewInflate = LayoutInflater.from(i()).inflate(2131492919, (ViewGroup) null, false);
        int i = 2131296431;
        CheckBox checkBox = (CheckBox) Vi.f(2131296431, viewInflate);
        if (checkBox != null) {
            i = 2131296433;
            CheckBox checkBox2 = (CheckBox) Vi.f(2131296433, viewInflate);
            if (checkBox2 != null) {
                i = R.id.list;
                ListView listView = (ListView) Vi.f(R.id.list, viewInflate);
                if (listView != null) {
                    this.o0 = new C0292gc((LinearLayout) viewInflate, checkBox, checkBox2, listView);
                    ArrayAdapter arrayAdapter = new ArrayAdapter(W(), R.layout.simple_list_item_single_choice, this.n0);
                    this.o0.d.setOnItemClickListener(new G(1, this));
                    this.o0.d.setAdapter((ListAdapter) arrayAdapter);
                    d.a aVar = new d.a(W());
                    aVar.h(2131820771);
                    aVar.i(this.o0.a);
                    aVar.f(R.string.ok, new DialogInterfaceOnClickListenerC0105b3(this, 3, string));
                    aVar.d(R.string.cancel, null);
                    Context contextY = Y();
                    String string2 = contextY.getSharedPreferences(e.b(contextY), 0).getString("default_profile", null);
                    if (string2 != null) {
                        int size = this.n0.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            if (this.n0.get(i2).b.equals(string2)) {
                                this.o0.d.setItemChecked(i2, true);
                                ListView listView2 = this.o0.d;
                                i0(i2);
                                break;
                            }
                        }
                    }
                    return aVar.a();
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    public final void i0(int i) {
        Ip ip = this.n0.get(i);
        ip.getClass();
        boolean z = new File(X9.e, Yt.d(new StringBuilder(), ip.b, "/config.json")).exists() || ip.a();
        boolean zExists = new File(X9.e, Yt.d(new StringBuilder(), ip.b, "/VirtualKeyboardLayout")).exists();
        this.o0.b.setEnabled(z && zExists);
        this.o0.b.setChecked(z);
        this.o0.c.setEnabled(zExists && z);
        this.o0.c.setChecked(zExists);
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void v(Bundle bundle) {
        super.v(bundle);
        ArrayList<Ip> arrayListA = Lp.a();
        this.n0 = arrayListA;
        Collections.sort(arrayListA);
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void z() {
        super.z();
        this.o0 = null;
    }
}
