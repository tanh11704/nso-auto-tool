package com.sun.midp.midlet;

import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Scheduler {
    private static Scheduler instance;

    public static Scheduler getScheduler() {
        if (instance == null) {
            instance = new Scheduler();
        }
        return instance;
    }

    public MIDlet getActiveMIDlet() {
        return null;
    }
}
