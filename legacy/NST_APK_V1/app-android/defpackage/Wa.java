package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import org.acra.interaction.DialogInteraction;
import org.json.JSONException;

/* JADX INFO: compiled from: CrashReportDialogHelper.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Wa {
    public final Context a;
    public final File b;
    public final Ja c;
    public final C0168cv d;

    /* JADX INFO: compiled from: CrashReportDialogHelper.kt */
    public static final class a extends AbstractC0657qj implements Sf<Ua> {
        public a() {
            super(0);
        }

        @Override // defpackage.Sf
        public final Ua c() throws IOException {
            try {
                File file = Wa.this.b;
                Bi.e("file", file);
                return new Ua(C0505mb.I(file));
            } catch (JSONException e) {
                throw new IOException(e);
            }
        }
    }

    public Wa(Context context, Intent intent) {
        Bi.e("context", context);
        this.a = context;
        Serializable serializableExtra = intent.getSerializableExtra(DialogInteraction.EXTRA_REPORT_CONFIG);
        Serializable serializableExtra2 = intent.getSerializableExtra(DialogInteraction.EXTRA_REPORT_FILE);
        if ((serializableExtra instanceof Ja) && (serializableExtra2 instanceof File)) {
            this.c = (Ja) serializableExtra;
            this.b = (File) serializableExtra2;
            this.d = new C0168cv(new a());
            return;
        }
        C0548ni c0548ni = C0101b.c;
        String str = C0101b.b;
        String strConcat = "Illegal or incomplete call of ".concat(Wa.class.getSimpleName());
        c0548ni.getClass();
        Bi.e("tag", str);
        Bi.e("msg", strConcat);
        Log.e(str, strConcat);
        throw new IllegalArgumentException();
    }
}
