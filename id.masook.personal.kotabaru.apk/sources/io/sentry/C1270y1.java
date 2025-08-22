package io.sentry;

import D8.a;
import V2.n;
import io.sentry.util.h;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.y1  reason: case insensitive filesystem */
public final class C1270y1 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f19556a;

    /* renamed from: b  reason: collision with root package name */
    public Double f19557b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f19558c;

    /* renamed from: d  reason: collision with root package name */
    public Double f19559d;

    /* renamed from: e  reason: collision with root package name */
    public String f19560e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f19561f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f19562g;

    /* renamed from: h  reason: collision with root package name */
    public int f19563h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f19564i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f19565k;

    /* renamed from: l  reason: collision with root package name */
    public C1192c1 f19566l;

    /* renamed from: m  reason: collision with root package name */
    public ConcurrentHashMap f19567m;

    public C1270y1(m2 m2Var, a aVar) {
        boolean z9;
        this.f19558c = ((Boolean) aVar.f671c).booleanValue();
        this.f19559d = (Double) aVar.f672d;
        this.f19556a = ((Boolean) aVar.f674f).booleanValue();
        this.f19557b = (Double) aVar.f670b;
        D2 internalTracesSampler = m2Var.getInternalTracesSampler();
        double c9 = h.a().c();
        Double profileSessionSampleRate = internalTracesSampler.f18036a.getProfileSessionSampleRate();
        if (profileSessionSampleRate == null || profileSessionSampleRate.doubleValue() < c9) {
            z9 = false;
        } else {
            z9 = true;
        }
        this.f19564i = z9;
        this.f19560e = m2Var.getProfilingTracesDirPath();
        this.f19561f = m2Var.isProfilingEnabled();
        this.f19562g = m2Var.isContinuousProfilingEnabled();
        this.f19566l = m2Var.getProfileLifecycle();
        this.f19563h = m2Var.getProfilingTracesHz();
        this.j = m2Var.isEnableAppStartProfiling();
        this.f19565k = m2Var.isStartProfilerOnAppStart();
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("profile_sampled");
        nVar.E(iLogger, Boolean.valueOf(this.f19556a));
        nVar.p("profile_sample_rate");
        nVar.E(iLogger, this.f19557b);
        nVar.p("continuous_profile_sampled");
        nVar.E(iLogger, Boolean.valueOf(this.f19564i));
        nVar.p("trace_sampled");
        nVar.E(iLogger, Boolean.valueOf(this.f19558c));
        nVar.p("trace_sample_rate");
        nVar.E(iLogger, this.f19559d);
        nVar.p("profiling_traces_dir_path");
        nVar.E(iLogger, this.f19560e);
        nVar.p("is_profiling_enabled");
        nVar.E(iLogger, Boolean.valueOf(this.f19561f));
        nVar.p("is_continuous_profiling_enabled");
        nVar.E(iLogger, Boolean.valueOf(this.f19562g));
        nVar.p("profile_lifecycle");
        nVar.E(iLogger, this.f19566l.name());
        nVar.p("profiling_traces_hz");
        nVar.E(iLogger, Integer.valueOf(this.f19563h));
        nVar.p("is_enable_app_start_profiling");
        nVar.E(iLogger, Boolean.valueOf(this.j));
        nVar.p("is_start_profiler_on_app_start");
        nVar.E(iLogger, Boolean.valueOf(this.f19565k));
        ConcurrentHashMap concurrentHashMap = this.f19567m;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                android.support.v4.media.session.h.y(this.f19567m, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
