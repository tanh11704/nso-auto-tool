package javax.microedition.shell;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class SessionProbe extends BroadcastReceiver {
    public static final String ACTION = "ru.playsoftware.j2meloader.PROBE_SESSION";
    public static final String EXTRA_NAME = "probe_session_name";
    public static final String EXTRA_PATH = "probe_session_path";
    public static final int RESULT_ALIVE = 1;
    public static final int RESULT_NO_ANSWER = 0;
    public static final int RESULT_NO_SESSION = 2;
    private static SessionProbe registered;

    private SessionProbe() {
    }

    public static synchronized void register(Context context) {
        if (registered != null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        SessionProbe sessionProbe = new SessionProbe();
        IntentFilter intentFilter = new IntentFilter(ACTION);
        if (Build.VERSION.SDK_INT >= 33) {
            applicationContext.registerReceiver(sessionProbe, intentFilter, 4);
        } else {
            applicationContext.registerReceiver(sessionProbe, intentFilter);
        }
        registered = sessionProbe;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        SlotSession slotSessionFindRestorableSession = MicroActivity.findRestorableSession();
        if (slotSessionFindRestorableSession == null) {
            setResultCode(2);
            return;
        }
        Bundle resultExtras = getResultExtras(true);
        resultExtras.putString(EXTRA_PATH, slotSessionFindRestorableSession.getAppPath());
        resultExtras.putString(EXTRA_NAME, slotSessionFindRestorableSession.getAppName());
        setResult(1, null, resultExtras);
    }
}
