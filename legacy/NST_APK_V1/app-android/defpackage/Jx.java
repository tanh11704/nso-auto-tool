package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: ViewGroupOverlayApi14.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Jx extends Wx implements Kx {
    public Jx(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    @Override // defpackage.Kx
    public final void b(View view) {
        Wx.a aVar = this.b;
        if (aVar.f) {
            throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            ViewGroup viewGroup2 = aVar.b;
            if (viewGroup != viewGroup2 && viewGroup.getParent() != null && Fx.s(viewGroup)) {
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                viewGroup.getLocationOnScreen(iArr);
                viewGroup2.getLocationOnScreen(iArr2);
                Fx.v(iArr[0] - iArr2[0], view);
                Fx.w(iArr[1] - iArr2[1], view);
            }
            viewGroup.removeView(view);
            if (view.getParent() != null) {
                viewGroup.removeView(view);
            }
        }
        aVar.addView(view);
    }

    @Override // defpackage.Kx
    public final void e(View view) {
        Wx.a aVar = this.b;
        aVar.removeView(view);
        if (aVar.getChildCount() == 0) {
            ArrayList<Drawable> arrayList = aVar.d;
            if (arrayList == null || arrayList.size() == 0) {
                aVar.f = true;
                aVar.b.removeView(aVar);
            }
        }
    }
}
