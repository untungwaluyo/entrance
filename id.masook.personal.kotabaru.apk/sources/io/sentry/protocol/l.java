package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public final class l implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19204a;

    /* renamed from: b  reason: collision with root package name */
    public String f19205b;

    /* renamed from: c  reason: collision with root package name */
    public List f19206c;

    /* renamed from: d  reason: collision with root package name */
    public ConcurrentHashMap f19207d;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19204a != null) {
            nVar.p("formatted");
            nVar.H(this.f19204a);
        }
        if (this.f19205b != null) {
            nVar.p("message");
            nVar.H(this.f19205b);
        }
        List list = this.f19206c;
        if (list != null && !list.isEmpty()) {
            nVar.p("params");
            nVar.E(iLogger, this.f19206c);
        }
        ConcurrentHashMap concurrentHashMap = this.f19207d;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19207d, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
