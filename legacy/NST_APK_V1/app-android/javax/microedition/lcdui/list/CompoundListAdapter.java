package javax.microedition.lcdui.list;

import android.R;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.ListAdapter;
import android.widget.TextView;
import defpackage.V0;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class CompoundListAdapter extends CompoundAdapter implements ListAdapter {
    private int fitPolicy = 0;
    protected int listType;
    protected int viewResourceID;

    public CompoundListAdapter(int i) {
        this.listType = i;
        if (i == 1) {
            this.viewResourceID = R.layout.simple_list_item_single_choice;
        } else if (i == 2) {
            this.viewResourceID = R.layout.simple_list_item_multiple_choice;
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(V0.p("list type ", i, " is not supported"));
            }
            this.viewResourceID = R.layout.simple_list_item_1;
        }
    }

    @Override // android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return true;
    }

    @Override // javax.microedition.lcdui.list.CompoundAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = getView(i, view, viewGroup, this.viewResourceID, true);
        TextView textView = (TextView) view2;
        boolean z = this.fitPolicy == 2;
        textView.setSingleLine(z);
        textView.setEllipsize(z ? TextUtils.TruncateAt.END : null);
        boolean zIsSelected = getItem(i).isSelected();
        if (this.listType != 3) {
            ((CheckedTextView) view2).setChecked(zIsSelected);
        } else if (zIsSelected) {
            view2.setBackgroundColor(-1717986817);
        } else {
            view2.setBackgroundColor(0);
        }
        return view2;
    }

    @Override // android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return true;
    }

    public void setFitPolicy(int i) {
        this.fitPolicy = i;
    }
}
