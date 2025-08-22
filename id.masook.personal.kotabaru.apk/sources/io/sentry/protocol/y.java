package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public final class y implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public List f19290a;

    /* renamed from: b  reason: collision with root package name */
    public ConcurrentHashMap f19291b;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f19292c;

    /* renamed from: d  reason: collision with root package name */
    public ConcurrentHashMap f19293d;

    public y(List list) {
        this.f19290a = list;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19290a != null) {
            nVar.p("frames");
            nVar.E(iLogger, this.f19290a);
        }
        if (this.f19291b != null) {
            nVar.p("registers");
            nVar.E(iLogger, this.f19291b);
        }
        if (this.f19292c != null) {
            nVar.p("snapshot");
            nVar.F(this.f19292c);
        }
        ConcurrentHashMap concurrentHashMap = this.f19293d;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19293d, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
