package io.sentry.rrweb;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Arrays;
import java.util.HashMap;
import k4.u0;

public final class j extends b implements C1269y0 {

    /* renamed from: c  reason: collision with root package name */
    public String f19349c = "";

    /* renamed from: d  reason: collision with root package name */
    public int f19350d;

    /* renamed from: e  reason: collision with root package name */
    public int f19351e;

    /* renamed from: f  reason: collision with root package name */
    public HashMap f19352f;

    public j() {
        super(c.Meta);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f19350d == jVar.f19350d && this.f19351e == jVar.f19351e && u0.d(this.f19349c, jVar.f19349c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f19349c, Integer.valueOf(this.f19350d), Integer.valueOf(this.f19351e)});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("type");
        nVar.E(iLogger, this.f19330a);
        nVar.p("timestamp");
        nVar.D(this.f19331b);
        nVar.p("data");
        nVar.a();
        nVar.p("href");
        nVar.H(this.f19349c);
        nVar.p("height");
        nVar.D((long) this.f19350d);
        nVar.p("width");
        nVar.D((long) this.f19351e);
        HashMap hashMap = this.f19352f;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f19352f, str, nVar, str, iLogger);
            }
        }
        nVar.f();
        nVar.f();
    }
}
