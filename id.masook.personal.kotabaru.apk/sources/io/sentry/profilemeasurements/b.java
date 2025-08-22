package io.sentry.profilemeasurements;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import io.sentry.Y1;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

public final class b implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public ConcurrentHashMap f19080a;

    /* renamed from: b  reason: collision with root package name */
    public Double f19081b;

    /* renamed from: c  reason: collision with root package name */
    public String f19082c;

    /* renamed from: d  reason: collision with root package name */
    public double f19083d;

    public b(Long l5, Number number, Y1 y12) {
        this.f19082c = l5.toString();
        this.f19083d = number.doubleValue();
        this.f19081b = Double.valueOf(((double) y12.d()) / 1.0E9d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (!u0.d(this.f19080a, bVar.f19080a) || !this.f19082c.equals(bVar.f19082c) || this.f19083d != bVar.f19083d || !u0.d(this.f19081b, bVar.f19081b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19080a, this.f19082c, Double.valueOf(this.f19083d)});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("value");
        nVar.E(iLogger, Double.valueOf(this.f19083d));
        nVar.p("elapsed_since_start_ns");
        nVar.E(iLogger, this.f19082c);
        if (this.f19081b != null) {
            nVar.p("timestamp");
            nVar.E(iLogger, BigDecimal.valueOf(this.f19081b.doubleValue()).setScale(6, RoundingMode.DOWN));
        }
        ConcurrentHashMap concurrentHashMap = this.f19080a;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19080a, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
