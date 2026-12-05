package defpackage;

import android.R;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.drawable.IconCompat;
import androidx.preference.e;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import ru.playsoftware.j2meloader.config.ConfigActivity;
import ru.playsoftware.j2meloader.config.ProfilesActivity;
import ru.playsoftware.j2meloader.settings.SettingsActivity;

/* JADX INFO: renamed from: e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppsListFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0211e3 extends Mj {
    public static final /* synthetic */ int n0 = 0;
    public final Z2 g0 = new Z2();
    public Uri h0;
    public SharedPreferences i0;
    public W2 j0;
    public C0692rj k0;
    public C0904xf l0;
    public final C0832vf m0;

    /* JADX INFO: renamed from: e3$a */
    /* JADX INFO: compiled from: AppsListFragment.java */
    public class a implements SearchView.m {
        public final /* synthetic */ Bn a;

        public a(C0948yn.a aVar) {
            this.a = aVar;
        }
    }

    /* JADX INFO: renamed from: e3$b */
    /* JADX INFO: compiled from: AppsListFragment.java */
    public static class b extends ArrayAdapter<String> {
        public int b;
        public final Drawable c;
        public final Drawable d;

        public b(ActivityC0868wf activityC0868wf, int i) {
            super(activityC0868wf, R.layout.simple_list_item_1, activityC0868wf.getResources().getStringArray(2130903059));
            this.b = i;
            this.c = C0548ni.s(activityC0868wf, 2131230869);
            this.d = C0548ni.s(activityC0868wf, 2131230871);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            TextView textView = (TextView) super.getView(i, view, viewGroup);
            int i2 = this.b;
            if ((Integer.MAX_VALUE & i2) == i) {
                Drawable drawable = i2 >= 0 ? this.c : this.d;
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 18) {
                    C0992zv.b.g(textView, null, null, drawable, null);
                } else if (i3 >= 17) {
                    boolean z = C0992zv.b.b(textView) == 1;
                    Drawable drawable2 = z ? drawable : null;
                    if (z) {
                        drawable = null;
                    }
                    textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
                } else {
                    textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
                }
            } else {
                textView.setCompoundDrawables(null, null, null, null);
            }
            return textView;
        }
    }

    public C0211e3() {
        this.m0 = (C0832vf) V(Be.i() ? new L0(2) : new M0(2), new C0062a3(this));
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final boolean C(MenuItem menuItem) {
        ActivityC0868wf activityC0868wfW = W();
        int itemId = menuItem.getItemId();
        if (itemId == 2131296308) {
            new C0351i().h0(h(), "about");
        } else if (itemId == 2131296356) {
            e0(new Intent(activityC0868wfW, (Class<?>) ProfilesActivity.class));
        } else {
            if (menuItem.getItemId() == 2131296365) {
                e0(new Intent(activityC0868wfW, (Class<?>) SettingsActivity.class));
                return true;
            }
            if (itemId == 2131296338) {
                new Qg().h0(h(), "help");
            } else if (itemId == 2131296362) {
                try {
                    Vi.v();
                    Toast.makeText(activityC0868wfW, 2131820773, 0).show();
                } catch (IOException e) {
                    e.printStackTrace();
                    Toast.makeText(activityC0868wfW, 2131820732, 0).show();
                }
            } else if (itemId == 2131296328) {
                activityC0868wfW.finish();
            } else if (itemId == 2131296366) {
                b bVar = new b(W(), this.j0.j);
                d.a aVar = new d.a(W());
                aVar.h(2131820936);
                DialogInterfaceOnClickListenerC0105b3 dialogInterfaceOnClickListenerC0105b3 = new DialogInterfaceOnClickListenerC0105b3(this, 1, bVar);
                AlertController.b bVar2 = aVar.a;
                bVar2.s = bVar;
                bVar2.t = dialogInterfaceOnClickListenerC0105b3;
                aVar.j();
            }
        }
        return false;
    }

    @Override // defpackage.Mj, defpackage.ComponentCallbacksC0760tf
    public final void J(Bundle bundle) {
        f0();
        f0();
        this.b0.setOnCreateContextMenuListener(this);
        if (!this.D) {
            this.D = true;
            Af<?> af = this.t;
            if (af != null && this.l && !this.z) {
                af.q();
            }
        }
        h0(this.g0);
        this.l0.a.setOnClickListener(new ViewOnClickListenerC0140c3(0, this));
    }

    @Override // defpackage.Mj
    public final void g0(int i) {
        G2 g2 = this.g0.c.get(i);
        X9.d(W(), g2.c, g2.b(), false, null);
    }

    @Override // defpackage.ComponentCallbacksC0760tf, android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        W().getMenuInflater().inflate(2131623938, contextMenu);
        if (!Is.a(Y())) {
            contextMenu.findItem(2131296326).setVisible(false);
        }
        if (new File(this.g0.c.get(((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position).b() + "/res.jar").exists()) {
            return;
        }
        contextMenu.findItem(2131296323).setVisible(false);
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final boolean u(MenuItem menuItem) {
        Rect rect;
        IconCompat iconCompat;
        Bitmap bitmapA;
        Object obj;
        int i = 0;
        int i2 = ((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position;
        Z2 z2 = this.g0;
        G2 g2 = z2.c.get(i2);
        int itemId = menuItem.getItemId();
        Resources resourcesForApplication = null;
        if (itemId == 2131296326) {
            ActivityC0868wf activityC0868wfW = W();
            int i3 = C0548ni.m;
            String strA = g2.a();
            Bitmap bitmapDecodeFile = strA == null ? null : BitmapFactory.decodeFile(strA);
            if (bitmapDecodeFile == null) {
                PorterDuff.Mode mode = IconCompat.k;
                iconCompat = IconCompat.b(activityC0868wfW.getResources(), activityC0868wfW.getPackageName(), 2131689473);
            } else {
                int width = bitmapDecodeFile.getWidth();
                int height = bitmapDecodeFile.getHeight();
                int launcherLargeIconSize = ((ActivityManager) activityC0868wfW.getSystemService("activity")).getLauncherLargeIconSize();
                if (width > height) {
                    int i4 = (width - height) / 2;
                    rect = new Rect(i4, 0, i4 + height, height);
                } else if (width < height) {
                    int i5 = (height - width) / 2;
                    rect = new Rect(0, i5, width, i5 + width);
                } else {
                    rect = null;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(launcherLargeIconSize, launcherLargeIconSize, Bitmap.Config.ARGB_8888);
                float f = launcherLargeIconSize;
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeFile, rect, new RectF(0.0f, 0.0f, f, f), (Paint) null);
                PorterDuff.Mode mode2 = IconCompat.k;
                bitmapCreateBitmap.getClass();
                iconCompat = new IconCompat(1);
                iconCompat.b = bitmapCreateBitmap;
            }
            String str = g2.c;
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(g2.b()), activityC0868wfW, ConfigActivity.class);
            intent.putExtra("midletName", str);
            Hs.a aVar = new Hs.a(activityC0868wfW, str);
            Intent[] intentArr = {intent};
            Hs hs = aVar.a;
            hs.c = intentArr;
            hs.d = str;
            hs.e = iconCompat;
            Hs hsA = aVar.a();
            int i6 = Build.VERSION.SDK_INT;
            if (i6 <= 31) {
                hsA.getClass();
            }
            if (i6 >= 26) {
                C0072ad.a(activityC0868wfW.getSystemService(C0072ad.b())).requestPinShortcut(hsA.a(), null);
            } else if (Is.a(activityC0868wfW)) {
                Intent intent2 = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
                Intent[] intentArr2 = hsA.c;
                intent2.putExtra("android.intent.extra.shortcut.INTENT", intentArr2[intentArr2.length - 1]).putExtra("android.intent.extra.shortcut.NAME", hsA.d.toString());
                IconCompat iconCompat2 = hsA.e;
                if (iconCompat2 != null) {
                    Context context = hsA.a;
                    if (iconCompat2.a == 2 && (obj = iconCompat2.b) != null) {
                        String str2 = (String) obj;
                        if (str2.contains(":")) {
                            String str3 = str2.split(":", -1)[1];
                            String str4 = str3.split("/", -1)[0];
                            String str5 = str3.split("/", -1)[1];
                            String str6 = str2.split(":", -1)[0];
                            if (!"0_resource_name_obfuscated".equals(str5)) {
                                String strD = iconCompat2.d();
                                if ("android".equals(strD)) {
                                    resourcesForApplication = Resources.getSystem();
                                } else {
                                    PackageManager packageManager = context.getPackageManager();
                                    try {
                                        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(strD, 8192);
                                        if (applicationInfo != null) {
                                            resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                                        }
                                    } catch (PackageManager.NameNotFoundException e) {
                                        Log.e("IconCompat", "Unable to find pkg=" + strD + " for icon", e);
                                    }
                                }
                                int identifier = resourcesForApplication.getIdentifier(str5, str4, str6);
                                if (iconCompat2.e != identifier) {
                                    iconCompat2.e = identifier;
                                }
                            }
                        }
                    }
                    int i7 = iconCompat2.a;
                    if (i7 == 1) {
                        bitmapA = (Bitmap) iconCompat2.b;
                    } else if (i7 == 2) {
                        try {
                            intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(context.createPackageContext(iconCompat2.d(), 0), iconCompat2.e));
                        } catch (PackageManager.NameNotFoundException e2) {
                            throw new IllegalArgumentException("Can't find package " + iconCompat2.b, e2);
                        }
                    } else {
                        if (i7 != 5) {
                            throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
                        }
                        bitmapA = IconCompat.a((Bitmap) iconCompat2.b, true);
                    }
                    intent2.putExtra("android.intent.extra.shortcut.ICON", bitmapA);
                }
                activityC0868wfW.sendBroadcast(intent2);
            }
        } else if (itemId == 2131296324) {
            final G2 g3 = z2.c.get(i2);
            ActivityC0868wf activityC0868wfW2 = W();
            final EditText editText = new EditText(activityC0868wfW2);
            editText.setText(g3.c);
            float f2 = m().getDisplayMetrics().density;
            LinearLayout linearLayout = new LinearLayout(activityC0868wfW2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            int i8 = (int) (20.0f * f2);
            layoutParams.setMargins(i8, 0, i8, 0);
            linearLayout.addView(editText, layoutParams);
            int i9 = (int) (16.0f * f2);
            int i10 = (int) (f2 * 8.0f);
            editText.setPadding(i10, i9, i10, i9);
            d.a aVar2 = new d.a(activityC0868wfW2);
            aVar2.h(2131820638);
            aVar2.i(linearLayout);
            aVar2.f(R.string.ok, new DialogInterface.OnClickListener() { // from class: d3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    C0211e3 c0211e3 = this.b;
                    c0211e3.getClass();
                    String strTrim = editText.getText().toString().trim();
                    if (strTrim.equals("")) {
                        Toast.makeText(c0211e3.g(), 2131820732, 0).show();
                        return;
                    }
                    G2 g4 = g3;
                    g4.c = strTrim;
                    W2 w2 = c0211e3.j0;
                    w2.getClass();
                    new B9(new T2(w2, g4, 2)).n(Wr.c).j(w2.g);
                }
            });
            aVar2.d(R.string.cancel, null);
            aVar2.j();
        } else if (itemId == 2131296325) {
            X9.d(W(), g2.c, g2.b(), true, null);
        } else if (itemId == 2131296323) {
            int i11 = g2.a;
            C0763ti c0763ti = new C0763ti();
            Bundle bundle = new Bundle();
            bundle.putInt("InstallerDialog.id", i11);
            c0763ti.c0(bundle);
            c0763ti.d0 = false;
            Dialog dialog = c0763ti.i0;
            if (dialog != null) {
                dialog.setCancelable(false);
            }
            c0763ti.h0(l(), "installer");
        } else {
            if (itemId != 2131296321) {
                return false;
            }
            d.a aVar3 = new d.a(W());
            aVar3.h(R.string.dialog_alert_title);
            aVar3.c(2131820825);
            aVar3.f(R.string.ok, new DialogInterfaceOnClickListenerC0105b3(this, i, g2));
            aVar3.d(R.string.cancel, null);
            aVar3.j();
        }
        return true;
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void v(Bundle bundle) {
        super.v(bundle);
        Bundle bundleX = X();
        this.h0 = (Uri) bundleX.getParcelable("appUri");
        bundleX.remove("appUri");
        ActivityC0868wf activityC0868wfW = W();
        this.i0 = activityC0868wfW.getSharedPreferences(e.b(activityC0868wfW), 0);
        W2 w2 = ((L2) new Rx(W()).a(L2.class)).e;
        this.j0 = w2;
        w2.e.e(this, new R2(2, this));
        W2 w3 = this.j0;
        w3.d.e(this, new C0062a3(this));
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void w(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(2131623940, menu);
        C0948yn c0948yn = new C0948yn(new J1(this, 1, (SearchView) menu.findItem(2131296364).getActionView()));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Sr sr = Wr.b;
        C0840vn.b("unit is null", timeUnit);
        C0840vn.b("scheduler is null", sr);
        An an = new An(new Cn(new C0984zn(c0948yn, timeUnit, sr), new P5(5)));
        Kg kgA = C0603p1.a();
        int i = Me.a;
        C0840vn.c(i, "bufferSize");
        Dn dn = new Dn(an, kgA, i);
        C0692rj c0692rj = new C0692rj(new C0062a3(this));
        dn.k(c0692rj);
        this.k0 = c0692rj;
    }

    @Override // defpackage.Mj, defpackage.ComponentCallbacksC0760tf
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(2131492924, viewGroup, false);
        int i = R.id.empty;
        if (((TextView) Vi.f(R.id.empty, viewInflate)) != null) {
            i = 2131296542;
            FloatingActionButton floatingActionButton = (FloatingActionButton) Vi.f(2131296542, viewInflate);
            if (floatingActionButton != null) {
                i = R.id.list;
                if (((ListView) Vi.f(R.id.list, viewInflate)) != null) {
                    FrameLayout frameLayout = (FrameLayout) viewInflate;
                    this.l0 = new C0904xf(frameLayout, floatingActionButton);
                    return frameLayout;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void y() {
        C0692rj c0692rj = this.k0;
        if (c0692rj != null) {
            EnumC0973zc.a(c0692rj);
        }
        this.F = true;
    }

    @Override // defpackage.Mj, defpackage.ComponentCallbacksC0760tf
    public final void z() {
        super.z();
        this.l0 = null;
    }
}
