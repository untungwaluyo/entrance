package g1;

import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import c1.G;
import kotlin.jvm.internal.k;

/* renamed from: g1.a  reason: case insensitive filesystem */
public abstract class C0971a {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f16294a = 0;

    static {
        k.e(G.c("SystemJobScheduler"), "tagWithPrefix(\"SystemJobScheduler\")");
    }

    public static final JobScheduler a(Context context) {
        k.f(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        k.d(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        if (Build.VERSION.SDK_INT < 34) {
            return jobScheduler;
        }
        JobScheduler f9 = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        k.e(f9, "jobScheduler.forNamespace(WORKMANAGER_NAMESPACE)");
        return f9;
    }
}
