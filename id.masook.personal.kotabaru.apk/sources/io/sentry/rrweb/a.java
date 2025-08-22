package io.sentry.rrweb;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.V0;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public final class a extends b implements C1269y0 {

    /* renamed from: c  reason: collision with root package name */
    public String f19321c = "breadcrumb";

    /* renamed from: d  reason: collision with root package name */
    public double f19322d;

    /* renamed from: e  reason: collision with root package name */
    public String f19323e;

    /* renamed from: f  reason: collision with root package name */
    public String f19324f;

    /* renamed from: g  reason: collision with root package name */
    public String f19325g;

    /* renamed from: h  reason: collision with root package name */
    public S1 f19326h;

    /* renamed from: i  reason: collision with root package name */
    public ConcurrentHashMap f19327i;
    public HashMap j;

    /* renamed from: k  reason: collision with root package name */
    public ConcurrentHashMap f19328k;

    /* renamed from: l  reason: collision with root package name */
    public ConcurrentHashMap f19329l;

    public a() {
        super(c.Custom);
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
        nVar.p("tag");
        nVar.H(this.f19321c);
        nVar.p("payload");
        nVar.a();
        if (this.f19323e != null) {
            nVar.p("type");
            nVar.H(this.f19323e);
        }
        nVar.p("timestamp");
        nVar.E(iLogger, BigDecimal.valueOf(this.f19322d));
        if (this.f19324f != null) {
            nVar.p("category");
            nVar.H(this.f19324f);
        }
        if (this.f19325g != null) {
            nVar.p("message");
            nVar.H(this.f19325g);
        }
        if (this.f19326h != null) {
            nVar.p("level");
            nVar.E(iLogger, this.f19326h);
        }
        if (this.f19327i != null) {
            nVar.p("data");
            nVar.E(iLogger, this.f19327i);
        }
        ConcurrentHashMap concurrentHashMap = this.f19328k;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19328k, str, nVar, str, iLogger);
            }
        }
        nVar.f();
        ConcurrentHashMap concurrentHashMap2 = this.f19329l;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                h.y(this.f19329l, str2, nVar, str2, iLogger);
            }
        }
        nVar.f();
        HashMap hashMap = this.j;
        if (hashMap != null) {
            for (String str3 : hashMap.keySet()) {
                h.x(this.j, str3, nVar, str3, iLogger);
            }
        }
        nVar.f();
    }
}
