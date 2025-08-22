package io.sentry.rrweb;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;
import java.util.List;

public final class i extends e implements C1269y0 {

    /* renamed from: d  reason: collision with root package name */
    public int f19345d;

    /* renamed from: e  reason: collision with root package name */
    public List f19346e;

    /* renamed from: f  reason: collision with root package name */
    public HashMap f19347f;

    /* renamed from: g  reason: collision with root package name */
    public HashMap f19348g;

    public i() {
        super(d.TouchMove);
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
        nVar.p("source");
        nVar.E(iLogger, this.f19332c);
        List list = this.f19346e;
        if (list != null && !list.isEmpty()) {
            nVar.p("positions");
            nVar.E(iLogger, this.f19346e);
        }
        nVar.p("pointerId");
        nVar.D((long) this.f19345d);
        HashMap hashMap = this.f19348g;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f19348g, str, nVar, str, iLogger);
            }
        }
        nVar.f();
        HashMap hashMap2 = this.f19347f;
        if (hashMap2 != null) {
            for (String str2 : hashMap2.keySet()) {
                h.x(this.f19347f, str2, nVar, str2, iLogger);
            }
        }
        nVar.f();
    }
}
