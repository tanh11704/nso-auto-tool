package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: ProfilesAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Kp extends BaseAdapter {
    public final ArrayList<Ip> b;
    public final LayoutInflater c;
    public Ip d;

    /* JADX INFO: compiled from: ProfilesAdapter.java */
    public static class a {
        public TextView a;
    }

    public Kp(LayoutInflater layoutInflater, ArrayList<Ip> arrayList) {
        this.b = arrayList;
        Collections.sort(arrayList);
        this.c = layoutInflater;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.b.get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = this.c.inflate(2131492927, viewGroup, false);
            aVar = new a();
            aVar.a = (TextView) view;
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        Ip ip = this.b.get(i);
        String string = ip.b;
        if (ip == this.d) {
            string = view.getResources().getString(2131820726, string);
        }
        aVar.a.setText(string);
        return view;
    }
}
