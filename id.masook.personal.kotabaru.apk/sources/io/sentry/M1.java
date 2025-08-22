package io.sentry;

import V1.c;
import V2.n;
import android.support.v4.media.session.h;
import io.sentry.exception.a;
import io.sentry.protocol.k;
import io.sentry.protocol.l;
import io.sentry.protocol.s;
import java.util.AbstractMap;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import v7.C1806a;

public final class M1 extends A1 implements C1269y0 {

    /* renamed from: p  reason: collision with root package name */
    public Date f18119p;

    /* renamed from: q  reason: collision with root package name */
    public l f18120q;

    /* renamed from: r  reason: collision with root package name */
    public String f18121r;

    /* renamed from: s  reason: collision with root package name */
    public c f18122s;

    /* renamed from: t  reason: collision with root package name */
    public c f18123t;

    /* renamed from: u  reason: collision with root package name */
    public S1 f18124u;

    /* renamed from: v  reason: collision with root package name */
    public String f18125v;

    /* renamed from: w  reason: collision with root package name */
    public List f18126w;
    public ConcurrentHashMap x;

    /* renamed from: y  reason: collision with root package name */
    public AbstractMap f18127y;

    public M1(a aVar) {
        this();
        this.j = aVar;
    }

    public final s c() {
        Boolean bool;
        c cVar = this.f18123t;
        if (cVar == null) {
            return null;
        }
        Iterator it = cVar.f5900a.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            k kVar = sVar.f19247f;
            if (kVar != null && (bool = kVar.f19197d) != null && !bool.booleanValue()) {
                return sVar;
            }
        }
        return null;
    }

    public final boolean d() {
        c cVar = this.f18123t;
        if (cVar == null || cVar.f5900a.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("timestamp");
        nVar.E(iLogger, this.f18119p);
        if (this.f18120q != null) {
            nVar.p("message");
            nVar.E(iLogger, this.f18120q);
        }
        if (this.f18121r != null) {
            nVar.p("logger");
            nVar.H(this.f18121r);
        }
        c cVar = this.f18122s;
        if (cVar != null && !cVar.f5900a.isEmpty()) {
            nVar.p("threads");
            nVar.a();
            nVar.p("values");
            nVar.E(iLogger, this.f18122s.f5900a);
            nVar.f();
        }
        c cVar2 = this.f18123t;
        if (cVar2 != null && !cVar2.f5900a.isEmpty()) {
            nVar.p("exception");
            nVar.a();
            nVar.p("values");
            nVar.E(iLogger, this.f18123t.f5900a);
            nVar.f();
        }
        if (this.f18124u != null) {
            nVar.p("level");
            nVar.E(iLogger, this.f18124u);
        }
        if (this.f18125v != null) {
            nVar.p("transaction");
            nVar.H(this.f18125v);
        }
        if (this.f18126w != null) {
            nVar.p("fingerprint");
            nVar.E(iLogger, this.f18126w);
        }
        if (this.f18127y != null) {
            nVar.p("modules");
            nVar.E(iLogger, this.f18127y);
        }
        C1806a.m(this, nVar, iLogger);
        ConcurrentHashMap concurrentHashMap = this.x;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.x, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public M1() {
        /*
            r2 = this;
            io.sentry.protocol.t r0 = new io.sentry.protocol.t
            r0.<init>()
            java.util.Date r1 = k4.u0.f()
            r2.<init>(r0)
            r2.f18119p = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.M1.<init>():void");
    }
}
