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
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
final class SqlTimeTypeAdapter extends TypeAdapter<Time> {
    public static final Lw b = new Lw() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // defpackage.Lw
        public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Time.class) {
                return new SqlTimeTypeAdapter(0);
            }
            return null;
        }
    };
    public final SimpleDateFormat a;

    public /* synthetic */ SqlTimeTypeAdapter(int i) {
        this();
    }

    @Override // com.google.gson.TypeAdapter
    public final Time read(C0227ej c0227ej) {
        Time time;
        if (c0227ej.W() == 9) {
            c0227ej.S();
            return null;
        }
        String strU = c0227ej.U();
        try {
            synchronized (this) {
                try {
                    time = new Time(this.a.parse(strU).getTime());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return time;
        } catch (ParseException e) {
            StringBuilder sbN = P5.n("Failed parsing '", strU, "' as SQL Time; at path ");
            sbN.append(c0227ej.G());
            throw new C0078aj(sbN.toString(), e);
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(C0370ij c0370ij, Time time) throws IOException {
        String str;
        Time time2 = time;
        if (time2 == null) {
            c0370ij.E();
            return;
        }
        synchronized (this) {
            str = this.a.format((Date) time2);
        }
        c0370ij.N(str);
    }

    private SqlTimeTypeAdapter() {
        this.a = new SimpleDateFormat("hh:mm:ss a");
    }
}
