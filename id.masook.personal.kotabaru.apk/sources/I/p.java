package I;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import androidx.core.app.JobIntentService;

public final class p extends JobServiceEngine {

    /* renamed from: a  reason: collision with root package name */
    public final JobIntentService f2113a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2114b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public JobParameters f2115c;

    public p(JobIntentService jobIntentService) {
        super(jobIntentService);
        this.f2113a = jobIntentService;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0011, code lost:
        if (r1 == null) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0013, code lost:
        r1.getIntent().setExtrasClassLoader(r3.f2113a.getClassLoader());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0025, code lost:
        return new I.o(r3, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0026, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final I.o a() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2114b
            monitor-enter(r0)
            android.app.job.JobParameters r1 = r3.f2115c     // Catch:{ all -> 0x000a }
            r2 = 0
            if (r1 != 0) goto L_0x000c
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            return r2
        L_0x000a:
            r1 = move-exception
            goto L_0x0027
        L_0x000c:
            android.app.job.JobWorkItem r1 = r1.dequeueWork()     // Catch:{ all -> 0x000a }
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            if (r1 == 0) goto L_0x0026
            android.content.Intent r0 = r1.getIntent()
            androidx.core.app.JobIntentService r2 = r3.f2113a
            java.lang.ClassLoader r2 = r2.getClassLoader()
            r0.setExtrasClassLoader(r2)
            I.o r0 = new I.o
            r0.<init>(r3, r1)
            return r0
        L_0x0026:
            return r2
        L_0x0027:
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I.p.a():I.o");
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        this.f2115c = jobParameters;
        this.f2113a.a(false);
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        C0042k kVar = this.f2113a.f7204c;
        if (kVar != null) {
            kVar.cancel(false);
        }
        synchronized (this.f2114b) {
            this.f2115c = null;
        }
        return true;
    }
}
