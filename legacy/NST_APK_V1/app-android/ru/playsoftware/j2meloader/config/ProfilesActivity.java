package ru.playsoftware.j2meloader.config;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import defpackage.AbstractC0709s0;
import defpackage.ActivityC0642q4;
import defpackage.Be;
import defpackage.Ip;
import defpackage.K0;
import defpackage.Kp;
import defpackage.Lp;
import defpackage.N0;
import defpackage.S2;
import defpackage.X9;
import defpackage.Yt;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ProfilesActivity extends ActivityC0642q4 implements b.a, AdapterView.OnItemClickListener {
    public static final /* synthetic */ int e = 0;
    public Kp b;
    public SharedPreferences c;
    public final N0<String> d = registerForActivityResult(new a(), new S2(19, this));

    public class a extends K0<String, String> {
        public a() {
        }

        @Override // defpackage.K0
        public final Intent a(Context context, String str) {
            return new Intent("config.edit.profile", Uri.parse(str), ProfilesActivity.this.getApplicationContext(), ConfigActivity.class);
        }

        @Override // defpackage.K0
        public final Object c(Intent intent, int i) {
            if (i != -1 || intent == null) {
                return null;
            }
            return intent.getDataString();
        }
    }

    @Override // ru.playsoftware.j2meloader.config.b.a
    public final void a(int i, String str) {
        if (i == -1) {
            this.d.a(str);
            return;
        }
        Ip ip = this.b.b.get(i);
        ip.getClass();
        File file = new File(X9.e, ip.b);
        File file2 = new File(X9.e, str);
        ip.b = str;
        file.renameTo(file2);
        this.b.notifyDataSetChanged();
        if (this.b.d == ip) {
            this.c.edit().putString("default_profile", str).apply();
        }
    }

    @Override // android.app.Activity
    public final boolean onContextItemSelected(MenuItem menuItem) {
        int i = ((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position;
        Ip ip = this.b.b.get(i);
        int itemId = menuItem.getItemId();
        if (itemId == 2131296320) {
            this.c.edit().putString("default_profile", ip.b).apply();
            Kp kp = this.b;
            kp.d = ip;
            kp.notifyDataSetChanged();
            return true;
        }
        if (itemId == 2131296322) {
            startActivity(new Intent("config.edit.profile", Uri.parse(ip.b), getApplicationContext(), ConfigActivity.class));
            return true;
        }
        if (itemId == 2131296324) {
            b.i0(getString(2131820730), i, ip.b).h0(getSupportFragmentManager(), "alert_rename_profile");
        } else if (itemId == 2131296321) {
            ip.getClass();
            Be.d(new File(X9.e, ip.b));
            Kp kp2 = this.b;
            kp2.b.remove(i);
            kp2.notifyDataSetChanged();
        }
        return super.onContextItemSelected(menuItem);
    }

    @Override // defpackage.ActivityC0642q4, defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131492897);
        AbstractC0709s0 supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.n(true);
        }
        setTitle(2131821000);
        this.c = getSharedPreferences(androidx.preference.e.b(this), 0);
        ArrayList<Ip> arrayListA = Lp.a();
        ListView listView = (ListView) findViewById(2131296616);
        listView.setEmptyView((TextView) findViewById(2131296513));
        registerForContextMenu(listView);
        Kp kp = new Kp(getLayoutInflater(), arrayListA);
        this.b = kp;
        listView.setAdapter((ListAdapter) kp);
        String string = this.c.getString("default_profile", null);
        if (string != null) {
            for (int size = arrayListA.size() - 1; size >= 0; size--) {
                Ip ip = arrayListA.get(size);
                if (ip.b.equals(string)) {
                    Kp kp2 = this.b;
                    kp2.d = ip;
                    kp2.notifyDataSetChanged();
                    break;
                }
            }
        }
        listView.setOnItemClickListener(this);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        getMenuInflater().inflate(2131623943, contextMenu);
        Kp kp = this.b;
        Ip ip = kp.b.get(((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position);
        ip.getClass();
        if (new File(X9.e, Yt.d(new StringBuilder(), ip.b, "/config.json")).exists() || ip.a()) {
            return;
        }
        contextMenu.findItem(2131296320).setVisible(false);
        contextMenu.findItem(2131296322).setVisible(false);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(2131623936, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        adapterView.showContextMenuForChild(view);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            finish();
            return true;
        }
        if (itemId != 2131296374) {
            return super.onOptionsItemSelected(menuItem);
        }
        b.i0(getString(2131820729), -1, null).h0(getSupportFragmentManager(), "alert_create_profile");
        return true;
    }
}
