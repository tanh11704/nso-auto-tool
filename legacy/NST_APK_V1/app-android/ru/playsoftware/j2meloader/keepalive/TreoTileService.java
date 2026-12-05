package ru.playsoftware.j2meloader.keepalive;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import defpackage.Fw;
import defpackage.Yt;
import javax.microedition.pim.RepeatRule;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class TreoTileService extends TileService {
    public final void a() {
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            return;
        }
        boolean zC = Fw.b().c();
        qsTile.setState(zC ? 2 : 1);
        if (zC && Build.VERSION.SDK_INT >= 29) {
            qsTile.setSubtitle(Yt.e(Fw.b().b));
        }
        qsTile.updateTile();
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        super.onClick();
        if (Fw.b().c()) {
            Intent action = new Intent(this, (Class<?>) TreoOnlineService.class).setAction("ru.playsoftware.j2meloader.treo.CYCLE_MODE");
            if (Build.VERSION.SDK_INT >= 26) {
                startForegroundService(action);
            } else {
                startService(action);
            }
            a();
            return;
        }
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launchIntentForPackage == null) {
            return;
        }
        launchIntentForPackage.addFlags(RepeatRule.DECEMBER);
        if (Build.VERSION.SDK_INT >= 34) {
            startActivityAndCollapse(PendingIntent.getActivity(this, 0, launchIntentForPackage, 201326592));
        } else {
            startActivityAndCollapse(launchIntentForPackage);
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        super.onStartListening();
        a();
    }
}
