package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: nx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UseCaseConfigFactory.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface InterfaceC0563nx {
    public static final a a = new a();

    /* JADX INFO: renamed from: nx$a */
    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    public class a implements InterfaceC0563nx {
        @Override // defpackage.InterfaceC0563nx
        public final W9 a(b bVar, int i) {
            return null;
        }
    }

    /* JADX INFO: renamed from: nx$b */
    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    public enum b {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE,
        STREAM_SHARING,
        METERING_REPEATING
    }

    /* JADX INFO: renamed from: nx$c */
    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    public interface c {
        C0428k6 a(Context context);
    }

    W9 a(b bVar, int i);
}
