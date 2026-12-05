package defpackage;

import android.app.Dialog;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import javax.microedition.util.ContextHolder;

/* JADX INFO: renamed from: yj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LicensesDialogFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0944yj extends DialogInterfaceOnCancelListenerC0256fc {
    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc
    public final Dialog g0() {
        String assetAsString = ContextHolder.getAssetAsString("licenses.html");
        Spanned spannedA = Build.VERSION.SDK_INT >= 24 ? Wg.a(assetAsString, 0) : Html.fromHtml(assetAsString);
        d.a aVar = new d.a(W());
        aVar.h(2131820770);
        AlertController.b bVar = aVar.a;
        bVar.c = 2131689473;
        bVar.g = spannedA;
        return aVar.a();
    }
}
