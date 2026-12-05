package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.C0078aj;
import defpackage.C0227ej;
import defpackage.C0370ij;
import defpackage.Lw;
import defpackage.P5;
import java.io.IOException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
final class SqlDateTypeAdapter extends TypeAdapter<Date> {
    public static final Lw b = new Lw() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // defpackage.Lw
        public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Date.class) {
                return new SqlDateTypeAdapter(0);
            }
            return null;
        }
    };
    public final SimpleDateFormat a;

    public /* synthetic */ SqlDateTypeAdapter(int i) {
        this();
    }

    @Override // com.google.gson.TypeAdapter
    public final Date read(C0227ej c0227ej) {
        java.util.Date date;
        if (c0227ej.W() == 9) {
            c0227ej.S();
            return null;
        }
        String strU = c0227ej.U();
        try {
            synchronized (this) {
                date = this.a.parse(strU);
            }
            return new Date(date.getTime());
        } catch (ParseException e) {
            StringBuilder sbN = P5.n("Failed parsing '", strU, "' as SQL Date; at path ");
            sbN.append(c0227ej.G());
            throw new C0078aj(sbN.toString(), e);
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(C0370ij c0370ij, Date date) throws IOException {
        String str;
        Date date2 = date;
        if (date2 == null) {
            c0370ij.E();
            return;
        }
        synchronized (this) {
            str = this.a.format((java.util.Date) date2);
        }
        c0370ij.N(str);
    }

    private SqlDateTypeAdapter() {
        this.a = new SimpleDateFormat("MMM d, yyyy");
    }
}
