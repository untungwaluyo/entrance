package b3;

import I2.D;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.Build;
import android.os.PersistableBundle;
import android.support.v4.media.session.h;

public final class V0 extends J {

    /* renamed from: d  reason: collision with root package name */
    public JobScheduler f8398d;

    public final boolean p() {
        return true;
    }

    public final void q(long j) {
        String str;
        n();
        m();
        JobScheduler jobScheduler = this.f8398d;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (jobScheduler == null || jobScheduler.getPendingJob("measurement-client".concat(String.valueOf(s0Var.f8732a.getPackageName())).hashCode()) == null) {
            int r7 = r();
            if (r7 == 2) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.f8428o.b(Long.valueOf(j), "[sgtm] Scheduling Scion upload, millis");
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
                JobInfo build = new JobInfo.Builder("measurement-client".concat(String.valueOf(s0Var.f8732a.getPackageName())).hashCode(), new ComponentName(s0Var.f8732a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build();
                JobScheduler jobScheduler2 = this.f8398d;
                D.g(jobScheduler2);
                int schedule = jobScheduler2.schedule(build);
                Y y9 = s0Var.f8737f;
                C0389s0.l(y9);
                if (schedule == 1) {
                    str = "SUCCESS";
                } else {
                    str = "FAILURE";
                }
                y9.f8428o.b(str, "[sgtm] Scion upload job scheduled with result");
                return;
            }
            Y y10 = s0Var.f8737f;
            C0389s0.l(y10);
            y10.f8428o.b(h.A(r7), "[sgtm] Not eligible for Scion upload");
            return;
        }
        Y y11 = s0Var.f8737f;
        C0389s0.l(y11);
        y11.f8428o.a("[sgtm] There's an existing pending job, skip this schedule.");
    }

    public final int r() {
        boolean z9;
        n();
        m();
        if (this.f8398d == null) {
            return 7;
        }
        C0389s0 s0Var = (C0389s0) this.f2148b;
        Boolean y8 = s0Var.f8735d.y("google_analytics_sgtm_upload_enabled");
        if (y8 == null) {
            z9 = false;
        } else {
            z9 = y8.booleanValue();
        }
        if (!z9) {
            return 8;
        }
        if (s0Var.q().f8306k < 119000) {
            return 6;
        }
        if (!P1.G(s0Var.f8732a, "com.google.android.gms.measurement.AppMeasurementJobService")) {
            return 3;
        }
        if (Build.VERSION.SDK_INT < 24) {
            return 4;
        }
        if (!s0Var.o().t()) {
            return 5;
        }
        return 2;
    }
}
