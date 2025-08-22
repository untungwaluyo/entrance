package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

/* renamed from: io.sentry.protocol.b  reason: case insensitive filesystem */
public final class C1239b implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19129a;

    /* renamed from: b  reason: collision with root package name */
    public String f19130b;

    /* renamed from: c  reason: collision with root package name */
    public ConcurrentHashMap f19131c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1239b.class != obj.getClass()) {
            return false;
        }
        C1239b bVar = (C1239b) obj;
        if (!u0.d(this.f19129a, bVar.f19129a) || !u0.d(this.f19130b, bVar.f19130b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19129a, this.f19130b});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19129a != null) {
            nVar.p("name");
            nVar.H(this.f19129a);
        }
        if (this.f19130b != null) {
            nVar.p("version");
            nVar.H(this.f19130b);
        }
        ConcurrentHashMap concurrentHashMap = this.f19131c;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19131c, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
