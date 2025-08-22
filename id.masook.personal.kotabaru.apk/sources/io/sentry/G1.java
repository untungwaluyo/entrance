package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.protocol.r;
import io.sentry.protocol.t;
import java.util.Date;
import java.util.HashMap;
import k4.u0;

public final class G1 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final t f18062a;

    /* renamed from: b  reason: collision with root package name */
    public final r f18063b;

    /* renamed from: c  reason: collision with root package name */
    public final C2 f18064c;

    /* renamed from: d  reason: collision with root package name */
    public Date f18065d;

    /* renamed from: e  reason: collision with root package name */
    public HashMap f18066e;

    public G1(t tVar, r rVar, C2 c22) {
        this.f18062a = tVar;
        this.f18063b = rVar;
        this.f18064c = c22;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        t tVar = this.f18062a;
        if (tVar != null) {
            nVar.p("event_id");
            nVar.E(iLogger, tVar);
        }
        r rVar = this.f18063b;
        if (rVar != null) {
            nVar.p("sdk");
            nVar.E(iLogger, rVar);
        }
        C2 c22 = this.f18064c;
        if (c22 != null) {
            nVar.p("trace");
            nVar.E(iLogger, c22);
        }
        if (this.f18065d != null) {
            nVar.p("sent_at");
            nVar.E(iLogger, u0.l(this.f18065d));
        }
        HashMap hashMap = this.f18066e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f18066e, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
