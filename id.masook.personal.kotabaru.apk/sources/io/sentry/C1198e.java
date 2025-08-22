package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import c1.K;
import java.util.Arrays;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

/* renamed from: io.sentry.e  reason: case insensitive filesystem */
public final class C1198e implements C1269y0, Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final Long f18928a;

    /* renamed from: b  reason: collision with root package name */
    public Date f18929b;

    /* renamed from: c  reason: collision with root package name */
    public final Long f18930c;

    /* renamed from: d  reason: collision with root package name */
    public String f18931d;

    /* renamed from: e  reason: collision with root package name */
    public String f18932e;

    /* renamed from: f  reason: collision with root package name */
    public ConcurrentHashMap f18933f;

    /* renamed from: g  reason: collision with root package name */
    public String f18934g;

    /* renamed from: h  reason: collision with root package name */
    public String f18935h;

    /* renamed from: i  reason: collision with root package name */
    public S1 f18936i;
    public ConcurrentHashMap j;

    public C1198e(Date date) {
        this.f18933f = new ConcurrentHashMap();
        this.f18930c = Long.valueOf(System.nanoTime());
        this.f18929b = date;
        this.f18928a = null;
    }

    public final Date a() {
        Date date = this.f18929b;
        if (date != null) {
            return (Date) date.clone();
        }
        Long l5 = this.f18928a;
        if (l5 != null) {
            Date g5 = u0.g(l5.longValue());
            this.f18929b = g5;
            return g5;
        }
        throw new IllegalStateException("No timestamp set for breadcrumb");
    }

    public final void b(Object obj, String str) {
        if (obj == null) {
            this.f18933f.remove(str);
        } else {
            this.f18933f.put(str, obj);
        }
    }

    public final int compareTo(Object obj) {
        return this.f18930c.compareTo(((C1198e) obj).f18930c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1198e.class != obj.getClass()) {
            return false;
        }
        C1198e eVar = (C1198e) obj;
        if (a().getTime() != eVar.a().getTime() || !u0.d(this.f18931d, eVar.f18931d) || !u0.d(this.f18932e, eVar.f18932e) || !u0.d(this.f18934g, eVar.f18934g) || !u0.d(this.f18935h, eVar.f18935h) || this.f18936i != eVar.f18936i) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18929b, this.f18931d, this.f18932e, this.f18934g, this.f18935h, this.f18936i});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("timestamp");
        nVar.E(iLogger, a());
        if (this.f18931d != null) {
            nVar.p("message");
            nVar.H(this.f18931d);
        }
        if (this.f18932e != null) {
            nVar.p("type");
            nVar.H(this.f18932e);
        }
        nVar.p("data");
        nVar.E(iLogger, this.f18933f);
        if (this.f18934g != null) {
            nVar.p("category");
            nVar.H(this.f18934g);
        }
        if (this.f18935h != null) {
            nVar.p("origin");
            nVar.H(this.f18935h);
        }
        if (this.f18936i != null) {
            nVar.p("level");
            nVar.E(iLogger, this.f18936i);
        }
        ConcurrentHashMap concurrentHashMap = this.j;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.j, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }

    public C1198e(long j5) {
        this.f18933f = new ConcurrentHashMap();
        this.f18930c = Long.valueOf(System.nanoTime());
        this.f18928a = Long.valueOf(j5);
        this.f18929b = null;
    }

    public C1198e(C1198e eVar) {
        this.f18933f = new ConcurrentHashMap();
        this.f18930c = Long.valueOf(System.nanoTime());
        this.f18929b = eVar.f18929b;
        this.f18928a = eVar.f18928a;
        this.f18931d = eVar.f18931d;
        this.f18932e = eVar.f18932e;
        this.f18934g = eVar.f18934g;
        this.f18935h = eVar.f18935h;
        ConcurrentHashMap s3 = K.s(eVar.f18933f);
        if (s3 != null) {
            this.f18933f = s3;
        }
        this.j = K.s(eVar.j);
        this.f18936i = eVar.f18936i;
    }

    public C1198e() {
        this(System.currentTimeMillis());
    }
}
