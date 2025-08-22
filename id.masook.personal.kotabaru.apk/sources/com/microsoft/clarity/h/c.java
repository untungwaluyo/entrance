package com.microsoft.clarity.h;

import H7.r;
import V7.a;
import android.content.Context;
import android.os.PersistableBundle;
import com.microsoft.clarity.jobs.UploadSessionJob;
import com.microsoft.clarity.models.LogLevel;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

public final class c extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UploadSessionJob f14920a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PersistableBundle f14921b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ t f14922c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f14923d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(UploadSessionJob uploadSessionJob, PersistableBundle persistableBundle, t tVar, String str) {
        super(0);
        this.f14920a = uploadSessionJob;
        this.f14921b = persistableBundle;
        this.f14922c = tVar;
        this.f14923d = str;
    }

    public final Object invoke() {
        UploadSessionJob uploadSessionJob = this.f14920a;
        PersistableBundle persistableBundle = this.f14921b;
        int i6 = UploadSessionJob.f15050a;
        uploadSessionJob.getClass();
        LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
        String string = persistableBundle.getString("clarity_log_level", "None");
        k.e(string, "extras.getString(JOB_LOG…_KEY, LogLevel.None.name)");
        LogLevel valueOf = LogLevel.valueOf(string);
        k.f(valueOf, "<set-?>");
        com.microsoft.clarity.q.l.f15423a = valueOf;
        t tVar = this.f14922c;
        Object obj = com.microsoft.clarity.b.a.f14686a;
        Context applicationContext = this.f14920a.getApplicationContext();
        k.e(applicationContext, "applicationContext");
        tVar.f20330a = com.microsoft.clarity.b.a.b(applicationContext, this.f14923d);
        UploadSessionJob.a(this.f14920a, this.f14923d, this.f14921b);
        return r.f2055a;
    }
}
