package defpackage;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AppsListAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Z2 extends BaseAdapter implements Filterable {
    public List<G2> b = new ArrayList();
    public List<G2> c = new ArrayList();
    public final a d = new a();
    public CharSequence e;

    /* JADX INFO: compiled from: AppsListAdapter.java */
    public class a extends Filter {
        public a() {
        }

        @Override // android.widget.Filter
        public final Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            boolean zIsEmpty = TextUtils.isEmpty(charSequence);
            Z2 z2 = Z2.this;
            if (zIsEmpty) {
                filterResults.count = z2.b.size();
                filterResults.values = z2.b;
            } else {
                ArrayList arrayList = new ArrayList();
                for (G2 g2 : z2.b) {
                    if (g2.c.toLowerCase().contains(charSequence) || g2.d.toLowerCase().contains(charSequence)) {
                        arrayList.add(g2);
                    }
                }
                filterResults.count = arrayList.size();
                filterResults.values = arrayList;
            }
            return filterResults;
        }

        @Override // android.widget.Filter
        public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            Z2 z2 = Z2.this;
            z2.e = charSequence;
            Object obj = filterResults.values;
            if (obj == null) {
                z2.notifyDataSetInvalidated();
            } else {
                z2.c = (List) obj;
                z2.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: compiled from: AppsListAdapter.java */
    public static class b {
        public final C0506mc a;

        public b(C0506mc c0506mc) {
            this.a = c0506mc;
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return this.d;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.c.get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        b bVar;
        View view2;
        if (view == null) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(2131492926, viewGroup, false);
            int i2 = 2131296399;
            TextView textView = (TextView) Vi.f(2131296399, viewInflate);
            if (textView != null) {
                i2 = 2131296403;
                TextView textView2 = (TextView) Vi.f(2131296403, viewInflate);
                if (textView2 != null) {
                    i2 = 2131296573;
                    ImageView imageView = (ImageView) Vi.f(2131296573, viewInflate);
                    if (imageView != null) {
                        i2 = 2131296683;
                        TextView textView3 = (TextView) Vi.f(2131296683, viewInflate);
                        if (textView3 != null) {
                            LinearLayout linearLayout = (LinearLayout) viewInflate;
                            bVar = new b(new C0506mc(linearLayout, textView, textView2, imageView, textView3));
                            linearLayout.setTag(bVar);
                            view2 = linearLayout;
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        }
        bVar = (b) view.getTag();
        view2 = view;
        G2 g2 = this.c.get(i);
        Drawable drawableCreateFromPath = Drawable.createFromPath(g2.a());
        if (drawableCreateFromPath != null) {
            drawableCreateFromPath.setFilterBitmap(false);
            ((ImageView) bVar.a.c).setImageDrawable(drawableCreateFromPath);
        } else {
            ((ImageView) bVar.a.c).setImageResource(2131689473);
        }
        ((TextView) bVar.a.d).setText(g2.c);
        C0506mc c0506mc = bVar.a;
        ((TextView) c0506mc.b).setText(g2.d);
        ((TextView) c0506mc.a).setText(g2.e);
        return view2;
    }
}
