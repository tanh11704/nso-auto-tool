package androidx.preference;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.i;
import defpackage.ActivityC0868wf;
import defpackage.C0447kp;
import defpackage.C0548ni;
import defpackage.C0556nq;
import defpackage.C0976zf;
import defpackage.ComponentCallbacksC0760tf;
import defpackage.Fx;
import defpackage.Nw;
import defpackage.P5;
import defpackage.Q4;
import defpackage.U4;
import defpackage.V4;
import defpackage.W4;
import java.util.ArrayList;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import ru.playsoftware.j2meloader.settings.BubbleSettingsFragment;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Preference implements Comparable<Preference> {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public int F;
    public final int G;
    public c H;
    public ArrayList I;
    public PreferenceGroup J;
    public boolean K;
    public f L;
    public g M;
    public final a N;
    public final Context b;
    public androidx.preference.e c;
    public long d;
    public boolean e;
    public d f;
    public e g;
    public int h;
    public CharSequence i;
    public CharSequence j;
    public int k;
    public Drawable l;
    public final String m;
    public Intent n;
    public final String o;
    public Bundle p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final String t;
    public final Object u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final boolean y;
    public final boolean z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Preference.this.s(view);
        }
    }

    public static class b extends AbsSavedState {
        public static final Parcelable.Creator<b> CREATOR = new a();

        public class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i) {
                return new b[i];
            }
        }

        public b(Parcel parcel) {
            super(parcel);
        }

        public b(AbsSavedState absSavedState) {
            super(absSavedState);
        }
    }

    public interface c {
    }

    public interface d {
    }

    public interface e {
        void c(Preference preference);
    }

    public static class f implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {
        public final Preference b;

        public f(Preference preference) {
            this.b = preference;
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            Preference preference = this.b;
            CharSequence charSequenceF = preference.f();
            if (!preference.D || TextUtils.isEmpty(charSequenceF)) {
                return;
            }
            contextMenu.setHeaderTitle(charSequenceF);
            contextMenu.add(0, 0, 0, 2131820721).setOnMenuItemClickListener(this);
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Preference preference = this.b;
            ClipboardManager clipboardManager = (ClipboardManager) preference.b.getSystemService("clipboard");
            CharSequence charSequenceF = preference.f();
            clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", charSequenceF));
            Context context = preference.b;
            Toast.makeText(context, context.getString(2131820999, charSequenceF), 0).show();
            return true;
        }
    }

    public interface g<T extends Preference> {
        CharSequence a(T t);
    }

    public Preference(Context context, AttributeSet attributeSet, int i, int i2) {
        this.h = ReverbSourceControl.DISCONNECT;
        this.q = true;
        this.r = true;
        this.s = true;
        this.v = true;
        this.w = true;
        this.x = true;
        this.y = true;
        this.z = true;
        this.B = true;
        this.E = true;
        this.F = 2131493001;
        this.N = new a();
        this.b = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0556nq.g, i, i2);
        this.k = typedArrayObtainStyledAttributes.getResourceId(23, typedArrayObtainStyledAttributes.getResourceId(0, 0));
        String string = typedArrayObtainStyledAttributes.getString(26);
        this.m = string == null ? typedArrayObtainStyledAttributes.getString(6) : string;
        CharSequence text = typedArrayObtainStyledAttributes.getText(34);
        this.i = text == null ? typedArrayObtainStyledAttributes.getText(4) : text;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(33);
        this.j = text2 == null ? typedArrayObtainStyledAttributes.getText(7) : text2;
        this.h = typedArrayObtainStyledAttributes.getInt(28, typedArrayObtainStyledAttributes.getInt(8, ReverbSourceControl.DISCONNECT));
        String string2 = typedArrayObtainStyledAttributes.getString(22);
        this.o = string2 == null ? typedArrayObtainStyledAttributes.getString(13) : string2;
        this.F = typedArrayObtainStyledAttributes.getResourceId(27, typedArrayObtainStyledAttributes.getResourceId(3, 2131493001));
        this.G = typedArrayObtainStyledAttributes.getResourceId(35, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.q = typedArrayObtainStyledAttributes.getBoolean(21, typedArrayObtainStyledAttributes.getBoolean(2, true));
        boolean z = typedArrayObtainStyledAttributes.getBoolean(30, typedArrayObtainStyledAttributes.getBoolean(5, true));
        this.r = z;
        this.s = typedArrayObtainStyledAttributes.getBoolean(29, typedArrayObtainStyledAttributes.getBoolean(1, true));
        String string3 = typedArrayObtainStyledAttributes.getString(19);
        this.t = string3 == null ? typedArrayObtainStyledAttributes.getString(10) : string3;
        this.y = typedArrayObtainStyledAttributes.getBoolean(16, typedArrayObtainStyledAttributes.getBoolean(16, z));
        this.z = typedArrayObtainStyledAttributes.getBoolean(17, typedArrayObtainStyledAttributes.getBoolean(17, z));
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            this.u = o(typedArrayObtainStyledAttributes, 18);
        } else if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.u = o(typedArrayObtainStyledAttributes, 11);
        }
        this.E = typedArrayObtainStyledAttributes.getBoolean(31, typedArrayObtainStyledAttributes.getBoolean(12, true));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(32);
        this.A = zHasValue;
        if (zHasValue) {
            this.B = typedArrayObtainStyledAttributes.getBoolean(32, typedArrayObtainStyledAttributes.getBoolean(14, true));
        }
        this.C = typedArrayObtainStyledAttributes.getBoolean(24, typedArrayObtainStyledAttributes.getBoolean(15, false));
        this.x = typedArrayObtainStyledAttributes.getBoolean(25, typedArrayObtainStyledAttributes.getBoolean(25, true));
        this.D = typedArrayObtainStyledAttributes.getBoolean(20, typedArrayObtainStyledAttributes.getBoolean(20, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void u(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                u(viewGroup.getChildAt(childCount), z);
            }
        }
    }

    public final boolean a(Object obj) {
        d dVar = this.f;
        if (dVar != null) {
            BubbleSettingsFragment bubbleSettingsFragment = ((U4) dVar).b;
            bubbleSettingsFragment.getClass();
            if (((Boolean) obj).booleanValue()) {
                ActivityC0868wf activityC0868wfG = bubbleSettingsFragment.g();
                if (activityC0868wfG != null) {
                    if (Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(activityC0868wfG)) {
                        bubbleSettingsFragment.W().runOnUiThread(new V4(0, activityC0868wfG));
                    } else {
                        ActivityC0868wf activityC0868wfG2 = bubbleSettingsFragment.g();
                        if (activityC0868wfG2 != null) {
                            androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(activityC0868wfG2);
                            aVar.h(2131820684);
                            aVar.c(2131820680);
                            aVar.f(2131820681, new W4(bubbleSettingsFragment, 0, activityC0868wfG2));
                            aVar.d(R.string.cancel, null);
                            aVar.j();
                        }
                    }
                }
                return false;
            }
            Q4.a(bubbleSettingsFragment.Y());
        }
        return true;
    }

    public void b(Bundle bundle) {
        Parcelable parcelable;
        if (!(!TextUtils.isEmpty(this.m)) || (parcelable = bundle.getParcelable(this.m)) == null) {
            return;
        }
        this.K = false;
        p(parcelable);
        if (!this.K) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    public void c(Bundle bundle) {
        if (!TextUtils.isEmpty(this.m)) {
            this.K = false;
            Parcelable parcelableQ = q();
            if (!this.K) {
                throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
            }
            if (parcelableQ != null) {
                bundle.putParcelable(this.m, parcelableQ);
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i = this.h;
        int i2 = preference2.h;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.i;
        CharSequence charSequence2 = preference2.i;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference2.i.toString());
    }

    public long d() {
        return this.d;
    }

    public final String e(String str) {
        return !x() ? str : this.c.e().getString(this.m, str);
    }

    public CharSequence f() {
        g gVar = this.M;
        return gVar != null ? gVar.a(this) : this.j;
    }

    public boolean g() {
        return this.q && this.v && this.w;
    }

    public void h() {
        c cVar = this.H;
        if (cVar != null) {
            androidx.preference.c cVar2 = (androidx.preference.c) cVar;
            int iIndexOf = cVar2.e.indexOf(this);
            if (iIndexOf != -1) {
                cVar2.a.c(iIndexOf, 1, this);
            }
        }
    }

    public void i(boolean z) {
        ArrayList arrayList = this.I;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Preference preference = (Preference) arrayList.get(i);
            if (preference.v == z) {
                preference.v = !z;
                preference.i(preference.w());
                preference.h();
            }
        }
    }

    public void j() {
        PreferenceScreen preferenceScreen;
        String str = this.t;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        androidx.preference.e eVar = this.c;
        Preference preferenceZ = null;
        if (eVar != null && (preferenceScreen = eVar.g) != null) {
            preferenceZ = preferenceScreen.z(str);
        }
        if (preferenceZ == null) {
            StringBuilder sbN = P5.n("Dependency \"", str, "\" not found for preference \"");
            sbN.append(this.m);
            sbN.append("\" (title: \"");
            sbN.append((Object) this.i);
            sbN.append("\"");
            throw new IllegalStateException(sbN.toString());
        }
        if (preferenceZ.I == null) {
            preferenceZ.I = new ArrayList();
        }
        preferenceZ.I.add(this);
        boolean zW = preferenceZ.w();
        if (this.v == zW) {
            this.v = !zW;
            i(w());
            h();
        }
    }

    public final void k(androidx.preference.e eVar) {
        this.c = eVar;
        if (!this.e) {
            this.d = eVar.d();
        }
        if (x()) {
            androidx.preference.e eVar2 = this.c;
            if ((eVar2 != null ? eVar2.e() : null).contains(this.m)) {
                r(null);
                return;
            }
        }
        Object obj = this.u;
        if (obj != null) {
            r(obj);
        }
    }

    public void l(C0447kp c0447kp) {
        Integer numValueOf;
        a aVar = this.N;
        View view = c0447kp.b;
        view.setOnClickListener(aVar);
        view.setId(0);
        TextView textView = (TextView) c0447kp.s(R.id.summary);
        if (textView != null) {
            CharSequence charSequenceF = f();
            if (TextUtils.isEmpty(charSequenceF)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceF);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) c0447kp.s(R.id.title);
        boolean z = this.r;
        if (textView2 != null) {
            CharSequence charSequence = this.i;
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequence);
                textView2.setVisibility(0);
                if (this.A) {
                    textView2.setSingleLine(this.B);
                }
                if (!z && g() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) c0447kp.s(R.id.icon);
        boolean z2 = this.C;
        if (imageView != null) {
            int i = this.k;
            if (i != 0 || this.l != null) {
                if (this.l == null) {
                    this.l = C0548ni.s(this.b, i);
                }
                Drawable drawable = this.l;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.l != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(z2 ? 4 : 8);
            }
        }
        View viewS = c0447kp.s(2131296574);
        if (viewS == null) {
            viewS = c0447kp.s(R.id.icon_frame);
        }
        if (viewS != null) {
            if (this.l != null) {
                viewS.setVisibility(0);
            } else {
                viewS.setVisibility(z2 ? 4 : 8);
            }
        }
        if (this.E) {
            u(view, g());
        } else {
            u(view, true);
        }
        view.setFocusable(z);
        view.setClickable(z);
        c0447kp.x = this.y;
        c0447kp.y = this.z;
        boolean z3 = this.D;
        if (z3 && this.L == null) {
            this.L = new f(this);
        }
        view.setOnCreateContextMenuListener(z3 ? this.L : null);
        view.setLongClickable(z3);
        if (!z3 || z) {
            return;
        }
        Fx.J(view, null);
    }

    public void n() {
        ArrayList arrayList;
        PreferenceScreen preferenceScreen;
        String str = this.t;
        if (str != null) {
            androidx.preference.e eVar = this.c;
            Preference preferenceZ = null;
            if (eVar != null && (preferenceScreen = eVar.g) != null) {
                preferenceZ = preferenceScreen.z(str);
            }
            if (preferenceZ == null || (arrayList = preferenceZ.I) == null) {
                return;
            }
            arrayList.remove(this);
        }
    }

    public Object o(TypedArray typedArray, int i) {
        return null;
    }

    public void p(Parcelable parcelable) {
        this.K = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    public Parcelable q() {
        this.K = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public void s(View view) {
        androidx.preference.e.c cVar;
        if (g() && this.r) {
            m();
            e eVar = this.g;
            if (eVar != null) {
                eVar.c(this);
                return;
            }
            androidx.preference.e eVar2 = this.c;
            if (eVar2 != null && (cVar = eVar2.h) != null) {
                ComponentCallbacksC0760tf componentCallbacksC0760tf = (androidx.preference.b) cVar;
                String str = this.o;
                if (str != null) {
                    boolean zA = false;
                    for (ComponentCallbacksC0760tf componentCallbacksC0760tf2 = componentCallbacksC0760tf; !zA && componentCallbacksC0760tf2 != null; componentCallbacksC0760tf2 = componentCallbacksC0760tf2.v) {
                        if (componentCallbacksC0760tf2 instanceof androidx.preference.b.e) {
                            zA = ((androidx.preference.b.e) componentCallbacksC0760tf2).a();
                        }
                    }
                    if (!zA && (componentCallbacksC0760tf.i() instanceof androidx.preference.b.e)) {
                        zA = ((androidx.preference.b.e) componentCallbacksC0760tf.i()).a();
                    }
                    if (!zA && (componentCallbacksC0760tf.g() instanceof androidx.preference.b.e)) {
                        zA = ((androidx.preference.b.e) componentCallbacksC0760tf.g()).a();
                    }
                    if (zA) {
                        return;
                    }
                    Log.w("PreferenceFragment", "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.");
                    i iVarL = componentCallbacksC0760tf.l();
                    if (this.p == null) {
                        this.p = new Bundle();
                    }
                    Bundle bundle = this.p;
                    C0976zf c0976zfZ = iVarL.z();
                    componentCallbacksC0760tf.W().getClassLoader();
                    ComponentCallbacksC0760tf componentCallbacksC0760tfA = c0976zfZ.a(str);
                    componentCallbacksC0760tfA.c0(bundle);
                    componentCallbacksC0760tfA.d0(componentCallbacksC0760tf);
                    androidx.fragment.app.a aVar = new androidx.fragment.app.a(iVarL);
                    aVar.d(((View) componentCallbacksC0760tf.Z().getParent()).getId(), componentCallbacksC0760tfA, null);
                    if (!aVar.h) {
                        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
                    }
                    aVar.g = true;
                    aVar.i = null;
                    aVar.f(false);
                    return;
                }
            }
            Intent intent = this.n;
            if (intent != null) {
                this.b.startActivity(intent);
            }
        }
    }

    public final void t(String str) {
        if (x() && !TextUtils.equals(str, e(null))) {
            SharedPreferences.Editor editorC = this.c.c();
            editorC.putString(this.m, str);
            y(editorC);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.i;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence charSequenceF = f();
        if (!TextUtils.isEmpty(charSequenceF)) {
            sb.append(charSequenceF);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public void v(CharSequence charSequence) {
        if (this.M != null) {
            throw new IllegalStateException("Preference already has a SummaryProvider set.");
        }
        if (TextUtils.equals(this.j, charSequence)) {
            return;
        }
        this.j = charSequence;
        h();
    }

    public boolean w() {
        return !g();
    }

    public final boolean x() {
        return this.c != null && this.s && (TextUtils.isEmpty(this.m) ^ true);
    }

    public final void y(SharedPreferences.Editor editor) {
        if (!this.c.e) {
            editor.apply();
        }
    }

    public void m() {
    }

    public void r(Object obj) {
    }

    public Preference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, Nw.a(context, 2130969510, R.attr.preferenceStyle));
    }

    public Preference(Context context) {
        this(context, null);
    }
}
