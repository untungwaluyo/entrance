package com.microsoft.clarity.jobs;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.os.PersistableBundle;
import com.microsoft.clarity.b.a;
import com.microsoft.clarity.g.F;
import com.microsoft.clarity.g.Q;
import com.microsoft.clarity.g.U;
import com.microsoft.clarity.g.V;
import com.microsoft.clarity.h.d;
import com.microsoft.clarity.h.e;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.PageMetadata;
import com.microsoft.clarity.models.SessionMetadata;
import com.microsoft.clarity.models.telemetry.ErrorType;
import com.microsoft.clarity.n.c;
import com.microsoft.clarity.q.l;
import java.io.FileNotFoundException;
import kotlin.jvm.internal.k;

public final class UploadSessionJob extends JobService {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f15050a = 0;

    public static final void a(UploadSessionJob uploadSessionJob, String str, PersistableBundle persistableBundle) {
        Long l5;
        U u9;
        uploadSessionJob.getClass();
        String string = persistableBundle.getString("clarity_session_id");
        boolean f9 = persistableBundle.getBoolean("clarity_is_fallback");
        Object obj = a.f14686a;
        Context applicationContext = uploadSessionJob.getApplicationContext();
        k.e(applicationContext, "applicationContext");
        if (persistableBundle.containsKey("clarity_max_daily_network_usage_mb")) {
            l5 = Long.valueOf(persistableBundle.getLong("clarity_max_daily_network_usage_mb", 0));
        } else {
            l5 = null;
        }
        F a3 = a.a(applicationContext, l5);
        Context applicationContext2 = uploadSessionJob.getApplicationContext();
        k.e(applicationContext2, "applicationContext");
        k.f(str, "projectId");
        k.f(a3, "networkUsageTracker");
        synchronized (a.f14686a) {
            try {
                if (a.j == null) {
                    a.j = new U(applicationContext2, a3, str);
                }
                u9 = a.j;
                k.c(u9);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (string != null) {
            LogLevel logLevel = l.f15423a;
            l.d("Upload job started for session '" + string + "'.");
            boolean z9 = f9 ^ true;
            SessionMetadata a7 = ((c) u9.f14786e).a(string);
            if (a7 != null) {
                try {
                    String sessionId = a7.getSessionId();
                    U.a(sessionId, new Q(u9, a7, sessionId, z9));
                } catch (Exception e9) {
                    if (!(e9 instanceof FileNotFoundException)) {
                        u9.f14784c.a(e9, ErrorType.UploadSession, (PageMetadata) null);
                    }
                }
            }
        } else {
            l.d("Upload job started for all sessions.");
            u9.a(!f9);
        }
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [kotlin.jvm.internal.t, java.lang.Object] */
    public final boolean onStartJob(JobParameters jobParameters) {
        PersistableBundle persistableBundle;
        String str = null;
        if (jobParameters != null) {
            persistableBundle = jobParameters.getExtras();
        } else {
            persistableBundle = null;
        }
        if (persistableBundle != null) {
            str = persistableBundle.getString("clarity_project_id");
        }
        if (str == null) {
            jobFinished(jobParameters, false);
            return false;
        }
        V a3 = a.a();
        ? obj = new Object();
        a3.a(new com.microsoft.clarity.h.c(this, persistableBundle, obj, str), new d(obj), new e(obj, this, jobParameters));
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
