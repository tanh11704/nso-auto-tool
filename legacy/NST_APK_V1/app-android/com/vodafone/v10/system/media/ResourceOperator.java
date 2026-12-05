package com.vodafone.v10.system.media;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ResourceOperator {
    int getIndexOfResource(int i);

    int getResourceCount();

    int getResourceID(int i);

    String getResourceName(int i);

    String[] getResourceNames();

    int getResourceType();

    void setResource(MediaPlayer mediaPlayer, int i);

    void setResourceByID(MediaPlayer mediaPlayer, int i);

    void setResourceByTitle(MediaPlayer mediaPlayer, String str);
}
