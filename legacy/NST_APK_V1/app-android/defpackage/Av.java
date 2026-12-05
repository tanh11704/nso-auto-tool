package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: TextViewOnReceiveContentListener.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Av implements Nn {

    /* JADX INFO: compiled from: TextViewOnReceiveContentListener.java */
    public static final class a {
        public static CharSequence a(Context context, ClipData.Item item, int i) {
            if ((i & 1) == 0) {
                return item.coerceToStyledText(context);
            }
            CharSequence charSequenceCoerceToText = item.coerceToText(context);
            return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
        }
    }

    @Override // defpackage.Nn
    public final Aa a(View view, Aa aa) {
        CharSequence charSequenceCoerceToText;
        if (Log.isLoggable("ReceiveContent", 3)) {
            V0.u(aa);
        }
        if (aa.a.d() == 2) {
            return aa;
        }
        Aa.e eVar = aa.a;
        ClipData clipDataA = eVar.a();
        int iB = eVar.b();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z = false;
        for (int i = 0; i < clipDataA.getItemCount(); i++) {
            ClipData.Item itemAt = clipDataA.getItemAt(i);
            if (Build.VERSION.SDK_INT >= 16) {
                charSequenceCoerceToText = a.a(context, itemAt, iB);
            } else {
                charSequenceCoerceToText = itemAt.coerceToText(context);
                if ((iB & 1) != 0 && (charSequenceCoerceToText instanceof Spanned)) {
                    charSequenceCoerceToText = charSequenceCoerceToText.toString();
                }
            }
            if (charSequenceCoerceToText != null) {
                if (z) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceCoerceToText);
                } else {
                    int selectionStart = Selection.getSelectionStart(editable);
                    int selectionEnd = Selection.getSelectionEnd(editable);
                    int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
                    int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
                    Selection.setSelection(editable, iMax2);
                    editable.replace(iMax, iMax2, charSequenceCoerceToText);
                    z = true;
                }
            }
        }
        return null;
    }
}
