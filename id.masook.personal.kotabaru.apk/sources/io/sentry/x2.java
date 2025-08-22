package io.sentry;

import D8.a;
import V2.n;
import android.support.v4.media.session.h;
import c1.K;
import io.sentry.protocol.t;
import io.sentry.util.j;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

public class x2 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final t f19542a;

    /* renamed from: b  reason: collision with root package name */
    public final z2 f19543b;

    /* renamed from: c  reason: collision with root package name */
    public final z2 f19544c;

    /* renamed from: d  reason: collision with root package name */
    public transient a f19545d;

    /* renamed from: e  reason: collision with root package name */
    public final String f19546e;

    /* renamed from: f  reason: collision with root package name */
    public String f19547f;

    /* renamed from: g  reason: collision with root package name */
    public A2 f19548g;

    /* renamed from: h  reason: collision with root package name */
    public ConcurrentHashMap f19549h;

    /* renamed from: i  reason: collision with root package name */
    public String f19550i;
    public Map j;

    /* renamed from: k  reason: collision with root package name */
    public ConcurrentHashMap f19551k;

    /* renamed from: l  reason: collision with root package name */
    public C1224l0 f19552l;

    /* renamed from: m  reason: collision with root package name */
    public C1190c f19553m;

    public x2(t tVar, z2 z2Var, String str, z2 z2Var2) {
        this(tVar, z2Var, z2Var2, str, (String) null, (a) null, (A2) null, "manual");
    }

    public final void a(a aVar) {
        String str;
        this.f19545d = aVar;
        C1190c cVar = this.f19553m;
        if (cVar != null && aVar != null) {
            Charset charset = j.f19469a;
            Boolean bool = (Boolean) aVar.f671c;
            if (bool == null) {
                str = null;
            } else {
                str = bool.toString();
            }
            cVar.b("sentry-sampled", str);
            Double d9 = (Double) aVar.f673e;
            if (d9 != null && cVar.f18851e) {
                cVar.f18850d = d9;
            }
            Double d10 = (Double) aVar.f672d;
            if (d10 != null) {
                cVar.f18849c = d10;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x2)) {
            return false;
        }
        x2 x2Var = (x2) obj;
        if (!this.f19542a.equals(x2Var.f19542a) || !this.f19543b.equals(x2Var.f19543b) || !u0.d(this.f19544c, x2Var.f19544c) || !this.f19546e.equals(x2Var.f19546e) || !u0.d(this.f19547f, x2Var.f19547f) || this.f19548g != x2Var.f19548g) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f19547f;
        A2 a22 = this.f19548g;
        return Arrays.hashCode(new Object[]{this.f19542a, this.f19543b, this.f19544c, this.f19546e, str, a22});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("trace_id");
        this.f19542a.serialize(nVar, iLogger);
        nVar.p("span_id");
        this.f19543b.serialize(nVar, iLogger);
        z2 z2Var = this.f19544c;
        if (z2Var != null) {
            nVar.p("parent_span_id");
            z2Var.serialize(nVar, iLogger);
        }
        nVar.p("op");
        nVar.H(this.f19546e);
        if (this.f19547f != null) {
            nVar.p("description");
            nVar.H(this.f19547f);
        }
        if (this.f19548g != null) {
            nVar.p("status");
            nVar.E(iLogger, this.f19548g);
        }
        if (this.f19550i != null) {
            nVar.p("origin");
            nVar.E(iLogger, this.f19550i);
        }
        if (!this.f19549h.isEmpty()) {
            nVar.p("tags");
            nVar.E(iLogger, this.f19549h);
        }
        if (!this.j.isEmpty()) {
            nVar.p("data");
            nVar.E(iLogger, this.j);
        }
        ConcurrentHashMap concurrentHashMap = this.f19551k;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19551k, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }

    public x2(t tVar, z2 z2Var, z2 z2Var2, String str, String str2, a aVar, A2 a22, String str3) {
        this.f19549h = new ConcurrentHashMap();
        this.f19550i = "manual";
        this.j = new ConcurrentHashMap();
        this.f19552l = C1224l0.SENTRY;
        u0.y(tVar, "traceId is required");
        this.f19542a = tVar;
        u0.y(z2Var, "spanId is required");
        this.f19543b = z2Var;
        u0.y(str, "operation is required");
        this.f19546e = str;
        this.f19544c = z2Var2;
        this.f19547f = str2;
        this.f19548g = a22;
        this.f19550i = str3;
        a(aVar);
        io.sentry.util.thread.a threadChecker = C1267x1.b().h().getThreadChecker();
        this.j.put("thread.id", String.valueOf(threadChecker.b()));
        this.j.put("thread.name", threadChecker.a());
    }

    public x2(x2 x2Var) {
        this.f19549h = new ConcurrentHashMap();
        this.f19550i = "manual";
        this.j = new ConcurrentHashMap();
        this.f19552l = C1224l0.SENTRY;
        this.f19542a = x2Var.f19542a;
        this.f19543b = x2Var.f19543b;
        this.f19544c = x2Var.f19544c;
        a(x2Var.f19545d);
        this.f19546e = x2Var.f19546e;
        this.f19547f = x2Var.f19547f;
        this.f19548g = x2Var.f19548g;
        ConcurrentHashMap s3 = K.s(x2Var.f19549h);
        if (s3 != null) {
            this.f19549h = s3;
        }
        ConcurrentHashMap s9 = K.s(x2Var.f19551k);
        if (s9 != null) {
            this.f19551k = s9;
        }
        this.f19553m = x2Var.f19553m;
        ConcurrentHashMap s10 = K.s(x2Var.j);
        if (s10 != null) {
            this.j = s10;
        }
    }
}
