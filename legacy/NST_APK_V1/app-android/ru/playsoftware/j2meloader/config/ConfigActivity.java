package ru.playsoftware.j2meloader.config;

import android.R;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.i;
import com.google.android.material.switchmaterial.SwitchMaterial;
import defpackage.ActivityC0642q4;
import defpackage.B0;
import defpackage.Be;
import defpackage.C0069aa;
import defpackage.C0147ca;
import defpackage.C0387j1;
import defpackage.C0992zv;
import defpackage.DialogInterfaceOnClickListenerC0112ba;
import defpackage.DialogInterfaceOnClickListenerC0315h;
import defpackage.Fr;
import defpackage.Jp;
import defpackage.Lp;
import defpackage.V0;
import defpackage.Vi;
import defpackage.X9;
import defpackage.Yt;
import defpackage.Zj;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.microedition.shell.MicroActivity;
import javax.microedition.util.ContextHolder;
import ru.playsoftware.j2meloader.config.ConfigActivity;
import ru.playsoftware.j2meloader.config.ConfigActivity.c;
import ru.playsoftware.j2meloader.config.c;
import ru.playsoftware.j2meloader.config.e;
import ru.playsoftware.j2meloader.settings.KeyMapperActivity;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ConfigActivity extends ActivityC0642q4 implements View.OnClickListener, ru.playsoftware.j2meloader.config.e.a {
    public static final /* synthetic */ int q = 0;
    public final ArrayList<String> b = new ArrayList<>();
    public final ArrayList<int[]> c = new ArrayList<>();
    public final ArrayList<String> d = new ArrayList<>();
    public File e;
    public File f;
    public Jp g;
    public i h;
    public boolean i;
    public Display j;
    public File k;
    public String l;
    public ArrayAdapter<ru.playsoftware.j2meloader.config.c> m;
    public String n;
    public boolean o;
    public B0 p;

    public class c implements View.OnLayoutChangeListener {
        public c() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            ConfigActivity configActivity = ConfigActivity.this;
            View viewFindFocus = configActivity.p.a0.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            view.scrollTo(0, configActivity.p.r.getTop());
            view.removeOnLayoutChangeListener(this);
        }
    }

    public class d implements C0387j1.a {
        public final /* synthetic */ EditText a;

        public d(EditText editText) {
            this.a = editText;
        }
    }

    public static int n(int i, String str) {
        try {
            return Integer.parseInt(str, i);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @Override // ru.playsoftware.j2meloader.config.e.a
    public final void e(float[] fArr) {
        this.g.q.j = fArr;
    }

    public final void h(int i, int i2, int i3, String str) {
        this.c.add(new int[]{i, i2, i3});
        this.d.add(str);
    }

    public final void i(int i, int i2) {
        ArrayList<String> arrayList = this.b;
        arrayList.clear();
        arrayList.add("128 x 128");
        arrayList.add("128 x 160");
        arrayList.add("132 x 176");
        arrayList.add("176 x 220");
        arrayList.add("240 x 320");
        arrayList.add("352 x 416");
        arrayList.add("640 x 360");
        arrayList.add("800 x 480");
        if (i > i2) {
            arrayList.add(((i2 * 3) / 4) + " x " + i2);
            arrayList.add(((i2 * 4) / 3) + " x " + i2);
        } else {
            arrayList.add(i + " x " + ((i * 4) / 3));
            arrayList.add(i + " x " + ((i * 3) / 4));
        }
        arrayList.add(i + " x " + i2);
        Object obj = null;
        Set<String> stringSet = getSharedPreferences(androidx.preference.e.b(this), 0).getStringSet("ResolutionsPreset", null);
        if (stringSet != null) {
            arrayList.addAll(stringSet);
        }
        Collections.sort(arrayList, new C0147ca(0));
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.equals(obj)) {
                it.remove();
            } else {
                obj = next;
            }
        }
    }

    public final String j() {
        String string = this.p.Q.getText().toString();
        String[] strArrSplit = string.split("\\n");
        StringBuilder sb = new StringBuilder(string.length());
        boolean z = false;
        for (int length = strArrSplit.length - 1; length >= 0; length--) {
            String str = strArrSplit[length];
            if (!str.trim().isEmpty()) {
                if (!str.startsWith("microedition.encoding:")) {
                    sb.append(str);
                    sb.append('\n');
                } else if (!z) {
                    try {
                        Charset.forName(str.substring(22).trim());
                        z = true;
                        sb.append(str);
                        sb.append('\n');
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return sb.toString();
    }

    public final void k() {
        Jp jpC = Lp.c(this.k);
        this.g = jpC;
        if (jpC == null && this.l != null) {
            Be.c(new File(X9.e, this.l), this.k);
            this.g = Lp.c(this.k);
        }
        if (this.g == null) {
            this.g = new Jp(this.k);
        }
    }

    public final void l() {
        File file = new File(this.k, "/VirtualKeyboardLayout");
        this.e = file;
        if (this.i || file.exists() || this.l == null) {
            return;
        }
        File file2 = new File(X9.e + this.l, "/VirtualKeyboardLayout");
        if (file2.exists()) {
            try {
                Be.b(file2, file);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void m(boolean z) {
        if (z) {
            k();
        }
        int i = this.g.d;
        if (i != 0) {
            this.p.F.setText(Integer.toString(i));
        }
        int i2 = this.g.e;
        if (i2 != 0) {
            this.p.D.setText(Integer.toString(i2));
        }
        this.p.B.setText(String.format("%06X", Integer.valueOf(this.g.f)));
        this.p.z.setText(Integer.toString(this.g.g));
        this.p.E.setSelection(this.g.h);
        this.p.A.setSelection(this.g.k);
        this.p.C.setSelection(this.g.l);
        this.p.i.setChecked(this.g.m);
        this.p.q.setChecked(this.g.n);
        this.p.y.setChecked(this.g.r);
        this.p.m.setChecked(this.g.u);
        this.p.p.setSelection(this.g.p);
        this.p.L.setChecked(this.g.s);
        this.p.I.setSelection(0);
        ArrayAdapter<ru.playsoftware.j2meloader.config.c> arrayAdapter = this.m;
        if (arrayAdapter != null) {
            ru.playsoftware.j2meloader.config.c cVar = this.g.q;
            int position = cVar == null ? -1 : arrayAdapter.getPosition(cVar);
            if (position > 0) {
                this.m.getItem(position).j = cVar.j;
                this.p.I.setSelection(position);
            }
        }
        this.p.l.setText(Integer.toString(this.g.v));
        this.p.k.setText(Integer.toString(this.g.w));
        this.p.j.setText(Integer.toString(this.g.x));
        this.p.K.setChecked(this.g.y);
        this.p.f.setChecked(this.g.z);
        boolean z2 = this.g.B;
        this.p.O.setChecked(z2);
        this.p.Y.setVisibility(z2 ? 0 : 8);
        this.p.g.setChecked(this.g.G);
        this.p.n.setChecked(this.g.F);
        this.p.h.setChecked(this.g.A);
        int i3 = this.g.t;
        this.p.o.setText(i3 > 0 ? Integer.toString(i3) : "");
        this.p.d.setSelection(this.g.N);
        this.p.c.setSelection(this.g.D);
        this.p.e.setProgress(this.g.E);
        int i4 = this.g.H;
        this.p.Z.setText(i4 > 0 ? Integer.toString(i4) : "");
        this.p.t.setText(String.format("%06X", Integer.valueOf(this.g.I)));
        this.p.u.setText(String.format("%06X", Integer.valueOf(this.g.K)));
        this.p.w.setText(String.format("%06X", Integer.valueOf(this.g.J)));
        this.p.x.setText(String.format("%06X", Integer.valueOf(this.g.L)));
        this.p.v.setText(String.format("%06X", Integer.valueOf(this.g.M)));
        String assetAsString = this.g.O;
        if (assetAsString == null) {
            assetAsString = ContextHolder.getAssetAsString("defaults/system.props");
        }
        this.p.Q.setText(assetAsString);
    }

    public final void o() {
        try {
            this.g.d = n(10, this.p.F.getText().toString());
            int iN = n(10, this.p.D.getText().toString());
            Jp jp = this.g;
            jp.e = iN;
            try {
                jp.f = Integer.parseInt(this.p.B.getText().toString(), 16);
            } catch (NumberFormatException unused) {
            }
            try {
                this.g.g = Integer.parseInt(this.p.z.getText().toString());
            } catch (NumberFormatException unused2) {
                this.g.g = 100;
            }
            this.g.h = this.p.E.getSelectedItemPosition();
            this.g.l = this.p.C.getSelectedItemPosition();
            this.g.k = this.p.A.getSelectedItemPosition();
            this.g.m = this.p.i.isChecked();
            this.g.n = this.p.q.isChecked();
            int selectedItemPosition = this.p.p.getSelectedItemPosition();
            this.g.p = selectedItemPosition;
            if (selectedItemPosition == 1) {
                if (this.p.I.getSelectedItemPosition() == 0) {
                    this.g.q = null;
                } else {
                    this.g.q = (ru.playsoftware.j2meloader.config.c) this.p.I.getSelectedItem();
                }
            }
            this.g.r = this.p.y.isChecked();
            this.g.u = this.p.m.isChecked();
            this.g.s = this.p.L.isChecked();
            this.g.t = n(10, this.p.o.getText().toString());
            try {
                this.g.v = Integer.parseInt(this.p.l.getText().toString());
            } catch (NumberFormatException unused3) {
                this.g.v = 0;
            }
            try {
                this.g.w = Integer.parseInt(this.p.k.getText().toString());
            } catch (NumberFormatException unused4) {
                this.g.w = 0;
            }
            try {
                this.g.x = Integer.parseInt(this.p.j.getText().toString());
            } catch (NumberFormatException unused5) {
                this.g.x = 0;
            }
            this.g.y = this.p.K.isChecked();
            this.g.z = this.p.f.isChecked();
            this.g.B = this.p.O.isChecked();
            this.g.G = this.p.g.isChecked();
            this.g.F = this.p.n.isChecked();
            this.g.A = this.p.h.isChecked();
            this.g.N = this.p.d.getSelectedItemPosition();
            this.g.D = this.p.c.getSelectedItemPosition();
            this.g.E = this.p.e.getProgress();
            this.g.H = n(10, this.p.Z.getText().toString());
            try {
                this.g.I = Integer.parseInt(this.p.t.getText().toString(), 16);
            } catch (Exception unused6) {
            }
            try {
                this.g.K = Integer.parseInt(this.p.u.getText().toString(), 16);
            } catch (Exception unused7) {
            }
            try {
                this.g.J = Integer.parseInt(this.p.w.getText().toString(), 16);
            } catch (Exception unused8) {
            }
            try {
                this.g.L = Integer.parseInt(this.p.x.getText().toString(), 16);
            } catch (Exception unused9) {
            }
            try {
                this.g.M = Integer.parseInt(this.p.v.getText().toString(), 16);
            } catch (Exception unused10) {
            }
            this.g.O = j();
            Lp.d(this.g);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"SetTextI18n"})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131296865) {
            String string = this.p.F.getText().toString();
            B0 b0 = this.p;
            b0.F.setText(b0.D.getText().toString());
            this.p.D.setText(string);
            return;
        }
        if (id == 2131296825) {
            androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(this);
            aVar.a.e = getString(2131820595);
            aVar.b((CharSequence[]) this.d.toArray(new String[0]), new DialogInterfaceOnClickListenerC0112ba(this, 0));
            aVar.j();
            return;
        }
        if (id == 2131296810) {
            p(this.p.B);
            return;
        }
        if (id == 2131296923) {
            p(this.p.t);
            return;
        }
        if (id == 2131296924) {
            p(this.p.u);
            return;
        }
        if (id == 2131296927) {
            p(this.p.x);
            return;
        }
        if (id == 2131296926) {
            p(this.p.w);
        } else if (id == 2131296925) {
            p(this.p.v);
        } else if (id == 2131296828) {
            startActivity(new Intent(getIntent().getAction(), Uri.parse(this.k.getPath()), this, KeyMapperActivity.class));
        }
    }

    @Override // androidx.appcompat.app.e, defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(this.j.getWidth(), this.j.getHeight());
    }

    @Override // defpackage.ActivityC0642q4, defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    @SuppressLint({"StringFormatMatches", "StringFormatInvalid"})
    public final void onCreate(Bundle bundle) {
        StorageManager storageManager;
        StorageVolume storageVolume;
        String description;
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        boolean zEquals = "config.edit.profile".equals(action);
        this.i = zEquals;
        final int i = 1;
        final int i2 = 0;
        this.o = zEquals || "config.edit".equals(action);
        String dataString = intent.getDataString();
        if (dataString == null) {
            this.o = false;
            finish();
            return;
        }
        if (!this.i) {
            setTitle(intent.getStringExtra("midletName"));
            File file = new File(dataString);
            File parentFile = file.getParentFile();
            if (file.isDirectory() && parentFile != null) {
                String parent = parentFile.getParent();
                this.n = parent;
                if (parent != null) {
                    File file2 = new File(this.n + "/data/" + file.getName());
                    this.f = file2;
                    file2.mkdirs();
                    this.k = new File(this.n + "/configs/" + file.getName());
                }
            }
            this.o = false;
            String strR = (Build.VERSION.SDK_INT < 24 || (storageManager = (StorageManager) getSystemService("storage")) == null || (storageVolume = storageManager.getStorageVolume(file)) == null || (description = storageVolume.getDescription(this)) == null) ? "" : V0.r("\"", description, "\" ");
            androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(this);
            aVar.h(2131820732);
            String string = getString(2131820731, strR);
            AlertController.b bVar = aVar.a;
            bVar.g = string;
            aVar.f(2131820739, new DialogInterfaceOnClickListenerC0112ba(this, 1));
            bVar.n = false;
            aVar.j();
            return;
        }
        setResult(-1, new Intent().setData(intent.getData()));
        this.k = new File(X9.e, dataString);
        this.n = X9.b;
        setTitle(dataString);
        this.k.mkdirs();
        this.l = androidx.preference.e.a(getApplicationContext()).getString("default_profile", null);
        k();
        if (!this.g.a && !this.o) {
            q();
            return;
        }
        l();
        View viewInflate = getLayoutInflater().inflate(2131492893, (ViewGroup) null, false);
        int i3 = 2131296375;
        ImageButton imageButton = (ImageButton) Vi.f(2131296375, viewInflate);
        if (imageButton != null) {
            i3 = 2131296409;
            if (((Barrier) Vi.f(2131296409, viewInflate)) != null) {
                i3 = 2131296422;
                if (((TextView) Vi.f(2131296422, viewInflate)) != null) {
                    i3 = 2131296423;
                    Spinner spinner = (Spinner) Vi.f(2131296423, viewInflate);
                    if (spinner != null) {
                        i3 = 2131296424;
                        if (((TextView) Vi.f(2131296424, viewInflate)) != null) {
                            i3 = 2131296425;
                            Spinner spinner2 = (Spinner) Vi.f(2131296425, viewInflate);
                            if (spinner2 != null) {
                                i3 = 2131296442;
                                SeekBar seekBar = (SeekBar) Vi.f(2131296442, viewInflate);
                                if (seekBar != null) {
                                    i3 = 2131296455;
                                    if (((TextView) Vi.f(2131296455, viewInflate)) != null) {
                                        i3 = 2131296514;
                                        SwitchMaterial switchMaterial = (SwitchMaterial) Vi.f(2131296514, viewInflate);
                                        if (switchMaterial != null) {
                                            i3 = 2131296515;
                                            SwitchMaterial switchMaterial2 = (SwitchMaterial) Vi.f(2131296515, viewInflate);
                                            if (switchMaterial2 != null) {
                                                i3 = 2131296516;
                                                SwitchMaterial switchMaterial3 = (SwitchMaterial) Vi.f(2131296516, viewInflate);
                                                if (switchMaterial3 != null) {
                                                    i3 = 2131296533;
                                                    SwitchMaterial switchMaterial4 = (SwitchMaterial) Vi.f(2131296533, viewInflate);
                                                    if (switchMaterial4 != null) {
                                                        i3 = 2131296543;
                                                        if (((TextView) Vi.f(2131296543, viewInflate)) != null) {
                                                            i3 = 2131296544;
                                                            if (((ConstraintLayout) Vi.f(2131296544, viewInflate)) != null) {
                                                                i3 = 2131296545;
                                                                EditText editText = (EditText) Vi.f(2131296545, viewInflate);
                                                                if (editText != null) {
                                                                    i3 = 2131296546;
                                                                    EditText editText2 = (EditText) Vi.f(2131296546, viewInflate);
                                                                    if (editText2 != null) {
                                                                        i3 = 2131296547;
                                                                        EditText editText3 = (EditText) Vi.f(2131296547, viewInflate);
                                                                        if (editText3 != null) {
                                                                            i3 = 2131296548;
                                                                            SwitchMaterial switchMaterial5 = (SwitchMaterial) Vi.f(2131296548, viewInflate);
                                                                            if (switchMaterial5 != null) {
                                                                                i3 = 2131296549;
                                                                                SwitchMaterial switchMaterial6 = (SwitchMaterial) Vi.f(2131296549, viewInflate);
                                                                                if (switchMaterial6 != null) {
                                                                                    i3 = 2131296551;
                                                                                    EditText editText4 = (EditText) Vi.f(2131296551, viewInflate);
                                                                                    if (editText4 != null) {
                                                                                        i3 = 2131296552;
                                                                                        if (((TextView) Vi.f(2131296552, viewInflate)) != null) {
                                                                                            i3 = 2131296562;
                                                                                            if (((TextView) Vi.f(2131296562, viewInflate)) != null) {
                                                                                                i3 = 2131296563;
                                                                                                Spinner spinner3 = (Spinner) Vi.f(2131296563, viewInflate);
                                                                                                if (spinner3 != null) {
                                                                                                    i3 = 2131296581;
                                                                                                    SwitchMaterial switchMaterial7 = (SwitchMaterial) Vi.f(2131296581, viewInflate);
                                                                                                    if (switchMaterial7 != null) {
                                                                                                        i3 = 2131296585;
                                                                                                        if (((Barrier) Vi.f(2131296585, viewInflate)) != null) {
                                                                                                            i3 = 2131296586;
                                                                                                            ConstraintLayout constraintLayout = (ConstraintLayout) Vi.f(2131296586, viewInflate);
                                                                                                            if (constraintLayout != null) {
                                                                                                                i3 = 2131296596;
                                                                                                                AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) Vi.f(2131296596, viewInflate);
                                                                                                                if (appCompatCheckBox != null) {
                                                                                                                    i3 = 2131296600;
                                                                                                                    EditText editText5 = (EditText) Vi.f(2131296600, viewInflate);
                                                                                                                    if (editText5 != null) {
                                                                                                                        i3 = 2131296601;
                                                                                                                        EditText editText6 = (EditText) Vi.f(2131296601, viewInflate);
                                                                                                                        if (editText6 != null) {
                                                                                                                            i3 = 2131296602;
                                                                                                                            EditText editText7 = (EditText) Vi.f(2131296602, viewInflate);
                                                                                                                            if (editText7 != null) {
                                                                                                                                i3 = 2131296603;
                                                                                                                                EditText editText8 = (EditText) Vi.f(2131296603, viewInflate);
                                                                                                                                if (editText8 != null) {
                                                                                                                                    i3 = 2131296604;
                                                                                                                                    EditText editText9 = (EditText) Vi.f(2131296604, viewInflate);
                                                                                                                                    if (editText9 != null) {
                                                                                                                                        i3 = 2131296658;
                                                                                                                                        if (((TextView) Vi.f(2131296658, viewInflate)) != null) {
                                                                                                                                            i3 = 2131296718;
                                                                                                                                            if (((TextView) Vi.f(2131296718, viewInflate)) != null) {
                                                                                                                                                i3 = 2131296725;
                                                                                                                                                SwitchMaterial switchMaterial8 = (SwitchMaterial) Vi.f(2131296725, viewInflate);
                                                                                                                                                if (switchMaterial8 != null) {
                                                                                                                                                    i3 = 2131296764;
                                                                                                                                                    EditText editText10 = (EditText) Vi.f(2131296764, viewInflate);
                                                                                                                                                    if (editText10 != null) {
                                                                                                                                                        i3 = 2131296765;
                                                                                                                                                        if (((TextView) Vi.f(2131296765, viewInflate)) != null) {
                                                                                                                                                            i3 = 2131296766;
                                                                                                                                                            if (((TextView) Vi.f(2131296766, viewInflate)) != null) {
                                                                                                                                                                i3 = 2131296767;
                                                                                                                                                                Spinner spinner4 = (Spinner) Vi.f(2131296767, viewInflate);
                                                                                                                                                                if (spinner4 != null) {
                                                                                                                                                                    i3 = 2131296769;
                                                                                                                                                                    EditText editText11 = (EditText) Vi.f(2131296769, viewInflate);
                                                                                                                                                                    if (editText11 != null) {
                                                                                                                                                                        i3 = 2131296770;
                                                                                                                                                                        if (((TextView) Vi.f(2131296770, viewInflate)) != null) {
                                                                                                                                                                            i3 = 2131296771;
                                                                                                                                                                            if (((ConstraintLayout) Vi.f(2131296771, viewInflate)) != null) {
                                                                                                                                                                                i3 = 2131296772;
                                                                                                                                                                                if (((TextView) Vi.f(2131296772, viewInflate)) != null) {
                                                                                                                                                                                    i3 = 2131296773;
                                                                                                                                                                                    Spinner spinner5 = (Spinner) Vi.f(2131296773, viewInflate);
                                                                                                                                                                                    if (spinner5 != null) {
                                                                                                                                                                                        i3 = 2131296774;
                                                                                                                                                                                        EditText editText12 = (EditText) Vi.f(2131296774, viewInflate);
                                                                                                                                                                                        if (editText12 != null) {
                                                                                                                                                                                            i3 = 2131296775;
                                                                                                                                                                                            if (((TextView) Vi.f(2131296775, viewInflate)) != null) {
                                                                                                                                                                                                i3 = 2131296776;
                                                                                                                                                                                                Spinner spinner6 = (Spinner) Vi.f(2131296776, viewInflate);
                                                                                                                                                                                                if (spinner6 != null) {
                                                                                                                                                                                                    i3 = 2131296777;
                                                                                                                                                                                                    EditText editText13 = (EditText) Vi.f(2131296777, viewInflate);
                                                                                                                                                                                                    if (editText13 != null) {
                                                                                                                                                                                                        i3 = 2131296810;
                                                                                                                                                                                                        Button button = (Button) Vi.f(2131296810, viewInflate);
                                                                                                                                                                                                        if (button != null) {
                                                                                                                                                                                                            i3 = 2131296813;
                                                                                                                                                                                                            if (((TextView) Vi.f(2131296813, viewInflate)) != null) {
                                                                                                                                                                                                                i3 = 2131296814;
                                                                                                                                                                                                                if (((TextView) Vi.f(2131296814, viewInflate)) != null) {
                                                                                                                                                                                                                    i3 = 2131296815;
                                                                                                                                                                                                                    LinearLayout linearLayout = (LinearLayout) Vi.f(2131296815, viewInflate);
                                                                                                                                                                                                                    if (linearLayout != null) {
                                                                                                                                                                                                                        i3 = 2131296816;
                                                                                                                                                                                                                        Spinner spinner7 = (Spinner) Vi.f(2131296816, viewInflate);
                                                                                                                                                                                                                        if (spinner7 != null) {
                                                                                                                                                                                                                            i3 = 2131296825;
                                                                                                                                                                                                                            Button button2 = (Button) Vi.f(2131296825, viewInflate);
                                                                                                                                                                                                                            if (button2 != null) {
                                                                                                                                                                                                                                i3 = 2131296826;
                                                                                                                                                                                                                                SwitchMaterial switchMaterial9 = (SwitchMaterial) Vi.f(2131296826, viewInflate);
                                                                                                                                                                                                                                if (switchMaterial9 != null) {
                                                                                                                                                                                                                                    i3 = 2131296827;
                                                                                                                                                                                                                                    SwitchMaterial switchMaterial10 = (SwitchMaterial) Vi.f(2131296827, viewInflate);
                                                                                                                                                                                                                                    if (switchMaterial10 != null) {
                                                                                                                                                                                                                                        i3 = 2131296828;
                                                                                                                                                                                                                                        Button button3 = (Button) Vi.f(2131296828, viewInflate);
                                                                                                                                                                                                                                        if (button3 != null) {
                                                                                                                                                                                                                                            i3 = 2131296829;
                                                                                                                                                                                                                                            ImageButton imageButton2 = (ImageButton) Vi.f(2131296829, viewInflate);
                                                                                                                                                                                                                                            if (imageButton2 != null) {
                                                                                                                                                                                                                                                i3 = 2131296830;
                                                                                                                                                                                                                                                SwitchMaterial switchMaterial11 = (SwitchMaterial) Vi.f(2131296830, viewInflate);
                                                                                                                                                                                                                                                if (switchMaterial11 != null) {
                                                                                                                                                                                                                                                    i3 = 2131296865;
                                                                                                                                                                                                                                                    ImageButton imageButton3 = (ImageButton) Vi.f(2131296865, viewInflate);
                                                                                                                                                                                                                                                    if (imageButton3 != null) {
                                                                                                                                                                                                                                                        i3 = 2131296867;
                                                                                                                                                                                                                                                        EditText editText14 = (EditText) Vi.f(2131296867, viewInflate);
                                                                                                                                                                                                                                                        if (editText14 != null) {
                                                                                                                                                                                                                                                            i3 = 2131296868;
                                                                                                                                                                                                                                                            if (((ConstraintLayout) Vi.f(2131296868, viewInflate)) != null) {
                                                                                                                                                                                                                                                                i3 = 2131296869;
                                                                                                                                                                                                                                                                if (((TextView) Vi.f(2131296869, viewInflate)) != null) {
                                                                                                                                                                                                                                                                    i3 = 2131296917;
                                                                                                                                                                                                                                                                    ImageButton imageButton4 = (ImageButton) Vi.f(2131296917, viewInflate);
                                                                                                                                                                                                                                                                    if (imageButton4 != null) {
                                                                                                                                                                                                                                                                        i3 = 2131296922;
                                                                                                                                                                                                                                                                        Button button4 = (Button) Vi.f(2131296922, viewInflate);
                                                                                                                                                                                                                                                                        if (button4 != null) {
                                                                                                                                                                                                                                                                            i3 = 2131296923;
                                                                                                                                                                                                                                                                            Button button5 = (Button) Vi.f(2131296923, viewInflate);
                                                                                                                                                                                                                                                                            if (button5 != null) {
                                                                                                                                                                                                                                                                                i3 = 2131296924;
                                                                                                                                                                                                                                                                                Button button6 = (Button) Vi.f(2131296924, viewInflate);
                                                                                                                                                                                                                                                                                if (button6 != null) {
                                                                                                                                                                                                                                                                                    i3 = 2131296925;
                                                                                                                                                                                                                                                                                    Button button7 = (Button) Vi.f(2131296925, viewInflate);
                                                                                                                                                                                                                                                                                    if (button7 != null) {
                                                                                                                                                                                                                                                                                        i3 = 2131296926;
                                                                                                                                                                                                                                                                                        Button button8 = (Button) Vi.f(2131296926, viewInflate);
                                                                                                                                                                                                                                                                                        if (button8 != null) {
                                                                                                                                                                                                                                                                                            i3 = 2131296927;
                                                                                                                                                                                                                                                                                            Button button9 = (Button) Vi.f(2131296927, viewInflate);
                                                                                                                                                                                                                                                                                            if (button9 != null) {
                                                                                                                                                                                                                                                                                                i3 = 2131296961;
                                                                                                                                                                                                                                                                                                Group group = (Group) Vi.f(2131296961, viewInflate);
                                                                                                                                                                                                                                                                                                if (group != null) {
                                                                                                                                                                                                                                                                                                    i3 = 2131296962;
                                                                                                                                                                                                                                                                                                    EditText editText15 = (EditText) Vi.f(2131296962, viewInflate);
                                                                                                                                                                                                                                                                                                    if (editText15 != null) {
                                                                                                                                                                                                                                                                                                        i3 = 2131296963;
                                                                                                                                                                                                                                                                                                        if (((TextView) Vi.f(2131296963, viewInflate)) != null) {
                                                                                                                                                                                                                                                                                                            ScrollView scrollView = (ScrollView) viewInflate;
                                                                                                                                                                                                                                                                                                            this.p = new B0(scrollView, imageButton, spinner, spinner2, seekBar, switchMaterial, switchMaterial2, switchMaterial3, switchMaterial4, editText, editText2, editText3, switchMaterial5, switchMaterial6, editText4, spinner3, switchMaterial7, constraintLayout, appCompatCheckBox, editText5, editText6, editText7, editText8, editText9, switchMaterial8, editText10, spinner4, editText11, spinner5, editText12, spinner6, editText13, button, linearLayout, spinner7, button2, switchMaterial9, switchMaterial10, button3, imageButton2, switchMaterial11, imageButton3, editText14, imageButton4, button4, button5, button6, button7, button8, button9, group, editText15, scrollView);
                                                                                                                                                                                                                                                                                                            setContentView(this.p.a);
                                                                                                                                                                                                                                                                                                            getSupportActionBar().n(true);
                                                                                                                                                                                                                                                                                                            this.j = getWindowManager().getDefaultDisplay();
                                                                                                                                                                                                                                                                                                            this.h = getSupportFragmentManager();
                                                                                                                                                                                                                                                                                                            i(this.j.getWidth(), this.j.getHeight());
                                                                                                                                                                                                                                                                                                            h(9, 13, 15, "128 x 128");
                                                                                                                                                                                                                                                                                                            h(13, 15, 20, "128 x 160");
                                                                                                                                                                                                                                                                                                            h(15, 18, 22, "176 x 220");
                                                                                                                                                                                                                                                                                                            h(18, 22, 26, "240 x 320");
                                                                                                                                                                                                                                                                                                            h(22, 26, 30, "360 x 640");
                                                                                                                                                                                                                                                                                                            this.p.s.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: da
                                                                                                                                                                                                                                                                                                                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                                                                                                                                                                                                                                                                                                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                                                                                                                                                                                                                                                                                                                    float f2;
                                                                                                                                                                                                                                                                                                                    float f3;
                                                                                                                                                                                                                                                                                                                    int i4 = ConfigActivity.q;
                                                                                                                                                                                                                                                                                                                    ConfigActivity configActivity = this.a;
                                                                                                                                                                                                                                                                                                                    configActivity.getClass();
                                                                                                                                                                                                                                                                                                                    if (!z) {
                                                                                                                                                                                                                                                                                                                        View.OnFocusChangeListener onFocusChangeListener = configActivity.p.F.getOnFocusChangeListener();
                                                                                                                                                                                                                                                                                                                        if (onFocusChangeListener != null) {
                                                                                                                                                                                                                                                                                                                            onFocusChangeListener.onFocusChange(configActivity.p.F, false);
                                                                                                                                                                                                                                                                                                                            configActivity.p.F.setOnFocusChangeListener(null);
                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                        View.OnFocusChangeListener onFocusChangeListener2 = configActivity.p.D.getOnFocusChangeListener();
                                                                                                                                                                                                                                                                                                                        if (onFocusChangeListener2 != null) {
                                                                                                                                                                                                                                                                                                                            onFocusChangeListener2.onFocusChange(configActivity.p.D, false);
                                                                                                                                                                                                                                                                                                                            configActivity.p.D.setOnFocusChangeListener(null);
                                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                                                                        f2 = Integer.parseInt(configActivity.p.F.getText().toString());
                                                                                                                                                                                                                                                                                                                    } catch (Exception unused) {
                                                                                                                                                                                                                                                                                                                        f2 = 0.0f;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                    if (f2 <= 0.0f) {
                                                                                                                                                                                                                                                                                                                        compoundButton.setChecked(false);
                                                                                                                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                                                                        f3 = Integer.parseInt(configActivity.p.D.getText().toString());
                                                                                                                                                                                                                                                                                                                    } catch (Exception unused2) {
                                                                                                                                                                                                                                                                                                                        f3 = 0.0f;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                    if (f3 <= 0.0f) {
                                                                                                                                                                                                                                                                                                                        compoundButton.setChecked(false);
                                                                                                                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                    B0 b0 = configActivity.p;
                                                                                                                                                                                                                                                                                                                    EditText editText16 = b0.F;
                                                                                                                                                                                                                                                                                                                    editText16.setOnFocusChangeListener(new ConfigActivity.f(editText16, b0.D, f3 / f2));
                                                                                                                                                                                                                                                                                                                    B0 b1 = configActivity.p;
                                                                                                                                                                                                                                                                                                                    EditText editText17 = b1.D;
                                                                                                                                                                                                                                                                                                                    editText17.setOnFocusChangeListener(new ConfigActivity.f(editText17, b1.F, f2 / f3));
                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                            });
                                                                                                                                                                                                                                                                                                            this.p.N.setOnClickListener(new View.OnClickListener(this) { // from class: Y9
                                                                                                                                                                                                                                                                                                                public final /* synthetic */ ConfigActivity c;

                                                                                                                                                                                                                                                                                                                {
                                                                                                                                                                                                                                                                                                                    this.c = this;
                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                                                                                                                                                                                                                public final void onClick(View view) {
                                                                                                                                                                                                                                                                                                                    ConfigActivity configActivity = this.c;
                                                                                                                                                                                                                                                                                                                    switch (i) {
                                                                                                                                                                                                                                                                                                                        case 0:
                                                                                                                                                                                                                                                                                                                            c cVar = (c) configActivity.p.I.getSelectedItem();
                                                                                                                                                                                                                                                                                                                            configActivity.g.q = cVar;
                                                                                                                                                                                                                                                                                                                            e eVar = new e();
                                                                                                                                                                                                                                                                                                                            Bundle bundle2 = new Bundle();
                                                                                                                                                                                                                                                                                                                            bundle2.putParcelable("shader", cVar);
                                                                                                                                                                                                                                                                                                                            eVar.c0(bundle2);
                                                                                                                                                                                                                                                                                                                            eVar.d0 = false;
                                                                                                                                                                                                                                                                                                                            Dialog dialog = eVar.i0;
                                                                                                                                                                                                                                                                                                                            if (dialog != null) {
                                                                                                                                                                                                                                                                                                                                dialog.setCancelable(false);
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            eVar.h0(configActivity.getSupportFragmentManager(), "ShaderTuning");
                                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                                        case 1:
                                                                                                                                                                                                                                                                                                                            int i4 = ConfigActivity.q;
                                                                                                                                                                                                                                                                                                                            configActivity.getClass();
                                                                                                                                                                                                                                                                                                                            C0269fp c0269fp = new C0269fp(configActivity, view);
                                                                                                                                                                                                                                                                                                                            f fVar = c0269fp.a;
                                                                                                                                                                                                                                                                                                                            Iterator<String> it = configActivity.b.iterator();
                                                                                                                                                                                                                                                                                                                            while (it.hasNext()) {
                                                                                                                                                                                                                                                                                                                                fVar.a(0, 0, 0, it.next());
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            c0269fp.c = new S2(10, configActivity);
                                                                                                                                                                                                                                                                                                                            androidx.appcompat.view.menu.i iVar = c0269fp.b;
                                                                                                                                                                                                                                                                                                                            if (iVar.b()) {
                                                                                                                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            if (iVar.f == null) {
                                                                                                                                                                                                                                                                                                                                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            iVar.d(0, 0, false, false);
                                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                                        default:
                                                                                                                                                                                                                                                                                                                            int i5 = ConfigActivity.q;
                                                                                                                                                                                                                                                                                                                            configActivity.getClass();
                                                                                                                                                                                                                                                                                                                            String[] strArr = (String[]) Charset.availableCharsets().keySet().toArray(new String[0]);
                                                                                                                                                                                                                                                                                                                            d.a aVar2 = new d.a(configActivity);
                                                                                                                                                                                                                                                                                                                            aVar2.b(strArr, new DialogInterfaceOnClickListenerC0105b3(configActivity, 2, strArr));
                                                                                                                                                                                                                                                                                                                            aVar2.h(2131820952);
                                                                                                                                                                                                                                                                                                                            aVar2.j();
                                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                            });
                                                                                                                                                                                                                                                                                                            this.p.P.setOnClickListener(this);
                                                                                                                                                                                                                                                                                                            this.p.b.setOnClickListener(new View.OnClickListener(this) { // from class: Z9
                                                                                                                                                                                                                                                                                                                public final /* synthetic */ ConfigActivity c;

                                                                                                                                                                                                                                                                                                                {
                                                                                                                                                                                                                                                                                                                    this.c = this;
                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                                                                                                                                                                                                                public final void onClick(View view) {
                                                                                                                                                                                                                                                                                                                    ConfigActivity configActivity = this.c;
                                                                                                                                                                                                                                                                                                                    switch (i) {
                                                                                                                                                                                                                                                                                                                        case 0:
                                                                                                                                                                                                                                                                                                                            int i4 = ConfigActivity.q;
                                                                                                                                                                                                                                                                                                                            configActivity.getClass();
                                                                                                                                                                                                                                                                                                                            configActivity.p.a0.addOnLayoutChangeListener(configActivity.new c());
                                                                                                                                                                                                                                                                                                                            B0 b0 = configActivity.p;
                                                                                                                                                                                                                                                                                                                            b0.Y.setVisibility(b0.O.isChecked() ? 0 : 8);
                                                                                                                                                                                                                                                                                                                            break;
                                                                                                                                                                                                                                                                                                                        default:
                                                                                                                                                                                                                                                                                                                            String string2 = configActivity.p.F.getText().toString();
                                                                                                                                                                                                                                                                                                                            String string3 = configActivity.p.D.getText().toString();
                                                                                                                                                                                                                                                                                                                            if (string2.isEmpty()) {
                                                                                                                                                                                                                                                                                                                                string2 = "-1";
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            if (string3.isEmpty()) {
                                                                                                                                                                                                                                                                                                                                string3 = "-1";
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            int iN = ConfigActivity.n(10, string2);
                                                                                                                                                                                                                                                                                                                            int iN2 = ConfigActivity.n(10, string3);
                                                                                                                                                                                                                                                                                                                            if (iN > 0 && iN2 > 0) {
                                                                                                                                                                                                                                                                                                                                String str = string2 + " x " + string3;
                                                                                                                                                                                                                                                                                                                                ArrayList<String> arrayList = configActivity.b;
                                                                                                                                                                                                                                                                                                                                if (!arrayList.contains(str)) {
                                                                                                                                                                                                                                                                                                                                    SharedPreferences sharedPreferences = configActivity.getSharedPreferences(androidx.preference.e.b(configActivity), 0);
                                                                                                                                                                                                                                                                                                                                    Set<String> stringSet = sharedPreferences.getStringSet("ResolutionsPreset", null);
                                                                                                                                                                                                                                                                                                                                    if (stringSet == null) {
                                                                                                                                                                                                                                                                                                                                        stringSet = new HashSet<>(1);
                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                    if (!stringSet.add(str)) {
                                                                                                                                                                                                                                                                                                                                        Toast.makeText(configActivity, 2131820908, 0).show();
                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                        sharedPreferences.edit().putStringSet("ResolutionsPreset", stringSet).apply();
                                                                                                                                                                                                                                                                                                                                        arrayList.add(str);
                                                                                                                                                                                                                                                                                                                                        Toast.makeText(configActivity, 2131821011, 0).show();
                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                    Toast.makeText(configActivity, 2131820908, 0).show();
                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                Toast.makeText(configActivity, 2131820732, 0).show();
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            break;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                            });
                                                                                                                                                                                                                                                                                                            this.p.J.setOnClickListener(this);
                                                                                                                                                                                                                                                                                                            this.p.G.setOnClickListener(this);
                                                                                                                                                                                                                                                                                                            this.p.M.setOnClickListener(this);
                                                                                                                                                                                                                                                                                                            this.p.T.setOnClickListener(this);
                                                                                                                                                                                                                                                                                                            this.p.U.setOnClickListener(this);
                                                                                                                                                                                                                                                                                                            this.p.W.setOnClickListener(this);
                                                                                                                                                                                                                                                                                                            this.p.X.setOnClickListener(this);
                                                                                                                                                                                                                                                                                                            this.p.V.setOnClickListener(this);
                                                                                                                                                                                                                                                                                                            final int i4 = 2;
                                                                                                                                                                                                                                                                                                            this.p.S.setOnClickListener(new View.OnClickListener(this) { // from class: Y9
                                                                                                                                                                                                                                                                                                                public final /* synthetic */ ConfigActivity c;

                                                                                                                                                                                                                                                                                                                {
                                                                                                                                                                                                                                                                                                                    this.c = this;
                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                                                                                                                                                                                                                public final void onClick(View view) {
                                                                                                                                                                                                                                                                                                                    ConfigActivity configActivity = this.c;
                                                                                                                                                                                                                                                                                                                    switch (i4) {
                                                                                                                                                                                                                                                                                                                        case 0:
                                                                                                                                                                                                                                                                                                                            ru.playsoftware.j2meloader.config.c cVar = (ru.playsoftware.j2meloader.config.c) configActivity.p.I.getSelectedItem();
                                                                                                                                                                                                                                                                                                                            configActivity.g.q = cVar;
                                                                                                                                                                                                                                                                                                                            e eVar = new e();
                                                                                                                                                                                                                                                                                                                            Bundle bundle2 = new Bundle();
                                                                                                                                                                                                                                                                                                                            bundle2.putParcelable("shader", cVar);
                                                                                                                                                                                                                                                                                                                            eVar.c0(bundle2);
                                                                                                                                                                                                                                                                                                                            eVar.d0 = false;
                                                                                                                                                                                                                                                                                                                            Dialog dialog = eVar.i0;
                                                                                                                                                                                                                                                                                                                            if (dialog != null) {
                                                                                                                                                                                                                                                                                                                                dialog.setCancelable(false);
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            eVar.h0(configActivity.getSupportFragmentManager(), "ShaderTuning");
                                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                                        case 1:
                                                                                                                                                                                                                                                                                                                            int i5 = ConfigActivity.q;
                                                                                                                                                                                                                                                                                                                            configActivity.getClass();
                                                                                                                                                                                                                                                                                                                            C0269fp c0269fp = new C0269fp(configActivity, view);
                                                                                                                                                                                                                                                                                                                            f fVar = c0269fp.a;
                                                                                                                                                                                                                                                                                                                            Iterator<String> it = configActivity.b.iterator();
                                                                                                                                                                                                                                                                                                                            while (it.hasNext()) {
                                                                                                                                                                                                                                                                                                                                fVar.a(0, 0, 0, it.next());
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            c0269fp.c = new S2(10, configActivity);
                                                                                                                                                                                                                                                                                                                            androidx.appcompat.view.menu.i iVar = c0269fp.b;
                                                                                                                                                                                                                                                                                                                            if (iVar.b()) {
                                                                                                                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            if (iVar.f == null) {
                                                                                                                                                                                                                                                                                                                                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            iVar.d(0, 0, false, false);
                                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                                        default:
                                                                                                                                                                                                                                                                                                                            int i6 = ConfigActivity.q;
                                                                                                                                                                                                                                                                                                                            configActivity.getClass();
                                                                                                                                                                                                                                                                                                                            String[] strArr = (String[]) Charset.availableCharsets().keySet().toArray(new String[0]);
                                                                                                                                                                                                                                                                                                                            d.a aVar2 = new d.a(configActivity);
                                                                                                                                                                                                                                                                                                                            aVar2.b(strArr, new DialogInterfaceOnClickListenerC0105b3(configActivity, 2, strArr));
                                                                                                                                                                                                                                                                                                                            aVar2.h(2131820952);
                                                                                                                                                                                                                                                                                                                            aVar2.j();
                                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                            });
                                                                                                                                                                                                                                                                                                            this.p.R.setOnClickListener(new View.OnClickListener(this) { // from class: Y9
                                                                                                                                                                                                                                                                                                                public final /* synthetic */ ConfigActivity c;

                                                                                                                                                                                                                                                                                                                {
                                                                                                                                                                                                                                                                                                                    this.c = this;
                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                                                                                                                                                                                                                public final void onClick(View view) {
                                                                                                                                                                                                                                                                                                                    ConfigActivity configActivity = this.c;
                                                                                                                                                                                                                                                                                                                    switch (i2) {
                                                                                                                                                                                                                                                                                                                        case 0:
                                                                                                                                                                                                                                                                                                                            ru.playsoftware.j2meloader.config.c cVar = (ru.playsoftware.j2meloader.config.c) configActivity.p.I.getSelectedItem();
                                                                                                                                                                                                                                                                                                                            configActivity.g.q = cVar;
                                                                                                                                                                                                                                                                                                                            e eVar = new e();
                                                                                                                                                                                                                                                                                                                            Bundle bundle2 = new Bundle();
                                                                                                                                                                                                                                                                                                                            bundle2.putParcelable("shader", cVar);
                                                                                                                                                                                                                                                                                                                            eVar.c0(bundle2);
                                                                                                                                                                                                                                                                                                                            eVar.d0 = false;
                                                                                                                                                                                                                                                                                                                            Dialog dialog = eVar.i0;
                                                                                                                                                                                                                                                                                                                            if (dialog != null) {
                                                                                                                                                                                                                                                                                                                                dialog.setCancelable(false);
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            eVar.h0(configActivity.getSupportFragmentManager(), "ShaderTuning");
                                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                                        case 1:
                                                                                                                                                                                                                                                                                                                            int i5 = ConfigActivity.q;
                                                                                                                                                                                                                                                                                                                            configActivity.getClass();
                                                                                                                                                                                                                                                                                                                            C0269fp c0269fp = new C0269fp(configActivity, view);
                                                                                                                                                                                                                                                                                                                            f fVar = c0269fp.a;
                                                                                                                                                                                                                                                                                                                            Iterator<String> it = configActivity.b.iterator();
                                                                                                                                                                                                                                                                                                                            while (it.hasNext()) {
                                                                                                                                                                                                                                                                                                                                fVar.a(0, 0, 0, it.next());
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            c0269fp.c = new S2(10, configActivity);
                                                                                                                                                                                                                                                                                                                            androidx.appcompat.view.menu.i iVar = c0269fp.b;
                                                                                                                                                                                                                                                                                                                            if (iVar.b()) {
                                                                                                                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            if (iVar.f == null) {
                                                                                                                                                                                                                                                                                                                                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            iVar.d(0, 0, false, false);
                                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                                        default:
                                                                                                                                                                                                                                                                                                                            int i6 = ConfigActivity.q;
                                                                                                                                                                                                                                                                                                                            configActivity.getClass();
                                                                                                                                                                                                                                                                                                                            String[] strArr = (String[]) Charset.availableCharsets().keySet().toArray(new String[0]);
                                                                                                                                                                                                                                                                                                                            d.a aVar2 = new d.a(configActivity);
                                                                                                                                                                                                                                                                                                                            aVar2.b(strArr, new DialogInterfaceOnClickListenerC0105b3(configActivity, 2, strArr));
                                                                                                                                                                                                                                                                                                                            aVar2.h(2131820952);
                                                                                                                                                                                                                                                                                                                            aVar2.j();
                                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                            });
                                                                                                                                                                                                                                                                                                            this.p.z.addTextChangedListener(new a());
                                                                                                                                                                                                                                                                                                            this.p.p.setOnItemSelectedListener(new b());
                                                                                                                                                                                                                                                                                                            this.p.O.setOnClickListener(new View.OnClickListener(this) { // from class: Z9
                                                                                                                                                                                                                                                                                                                public final /* synthetic */ ConfigActivity c;

                                                                                                                                                                                                                                                                                                                {
                                                                                                                                                                                                                                                                                                                    this.c = this;
                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                                                                                                                                                                                                                public final void onClick(View view) {
                                                                                                                                                                                                                                                                                                                    ConfigActivity configActivity = this.c;
                                                                                                                                                                                                                                                                                                                    switch (i2) {
                                                                                                                                                                                                                                                                                                                        case 0:
                                                                                                                                                                                                                                                                                                                            int i5 = ConfigActivity.q;
                                                                                                                                                                                                                                                                                                                            configActivity.getClass();
                                                                                                                                                                                                                                                                                                                            configActivity.p.a0.addOnLayoutChangeListener(configActivity.new c());
                                                                                                                                                                                                                                                                                                                            B0 b0 = configActivity.p;
                                                                                                                                                                                                                                                                                                                            b0.Y.setVisibility(b0.O.isChecked() ? 0 : 8);
                                                                                                                                                                                                                                                                                                                            break;
                                                                                                                                                                                                                                                                                                                        default:
                                                                                                                                                                                                                                                                                                                            String string2 = configActivity.p.F.getText().toString();
                                                                                                                                                                                                                                                                                                                            String string3 = configActivity.p.D.getText().toString();
                                                                                                                                                                                                                                                                                                                            if (string2.isEmpty()) {
                                                                                                                                                                                                                                                                                                                                string2 = "-1";
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            if (string3.isEmpty()) {
                                                                                                                                                                                                                                                                                                                                string3 = "-1";
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            int iN = ConfigActivity.n(10, string2);
                                                                                                                                                                                                                                                                                                                            int iN2 = ConfigActivity.n(10, string3);
                                                                                                                                                                                                                                                                                                                            if (iN > 0 && iN2 > 0) {
                                                                                                                                                                                                                                                                                                                                String str = string2 + " x " + string3;
                                                                                                                                                                                                                                                                                                                                ArrayList<String> arrayList = configActivity.b;
                                                                                                                                                                                                                                                                                                                                if (!arrayList.contains(str)) {
                                                                                                                                                                                                                                                                                                                                    SharedPreferences sharedPreferences = configActivity.getSharedPreferences(androidx.preference.e.b(configActivity), 0);
                                                                                                                                                                                                                                                                                                                                    Set<String> stringSet = sharedPreferences.getStringSet("ResolutionsPreset", null);
                                                                                                                                                                                                                                                                                                                                    if (stringSet == null) {
                                                                                                                                                                                                                                                                                                                                        stringSet = new HashSet<>(1);
                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                    if (!stringSet.add(str)) {
                                                                                                                                                                                                                                                                                                                                        Toast.makeText(configActivity, 2131820908, 0).show();
                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                        sharedPreferences.edit().putStringSet("ResolutionsPreset", stringSet).apply();
                                                                                                                                                                                                                                                                                                                                        arrayList.add(str);
                                                                                                                                                                                                                                                                                                                                        Toast.makeText(configActivity, 2131821011, 0).show();
                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                    Toast.makeText(configActivity, 2131820908, 0).show();
                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                Toast.makeText(configActivity, 2131820732, 0).show();
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            break;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                            });
                                                                                                                                                                                                                                                                                                            this.p.B.addTextChangedListener(new e(this.p.B));
                                                                                                                                                                                                                                                                                                            this.p.u.addTextChangedListener(new e(this.p.u));
                                                                                                                                                                                                                                                                                                            this.p.t.addTextChangedListener(new e(this.p.t));
                                                                                                                                                                                                                                                                                                            this.p.x.addTextChangedListener(new e(this.p.x));
                                                                                                                                                                                                                                                                                                            this.p.w.addTextChangedListener(new e(this.p.w));
                                                                                                                                                                                                                                                                                                            this.p.v.addTextChangedListener(new e(this.p.v));
                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(2131623937, menu);
        if (this.i) {
            menu.findItem(2131296367).setVisible(false);
            menu.findItem(2131296317).setVisible(false);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // androidx.appcompat.app.e, defpackage.ActivityC0868wf, android.app.Activity
    public final void onDestroy() {
        this.p = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 2131296367) {
            q();
        } else if (itemId == 2131296317) {
            androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(this);
            aVar.h(R.string.dialog_alert_title);
            aVar.c(2131820824);
            aVar.f(R.string.ok, new DialogInterfaceOnClickListenerC0315h(1, this));
            aVar.d(R.string.cancel, null);
            aVar.j();
        } else if (itemId == 2131296361) {
            this.g = new Jp(this.k);
            m(false);
        } else if (itemId == 2131296359) {
            this.e.delete();
            l();
        } else if (itemId == 2131296348) {
            String parent = this.e.getParent();
            Zj zj = new Zj();
            Bundle bundle = new Bundle();
            bundle.putString("configPath", parent);
            zj.c0(bundle);
            zj.h0(this.h, "load_profile");
        } else if (itemId == 2131296363) {
            o();
            String parent2 = this.e.getParent();
            Fr fr = new Fr();
            Bundle bundle2 = new Bundle();
            bundle2.putString("configPath", parent2);
            fr.c0(bundle2);
            fr.h0(this.h, "save_profile");
        } else if (itemId == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // defpackage.ActivityC0868wf, android.app.Activity
    public final void onPause() {
        if (this.o && this.k != null) {
            o();
        }
        super.onPause();
    }

    @Override // defpackage.ActivityC0868wf, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.o) {
            m(true);
        }
    }

    public final void p(EditText editText) {
        new C0387j1(this, n(16, editText.getText().toString().trim()) | (-16777216), new d(editText)).a.show();
    }

    public final void q() {
        Intent intent = new Intent(this, (Class<?>) MicroActivity.class);
        intent.setData(getIntent().getData());
        intent.putExtra("midletName", getIntent().getStringExtra("midletName"));
        startActivity(intent);
        finish();
    }

    public class b implements AdapterView.OnItemSelectedListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            int iIndexOf;
            ConfigActivity configActivity = ConfigActivity.this;
            if (i != 0) {
                if (i == 1) {
                    configActivity.p.y.setVisibility(8);
                    if (configActivity.m != null) {
                        configActivity.p.H.setVisibility(0);
                        return;
                    }
                    File file = new File(Yt.d(new StringBuilder(), configActivity.n, "/shaders/"));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayAdapter<ru.playsoftware.j2meloader.config.c> arrayAdapter = new ArrayAdapter<>(configActivity, R.layout.simple_spinner_item, arrayList);
                    configActivity.m = arrayAdapter;
                    arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
                    configActivity.p.I.setAdapter((SpinnerAdapter) configActivity.m);
                    File[] fileArrListFiles = file.listFiles(new C0069aa(0));
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            ru.playsoftware.j2meloader.config.c cVar = null;
                            for (String str : Be.g(file2.getAbsolutePath()).split("[\\n\\r]+")) {
                                if (str.startsWith("[")) {
                                    if (cVar != null && cVar.c != null && cVar.d != null) {
                                        arrayList.add(cVar);
                                    }
                                    cVar = new ru.playsoftware.j2meloader.config.c(str.replaceAll("[\\[\\]]", ""), "unknown");
                                } else if (cVar != null) {
                                    try {
                                        cVar.m(str);
                                    } catch (Exception e) {
                                        Log.e("ConfigActivity", "initShaderSpinner: ", e);
                                    }
                                }
                            }
                            if (cVar != null && cVar.c != null && cVar.d != null) {
                                arrayList.add(cVar);
                            }
                        }
                        Collections.sort(arrayList);
                    }
                    arrayList.add(0, new ru.playsoftware.j2meloader.config.c(configActivity.getString(2131820758), "woesss"));
                    configActivity.m.notifyDataSetChanged();
                    ru.playsoftware.j2meloader.config.c cVar2 = configActivity.g.q;
                    if (cVar2 != null && (iIndexOf = arrayList.indexOf(cVar2)) > 0) {
                        ((ru.playsoftware.j2meloader.config.c) arrayList.get(iIndexOf)).j = cVar2.j;
                        configActivity.p.I.setSelection(iIndexOf);
                    }
                    configActivity.p.H.setVisibility(0);
                    configActivity.p.I.setOnItemSelectedListener(new ru.playsoftware.j2meloader.config.a(configActivity));
                    return;
                }
                if (i == 2) {
                    configActivity.p.y.setVisibility(8);
                    configActivity.p.H.setVisibility(8);
                    return;
                } else if (i != 3) {
                    return;
                }
            }
            configActivity.p.y.setVisibility(0);
            configActivity.p.H.setVisibility(8);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            if (editable.length() == 0) {
                return;
            }
            try {
                if (Integer.parseInt(editable.toString()) > 1000) {
                    editable.replace(0, editable.length(), "1000");
                }
            } catch (NumberFormatException unused) {
                editable.clear();
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            int length = charSequence.length();
            if (length > 4) {
                ConfigActivity configActivity = ConfigActivity.this;
                if (i >= 4) {
                    configActivity.p.z.getText().delete(4, length);
                    return;
                }
                int i4 = i + i3;
                if (i2 == 0) {
                    i2 = i3;
                }
                configActivity.p.z.getText().delete(i4, Math.min(i2 + i4, length));
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static class e implements TextWatcher {
        public final EditText b;
        public final ColorDrawable c;

        public e(EditText editText) {
            this.b = editText;
            int iApplyDimension = (int) TypedValue.applyDimension(1, 32.0f, editText.getResources().getDisplayMetrics());
            ColorDrawable colorDrawable = new ColorDrawable();
            colorDrawable.setBounds(0, 0, iApplyDimension, iApplyDimension);
            C0992zv.c(editText, null, null, colorDrawable, null);
            this.c = colorDrawable;
            editText.setFilters(new InputFilter[]{new InputFilter() { // from class: ea
                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                    this.a.getClass();
                    StringBuilder sb = new StringBuilder(i2 - i);
                    while (i < i2) {
                        char cCharAt = charSequence.charAt(i);
                        if ((cCharAt >= '0' && cCharAt <= '9') || (cCharAt >= 'A' && cCharAt <= 'F')) {
                            sb.append(cCharAt);
                        } else if (cCharAt >= 'a' && cCharAt <= 'f') {
                            sb.append((char) (cCharAt - ' '));
                        }
                        i++;
                    }
                    return sb;
                }
            }});
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ColorDrawable colorDrawable = this.c;
            if (editable.length() == 0) {
                return;
            }
            try {
                colorDrawable.setColor(Integer.parseInt(editable.toString(), 16) | (-16777216));
            } catch (NumberFormatException unused) {
                colorDrawable.setColor(-16777216);
                editable.clear();
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (charSequence.length() > 6) {
                EditText editText = this.b;
                if (i >= 6) {
                    editText.getText().delete(6, charSequence.length());
                    return;
                }
                int i4 = i + i3;
                if (i2 == 0) {
                    i2 = i3;
                }
                editText.getText().delete(i4, Math.min(i2 + i4, charSequence.length()));
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static class f implements TextWatcher, View.OnFocusChangeListener {
        public final EditText b;
        public final EditText c;
        public final float d;

        public f(EditText editText, EditText editText2, float f) {
            this.b = editText;
            this.c = editText2;
            this.d = f;
            if (editText.hasFocus()) {
                editText.addTextChangedListener(this);
            }
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            try {
                int i = Integer.parseInt(this.b.getText().toString());
                if (i <= 0) {
                    return;
                }
                this.c.setText(String.valueOf(Math.round(i * this.d)));
            } catch (NumberFormatException unused) {
            }
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            EditText editText = this.b;
            if (z) {
                editText.addTextChangedListener(this);
            } else {
                editText.removeTextChangedListener(this);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
