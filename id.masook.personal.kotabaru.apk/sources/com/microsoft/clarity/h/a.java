package com.microsoft.clarity.h;

import Y7.e;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import com.google.android.gms.internal.measurement.J1;
import com.microsoft.clarity.a.H;
import com.microsoft.clarity.jobs.UploadSessionJob;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.q.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final DynamicConfig f14916a;

    /* renamed from: b  reason: collision with root package name */
    public final JobScheduler f14917b;

    /* renamed from: c  reason: collision with root package name */
    public final ComponentName f14918c;

    public a(Context context, DynamicConfig dynamicConfig) {
        boolean z9;
        k.f(context, "context");
        k.f(dynamicConfig, "dynamicConfig");
        this.f14916a = dynamicConfig;
        if (Build.VERSION.SDK_INT >= 34) {
            z9 = true;
        } else {
            z9 = false;
        }
        Object systemService = context.getSystemService("jobscheduler");
        k.d(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        if (z9) {
            jobScheduler = jobScheduler.forNamespace("com.microsoft.clarity");
            k.e(jobScheduler, "default.forNamespace(SCHEDULER_NAMESPACE)");
        }
        this.f14917b = jobScheduler;
        this.f14918c = new ComponentName(context, UploadSessionJob.class);
    }

    public final void a(String str, String str2) {
        k.f(str, "projectId");
        k.f(str2, "sessionId");
        int hashCode = str2.concat("_fallback").hashCode();
        int n5 = J1.n(new e(hashCode, hashCode >> 31), H.f14641a);
        PersistableBundle a3 = a(str, str2, true);
        JobInfo c9 = this.f14917b.getPendingJob(n5);
        if (c9 != null) {
            if (!c9.getExtras().containsKey("clarity_project_id")) {
                l.e("Failed to cancel fallback job with id '" + n5 + "' for session '" + str2 + "' as it's not a Clarity job.");
                return;
            }
            this.f14917b.cancel(n5);
        }
        if (a(n5, a3, 600000) == 1) {
            LogLevel logLevel = l.f15423a;
            l.d("(Re)scheduled a fallback job with id '" + n5 + "' for session '" + str2 + "' successfully.");
            return;
        }
        l.e("Failed to schedule a fallback job with id '" + n5 + "' for session '" + str2 + "'.");
    }

    public final void b(String str, String str2) {
        k.f(str, "projectId");
        k.f(str2, "sessionId");
        int hashCode = str2.hashCode();
        int n5 = J1.n(new e(hashCode, hashCode >> 31), H.f14641a);
        if (this.f14917b.getPendingJob(n5) != null) {
            LogLevel logLevel = l.f15423a;
            l.d("Scheduling upload session '" + str2 + "' job skipped as there's a pending/running one with the same id.");
        } else if (a(n5, a(str, str2, false), 0) == 1) {
            LogLevel logLevel2 = l.f15423a;
            l.d("Scheduled a session upload job with id '" + n5 + "' for session '" + str2 + "' successfully.");
        } else {
            l.e("Failed to schedule a session upload job with id '" + n5 + "' for session '" + str2 + "'.");
        }
    }

    public final void a(long j) {
        List<JobInfo> allPendingJobs = this.f14917b.getAllPendingJobs();
        k.e(allPendingJobs, "scheduler.allPendingJobs");
        ArrayList arrayList = new ArrayList();
        for (T next : allPendingJobs) {
            JobInfo jobInfo = (JobInfo) next;
            k.e(jobInfo, "it");
            if (jobInfo.getExtras().containsKey("clarity_project_id") && jobInfo.getExtras().getLong("clarity_enqueue_timestamp") < j) {
                arrayList.add(next);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f14917b.cancel(((JobInfo) it.next()).getId());
        }
    }

    public final int a(int i6, PersistableBundle persistableBundle, long j) {
        JobInfo.Builder requiredNetworkType = new JobInfo.Builder(i6, this.f14918c).setRequiresBatteryNotLow(true).setMinimumLatency(j).setRequiredNetworkType(!this.f14916a.getAllowMeteredNetwork() ? 2 : 1);
        if (persistableBundle != null) {
            requiredNetworkType.setExtras(persistableBundle);
        }
        return this.f14917b.schedule(requiredNetworkType.build());
    }

    public final PersistableBundle a(String str, String str2, boolean z9) {
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("clarity_project_id", str);
        persistableBundle.putLong("clarity_enqueue_timestamp", System.currentTimeMillis());
        if (str2 != null) {
            persistableBundle.putString("clarity_session_id", str2);
        }
        Long networkMaxDailyDataInMB = this.f14916a.getNetworkMaxDailyDataInMB();
        if (networkMaxDailyDataInMB != null) {
            persistableBundle.putLong("clarity_max_daily_network_usage_mb", networkMaxDailyDataInMB.longValue());
        }
        if (z9) {
            persistableBundle.putBoolean("clarity_is_fallback", true);
        }
        persistableBundle.putString("clarity_log_level", l.f15423a.name());
        return persistableBundle;
    }

    public final void a(String str) {
        k.f(str, "projectId");
        int n5 = J1.n(new e(-1807994727, -1), H.f14641a);
        if (this.f14917b.getPendingJob(n5) != null) {
            l.d("Scheduling sweeper job skipped as it's already pending.");
        } else if (a(n5, a(str, (String) null, false), 0) == 1) {
            LogLevel logLevel = l.f15423a;
            l.d("Scheduled a sweeper job with id '" + n5 + "' successfully.");
        } else {
            l.e("Failed to schedule a sweeper job with id '" + n5 + "'.");
        }
    }
}
