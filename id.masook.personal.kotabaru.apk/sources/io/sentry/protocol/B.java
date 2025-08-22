package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

public final class B implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String[] f19091a;

    /* renamed from: b  reason: collision with root package name */
    public ConcurrentHashMap f19092b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || B.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f19091a, ((B) obj).f19091a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f19091a);
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19091a != null) {
            nVar.p("active_profiles");
            nVar.E(iLogger, this.f19091a);
        }
        ConcurrentHashMap concurrentHashMap = this.f19092b;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19092b, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
