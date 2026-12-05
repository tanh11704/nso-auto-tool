package org.acra.sender;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Bundle;
import android.os.PersistableBundle;
import defpackage.Bi;
import defpackage.C0509mf;
import defpackage.C0698rp;
import defpackage.Ja;
import defpackage.RunnableC0785u4;

/* JADX INFO: compiled from: JobSenderService.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class JobSenderService extends JobService {
    public static void a(JobSenderService jobSenderService, Ja ja, PersistableBundle persistableBundle, JobParameters jobParameters) {
        Bi.e("this$0", jobSenderService);
        Bi.e("$params", jobParameters);
        new C0698rp(jobSenderService, ja).c(false, new Bundle(persistableBundle));
        jobSenderService.jobFinished(jobParameters, false);
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        Bi.e("params", jobParameters);
        PersistableBundle extras = jobParameters.getExtras();
        Bi.d("params.extras", extras);
        Ja ja = (Ja) C0509mf.q(extras.getString("acraConfig"));
        if (ja == null) {
            return true;
        }
        new Thread(new RunnableC0785u4(this, ja, extras, jobParameters, 4)).start();
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        Bi.e("params", jobParameters);
        return true;
    }
}
