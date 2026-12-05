package defpackage;

import android.app.Person;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: yo, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Person.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0949yo {
    public final CharSequence a;
    public final IconCompat b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;

    /* JADX INFO: renamed from: yo$a */
    /* JADX INFO: compiled from: Person.java */
    public static class a {
        public static C0949yo a(Person person) {
            IconCompat iconCompat;
            b bVar = new b();
            bVar.a = person.getName();
            IconCompat iconCompatB = null;
            if (person.getIcon() != null) {
                Icon icon = person.getIcon();
                PorterDuff.Mode mode = IconCompat.k;
                icon.getClass();
                int iC = IconCompat.a.c(icon);
                if (iC != 2) {
                    if (iC == 4) {
                        Uri uriD = IconCompat.a.d(icon);
                        uriD.getClass();
                        String string = uriD.toString();
                        string.getClass();
                        iconCompat = new IconCompat(4);
                        iconCompat.b = string;
                    } else if (iC != 6) {
                        iconCompatB = new IconCompat(-1);
                        iconCompatB.b = icon;
                    } else {
                        Uri uriD2 = IconCompat.a.d(icon);
                        uriD2.getClass();
                        String string2 = uriD2.toString();
                        string2.getClass();
                        iconCompat = new IconCompat(6);
                        iconCompat.b = string2;
                    }
                    iconCompatB = iconCompat;
                } else {
                    iconCompatB = IconCompat.b(null, IconCompat.a.b(icon), IconCompat.a.a(icon));
                }
            }
            bVar.b = iconCompatB;
            bVar.c = person.getUri();
            bVar.d = person.getKey();
            bVar.e = person.isBot();
            bVar.f = person.isImportant();
            return new C0949yo(bVar);
        }

        public static Person b(C0949yo c0949yo) {
            Person.Builder name = new Person.Builder().setName(c0949yo.a);
            IconCompat iconCompat = c0949yo.b;
            return name.setIcon(iconCompat != null ? iconCompat.f(null) : null).setUri(c0949yo.c).setKey(c0949yo.d).setBot(c0949yo.e).setImportant(c0949yo.f).build();
        }
    }

    /* JADX INFO: renamed from: yo$b */
    /* JADX INFO: compiled from: Person.java */
    public static class b {
        public CharSequence a;
        public IconCompat b;
        public String c;
        public String d;
        public boolean e;
        public boolean f;
    }

    public C0949yo(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
    }
}
