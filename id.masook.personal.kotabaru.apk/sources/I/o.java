package I;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;

public final class o implements n {

    /* renamed from: a  reason: collision with root package name */
    public final JobWorkItem f2111a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p f2112b;

    public o(p pVar, JobWorkItem jobWorkItem) {
        this.f2112b = pVar;
        this.f2111a = jobWorkItem;
    }

    public final void a() {
        synchronized (this.f2112b.f2114b) {
            try {
                JobParameters jobParameters = this.f2112b.f2115c;
                if (jobParameters != null) {
                    jobParameters.completeWork(this.f2111a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Intent getIntent() {
        return this.f2111a.getIntent();
    }
}
