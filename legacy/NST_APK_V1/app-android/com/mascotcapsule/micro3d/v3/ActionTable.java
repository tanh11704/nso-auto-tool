package com.mascotcapsule.micro3d.v3;

import android.util.Log;
import java.io.IOException;
import javax.microedition.shell.AppClassLoader;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ActionTable {
    Action[] actions;

    public ActionTable(byte[] bArr) {
        bArr.getClass();
        try {
            this.actions = Loader.loadMtraData(bArr);
        } catch (IOException e) {
            Log.e("micro3d", "Error loading data", e);
            throw new RuntimeException(e);
        }
    }

    public void checkDisposed() {
        if (this.actions == null) {
            throw new IllegalStateException("ActionTable disposed!");
        }
    }

    public final void dispose() {
        this.actions = null;
    }

    public final int getNumAction() {
        return getNumActions();
    }

    public final int getNumActions() {
        checkDisposed();
        return this.actions.length;
    }

    public final int getNumFrame(int i) {
        return getNumFrames(i);
    }

    public final int getNumFrames(int i) {
        checkDisposed();
        if (i >= 0) {
            Action[] actionArr = this.actions;
            if (i < actionArr.length) {
                return actionArr[i].keyframes << 16;
            }
        }
        throw new IllegalArgumentException();
    }

    public ActionTable(String str) throws IOException {
        str.getClass();
        byte[] resourceAsBytes = AppClassLoader.getResourceAsBytes(str);
        if (resourceAsBytes != null) {
            try {
                this.actions = Loader.loadMtraData(resourceAsBytes);
                return;
            } catch (IOException e) {
                Log.e("micro3d", "Error loading data from [" + str + "]", e);
                throw new RuntimeException(e);
            }
        }
        throw new IOException();
    }
}
