package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

/* renamed from: io.sentry.e1  reason: case insensitive filesystem */
public final class C1200e1 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f18937a;

    /* renamed from: b  reason: collision with root package name */
    public String f18938b;

    /* renamed from: c  reason: collision with root package name */
    public String f18939c;

    /* renamed from: d  reason: collision with root package name */
    public Long f18940d;

    /* renamed from: e  reason: collision with root package name */
    public Long f18941e;

    /* renamed from: f  reason: collision with root package name */
    public Long f18942f;

    /* renamed from: g  reason: collision with root package name */
    public Long f18943g;

    /* renamed from: h  reason: collision with root package name */
    public ConcurrentHashMap f18944h;

    public C1200e1(C1207g0 g0Var, Long l5, Long l7) {
        String str;
        this.f18937a = g0Var.g().toString();
        this.f18938b = g0Var.k().f19542a.toString();
        if (g0Var.getName().isEmpty()) {
            str = "unknown";
        } else {
            str = g0Var.getName();
        }
        this.f18939c = str;
        this.f18940d = l5;
        this.f18942f = l7;
    }

    public final void a(Long l5, Long l7, Long l8, Long l9) {
        if (this.f18941e == null) {
            this.f18941e = Long.valueOf(l5.longValue() - l7.longValue());
            this.f18940d = Long.valueOf(this.f18940d.longValue() - l7.longValue());
            this.f18943g = Long.valueOf(l8.longValue() - l9.longValue());
            this.f18942f = Long.valueOf(this.f18942f.longValue() - l9.longValue());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1200e1.class != obj.getClass()) {
            return false;
        }
        C1200e1 e1Var = (C1200e1) obj;
        if (!this.f18937a.equals(e1Var.f18937a) || !this.f18938b.equals(e1Var.f18938b) || !this.f18939c.equals(e1Var.f18939c) || !this.f18940d.equals(e1Var.f18940d) || !this.f18942f.equals(e1Var.f18942f) || !u0.d(this.f18943g, e1Var.f18943g) || !u0.d(this.f18941e, e1Var.f18941e) || !u0.d(this.f18944h, e1Var.f18944h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18937a, this.f18938b, this.f18939c, this.f18940d, this.f18941e, this.f18942f, this.f18943g, this.f18944h});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("id");
        nVar.E(iLogger, this.f18937a);
        nVar.p("trace_id");
        nVar.E(iLogger, this.f18938b);
        nVar.p("name");
        nVar.E(iLogger, this.f18939c);
        nVar.p("relative_start_ns");
        nVar.E(iLogger, this.f18940d);
        nVar.p("relative_end_ns");
        nVar.E(iLogger, this.f18941e);
        nVar.p("relative_cpu_start_ms");
        nVar.E(iLogger, this.f18942f);
        nVar.p("relative_cpu_end_ms");
        nVar.E(iLogger, this.f18943g);
        ConcurrentHashMap concurrentHashMap = this.f18944h;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f18944h, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
