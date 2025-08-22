package b3;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.google.android.gms.internal.measurement.E;

public final class A1 extends F1 {

    /* renamed from: e  reason: collision with root package name */
    public final AlarmManager f8002e = ((AlarmManager) ((C0389s0) this.f2148b).f8732a.getSystemService("alarm"));

    /* renamed from: f  reason: collision with root package name */
    public t1 f8003f;

    /* renamed from: g  reason: collision with root package name */
    public Integer f8004g;

    public A1(K1 k12) {
        super(k12);
    }

    public final void p() {
        AlarmManager alarmManager = this.f8002e;
        if (alarmManager != null) {
            alarmManager.cancel(u());
        }
        if (Build.VERSION.SDK_INT >= 24) {
            s();
        }
    }

    public final void q() {
        n();
        Y y8 = ((C0389s0) this.f2148b).f8737f;
        C0389s0.l(y8);
        y8.f8428o.a("Unscheduling upload");
        AlarmManager alarmManager = this.f8002e;
        if (alarmManager != null) {
            alarmManager.cancel(u());
        }
        r().c();
        if (Build.VERSION.SDK_INT >= 24) {
            s();
        }
    }

    public final C0380p r() {
        if (this.f8003f == null) {
            this.f8003f = new t1(this, (A0) this.f8030c.f8246l);
        }
        return this.f8003f;
    }

    public final void s() {
        JobScheduler jobScheduler = (JobScheduler) ((C0389s0) this.f2148b).f8732a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(t());
        }
    }

    public final int t() {
        if (this.f8004g == null) {
            this.f8004g = Integer.valueOf("measurement".concat(String.valueOf(((C0389s0) this.f2148b).f8732a.getPackageName())).hashCode());
        }
        return this.f8004g.intValue();
    }

    public final PendingIntent u() {
        Context context = ((C0389s0) this.f2148b).f8732a;
        return PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), E.f13222a);
    }
}
