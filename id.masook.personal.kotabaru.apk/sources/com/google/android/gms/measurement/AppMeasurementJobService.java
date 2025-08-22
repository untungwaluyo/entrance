package com.google.android.gms.measurement;

import E2.j;
import F3.e;
import I2.D;
import L8.h;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Bundle;
import b3.C0367k1;
import b3.C0385q1;
import b3.K1;
import b3.Y;
import com.google.android.gms.internal.measurement.C0573l0;
import java.util.Objects;

public final class AppMeasurementJobService extends JobService implements C0385q1 {

    /* renamed from: a  reason: collision with root package name */
    public h f13755a;

    public final boolean a(int i6) {
        throw new UnsupportedOperationException();
    }

    public final void b(Intent intent) {
    }

    public final void c(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final h d() {
        if (this.f13755a == null) {
            this.f13755a = new h((Object) this, 24);
        }
        return this.f13755a;
    }

    public final void onCreate() {
        super.onCreate();
        ((Service) d().f3856b).getClass().getSimpleName().concat(" is starting up.");
    }

    public final void onDestroy() {
        ((Service) d().f3856b).getClass().getSimpleName().concat(" is shutting down.");
        super.onDestroy();
    }

    public final void onRebind(Intent intent) {
        d();
        if (intent != null) {
            "onRebind called. action: ".concat(String.valueOf(intent.getAction()));
        }
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        h d9 = d();
        d9.getClass();
        String string = jobParameters.getExtras().getString("action");
        "onStartJob received action: ".concat(String.valueOf(string));
        boolean equals = Objects.equals(string, "com.google.android.gms.measurement.UPLOAD");
        Service service = (Service) d9.f3856b;
        if (equals) {
            D.g(string);
            K1 B9 = K1.B(service);
            Y a3 = B9.a();
            e eVar = B9.f8246l.f8734c;
            a3.f8428o.b(string, "Local AppMeasurementJobService called. action");
            B9.c().v(new C0367k1(d9, B9, (Runnable) new j(d9, a3, jobParameters, 10)));
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        D.g(string);
        C0573l0 c9 = C0573l0.c(service, (Bundle) null);
        C0367k1 k1Var = new C0367k1(3, d9, jobParameters, false);
        c9.getClass();
        c9.a(new com.google.android.gms.internal.measurement.Y(c9, k1Var, 1));
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    public final boolean onUnbind(Intent intent) {
        d();
        if (intent == null) {
            return true;
        }
        "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction()));
        return true;
    }
}
