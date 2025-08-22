package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.protocol.t;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.b1  reason: case insensitive filesystem */
public final class C1188b1 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public t f18838a;

    /* renamed from: b  reason: collision with root package name */
    public ConcurrentHashMap f18839b;

    public C1188b1(t tVar) {
        this.f18838a = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1188b1)) {
            return false;
        }
        return this.f18838a.equals(((C1188b1) obj).f18838a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18838a});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("profiler_id");
        nVar.E(iLogger, this.f18838a);
        ConcurrentHashMap concurrentHashMap = this.f18839b;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f18839b, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
