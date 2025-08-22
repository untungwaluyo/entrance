package io.sentry.rrweb;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;

public final class g extends e implements C1269y0 {

    /* renamed from: d  reason: collision with root package name */
    public f f19333d;

    /* renamed from: e  reason: collision with root package name */
    public int f19334e;

    /* renamed from: f  reason: collision with root package name */
    public float f19335f;

    /* renamed from: g  reason: collision with root package name */
    public float f19336g;

    /* renamed from: h  reason: collision with root package name */
    public int f19337h = 2;

    /* renamed from: i  reason: collision with root package name */
    public int f19338i;
    public HashMap j;

    /* renamed from: k  reason: collision with root package name */
    public HashMap f19339k;

    public g() {
        super(d.MouseInteraction);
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
        nVar.p("type");
        nVar.E(iLogger, this.f19333d);
        nVar.p("id");
        nVar.D((long) this.f19334e);
        nVar.p("x");
        nVar.C((double) this.f19335f);
        nVar.p("y");
        nVar.C((double) this.f19336g);
        nVar.p("pointerType");
        nVar.D((long) this.f19337h);
        nVar.p("pointerId");
        nVar.D((long) this.f19338i);
        HashMap hashMap = this.f19339k;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f19339k, str, nVar, str, iLogger);
            }
        }
        nVar.f();
        HashMap hashMap2 = this.j;
        if (hashMap2 != null) {
            for (String str2 : hashMap2.keySet()) {
                h.x(this.j, str2, nVar, str2, iLogger);
            }
        }
        nVar.f();
    }
}
