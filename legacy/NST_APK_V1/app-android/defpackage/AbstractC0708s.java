package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.i;
import androidx.recyclerview.widget.B;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractFilePickerFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0708s<T> extends ComponentCallbacksC0760tf implements AbstractC0122bk.a<B<T>>, Zm.a, InterfaceC0658qk<T> {
    public h f0;
    public TextView h0;
    public EditText i0;
    public RecyclerView j0;
    public int Z = 0;
    public T a0 = null;
    public boolean b0 = false;
    public boolean c0 = false;
    public boolean d0 = true;
    public boolean e0 = false;
    public C0795ue<T> g0 = null;
    public Toast k0 = null;
    public boolean l0 = false;
    public View m0 = null;
    public View n0 = null;
    public final HashSet<T> X = new HashSet<>();
    public final HashSet<AbstractC0708s<T>.e> Y = new HashSet<>();

    /* JADX INFO: renamed from: s$a */
    /* JADX INFO: compiled from: AbstractFilePickerFragment.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            h hVar = AbstractC0708s.this.f0;
            if (hVar != null) {
                hVar.c();
            }
        }
    }

    /* JADX INFO: renamed from: s$b */
    /* JADX INFO: compiled from: AbstractFilePickerFragment.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbstractC0708s.this.l0();
        }
    }

    /* JADX INFO: renamed from: s$c */
    /* JADX INFO: compiled from: AbstractFilePickerFragment.java */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbstractC0708s.this.l0();
        }
    }

    /* JADX INFO: renamed from: s$e */
    /* JADX INFO: compiled from: AbstractFilePickerFragment.java */
    public class e extends AbstractC0708s<T>.f {
        public final CheckBox y;

        /* JADX INFO: renamed from: s$e$a */
        /* JADX INFO: compiled from: AbstractFilePickerFragment.java */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC0708s<T>.e eVar = e.this;
                AbstractC0708s.this.k0(eVar);
            }
        }

        public e(View view) {
            super(view);
            boolean z = AbstractC0708s.this.Z == 3;
            CheckBox checkBox = (CheckBox) view.findViewById(2131296443);
            this.y = checkBox;
            checkBox.setVisibility((z || AbstractC0708s.this.e0) ? 8 : 0);
            checkBox.setOnClickListener(new a());
        }

        @Override // defpackage.AbstractC0708s.f, android.view.View.OnClickListener
        public final void onClick(View view) {
            AbstractC0708s abstractC0708s = AbstractC0708s.this;
            abstractC0708s.getClass();
            if (((File) this.w).isDirectory()) {
                abstractC0708s.g0(this.w);
                return;
            }
            if (3 == abstractC0708s.Z) {
                abstractC0708s.i0.setText(((File) this.w).getName());
            }
            abstractC0708s.k0(this);
            if (abstractC0708s.e0) {
                abstractC0708s.l0();
            }
        }

        @Override // defpackage.AbstractC0708s.f, android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            AbstractC0708s abstractC0708s = AbstractC0708s.this;
            if (3 == abstractC0708s.Z) {
                abstractC0708s.i0.setText(((File) this.w).getName());
            }
            abstractC0708s.k0(this);
            return true;
        }
    }

    /* JADX INFO: renamed from: s$f */
    /* JADX INFO: compiled from: AbstractFilePickerFragment.java */
    public class f extends RecyclerView.A implements View.OnClickListener, View.OnLongClickListener {
        public final View u;
        public final TextView v;
        public T w;

        public f(View view) {
            super(view);
            view.setOnClickListener(this);
            view.setOnLongClickListener(this);
            this.u = view.findViewById(2131296592);
            this.v = (TextView) view.findViewById(R.id.text1);
        }

        public void onClick(View view) {
            AbstractC0708s abstractC0708s = AbstractC0708s.this;
            abstractC0708s.getClass();
            if (((File) this.w).isDirectory()) {
                abstractC0708s.g0(this.w);
            }
        }

        public boolean onLongClick(View view) {
            AbstractC0708s.this.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: s$g */
    /* JADX INFO: compiled from: AbstractFilePickerFragment.java */
    public class g extends RecyclerView.A implements View.OnClickListener {
        public final TextView u;

        public g(View view) {
            super(view);
            view.setOnClickListener(this);
            this.u = (TextView) view.findViewById(R.id.text1);
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbstractC0708s abstractC0708s = AbstractC0708s.this;
            File parentFile = (File) abstractC0708s.a0;
            if (!parentFile.getPath().equals(new File("/").getPath()) && parentFile.getParentFile() != null) {
                parentFile = parentFile.getParentFile();
            }
            abstractC0708s.g0(parentFile);
        }
    }

    /* JADX INFO: renamed from: s$h */
    /* JADX INFO: compiled from: AbstractFilePickerFragment.java */
    public interface h {
        void b(ArrayList arrayList);

        void c();

        void d(Uri uri);
    }

    public AbstractC0708s() {
        this.B = true;
        i iVar = this.s;
        if (iVar != null) {
            iVar.H.c(this);
        } else {
            this.C = true;
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void A() {
        this.F = true;
        this.f0 = null;
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final boolean C(MenuItem menuItem) {
        if (2131296696 != menuItem.getItemId()) {
            return false;
        }
        ActivityC0868wf activityC0868wfG = g();
        if (!(activityC0868wfG instanceof androidx.appcompat.app.e)) {
            return true;
        }
        i supportFragmentManager = ((androidx.appcompat.app.e) activityC0868wfG).getSupportFragmentManager();
        Xm xm = new Xm();
        xm.n0 = this;
        xm.h0(supportFragmentManager, "new_folder_fragment");
        return true;
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void G(Bundle bundle) {
        bundle.putString("KEY_CURRENT_PATH", this.a0.toString());
        bundle.putBoolean("KEY_ALLOW_MULTIPLE", this.c0);
        bundle.putBoolean("KEY_ALLOW_EXISTING_FILE", this.d0);
        bundle.putBoolean("KEY_ALLOW_DIR_CREATE", this.b0);
        bundle.putBoolean("KEY_SINGLE_CLICK", this.e0);
        bundle.putInt("KEY_MODE", this.Z);
    }

    public RecyclerView.A b(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return i != 2 ? new f(LayoutInflater.from(g()).inflate(2131492984, viewGroup, false)) : new e(LayoutInflater.from(g()).inflate(2131492983, viewGroup, false));
        }
        return new g(LayoutInflater.from(g()).inflate(2131492984, viewGroup, false));
    }

    public void c(AbstractC0708s<T>.g gVar) {
        gVar.u.setText("..");
    }

    public final void f0() {
        HashSet<AbstractC0708s<T>.e> hashSet = this.Y;
        Iterator<AbstractC0708s<T>.e> it = hashSet.iterator();
        while (it.hasNext()) {
            it.next().y.setChecked(false);
        }
        hashSet.clear();
        this.X.clear();
    }

    public void g0(T t) {
        if (this.l0) {
            return;
        }
        this.X.clear();
        this.Y.clear();
        m0(t);
    }

    public boolean i0(T t) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean j0(T t) {
        if (((File) t).isDirectory()) {
            int i = this.Z;
            if ((i != 1 || !this.c0) && (i != 2 || !this.c0)) {
                return false;
            }
        } else {
            int i2 = this.Z;
            if (i2 != 0 && i2 != 2 && !this.d0) {
                return false;
            }
        }
        return true;
    }

    public final void k0(AbstractC0708s<T>.e eVar) {
        HashSet<T> hashSet = this.X;
        boolean zContains = hashSet.contains(eVar.w);
        HashSet<AbstractC0708s<T>.e> hashSet2 = this.Y;
        CheckBox checkBox = eVar.y;
        if (zContains) {
            checkBox.setChecked(false);
            hashSet.remove(eVar.w);
            hashSet2.remove(eVar);
        } else {
            if (!this.c0) {
                f0();
            }
            checkBox.setChecked(true);
            hashSet.add(eVar.w);
            hashSet2.add(eVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        if ((r0.hasNext() ? r0.next() : null) == null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0() {
        Uri uriP0;
        if (this.f0 == null) {
            return;
        }
        boolean z = this.c0;
        HashSet<T> hashSet = this.X;
        if (z || this.Z == 0) {
            if (!hashSet.isEmpty()) {
                Iterator<T> it = hashSet.iterator();
            }
            if (this.k0 == null) {
                this.k0 = Toast.makeText(g(), 2131820906, 0);
            }
            this.k0.show();
            return;
        }
        int i = this.Z;
        if (i == 3) {
            String string = this.i0.getText().toString();
            if (string.startsWith("/")) {
                uriP0 = ((C0939ye) this).p0(new File(string));
            } else {
                String strSubstring = ((File) this.a0).getPath() + "/" + string;
                while (strSubstring.contains("//")) {
                    strSubstring = strSubstring.replaceAll("//", "/");
                }
                if (strSubstring.length() > 1 && strSubstring.endsWith("/")) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                }
                uriP0 = ((C0939ye) this).p0(new File(strSubstring));
            }
            this.f0.d(uriP0);
            return;
        }
        if (this.c0) {
            h hVar = this.f0;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = hashSet.iterator();
            while (it2.hasNext()) {
                arrayList.add(((C0939ye) this).p0(it2.next()));
            }
            hVar.b(arrayList);
            return;
        }
        if (i == 0) {
            h hVar2 = this.f0;
            Iterator<T> it3 = hashSet.iterator();
            hVar2.d(((C0939ye) this).p0(it3.hasNext() ? it3.next() : null));
        } else if (i == 1) {
            this.f0.d(((C0939ye) this).p0(this.a0));
        } else {
            if (hashSet.isEmpty()) {
                this.f0.d(((C0939ye) this).p0(this.a0));
                return;
            }
            h hVar3 = this.f0;
            Iterator<T> it4 = hashSet.iterator();
            hVar3.d(((C0939ye) this).p0(it4.hasNext() ? it4.next() : null));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m0(T t) {
        if (!i0(t)) {
            h0(t);
            return;
        }
        this.a0 = t;
        this.l0 = true;
        C0157ck c0157ckA = AbstractC0122bk.a(this);
        C0157ck.c cVar = c0157ckA.b;
        if (cVar.e) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
        C0157ck.a aVar = (C0157ck.a) cVar.d.d(0, null);
        C0079ak c0079akL = aVar != null ? aVar.l(false) : null;
        try {
            cVar.e = true;
            C0939ye c0939ye = (C0939ye) this;
            C0903xe c0903xe = new C0903xe(c0939ye, c0939ye.g());
            if (C0903xe.class.isMemberClass() && !Modifier.isStatic(C0903xe.class.getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + c0903xe);
            }
            C0157ck.a aVar2 = new C0157ck.a(c0903xe, c0079akL);
            cVar.d.e(0, aVar2);
            cVar.e = false;
            C0157ck.b<D> bVar = new C0157ck.b<>((C0903xe) aVar2.n, this);
            Cj cj = c0157ckA.a;
            aVar2.e(cj, bVar);
            Gn gn = aVar2.p;
            if (gn != null) {
                aVar2.i(gn);
            }
            aVar2.o = cj;
            aVar2.p = bVar;
        } catch (Throwable th) {
            cVar.e = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r9v38 */
    @Override // defpackage.ComponentCallbacksC0760tf
    public final void r(Bundle bundle) {
        String string;
        this.F = true;
        if (this.a0 == null) {
            if (bundle != null) {
                this.Z = bundle.getInt("KEY_MODE", this.Z);
                this.b0 = bundle.getBoolean("KEY_ALLOW_DIR_CREATE", this.b0);
                this.c0 = bundle.getBoolean("KEY_ALLOW_MULTIPLE", this.c0);
                this.d0 = bundle.getBoolean("KEY_ALLOW_EXISTING_FILE", this.d0);
                this.e0 = bundle.getBoolean("KEY_SINGLE_CLICK", this.e0);
                String string2 = bundle.getString("KEY_CURRENT_PATH");
                if (string2 != null) {
                    this.a0 = (T) new File(string2.trim());
                }
            } else {
                Bundle bundle2 = this.g;
                if (bundle2 != null) {
                    this.Z = bundle2.getInt("KEY_MODE", this.Z);
                    this.b0 = this.g.getBoolean("KEY_ALLOW_DIR_CREATE", this.b0);
                    this.c0 = this.g.getBoolean("KEY_ALLOW_MULTIPLE", this.c0);
                    this.d0 = this.g.getBoolean("KEY_ALLOW_EXISTING_FILE", this.d0);
                    this.e0 = this.g.getBoolean("KEY_SINGLE_CLICK", this.e0);
                    if (this.g.containsKey("KEY_START_PATH") && (string = this.g.getString("KEY_START_PATH")) != null) {
                        ?? r1 = (T) new File(string.trim());
                        if (r1.isDirectory()) {
                            this.a0 = r1;
                        } else {
                            this.a0 = (r1.getPath().equals(new File("/").getPath()) || r1.getParentFile() == null) ? (T) r1 : (T) r1.getParentFile();
                            this.i0.setText(r1.getName());
                        }
                    }
                }
            }
        }
        boolean z = this.Z == 3;
        this.m0.setVisibility(z ? 0 : 8);
        this.n0.setVisibility(z ? 8 : 0);
        if (!z && this.e0) {
            g().findViewById(2131296699).setVisibility(8);
        }
        if (this.a0 == null) {
            this.a0 = (T) new File("/");
        }
        m0(this.a0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ComponentCallbacksC0760tf
    public final void t(Context context) {
        super.t(context);
        try {
            this.f0 = (h) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement OnFilePickedListener");
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void v(Bundle bundle) {
        super.v(bundle);
        if (!this.D) {
            this.D = true;
            Af<?> af = this.t;
            if (af == null || !this.l || this.z) {
                return;
            }
            af.q();
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void w(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(2131623942, menu);
        menu.findItem(2131296696).setVisible(this.b0);
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(2131492985, viewGroup, false);
        Toolbar toolbar = (Toolbar) viewInflate.findViewById(2131296705);
        if (toolbar != null) {
            ((androidx.appcompat.app.e) g()).setSupportActionBar(toolbar);
        }
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.list);
        this.j0 = recyclerView;
        recyclerView.setHasFixedSize(true);
        g();
        this.j0.setLayoutManager(new LinearLayoutManager(1));
        RecyclerView recyclerView2 = this.j0;
        TypedArray typedArrayObtainStyledAttributes = g().obtainStyledAttributes(new int[]{2130969448});
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        if (drawable != null) {
            recyclerView2.g(new Bc(drawable));
        }
        C0795ue<T> c0795ue = new C0795ue<>(this);
        this.g0 = c0795ue;
        this.j0.setAdapter(c0795ue);
        viewInflate.findViewById(2131296697).setOnClickListener(new a());
        viewInflate.findViewById(2131296699).setOnClickListener(new b());
        viewInflate.findViewById(2131296700).setOnClickListener(new c());
        this.m0 = viewInflate.findViewById(2131296704);
        this.n0 = viewInflate.findViewById(2131296698);
        EditText editText = (EditText) viewInflate.findViewById(2131296706);
        this.i0 = editText;
        editText.addTextChangedListener(new d());
        TextView textView = (TextView) viewInflate.findViewById(2131296702);
        this.h0 = textView;
        T t = this.a0;
        if (t != null && textView != null) {
            textView.setText(((File) t).getPath());
        }
        return viewInflate;
    }

    public void h0(T t) {
    }

    /* JADX INFO: renamed from: s$d */
    /* JADX INFO: compiled from: AbstractFilePickerFragment.java */
    public class d implements TextWatcher {
        public d() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            AbstractC0708s.this.f0();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
