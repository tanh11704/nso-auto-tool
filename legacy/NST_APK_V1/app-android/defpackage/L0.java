package defpackage;

import android.content.Context;
import android.content.Intent;
import ru.playsoftware.j2meloader.filepicker.FilteredFilePickerActivity;

/* JADX INFO: compiled from: ActivityResultContracts.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class L0 extends K0 {
    public final /* synthetic */ int a;

    @Override // defpackage.K0
    public final Intent a(Context context, Object obj) {
        switch (this.a) {
            case 0:
                String[] strArr = (String[]) obj;
                Bi.e("context", context);
                Bi.e("input", strArr);
                Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).setType("*/*");
                Bi.d("Intent(Intent.ACTION_OPE…          .setType(\"*/*\")", type);
                return type;
            case 1:
                Intent intent = (Intent) obj;
                Bi.e("context", context);
                Bi.e("input", intent);
                return intent;
            default:
                Intent intent2 = new Intent(context, (Class<?>) FilteredFilePickerActivity.class);
                intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
                intent2.putExtra("nononsense.intent.SINGLE_CLICK", true);
                intent2.putExtra("nononsense.intent.ALLOW_CREATE_DIR", false);
                intent2.putExtra("nononsense.intent.MODE", 0);
                intent2.putExtra("nononsense.intent.START_PATH", (String) obj);
                return intent2;
        }
    }

    @Override // defpackage.K0
    public K0.a b(Context context, Object obj) {
        switch (this.a) {
            case 0:
                Bi.e("context", context);
                Bi.e("input", (String[]) obj);
                return null;
            default:
                return super.b(context, obj);
        }
    }

    @Override // defpackage.K0
    public final Object c(Intent intent, int i) {
        switch (this.a) {
            case 0:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 1:
                return new I0(intent, i);
            default:
                if (i != -1 || intent == null) {
                    return null;
                }
                return intent.getData();
        }
    }
}
