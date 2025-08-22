package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import g6.V;
import io.sentry.android.replay.capture.f;
import p2.i;
import p2.p;
import v2.C1790e;
import v2.C1793h;
import z2.C1907a;

public class JobInfoSchedulerService extends JobService {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f13168a = 0;

    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i6 = jobParameters.getExtras().getInt("priority");
        int i9 = jobParameters.getExtras().getInt("attemptNumber");
        p.b(getApplicationContext());
        V a3 = i.a();
        a3.c0(string);
        a3.f16484d = C1907a.b(i6);
        if (string2 != null) {
            a3.f16483c = Base64.decode(string2, 0);
        }
        C1793h hVar = p.a().f22180d;
        i K9 = a3.K();
        f fVar = new f(this, jobParameters, 18);
        hVar.getClass();
        hVar.f23652e.execute(new C1790e(hVar, K9, i9, fVar));
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
