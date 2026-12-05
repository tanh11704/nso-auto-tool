package com.siemens.mp.media;

import com.siemens.mp.media.protocol.DataSource;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Manager {
    public static Player createPlayer(String str) throws MediaException {
        throw new MediaException("Not implemented");
    }

    public static String[] getSupportedContentTypes(String str) {
        return new String[0];
    }

    public static String[] getSupportedProtocols(String str) {
        return new String[0];
    }

    public static Player createPlayer(InputStream inputStream, String str) throws MediaException {
        throw new MediaException("Content not supported");
    }

    public static Player createPlayer(DataSource dataSource) throws MediaException {
        throw new MediaException("Not implemented");
    }

    public static void playTone(int i, int i2, int i3) {
    }
}
