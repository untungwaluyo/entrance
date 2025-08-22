package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.concurrent.ConcurrentHashMap;

public final class p implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19226a;

    /* renamed from: b  reason: collision with root package name */
    public ConcurrentHashMap f19227b;

    /* renamed from: c  reason: collision with root package name */
    public Integer f19228c;

    /* renamed from: d  reason: collision with root package name */
    public Long f19229d;

    /* renamed from: e  reason: collision with root package name */
    public Object f19230e;

    /* renamed from: f  reason: collision with root package name */
    public ConcurrentHashMap f19231f;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19226a != null) {
            nVar.p("cookies");
            nVar.H(this.f19226a);
        }
        if (this.f19227b != null) {
            nVar.p("headers");
            nVar.E(iLogger, this.f19227b);
        }
        if (this.f19228c != null) {
            nVar.p("status_code");
            nVar.E(iLogger, this.f19228c);
        }
        if (this.f19229d != null) {
            nVar.p("body_size");
            nVar.E(iLogger, this.f19229d);
        }
        if (this.f19230e != null) {
            nVar.p("data");
            nVar.E(iLogger, this.f19230e);
        }
        ConcurrentHashMap concurrentHashMap = this.f19231f;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19231f, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
