package ru.playsoftware.j2meloader.settings;

import android.graphics.Rect;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.d;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.Gson;
import defpackage.AbstractC0709s0;
import defpackage.ActivityC0642q4;
import defpackage.Ag;
import defpackage.C0;
import defpackage.C0227ej;
import defpackage.C0509mf;
import defpackage.DialogInterfaceOnClickListenerC0279g;
import defpackage.Jp;
import defpackage.Lp;
import defpackage.Vi;
import java.io.File;
import java.io.StringReader;
import java.util.ArrayList;
import javax.microedition.lcdui.keyboard.KeyMapper;
import ru.playsoftware.j2meloader.util.SparseIntArrayAdapter;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class KeyMapperActivity extends ActivityC0642q4 implements View.OnClickListener {
    public final SparseIntArray b = KeyMapper.getDefaultKeyMap();
    public final SparseIntArray c = new SparseIntArray();
    public final Rect d = new Rect();
    public SparseIntArray e;
    public Jp f;
    public int g;
    public C0 h;
    public ArrayList<a> i;

    public static class a {
        public final Button a;
        public final Integer b;

        public a(Button button, Integer num) {
            this.a = button;
            this.b = num;
        }
    }

    public static /* synthetic */ void h(KeyMapperActivity keyMapperActivity) {
        keyMapperActivity.k();
        super.onBackPressed();
    }

    public static boolean j(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2) {
        if (sparseIntArray == sparseIntArray2) {
            return true;
        }
        if (sparseIntArray == null || sparseIntArray2 == null || sparseIntArray.size() != sparseIntArray2.size()) {
            return false;
        }
        int size = sparseIntArray.size();
        for (int i = 0; i < size; i++) {
            if (sparseIntArray2.keyAt(i) != sparseIntArray.keyAt(i) || sparseIntArray2.valueAt(i) != sparseIntArray.valueAt(i)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.appcompat.app.e, defpackage.M9, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode;
        if (this.h.a.getVisibility() != 0 || keyEvent.getAction() != 0 || (keyCode = keyEvent.getKeyCode()) == 3 || keyCode == 24 || keyCode == 25) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int i = this.g;
        SparseIntArray sparseIntArray = this.e;
        for (int size = sparseIntArray.size() - 1; size >= 0; size--) {
            if (sparseIntArray.valueAt(size) == i) {
                sparseIntArray.removeAt(size);
            }
        }
        this.e.put(keyCode, this.g);
        this.h.a.setVisibility(8);
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.h.a.getVisibility() != 0 || motionEvent.getAction() != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        ConstraintLayout constraintLayout = this.h.b;
        Rect rect = this.d;
        constraintLayout.getGlobalVisibleRect(rect);
        if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return true;
        }
        this.h.a.setVisibility(8);
        return true;
    }

    public final void i(Button button, Integer num) {
        this.i.add(new a(button, num));
    }

    public final void k() {
        SparseIntArray sparseIntArray = this.e;
        SparseIntArray sparseIntArray2 = this.f.keyMappings;
        if (j(sparseIntArray, this.b)) {
            sparseIntArray = null;
        }
        if (j(sparseIntArray2, sparseIntArray)) {
            return;
        }
        Jp jp = this.f;
        jp.keyMappings = sparseIntArray;
        Lp.d(jp);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.e.indexOfValue(0) >= 0) {
            k();
            super.onBackPressed();
            return;
        }
        d.a aVar = new d.a(this);
        aVar.c(2131820646);
        aVar.h(2131821104);
        aVar.d(2131821008, new DialogInterfaceOnClickListenerC0279g(1, this));
        aVar.f(2131820544, null);
        aVar.j();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i = this.c.get(view.getId());
        this.g = i;
        SparseIntArray sparseIntArray = this.e;
        int iIndexOfValue = sparseIntArray.indexOfValue(i);
        this.h.c.setText(getString(2131820790, iIndexOfValue < 0 ? getString(2131820789) : KeyEvent.keyCodeToString(sparseIntArray.keyAt(iIndexOfValue))));
        this.h.a.setVisibility(0);
    }

    @Override // defpackage.ActivityC0642q4, defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String dataString = getIntent().getDataString();
        if (dataString == null) {
            Toast.makeText(this, "Error", 0).show();
            finish();
            return;
        }
        View viewInflate = getLayoutInflater().inflate(2131492894, (ViewGroup) null, false);
        int i = 2131296597;
        FrameLayout frameLayout = (FrameLayout) Vi.f(2131296597, viewInflate);
        if (frameLayout != null) {
            i = 2131296598;
            ConstraintLayout constraintLayout = (ConstraintLayout) Vi.f(2131296598, viewInflate);
            if (constraintLayout != null) {
                i = 2131296599;
                TextView textView = (TextView) Vi.f(2131296599, viewInflate);
                if (textView != null) {
                    i = 2131296901;
                    if (((TextView) Vi.f(2131296901, viewInflate)) != null) {
                        i = 2131296937;
                        Button button = (Button) Vi.f(2131296937, viewInflate);
                        if (button != null) {
                            i = 2131296938;
                            Button button2 = (Button) Vi.f(2131296938, viewInflate);
                            if (button2 != null) {
                                i = 2131296939;
                                Button button3 = (Button) Vi.f(2131296939, viewInflate);
                                if (button3 != null) {
                                    i = 2131296940;
                                    Button button4 = (Button) Vi.f(2131296940, viewInflate);
                                    if (button4 != null) {
                                        i = 2131296941;
                                        Button button5 = (Button) Vi.f(2131296941, viewInflate);
                                        if (button5 != null) {
                                            i = 2131296942;
                                            Button button6 = (Button) Vi.f(2131296942, viewInflate);
                                            if (button6 != null) {
                                                i = 2131296943;
                                                Button button7 = (Button) Vi.f(2131296943, viewInflate);
                                                if (button7 != null) {
                                                    i = 2131296944;
                                                    Button button8 = (Button) Vi.f(2131296944, viewInflate);
                                                    if (button8 != null) {
                                                        i = 2131296945;
                                                        Button button9 = (Button) Vi.f(2131296945, viewInflate);
                                                        if (button9 != null) {
                                                            i = 2131296946;
                                                            Button button10 = (Button) Vi.f(2131296946, viewInflate);
                                                            if (button10 != null) {
                                                                i = 2131296947;
                                                                Button button11 = (Button) Vi.f(2131296947, viewInflate);
                                                                if (button11 != null) {
                                                                    i = 2131296948;
                                                                    Button button12 = (Button) Vi.f(2131296948, viewInflate);
                                                                    if (button12 != null) {
                                                                        i = 2131296949;
                                                                        Button button13 = (Button) Vi.f(2131296949, viewInflate);
                                                                        if (button13 != null) {
                                                                            i = 2131296950;
                                                                            Button button14 = (Button) Vi.f(2131296950, viewInflate);
                                                                            if (button14 != null) {
                                                                                i = 2131296951;
                                                                                Button button15 = (Button) Vi.f(2131296951, viewInflate);
                                                                                if (button15 != null) {
                                                                                    i = 2131296952;
                                                                                    Button button16 = (Button) Vi.f(2131296952, viewInflate);
                                                                                    if (button16 != null) {
                                                                                        i = 2131296953;
                                                                                        Button button17 = (Button) Vi.f(2131296953, viewInflate);
                                                                                        if (button17 != null) {
                                                                                            i = 2131296954;
                                                                                            Button button18 = (Button) Vi.f(2131296954, viewInflate);
                                                                                            if (button18 != null) {
                                                                                                i = 2131296955;
                                                                                                Button button19 = (Button) Vi.f(2131296955, viewInflate);
                                                                                                if (button19 != null) {
                                                                                                    i = 2131296956;
                                                                                                    Button button20 = (Button) Vi.f(2131296956, viewInflate);
                                                                                                    if (button20 != null) {
                                                                                                        i = 2131296957;
                                                                                                        Button button21 = (Button) Vi.f(2131296957, viewInflate);
                                                                                                        if (button21 != null) {
                                                                                                            i = 2131296958;
                                                                                                            Button button22 = (Button) Vi.f(2131296958, viewInflate);
                                                                                                            if (button22 != null) {
                                                                                                                i = 2131296959;
                                                                                                                Button button23 = (Button) Vi.f(2131296959, viewInflate);
                                                                                                                if (button23 != null) {
                                                                                                                    i = 2131296960;
                                                                                                                    Button button24 = (Button) Vi.f(2131296960, viewInflate);
                                                                                                                    if (button24 != null) {
                                                                                                                        FrameLayout frameLayout2 = (FrameLayout) viewInflate;
                                                                                                                        this.h = new C0(frameLayout2, frameLayout, constraintLayout, textView, button, button2, button3, button4, button5, button6, button7, button8, button9, button10, button11, button12, button13, button14, button15, button16, button17, button18, button19, button20, button21, button22, button23, button24);
                                                                                                                        setContentView(frameLayout2);
                                                                                                                        AbstractC0709s0 supportActionBar = getSupportActionBar();
                                                                                                                        if (supportActionBar != null) {
                                                                                                                            supportActionBar.n(true);
                                                                                                                            supportActionBar.q();
                                                                                                                        }
                                                                                                                        this.f = Lp.c(new File(dataString));
                                                                                                                        this.i = new ArrayList<>();
                                                                                                                        i(this.h.u, -6);
                                                                                                                        i(this.h.y, -7);
                                                                                                                        i(this.h.q, -10);
                                                                                                                        i(this.h.p, -11);
                                                                                                                        i(this.h.t, -3);
                                                                                                                        i(this.h.x, -4);
                                                                                                                        i(this.h.A, -1);
                                                                                                                        i(this.h.r, -2);
                                                                                                                        i(this.h.s, -5);
                                                                                                                        i(this.h.e, 49);
                                                                                                                        i(this.h.f, 50);
                                                                                                                        i(this.h.g, 51);
                                                                                                                        i(this.h.h, 52);
                                                                                                                        i(this.h.i, 53);
                                                                                                                        i(this.h.j, 54);
                                                                                                                        i(this.h.k, 55);
                                                                                                                        i(this.h.l, 56);
                                                                                                                        i(this.h.m, 57);
                                                                                                                        i(this.h.d, 48);
                                                                                                                        i(this.h.z, 42);
                                                                                                                        i(this.h.w, 35);
                                                                                                                        i(this.h.n, -13);
                                                                                                                        i(this.h.o, -14);
                                                                                                                        i(this.h.v, 0);
                                                                                                                        for (a aVar : this.i) {
                                                                                                                            Button button25 = aVar.a;
                                                                                                                            this.c.put(button25.getId(), aVar.b.intValue());
                                                                                                                            button25.setOnClickListener(this);
                                                                                                                        }
                                                                                                                        SparseIntArray sparseIntArray = this.b;
                                                                                                                        if (bundle == null) {
                                                                                                                            SparseIntArray sparseIntArray2 = this.f.keyMappings;
                                                                                                                            this.e = sparseIntArray2 == null ? sparseIntArray.clone() : sparseIntArray2.clone();
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        String string = bundle.getString("KEY_MAP_SAVE");
                                                                                                                        if (string == null) {
                                                                                                                            this.e = sparseIntArray.clone();
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        if (string.isEmpty()) {
                                                                                                                            SparseIntArray sparseIntArray3 = this.f.keyMappings;
                                                                                                                            this.e = sparseIntArray3 == null ? sparseIntArray.clone() : sparseIntArray3.clone();
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        Ag ag = new Ag();
                                                                                                                        ag.b(new SparseIntArrayAdapter());
                                                                                                                        Gson gsonA = ag.a();
                                                                                                                        C0227ej c0227ej = new C0227ej(new StringReader(string));
                                                                                                                        c0227ej.c = gsonA.k;
                                                                                                                        Object objC = gsonA.c(c0227ej, SparseIntArray.class);
                                                                                                                        Gson.a(c0227ej, objC);
                                                                                                                        this.e = (SparseIntArray) C0509mf.J(SparseIntArray.class).cast(objC);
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
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(2131623939, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // androidx.appcompat.app.e, defpackage.ActivityC0868wf, android.app.Activity
    public final void onDestroy() {
        this.h = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
        } else if (itemId == 2131296360) {
            this.e = this.b.clone();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        if (!j(this.e, this.b)) {
            if (j(this.f.keyMappings, this.e)) {
                bundle.putString("KEY_MAP_SAVE", "");
            } else {
                Ag ag = new Ag();
                ag.b(new SparseIntArrayAdapter());
                bundle.putString("KEY_MAP_SAVE", ag.a().g(this.e));
            }
        }
        super.onSaveInstanceState(bundle);
    }
}
