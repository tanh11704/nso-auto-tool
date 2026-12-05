package com.arthenica.mobileffmpeg.util;

import android.os.AsyncTask;
import com.arthenica.mobileffmpeg.Config;
import com.arthenica.mobileffmpeg.FFprobe;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AsyncSingleFFprobeExecuteTask extends AsyncTask<String, Integer, Integer> {
    private final String command;
    private final SingleExecuteCallback singleExecuteCallback;

    public AsyncSingleFFprobeExecuteTask(String str, SingleExecuteCallback singleExecuteCallback) {
        this.command = str;
        this.singleExecuteCallback = singleExecuteCallback;
    }

    @Override // android.os.AsyncTask
    public Integer doInBackground(String... strArr) {
        return Integer.valueOf(FFprobe.execute(this.command));
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Integer num) {
        SingleExecuteCallback singleExecuteCallback = this.singleExecuteCallback;
        if (singleExecuteCallback != null) {
            singleExecuteCallback.apply(num.intValue(), Config.getLastCommandOutput());
        }
    }
}
