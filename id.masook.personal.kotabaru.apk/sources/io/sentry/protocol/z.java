package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class z implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public Long f19294a;

    /* renamed from: b  reason: collision with root package name */
    public Integer f19295b;

    /* renamed from: c  reason: collision with root package name */
    public String f19296c;

    /* renamed from: d  reason: collision with root package name */
    public String f19297d;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f19298e;

    /* renamed from: f  reason: collision with root package name */
    public Boolean f19299f;

    /* renamed from: g  reason: collision with root package name */
    public Boolean f19300g;

    /* renamed from: h  reason: collision with root package name */
    public Boolean f19301h;

    /* renamed from: i  reason: collision with root package name */
    public y f19302i;
    public Map j;

    /* renamed from: k  reason: collision with root package name */
    public ConcurrentHashMap f19303k;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19294a != null) {
            nVar.p("id");
            nVar.G(this.f19294a);
        }
        if (this.f19295b != null) {
            nVar.p("priority");
            nVar.G(this.f19295b);
        }
        if (this.f19296c != null) {
            nVar.p("name");
            nVar.H(this.f19296c);
        }
        if (this.f19297d != null) {
            nVar.p("state");
            nVar.H(this.f19297d);
        }
        if (this.f19298e != null) {
            nVar.p("crashed");
            nVar.F(this.f19298e);
        }
        if (this.f19299f != null) {
            nVar.p("current");
            nVar.F(this.f19299f);
        }
        if (this.f19300g != null) {
            nVar.p("daemon");
            nVar.F(this.f19300g);
        }
        if (this.f19301h != null) {
            nVar.p("main");
            nVar.F(this.f19301h);
        }
        if (this.f19302i != null) {
            nVar.p("stacktrace");
            nVar.E(iLogger, this.f19302i);
        }
        if (this.j != null) {
            nVar.p("held_locks");
            nVar.E(iLogger, this.j);
        }
        ConcurrentHashMap concurrentHashMap = this.f19303k;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19303k, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
