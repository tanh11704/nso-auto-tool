package defpackage;

import android.app.Dialog;
import android.text.Html;
import android.text.method.ScrollingMovementMethod;
import android.text.util.Linkify;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import ru.playsoftware.j2meloader.BuildConfig;

/* JADX INFO: renamed from: i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AboutDialogFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0351i extends DialogInterfaceOnCancelListenerC0256fc {
    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc
    public final Dialog g0() {
        TextView textView = new TextView(g());
        textView.setText(Html.fromHtml(q(2131821078) + BuildConfig.VERSION_NAME + q(2131820632) + q(2131820634) + q(2131820629) + q(2131820636) + q(2131820633) + q(2131820631) + q(2131820630)));
        textView.setTextSize(16.0f);
        textView.setMovementMethod(new ScrollingMovementMethod());
        Linkify.addLinks(textView, 15);
        float f = m().getDisplayMetrics().density;
        int i = (int) (20.0f * f);
        textView.setPadding(i, (int) (f * 14.0f), i, 0);
        d.a aVar = new d.a(W());
        aVar.h(2131820650);
        AlertController.b bVar = aVar.a;
        bVar.c = 2131689473;
        aVar.i(textView);
        aVar.f(2131820770, new DialogInterfaceOnClickListenerC0279g(0, this));
        DialogInterfaceOnClickListenerC0315h dialogInterfaceOnClickListenerC0315h = new DialogInterfaceOnClickListenerC0315h(0, this);
        bVar.l = bVar.a.getText(2131820831);
        bVar.m = dialogInterfaceOnClickListenerC0315h;
        return aVar.a();
    }
}
