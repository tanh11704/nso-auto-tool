package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: CaptureCallbackConverter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class V7 {
    public static void a(AbstractC0572o6 abstractC0572o6, ArrayList arrayList) {
        if (abstractC0572o6 instanceof C0608p6) {
            ((C0608p6) abstractC0572o6).getClass();
            throw null;
        }
        if (abstractC0572o6 instanceof U7) {
            arrayList.add(((U7) abstractC0572o6).a);
        } else {
            arrayList.add(new T7(abstractC0572o6));
        }
    }
}
