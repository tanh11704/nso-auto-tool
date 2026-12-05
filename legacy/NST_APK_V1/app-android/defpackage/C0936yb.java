package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import org.acra.sender.JobSenderService;
import org.acra.sender.LegacySenderService;

/* JADX INFO: renamed from: yb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultSenderScheduler.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0936yb implements Yr {
    public final Context a;
    public final Ja b;

    public C0936yb(Context context, Ja ja) {
        Bi.e("context", context);
        Bi.e("config", ja);
        this.a = context;
        this.b = ja;
    }

    @Override // defpackage.Yr
    public final void a() {
        Bundle bundle = new Bundle();
        Ja ja = this.b;
        Bi.e("serializable", ja);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String str = null;
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(ja);
                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                C0548ni.l(objectOutputStream, null);
                str = strEncodeToString;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0548ni.l(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        bundle.putString("acraConfig", str);
        bundle.putBoolean("onlySendSilentReports", false);
        Context context = this.a;
        C0698rp c0698rp = new C0698rp(context, ja);
        if (!c0698rp.b(false).isEmpty()) {
            if (Build.VERSION.SDK_INT >= 22) {
                Object systemService = context.getSystemService("jobscheduler");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.app.job.JobScheduler");
                }
                JobScheduler jobScheduler = (JobScheduler) systemService;
                JobInfo.Builder builder = new JobInfo.Builder(0, new ComponentName(context, (Class<?>) JobSenderService.class));
                PersistableBundle persistableBundle = new PersistableBundle();
                for (String str2 : bundle.keySet()) {
                    Object obj = bundle.get(str2);
                    if ((obj instanceof PersistableBundle) || (obj instanceof Integer) || (obj instanceof int[]) || (obj instanceof Long) || (obj instanceof long[]) || (obj instanceof Double) || (obj instanceof double[]) || (obj instanceof String) || (((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) || (obj instanceof Boolean) || (obj instanceof boolean[]))) {
                        Bi.d("key", str2);
                        if (obj == null) {
                            throw new IllegalArgumentException("Unable to determine type of null values".toString());
                        }
                        if (obj instanceof Integer) {
                            persistableBundle.putInt(str2, ((Number) obj).intValue());
                        } else if (obj instanceof int[]) {
                            persistableBundle.putIntArray(str2, (int[]) obj);
                        } else if (obj instanceof Long) {
                            persistableBundle.putLong(str2, ((Number) obj).longValue());
                        } else if (obj instanceof long[]) {
                            persistableBundle.putLongArray(str2, (long[]) obj);
                        } else if (obj instanceof Double) {
                            persistableBundle.putDouble(str2, ((Number) obj).doubleValue());
                        } else if (obj instanceof double[]) {
                            persistableBundle.putDoubleArray(str2, (double[]) obj);
                        } else if (obj instanceof String) {
                            persistableBundle.putString(str2, (String) obj);
                        } else if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                            persistableBundle.putStringArray(str2, (String[]) obj);
                        } else if (obj instanceof Boolean) {
                            persistableBundle.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof boolean[]) {
                            persistableBundle.putBooleanArray(str2, (boolean[]) obj);
                        } else {
                            if (!(obj instanceof PersistableBundle)) {
                                throw new IllegalArgumentException("Objects of type " + obj.getClass().getSimpleName() + " can not be put into a PersistableBundle");
                            }
                            persistableBundle.putAll((PersistableBundle) obj);
                        }
                    }
                }
                JobInfo.Builder extras = builder.setExtras(persistableBundle);
                Bi.d("builder", extras);
                extras.setOverrideDeadline(0L);
                jobScheduler.schedule(extras.build());
            } else {
                Intent intent = new Intent();
                intent.putExtras(bundle);
                intent.setComponent(new ComponentName(context, (Class<?>) LegacySenderService.class));
                context.startService(intent);
            }
        }
        if (!c0698rp.b(true).isEmpty()) {
            c0698rp.c(true, bundle);
        }
    }
}
