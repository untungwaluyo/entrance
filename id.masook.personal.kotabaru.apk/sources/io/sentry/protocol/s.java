package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;

public final class s implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19242a;

    /* renamed from: b  reason: collision with root package name */
    public String f19243b;

    /* renamed from: c  reason: collision with root package name */
    public String f19244c;

    /* renamed from: d  reason: collision with root package name */
    public Long f19245d;

    /* renamed from: e  reason: collision with root package name */
    public y f19246e;

    /* renamed from: f  reason: collision with root package name */
    public k f19247f;

    /* renamed from: g  reason: collision with root package name */
    public HashMap f19248g;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19242a != null) {
            nVar.p("type");
            nVar.H(this.f19242a);
        }
        if (this.f19243b != null) {
            nVar.p("value");
            nVar.H(this.f19243b);
        }
        if (this.f19244c != null) {
            nVar.p("module");
            nVar.H(this.f19244c);
        }
        if (this.f19245d != null) {
            nVar.p("thread_id");
            nVar.G(this.f19245d);
        }
        if (this.f19246e != null) {
            nVar.p("stacktrace");
            nVar.E(iLogger, this.f19246e);
        }
        if (this.f19247f != null) {
            nVar.p("mechanism");
            nVar.E(iLogger, this.f19247f);
        }
        HashMap hashMap = this.f19248g;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f19248g, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
