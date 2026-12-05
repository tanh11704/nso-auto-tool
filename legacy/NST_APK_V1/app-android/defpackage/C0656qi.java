package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import java.io.File;

/* JADX INFO: renamed from: qi, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0656qi implements InterfaceC0827va, J0 {
    public final /* synthetic */ C0763ti b;

    public /* synthetic */ C0656qi(C0763ti c0763ti) {
        this.b = c0763ti;
    }

    @Override // defpackage.InterfaceC0827va
    public void accept(Object obj) {
        SpannableStringBuilder spannableStringBuilder;
        final C0763ti c0763ti = this.b;
        Integer num = (Integer) obj;
        if (c0763ti.t == null || !c0763ti.l) {
            return;
        }
        if (num.intValue() == 5) {
            ((ProgressBar) c0763ti.u0.b).setVisibility(8);
            ((TextView) c0763ti.u0.c).setText(c0763ti.n(2131820760));
            final G2 g2 = c0763ti.s0.l;
            Drawable drawableCreateFromPath = Drawable.createFromPath(g2.a());
            if (drawableCreateFromPath != null) {
                AlertController alertController = c0763ti.t0.f;
                alertController.C = drawableCreateFromPath;
                alertController.B = 0;
                ImageView imageView = alertController.D;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    alertController.D.setImageDrawable(drawableCreateFromPath);
                }
            }
            c0763ti.p0.setText(2131820596);
            c0763ti.p0.setOnClickListener(new View.OnClickListener() { // from class: ri
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0763ti c0763ti2 = c0763ti;
                    c0763ti2.getClass();
                    Context context = view.getContext();
                    G2 g3 = g2;
                    X9.d(context, g3.c, g3.b(), false, null);
                    c0763ti2.f0(false, false);
                }
            });
            c0763ti.q0.setText(2131820718);
            c0763ti.p0.setVisibility(0);
            c0763ti.q0.setVisibility(0);
            return;
        }
        Ub ub = c0763ti.s0.g;
        int iIntValue = num.intValue();
        if (iIntValue == -1) {
            spannableStringBuilder = new SpannableStringBuilder(c0763ti.o(2131821003, ub.e(), c0763ti.s0.l.e));
        } else if (iIntValue == 0) {
            spannableStringBuilder = new SpannableStringBuilder(c0763ti.n(2131821001));
            final G2 g3 = c0763ti.s0.l;
            c0763ti.r0.setVisibility(0);
            c0763ti.r0.setOnClickListener(new View.OnClickListener() { // from class: si
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0763ti c0763ti2 = c0763ti;
                    Be.d(c0763ti2.s0.d);
                    c0763ti2.s0.b();
                    Context context = view.getContext();
                    G2 g4 = g3;
                    X9.d(context, g4.c, g4.b(), false, null);
                    c0763ti2.f0(false, false);
                }
            });
        } else if (iIntValue == 1) {
            spannableStringBuilder = new SpannableStringBuilder(c0763ti.o(2131821002, ub.e(), c0763ti.s0.l.e));
        } else {
            if (iIntValue != 2) {
                if (iIntValue == 3) {
                    SpannableStringBuilder spannableStringBuilderB = c0763ti.s0.f.b(c0763ti.W());
                    spannableStringBuilderB.append((CharSequence) c0763ti.n(2131820762));
                    ViewOnClickListenerC0584oi viewOnClickListenerC0584oi = new ViewOnClickListenerC0584oi(c0763ti, 1);
                    c0763ti.j0();
                    c0763ti.t0.setCancelable(false);
                    c0763ti.t0.setCanceledOnTouchOutside(false);
                    AlertController alertController2 = c0763ti.t0.f;
                    alertController2.f = spannableStringBuilderB;
                    TextView textView = alertController2.F;
                    if (textView != null) {
                        textView.setText(spannableStringBuilderB);
                    }
                    c0763ti.p0.setOnClickListener(viewOnClickListenerC0584oi);
                    c0763ti.p0.setVisibility(0);
                    c0763ti.q0.setVisibility(0);
                    return;
                }
                if (iIntValue != 4) {
                    throw new IllegalStateException("Unexpected value: " + num);
                }
                ViewOnClickListenerC0620pi viewOnClickListenerC0620pi = new ViewOnClickListenerC0620pi(c0763ti, 2);
                c0763ti.j0();
                c0763ti.t0.setCancelable(false);
                c0763ti.t0.setCanceledOnTouchOutside(false);
                d dVar = c0763ti.t0;
                String strN = c0763ti.n(2131820761);
                AlertController alertController3 = dVar.f;
                alertController3.f = strN;
                TextView textView2 = alertController3.F;
                if (textView2 != null) {
                    textView2.setText(strN);
                }
                c0763ti.p0.setOnClickListener(viewOnClickListenerC0620pi);
                c0763ti.p0.setVisibility(0);
                c0763ti.q0.setVisibility(0);
                return;
            }
            File file = c0763ti.s0.j;
            if ((file == null ? null : file.getAbsolutePath()) != null) {
                c0763ti.i0();
                return;
            }
            spannableStringBuilder = ub.b(c0763ti.W());
        }
        File file2 = c0763ti.s0.j;
        if ((file2 != null ? file2.getAbsolutePath() : null) == null) {
            spannableStringBuilder.append('\n').append((CharSequence) c0763ti.n(2131821103));
        }
        Drawable drawableCreateFromPath2 = Drawable.createFromPath(c0763ti.s0.i.getAbsolutePath() + "/icon.png");
        if (drawableCreateFromPath2 != null) {
            AlertController alertController4 = c0763ti.t0.f;
            alertController4.C = drawableCreateFromPath2;
            alertController4.B = 0;
            ImageView imageView2 = alertController4.D;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
                alertController4.D.setImageDrawable(drawableCreateFromPath2);
            }
        }
        c0763ti.t0.setTitle(ub.c());
        c0763ti.t0.setCancelable(false);
        c0763ti.t0.setCanceledOnTouchOutside(false);
        AlertController alertController5 = c0763ti.t0.f;
        alertController5.f = spannableStringBuilder;
        TextView textView3 = alertController5.F;
        if (textView3 != null) {
            textView3.setText(spannableStringBuilder);
        }
        c0763ti.p0.setOnClickListener(new ViewOnClickListenerC0620pi(c0763ti, 0));
        c0763ti.j0();
        c0763ti.p0.setVisibility(0);
        c0763ti.q0.setVisibility(0);
    }

    @Override // defpackage.J0
    public void b(Object obj) {
        Uri uri = (Uri) obj;
        C0763ti c0763ti = this.b;
        if (uri == null) {
            c0763ti.getClass();
            return;
        }
        F2 f2 = c0763ti.s0;
        f2.getClass();
        Vs vsA = new Ss(new E2(f2, uri)).d(Wr.b).a(C0603p1.a());
        C0899xa c0899xa = new C0899xa(new C0656qi(c0763ti), new S2(14, c0763ti));
        vsA.b(c0899xa);
        c0763ti.n0.a(c0899xa);
    }
}
