package com.microsoft.clarity.h;

import H7.r;
import V7.a;
import android.app.job.JobParameters;
import com.microsoft.clarity.g.b0;
import com.microsoft.clarity.jobs.UploadSessionJob;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

public final class e extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f14925a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UploadSessionJob f14926b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ JobParameters f14927c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(t tVar, UploadSessionJob uploadSessionJob, JobParameters jobParameters) {
        super(0);
        this.f14925a = tVar;
        this.f14926b = uploadSessionJob;
        this.f14927c = jobParameters;
    }

    public final Object invoke() {
        b0 b0Var = (b0) this.f14925a.f20330a;
        if (b0Var != null) {
            b0Var.a();
        }
        this.f14926b.jobFinished(this.f14927c, false);
        return r.f2055a;
    }
}
