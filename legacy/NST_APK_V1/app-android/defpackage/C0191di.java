package defpackage;

import android.app.Dialog;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import androidx.appcompat.app.d;

/* JADX INFO: renamed from: di, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InfoDialogFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0191di extends DialogInterfaceOnCancelListenerC0256fc {
    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc
    public final Dialog g0() {
        ActivityC0868wf activityC0868wfW = W();
        TextView textView = new TextView(activityC0868wfW);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(Html.fromHtml(n(2131820635)));
        textView.setTextSize(16.0f);
        float f = m().getDisplayMetrics().density;
        int i = (int) (20.0f * f);
        textView.setPadding(i, (int) (f * 14.0f), i, 0);
        d.a aVar = new d.a(activityC0868wfW);
        aVar.h(2131820650);
        aVar.a.c = 2131689473;
        aVar.i(textView);
        return aVar.a();
    }
}
