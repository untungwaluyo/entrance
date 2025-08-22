package io.sentry.profilemeasurements;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

public final class a implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public ConcurrentHashMap f19077a;

    /* renamed from: b  reason: collision with root package name */
    public String f19078b;

    /* renamed from: c  reason: collision with root package name */
    public Collection f19079c;

    public a(String str, AbstractCollection abstractCollection) {
        this.f19078b = str;
        this.f19079c = abstractCollection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (!u0.d(this.f19077a, aVar.f19077a) || !this.f19078b.equals(aVar.f19078b) || !new ArrayList(this.f19079c).equals(new ArrayList(aVar.f19079c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19077a, this.f19078b, this.f19079c});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("unit");
        nVar.E(iLogger, this.f19078b);
        nVar.p("values");
        nVar.E(iLogger, this.f19079c);
        ConcurrentHashMap concurrentHashMap = this.f19077a;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19077a, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
