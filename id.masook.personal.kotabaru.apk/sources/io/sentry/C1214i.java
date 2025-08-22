package io.sentry;

import io.sentry.protocol.B;
import io.sentry.protocol.C1238a;
import io.sentry.protocol.C1239b;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.C1243f;
import io.sentry.protocol.i;
import io.sentry.protocol.m;
import io.sentry.protocol.p;
import io.sentry.protocol.v;
import java.util.Enumeration;
import java.util.Set;

/* renamed from: io.sentry.i  reason: case insensitive filesystem */
public final class C1214i extends C1240c {

    /* renamed from: c  reason: collision with root package name */
    public final C1240c f18982c;

    /* renamed from: d  reason: collision with root package name */
    public final C1240c f18983d;

    /* renamed from: e  reason: collision with root package name */
    public final C1240c f18984e;

    /* renamed from: f  reason: collision with root package name */
    public final C1249r1 f18985f;

    public C1214i(C1240c cVar, C1240c cVar2, C1240c cVar3, C1249r1 r1Var) {
        this.f18982c = cVar;
        this.f18983d = cVar2;
        this.f18984e = cVar3;
        this.f18985f = r1Var;
    }

    public final boolean a(Object obj) {
        throw null;
    }

    public final Set b() {
        return w().f19132a.entrySet();
    }

    public final Object c(String str) {
        Object c9 = this.f18984e.c(str);
        if (c9 != null) {
            return c9;
        }
        Object c10 = this.f18983d.c(str);
        if (c10 != null) {
            return c10;
        }
        return this.f18982c.c(str);
    }

    public final C1238a d() {
        C1238a d9 = this.f18984e.d();
        if (d9 != null) {
            return d9;
        }
        C1238a d10 = this.f18983d.d();
        if (d10 != null) {
            return d10;
        }
        return this.f18982c.d();
    }

    public final C1243f e() {
        C1243f e9 = this.f18984e.e();
        if (e9 != null) {
            return e9;
        }
        C1243f e10 = this.f18983d.e();
        if (e10 != null) {
            return e10;
        }
        return this.f18982c.e();
    }

    public final m f() {
        m f9 = this.f18984e.f();
        if (f9 != null) {
            return f9;
        }
        m f10 = this.f18983d.f();
        if (f10 != null) {
            return f10;
        }
        return this.f18982c.f();
    }

    public final v g() {
        v g5 = this.f18984e.g();
        if (g5 != null) {
            return g5;
        }
        v g9 = this.f18983d.g();
        if (g9 != null) {
            return g9;
        }
        return this.f18982c.g();
    }

    public final x2 h() {
        x2 h5 = this.f18984e.h();
        if (h5 != null) {
            return h5;
        }
        x2 h9 = this.f18983d.h();
        if (h9 != null) {
            return h9;
        }
        return this.f18982c.h();
    }

    public final Enumeration i() {
        return w().f19132a.keys();
    }

    public final Object j(Object obj, String str) {
        return v().j(obj, str);
    }

    public final void k(C1240c cVar) {
        throw null;
    }

    public final void l(C1238a aVar) {
        v().l(aVar);
    }

    public final void m(C1239b bVar) {
        v().m(bVar);
    }

    public final void n(C1243f fVar) {
        v().n(fVar);
    }

    public final void o(i iVar) {
        v().o(iVar);
    }

    public final void p(m mVar) {
        v().p(mVar);
    }

    public final void q(p pVar) {
        v().q(pVar);
    }

    public final void r(v vVar) {
        v().r(vVar);
    }

    public final void s(B b9) {
        v().s(b9);
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        w().serialize(v0, iLogger);
    }

    public final void t(x2 x2Var) {
        v().t(x2Var);
    }

    public final C1240c v() {
        int i6 = C1210h.f18963a[this.f18985f.ordinal()];
        C1240c cVar = this.f18984e;
        if (i6 == 1) {
            return cVar;
        }
        if (i6 == 2) {
            return this.f18983d;
        }
        if (i6 != 3) {
            return cVar;
        }
        return this.f18982c;
    }

    public final C1240c w() {
        C1240c cVar = new C1240c();
        cVar.k(this.f18982c);
        cVar.k(this.f18983d);
        cVar.k(this.f18984e);
        return cVar;
    }
}
