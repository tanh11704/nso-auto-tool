package org.acra.dialog;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import defpackage.Bi;
import defpackage.C0185dc;
import defpackage.C0282g2;
import defpackage.C0505mb;
import defpackage.D6;
import defpackage.I;
import defpackage.Wa;
import defpackage.X0;

/* JADX INFO: compiled from: CrashReportDialog.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class CrashReportDialog extends Activity implements DialogInterface.OnClickListener {
    public static final /* synthetic */ int j = 0;
    public LinearLayout b;
    public EditText c;
    public EditText d;
    public C0282g2 e;
    public C0185dc f;
    public Wa g;
    public int h;
    public AlertDialog i;

    public final void a(TextView textView) {
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            linearLayout.addView(textView);
        } else {
            Bi.h("scrollable");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e0  */
    public final void b(Bundle bundle) {
        TextView textView;
        TextView textView2;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        C0185dc c0185dc = this.f;
        if (c0185dc == null) {
            Bi.h("dialogConfiguration");
            throw null;
        }
        String str = c0185dc.j;
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                builder.setTitle(getTitle());
            }
        }
        C0185dc c0185dc2 = this.f;
        if (c0185dc2 == null) {
            Bi.h("dialogConfiguration");
            throw null;
        }
        int i = c0185dc2.h;
        Integer numValueOf = Integer.valueOf(i);
        if (i == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            builder.setIcon(numValueOf.intValue());
        }
        ScrollView scrollView = new ScrollView(this);
        int i2 = this.h;
        scrollView.setPadding(i2, i2, i2, i2);
        scrollView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        scrollView.setFocusable(true);
        scrollView.setFocusableInTouchMode(true);
        LinearLayout linearLayout = this.b;
        if (linearLayout == null) {
            Bi.h("scrollable");
            throw null;
        }
        scrollView.addView(linearLayout);
        TextView textView3 = new TextView(this);
        C0185dc c0185dc3 = this.f;
        if (c0185dc3 == null) {
            Bi.h("dialogConfiguration");
            throw null;
        }
        String str2 = c0185dc3.i;
        if (str2 != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                textView3.setText(str2);
            }
        }
        a(textView3);
        C0185dc c0185dc4 = this.f;
        if (c0185dc4 == null) {
            Bi.h("dialogConfiguration");
            throw null;
        }
        String str3 = c0185dc4.f;
        if (str3 == null) {
            textView = null;
        } else {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                textView = new TextView(this);
                textView.setText(str3);
            } else {
                textView = null;
            }
        }
        if (textView != null) {
            textView.setPadding(textView.getPaddingLeft(), this.h, textView.getPaddingRight(), textView.getPaddingBottom());
            a(textView);
            String string = bundle != null ? bundle.getString("comment") : null;
            EditText editText = new EditText(this);
            editText.setLines(2);
            if (string != null) {
                editText.setText(string);
            }
            a(editText);
            this.c = editText;
        }
        C0185dc c0185dc5 = this.f;
        if (c0185dc5 == null) {
            Bi.h("dialogConfiguration");
            throw null;
        }
        String str4 = c0185dc5.g;
        if (str4 == null) {
            textView2 = null;
        } else {
            if (str4.length() <= 0) {
                str4 = null;
            }
            if (str4 != null) {
                textView2 = new TextView(this);
                textView2.setText(str4);
            } else {
                textView2 = null;
            }
        }
        if (textView2 != null) {
            textView2.setPadding(textView2.getPaddingLeft(), this.h, textView2.getPaddingRight(), textView2.getPaddingBottom());
            a(textView2);
            String string2 = bundle != null ? bundle.getString("email") : null;
            EditText editText2 = new EditText(this);
            editText2.setSingleLine();
            editText2.setInputType(33);
            if (string2 == null) {
                C0282g2 c0282g2 = this.e;
                if (c0282g2 == null) {
                    Bi.h("sharedPreferencesFactory");
                    throw null;
                }
                string2 = c0282g2.b().getString("acra.user.email", "");
            }
            editText2.setText(string2);
            a(editText2);
            this.d = editText2;
        }
        AlertDialog.Builder view = builder.setView(scrollView);
        C0185dc c0185dc6 = this.f;
        if (c0185dc6 == null) {
            Bi.h("dialogConfiguration");
            throw null;
        }
        String string3 = c0185dc6.d;
        if (string3 == null) {
            string3 = getString(R.string.ok);
            Bi.d("getString(android.R.string.ok)", string3);
        }
        AlertDialog.Builder positiveButton = view.setPositiveButton(string3, this);
        C0185dc c0185dc7 = this.f;
        if (c0185dc7 == null) {
            Bi.h("dialogConfiguration");
            throw null;
        }
        String string4 = c0185dc7.e;
        if (string4 == null) {
            string4 = getString(R.string.cancel);
            Bi.d("getString(android.R.string.cancel)", string4);
        }
        positiveButton.setNegativeButton(string4, this);
        AlertDialog alertDialogCreate = builder.create();
        Bi.d("dialogBuilder.create()", alertDialogCreate);
        this.i = alertDialogCreate;
        alertDialogCreate.setCanceledOnTouchOutside(false);
        AlertDialog alertDialog = this.i;
        if (alertDialog == null) {
            Bi.h("dialog");
            throw null;
        }
        alertDialog.setOnDismissListener(new X0(1, this));
        AlertDialog alertDialog2 = this.i;
        if (alertDialog2 != null) {
            alertDialog2.show();
        } else {
            Bi.h("dialog");
            throw null;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String string;
        String string2;
        Editable text;
        Editable text2;
        Bi.e("dialog", dialogInterface);
        if (i == -1) {
            EditText editText = this.c;
            if (editText == null || (text2 = editText.getText()) == null || (string = text2.toString()) == null) {
                string = "";
            }
            C0282g2 c0282g2 = this.e;
            if (c0282g2 == null) {
                Bi.h("sharedPreferencesFactory");
                throw null;
            }
            SharedPreferences sharedPreferencesB = c0282g2.b();
            EditText editText2 = this.d;
            if (editText2 == null || (text = editText2.getText()) == null || (string2 = text.toString()) == null) {
                string2 = sharedPreferencesB.getString("acra.user.email", "");
                Bi.b(string2);
            } else {
                sharedPreferencesB.edit().putString("acra.user.email", string2).apply();
            }
            Wa wa = this.g;
            if (wa == null) {
                Bi.h("helper");
                throw null;
            }
            new Thread(new D6(wa, string, string2, 2)).start();
        } else {
            Wa wa2 = this.g;
            if (wa2 == null) {
                Bi.h("helper");
                throw null;
            }
            new Thread(new I(11, wa2)).start();
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            Bi.d("intent", intent);
            this.g = new Wa(this, intent);
            LinearLayout linearLayout = new LinearLayout(this);
            this.b = linearLayout;
            linearLayout.setOrientation(1);
            Context applicationContext = getApplicationContext();
            Bi.d("applicationContext", applicationContext);
            Wa wa = this.g;
            if (wa == null) {
                Bi.h("helper");
                throw null;
            }
            this.e = new C0282g2(applicationContext, wa.c);
            Wa wa2 = this.g;
            if (wa2 == null) {
                Bi.h("helper");
                throw null;
            }
            C0185dc c0185dc = (C0185dc) C0505mb.v(wa2.c);
            this.f = c0185dc;
            Integer num = c0185dc.k;
            Integer num2 = (num == null || num.intValue() != 0) ? num : null;
            if (num2 != null) {
                setTheme(num2.intValue());
            }
            TypedValue typedValue = new TypedValue();
            this.h = getTheme().resolveAttribute(R.attr.dialogPreferredPadding, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics()) : 10;
            b(bundle);
        } catch (IllegalArgumentException unused) {
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        Editable text;
        Editable text2;
        Bi.e("outState", bundle);
        super.onSaveInstanceState(bundle);
        EditText editText = this.c;
        if (editText != null && (text2 = editText.getText()) != null) {
            bundle.putString("comment", text2.toString());
        }
        EditText editText2 = this.d;
        if (editText2 == null || (text = editText2.getText()) == null) {
            return;
        }
        bundle.putString("email", text.toString());
    }
}
