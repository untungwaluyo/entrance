package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.concurrent.ConcurrentHashMap;

public final class v implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19254a;

    /* renamed from: b  reason: collision with root package name */
    public String f19255b;

    /* renamed from: c  reason: collision with root package name */
    public String f19256c;

    /* renamed from: d  reason: collision with root package name */
    public ConcurrentHashMap f19257d;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19254a != null) {
            nVar.p("name");
            nVar.H(this.f19254a);
        }
        if (this.f19255b != null) {
            nVar.p("version");
            nVar.H(this.f19255b);
        }
        if (this.f19256c != null) {
            nVar.p("raw_description");
            nVar.H(this.f19256c);
        }
        ConcurrentHashMap concurrentHashMap = this.f19257d;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19257d, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
