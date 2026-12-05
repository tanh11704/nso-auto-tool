package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: renamed from: iw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TooltipCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0382iw {

    /* JADX INFO: renamed from: iw$a */
    /* JADX INFO: compiled from: TooltipCompat.java */
    public static class a {
        public static void a(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            a.a(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC0418jw viewOnLongClickListenerC0418jw = ViewOnLongClickListenerC0418jw.l;
        if (viewOnLongClickListenerC0418jw != null && viewOnLongClickListenerC0418jw.b == view) {
            ViewOnLongClickListenerC0418jw.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ViewOnLongClickListenerC0418jw(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC0418jw viewOnLongClickListenerC0418jw2 = ViewOnLongClickListenerC0418jw.m;
        if (viewOnLongClickListenerC0418jw2 != null && viewOnLongClickListenerC0418jw2.b == view) {
            viewOnLongClickListenerC0418jw2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
