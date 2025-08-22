package io.sentry.clientreport;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import k4.u0;

public final class b implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final Date f18888a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f18889b;

    /* renamed from: c  reason: collision with root package name */
    public HashMap f18890c;

    public b(Date date, ArrayList arrayList) {
        this.f18888a = date;
        this.f18889b = arrayList;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("timestamp");
        nVar.H(u0.l(this.f18888a));
        nVar.p("discarded_events");
        nVar.E(iLogger, this.f18889b);
        HashMap hashMap = this.f18890c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f18890c, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
