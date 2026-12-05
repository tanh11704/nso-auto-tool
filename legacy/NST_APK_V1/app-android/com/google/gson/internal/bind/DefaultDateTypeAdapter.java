package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import defpackage.C0078aj;
import defpackage.C0227ej;
import defpackage.C0368ih;
import defpackage.C0370ij;
import defpackage.C0509mf;
import defpackage.Li;
import defpackage.Lw;
import defpackage.P5;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class DefaultDateTypeAdapter<T extends Date> extends TypeAdapter<T> {
    public final a<T> a;
    public final ArrayList b;

    public DefaultDateTypeAdapter() {
        throw null;
    }

    public DefaultDateTypeAdapter(a aVar, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        aVar.getClass();
        this.a = aVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (Li.a >= 9) {
            arrayList.add(C0509mf.u(i, i2));
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final Object read(C0227ej c0227ej) {
        Date dateB;
        if (c0227ej.W() == 9) {
            c0227ej.S();
            return null;
        }
        String strU = c0227ej.U();
        synchronized (this.b) {
            try {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    try {
                        dateB = ((DateFormat) it.next()).parse(strU);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    dateB = C0368ih.b(strU, new ParsePosition(0));
                } catch (ParseException e) {
                    StringBuilder sbN = P5.n("Failed parsing '", strU, "' as Date; at path ");
                    sbN.append(c0227ej.G());
                    throw new C0078aj(sbN.toString(), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.a.b(dateB);
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(C0370ij c0370ij, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            c0370ij.E();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.b.get(0);
        synchronized (this.b) {
            str = dateFormat.format(date);
        }
        c0370ij.N(str);
    }

    public static abstract class a<T extends Date> {
        public static final C0050a b = new C0050a();
        public final Class<T> a;

        public a(Class<T> cls) {
            this.a = cls;
        }

        public final Lw a(int i, int i2) {
            DefaultDateTypeAdapter defaultDateTypeAdapter = new DefaultDateTypeAdapter(this, i, i2);
            Lw lw = TypeAdapters.a;
            return new TypeAdapters.AnonymousClass31(this.a, defaultDateTypeAdapter);
        }

        public abstract T b(Date date);

        /* JADX INFO: renamed from: com.google.gson.internal.bind.DefaultDateTypeAdapter$a$a, reason: collision with other inner class name */
        public class C0050a extends a<Date> {
            public C0050a() {
                super(Date.class);
            }

            @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.a
            public final Date b(Date date) {
                return date;
            }
        }
    }
}
