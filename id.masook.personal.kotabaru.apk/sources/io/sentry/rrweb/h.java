package io.sentry.rrweb;

import V2.n;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;

public final class h implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public int f19340a;

    /* renamed from: b  reason: collision with root package name */
    public float f19341b;

    /* renamed from: c  reason: collision with root package name */
    public float f19342c;

    /* renamed from: d  reason: collision with root package name */
    public long f19343d;

    /* renamed from: e  reason: collision with root package name */
    public HashMap f19344e;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("id");
        nVar.D((long) this.f19340a);
        nVar.p("x");
        nVar.C((double) this.f19341b);
        nVar.p("y");
        nVar.C((double) this.f19342c);
        nVar.p("timeOffset");
        nVar.D(this.f19343d);
        HashMap hashMap = this.f19344e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                android.support.v4.media.session.h.x(this.f19344e, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
