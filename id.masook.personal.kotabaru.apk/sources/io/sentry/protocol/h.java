package io.sentry.protocol;

import V2.n;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.concurrent.ConcurrentHashMap;

public final class h implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19177a;

    /* renamed from: b  reason: collision with root package name */
    public String f19178b;

    /* renamed from: c  reason: collision with root package name */
    public String f19179c;

    /* renamed from: d  reason: collision with root package name */
    public ConcurrentHashMap f19180d;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19177a != null) {
            nVar.p("city");
            nVar.H(this.f19177a);
        }
        if (this.f19178b != null) {
            nVar.p("country_code");
            nVar.H(this.f19178b);
        }
        if (this.f19179c != null) {
            nVar.p("region");
            nVar.H(this.f19179c);
        }
        ConcurrentHashMap concurrentHashMap = this.f19180d;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                android.support.v4.media.session.h.y(this.f19180d, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
