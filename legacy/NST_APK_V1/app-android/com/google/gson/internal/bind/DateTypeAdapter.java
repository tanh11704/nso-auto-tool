package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class DateTypeAdapter extends TypeAdapter<Date> {
    public static final Lw b = new Lw() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // defpackage.Lw
        public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };
    public final ArrayList a;

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (Li.a >= 9) {
            arrayList.add(C0509mf.u(2, 2));
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final Date read(C0227ej c0227ej) {
        Date dateB;
        if (c0227ej.W() == 9) {
            c0227ej.S();
            return null;
        }
        String strU = c0227ej.U();
        synchronized (this.a) {
            try {
                Iterator it = this.a.iterator();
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
        return dateB;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(C0370ij c0370ij, Date date) throws IOException {
        String str;
        Date date2 = date;
        if (date2 == null) {
            c0370ij.E();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.a.get(0);
        synchronized (this.a) {
            str = dateFormat.format(date2);
        }
        c0370ij.N(str);
    }
}
