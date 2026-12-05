package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import ru.playsoftware.j2meloader.filepicker.FilteredFilePickerActivity;

/* JADX INFO: compiled from: ActivityResultContracts.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class M0 extends K0 {
    public final /* synthetic */ int a;

    public /* synthetic */ M0(int i) {
        this.a = i;
    }

    @Override // defpackage.K0
    public final Intent a(Context context, Object obj) {
        switch (this.a) {
            case 0:
                String[] strArr = (String[]) obj;
                Bi.e("context", context);
                Bi.e("input", strArr);
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                Bi.d("Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)", intentPutExtra);
                return intentPutExtra;
            case 1:
                String str = (String) obj;
                Intent intent = new Intent(context, (Class<?>) FilteredFilePickerActivity.class);
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
                intent.putExtra("nononsense.intent.SINGLE_CLICK", false);
                intent.putExtra("nononsense.intent.ALLOW_CREATE_DIR", true);
                intent.putExtra("nononsense.intent.MODE", 1);
                if (str == null) {
                    str = X9.b;
                }
                intent.putExtra("nononsense.intent.START_PATH", str);
                return intent;
            default:
                Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent2.setType("*/*");
                intent2.addFlags(1);
                return intent2;
        }
    }

    @Override // defpackage.K0
    public K0.a b(Context context, Object obj) {
        switch (this.a) {
            case 0:
                String[] strArr = (String[]) obj;
                Bi.e("context", context);
                Bi.e("input", strArr);
                if (strArr.length == 0) {
                    return new K0.a(C0866wd.b);
                }
                for (String str : strArr) {
                    if (Da.a(context, str) != 0) {
                        return null;
                    }
                }
                int iX = Pk.x(strArr.length);
                if (iX < 16) {
                    iX = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iX);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new K0.a(linkedHashMap);
            default:
                return super.b(context, obj);
        }
    }

    @Override // defpackage.K0
    public final Object c(Intent intent, int i) {
        switch (this.a) {
            case 0:
                C0866wd c0866wd = C0866wd.b;
                if (i != -1 || intent == null) {
                    return c0866wd;
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return c0866wd;
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i2 : intArrayExtra) {
                    arrayList.add(Boolean.valueOf(i2 == 0));
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : stringArrayExtra) {
                    if (str != null) {
                        arrayList2.add(str);
                    }
                }
                Iterator it = arrayList2.iterator();
                Iterator it2 = arrayList.iterator();
                ArrayList arrayList3 = new ArrayList(Math.min(C0539n9.S(arrayList2), C0539n9.S(arrayList)));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList3.add(new C0590oo(it.next(), it2.next()));
                }
                return Pk.y(arrayList3);
            case 1:
                if (i != -1 || intent == null) {
                    return null;
                }
                return intent.getData();
            default:
                if (i != -1 || intent == null) {
                    return null;
                }
                return intent.getData();
        }
    }
}
