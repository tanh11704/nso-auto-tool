package defpackage;

import android.content.Context;
import android.media.CamcorderProfile;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: f6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0250f6 implements InterfaceC0215e7 {
    public final HashMap a;
    public final InterfaceC0750t5 b;

    /* JADX INFO: renamed from: f6$a */
    /* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
    public class a implements InterfaceC0750t5 {
        @Override // defpackage.InterfaceC0750t5
        public final CamcorderProfile a(int i, int i2) {
            return CamcorderProfile.get(i, i2);
        }

        @Override // defpackage.InterfaceC0750t5
        public final boolean b(int i, int i2) {
            return CamcorderProfile.hasProfile(i, i2);
        }
    }

    public C0250f6(Context context, Object obj, Set<String> set) {
        a aVar = new a();
        this.a = new HashMap();
        this.b = aVar;
        C0645q7 c0645q7A = obj instanceof C0645q7 ? (C0645q7) obj : C0645q7.a(context, Dk.a());
        context.getClass();
        for (String str : set) {
            this.a.put(str, new C0739su(context, str, c0645q7A, this.b));
        }
    }
}
