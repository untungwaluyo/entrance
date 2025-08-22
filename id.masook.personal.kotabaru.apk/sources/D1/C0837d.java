package d1;

import M0.a;
import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.k;

/* renamed from: d1.d  reason: case insensitive filesystem */
public final class C0837d extends a {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f15598c = 1;

    /* renamed from: d  reason: collision with root package name */
    public final Context f15599d;

    public C0837d(Context context, int i6, int i9) {
        super(i6, i9);
        this.f15599d = context;
    }

    public final void a(S0.a aVar) {
        Context context = this.f15599d;
        int i6 = this.f15598c;
        k.f(aVar, "db");
        switch (i6) {
            case 0:
                if (this.f3902b >= 10) {
                    aVar.a0(new Object[]{"reschedule_needed", 1});
                    return;
                }
                context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                return;
            default:
                aVar.K("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = 0;
                    long j5 = sharedPreferences.getLong("last_cancel_all_time_ms", 0);
                    if (sharedPreferences.getBoolean("reschedule_needed", false)) {
                        j = 1;
                    }
                    aVar.I();
                    try {
                        aVar.a0(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j5)});
                        aVar.a0(new Object[]{"reschedule_needed", Long.valueOf(j)});
                        sharedPreferences.edit().clear().apply();
                        aVar.b0();
                    } finally {
                        aVar.H();
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i9 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i10 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    aVar.I();
                    try {
                        aVar.a0(new Object[]{"next_job_scheduler_id", Integer.valueOf(i9)});
                        aVar.a0(new Object[]{"next_alarm_manager_id", Integer.valueOf(i10)});
                        sharedPreferences2.edit().clear().apply();
                        aVar.b0();
                        return;
                    } finally {
                        aVar.H();
                    }
                } else {
                    return;
                }
        }
    }

    public C0837d(Context context) {
        super(9, 10);
        this.f15599d = context;
    }
}
