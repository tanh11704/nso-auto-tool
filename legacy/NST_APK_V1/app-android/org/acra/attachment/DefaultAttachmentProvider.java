package org.acra.attachment;

import android.content.Context;
import android.net.Uri;
import defpackage.Bi;
import defpackage.C0101b;
import defpackage.Ja;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DefaultAttachmentProvider.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class DefaultAttachmentProvider {
    public List<Uri> getAttachments(Context context, Ja ja) {
        Uri uri;
        Bi.e("context", context);
        Bi.e("configuration", ja);
        ArrayList arrayList = new ArrayList();
        for (String str : ja.v) {
            try {
                uri = Uri.parse(str);
            } catch (Exception e) {
                C0101b.c.n(C0101b.b, "Failed to parse Uri " + str, e);
                uri = null;
            }
            if (uri != null) {
                arrayList.add(uri);
            }
        }
        return arrayList;
    }
}
