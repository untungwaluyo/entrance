package io.sentry.rrweb;

import V2.n;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;

public final class k extends b implements C1269y0 {

    /* renamed from: c  reason: collision with root package name */
    public String f19353c;

    /* renamed from: d  reason: collision with root package name */
    public HashMap f19354d;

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
        nVar.H(this.f19353c);
        nVar.p("payload");
        nVar.a();
        HashMap hashMap = this.f19354d;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = hashMap.get(str);
                nVar.p(str);
                nVar.E(iLogger, obj);
            }
        }
        nVar.f();
        nVar.f();
        nVar.f();
    }
}
