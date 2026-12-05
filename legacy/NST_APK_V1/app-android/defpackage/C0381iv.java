package defpackage;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: renamed from: iv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TagBundle.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0381iv {
    public static final C0381iv b = new C0381iv(new ArrayMap());
    public final Map<String, Object> a;

    public C0381iv(Map<String, Object> map) {
        this.a = map;
    }

    public static C0381iv a(C0381iv c0381iv) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : c0381iv.a.keySet()) {
            arrayMap.put(str, c0381iv.a.get(str));
        }
        return new C0381iv(arrayMap);
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
