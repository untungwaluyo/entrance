package io.sentry.rrweb;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public final class l extends b implements C1269y0 {

    /* renamed from: c  reason: collision with root package name */
    public String f19355c = "performanceSpan";

    /* renamed from: d  reason: collision with root package name */
    public String f19356d;

    /* renamed from: e  reason: collision with root package name */
    public String f19357e;

    /* renamed from: f  reason: collision with root package name */
    public double f19358f;

    /* renamed from: g  reason: collision with root package name */
    public double f19359g;

    /* renamed from: h  reason: collision with root package name */
    public ConcurrentHashMap f19360h;

    /* renamed from: i  reason: collision with root package name */
    public HashMap f19361i;
    public ConcurrentHashMap j;

    /* renamed from: k  reason: collision with root package name */
    public ConcurrentHashMap f19362k;

    public l() {
        super(c.Custom);
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("type");
        nVar.E(iLogger, this.f19330a);
        nVar.p("timestamp");
        nVar.D(this.f19331b);
        nVar.p("data");
        nVar.a();
        nVar.p("tag");
        nVar.H(this.f19355c);
        nVar.p("payload");
        nVar.a();
        if (this.f19356d != null) {
            nVar.p("op");
            nVar.H(this.f19356d);
        }
        if (this.f19357e != null) {
            nVar.p("description");
            nVar.H(this.f19357e);
        }
        nVar.p("startTimestamp");
        nVar.E(iLogger, BigDecimal.valueOf(this.f19358f));
        nVar.p("endTimestamp");
        nVar.E(iLogger, BigDecimal.valueOf(this.f19359g));
        if (this.f19360h != null) {
            nVar.p("data");
            nVar.E(iLogger, this.f19360h);
        }
        ConcurrentHashMap concurrentHashMap = this.j;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.j, str, nVar, str, iLogger);
            }
        }
        nVar.f();
        ConcurrentHashMap concurrentHashMap2 = this.f19362k;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                h.y(this.f19362k, str2, nVar, str2, iLogger);
            }
        }
        nVar.f();
        HashMap hashMap = this.f19361i;
        if (hashMap != null) {
            for (String str3 : hashMap.keySet()) {
                h.x(this.f19361i, str3, nVar, str3, iLogger);
            }
        }
        nVar.f();
    }
}
