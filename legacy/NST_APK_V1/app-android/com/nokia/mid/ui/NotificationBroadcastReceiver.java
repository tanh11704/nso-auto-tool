package com.nokia.mid.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class NotificationBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("id", 0);
        int intExtra2 = intent.getIntExtra("event", 0);
        SoftNotificationImpl softNotificationImpl = SoftNotificationImpl.instanceMap.get(Integer.valueOf(intExtra));
        if (softNotificationImpl != null) {
            softNotificationImpl.notificationCallback(intExtra2);
            if (intExtra2 == 2) {
                try {
                    softNotificationImpl.remove();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
