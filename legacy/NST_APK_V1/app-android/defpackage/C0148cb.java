package defpackage;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: cb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CursorFilter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0148cb extends Filter {
    public final a a;

    /* JADX INFO: renamed from: cb$a */
    /* JADX INFO: compiled from: CursorFilter.java */
    public interface a {
    }

    public C0148cb(a aVar) {
        this.a = aVar;
    }

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((ViewOnClickListenerC0167cu) this.a).d((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String string;
        Cursor cursorH;
        ViewOnClickListenerC0167cu viewOnClickListenerC0167cu = (ViewOnClickListenerC0167cu) this.a;
        if (charSequence == null) {
            string = "";
        } else {
            viewOnClickListenerC0167cu.getClass();
            string = charSequence.toString();
        }
        SearchView searchView = viewOnClickListenerC0167cu.l;
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursorH = viewOnClickListenerC0167cu.h(viewOnClickListenerC0167cu.m, string);
                if (cursorH != null) {
                    cursorH.getCount();
                } else {
                    cursorH = null;
                }
            } catch (RuntimeException e) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
            }
        } else {
            cursorH = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorH != null) {
            filterResults.count = cursorH.getCount();
            filterResults.values = cursorH;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        a aVar = this.a;
        Cursor cursor = ((AbstractC0113bb) aVar).d;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((ViewOnClickListenerC0167cu) aVar).c((Cursor) obj);
    }
}
