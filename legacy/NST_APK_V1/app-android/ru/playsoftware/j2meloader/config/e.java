package ru.playsoftware.j2meloader.config;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import defpackage.C0364ic;
import defpackage.DialogInterfaceOnCancelListenerC0256fc;
import defpackage.V1;
import defpackage.Vi;
import defpackage.Xc;
import java.text.DecimalFormat;
import ru.playsoftware.j2meloader.config.c;
import ru.playsoftware.j2meloader.config.e;

/* JADX INFO: compiled from: ShaderTuneDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class e extends DialogInterfaceOnCancelListenerC0256fc {
    public c n0;
    public final SeekBar[] o0 = new SeekBar[4];
    public a p0;
    public float[] q0;
    public C0364ic r0;

    /* JADX INFO: compiled from: ShaderTuneDialog.java */
    public interface a {
        void e(float[] fArr);
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc
    public final Dialog g0() {
        boolean z = false;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(i());
        View viewInflate = layoutInflaterFrom.inflate(2131492921, (ViewGroup) null, false);
        int i = 2131296458;
        LinearLayout linearLayout = (LinearLayout) Vi.f(2131296458, viewInflate);
        if (linearLayout != null) {
            i = 2131296691;
            Button button = (Button) Vi.f(2131296691, viewInflate);
            if (button != null) {
                i = 2131296692;
                Button button2 = (Button) Vi.f(2131296692, viewInflate);
                if (button2 != null) {
                    i = 2131296738;
                    Button button3 = (Button) Vi.f(2131296738, viewInflate);
                    if (button3 != null) {
                        this.r0 = new C0364ic((LinearLayout) viewInflate, linearLayout, button, button2, button3);
                        c.b[] bVarArr = this.n0.i;
                        DecimalFormat decimalFormat = new DecimalFormat("#.######");
                        int i2 = 0;
                        while (i2 < 4) {
                            c.b bVar = bVarArr[i2];
                            if (bVar != null) {
                                View viewInflate2 = layoutInflaterFrom.inflate(2131492922, (LinearLayout) this.r0.c, z);
                                int i3 = 2131296817;
                                TextView textView = (TextView) Vi.f(2131296817, viewInflate2);
                                if (textView != null) {
                                    i3 = 2131296818;
                                    SeekBar seekBar = (SeekBar) Vi.f(2131296818, viewInflate2);
                                    if (seekBar != null) {
                                        LinearLayout linearLayout2 = (LinearLayout) viewInflate2;
                                        V1 v1 = new V1(linearLayout2, textView, seekBar);
                                        this.o0[i2] = seekBar;
                                        float[] fArr = this.q0;
                                        float f = fArr != null ? fArr[i2] : bVar.c;
                                        textView.setText(o(2131821022, bVar.b, decimalFormat.format(f)));
                                        if (bVar.f <= 0.0f) {
                                            bVar.f = (bVar.e - bVar.d) / 100.0f;
                                        }
                                        seekBar.setMax((int) ((bVar.e - bVar.d) / bVar.f));
                                        seekBar.setProgress((int) ((f - bVar.d) / bVar.f));
                                        seekBar.setOnSeekBarChangeListener(new d(this, decimalFormat, bVar, v1));
                                        ((LinearLayout) this.r0.c).addView(linearLayout2);
                                    }
                                }
                                throw new NullPointerException("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i3)));
                            }
                            i2++;
                            z = false;
                        }
                        final int i4 = 0;
                        ((Button) this.r0.d).setOnClickListener(new View.OnClickListener(this) { // from class: ss
                            public final /* synthetic */ e c;

                            {
                                this.c = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i4) {
                                    case 0:
                                        this.c.f0(false, false);
                                        break;
                                    default:
                                        int i5 = 0;
                                        while (true) {
                                            e eVar = this.c;
                                            if (i5 >= 4) {
                                                eVar.getClass();
                                            } else {
                                                SeekBar seekBar2 = eVar.o0[i5];
                                                if (seekBar2 != null) {
                                                    c.b bVar2 = eVar.n0.i[i5];
                                                    seekBar2.setProgress((int) ((bVar2.c - bVar2.d) / bVar2.f));
                                                }
                                                i5++;
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ((Button) this.r0.f).setOnClickListener(new Xc(5, this));
                        final int i5 = 1;
                        ((Button) this.r0.e).setOnClickListener(new View.OnClickListener(this) { // from class: ss
                            public final /* synthetic */ e c;

                            {
                                this.c = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i5) {
                                    case 0:
                                        this.c.f0(false, false);
                                        break;
                                    default:
                                        int i6 = 0;
                                        while (true) {
                                            e eVar = this.c;
                                            if (i6 >= 4) {
                                                eVar.getClass();
                                            } else {
                                                SeekBar seekBar2 = eVar.o0[i6];
                                                if (seekBar2 != null) {
                                                    c.b bVar2 = eVar.n0.i[i6];
                                                    seekBar2.setProgress((int) ((bVar2.c - bVar2.d) / bVar2.f));
                                                }
                                                i6++;
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(W());
                        aVar.h(2131821023);
                        aVar.i((LinearLayout) this.r0.b);
                        return aVar.a();
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void t(Context context) {
        super.t(context);
        if (context instanceof a) {
            this.p0 = (a) context;
        }
        c cVar = (c) X().getParcelable("shader");
        this.n0 = cVar;
        if (cVar != null) {
            this.q0 = cVar.j;
        } else {
            Toast.makeText(context, 2131820732, 0).show();
            f0(false, false);
        }
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void z() {
        super.z();
        this.r0 = null;
    }
}
