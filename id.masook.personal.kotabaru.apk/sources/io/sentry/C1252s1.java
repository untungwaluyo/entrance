package io.sentry;

import D8.a;
import b3.C;
import com.google.android.gms.internal.measurement.A1;
import g6.V;
import io.sentry.clientreport.d;
import io.sentry.clientreport.f;
import io.sentry.protocol.A;
import io.sentry.protocol.E;
import io.sentry.protocol.t;
import io.sentry.transport.o;
import io.sentry.util.i;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import k4.u0;

/* renamed from: io.sentry.s1  reason: case insensitive filesystem */
public final class C1252s1 implements X {

    /* renamed from: a  reason: collision with root package name */
    public final V f19380a;

    /* renamed from: b  reason: collision with root package name */
    public final V f19381b;

    /* renamed from: c  reason: collision with root package name */
    public final C1231n1 f19382c;

    /* renamed from: d  reason: collision with root package name */
    public final C1220k f19383d;

    /* renamed from: e  reason: collision with root package name */
    public final V f19384e;

    public C1252s1(V v9, V v10, C1231n1 n1Var) {
        this.f19384e = new V((Object) n1Var, (Object) v10, (Object) v9, 3);
        this.f19380a = v9;
        this.f19381b = v10;
        this.f19382c = n1Var;
        m2 h5 = h();
        u0.y(h5, "SentryOptions is required.");
        if (h5.getDsn() == null || h5.getDsn().isEmpty()) {
            throw new IllegalArgumentException("Scopes requires a DSN to be instantiated. Considering using the NoOpScopes if no DSN is available.");
        }
        this.f19383d = h5.getCompositePerformanceCollector();
    }

    public final o A() {
        return this.f19384e.F().A();
    }

    public final boolean D() {
        return this.f19384e.F().D();
    }

    public final t E(C1219j1 j1Var, F f9) {
        t tVar = t.f19249b;
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'captureEnvelope' call is a no-op.", new Object[0]);
            return tVar;
        }
        try {
            t E9 = this.f19384e.F().E(j1Var, f9);
            if (E9 != null) {
                return E9;
            }
            return tVar;
        } catch (Throwable th) {
            h().getLogger().q(S1.ERROR, "Error while capturing envelope.", th);
            return tVar;
        }
    }

    public final t F(C1158a1 a1Var) {
        u0.y(a1Var, "profilingContinuousData is required");
        t tVar = t.f19249b;
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return tVar;
        }
        try {
            return this.f19384e.F().F(a1Var);
        } catch (Throwable th) {
            ILogger logger = h().getLogger();
            S1 s12 = S1.ERROR;
            logger.q(s12, "Error while capturing profile chunk with id: " + a1Var.f18201c, th);
            return tVar;
        }
    }

    public final C1207g0 G(E2 e22, F2 f22) {
        Double d9;
        C1192c1 c1Var;
        double d10;
        e22.f19550i = (String) f22.f909e;
        boolean isEnabled = isEnabled();
        C1207g0 g0Var = S0.f18148a;
        if (!isEnabled) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
        } else {
            if (i.a(e22.f19550i, h().getIgnoredSpanOrigins())) {
                h().getLogger().h(S1.DEBUG, "Returning no-op for span origin %s as the SDK has been configured to ignore it", e22.f19550i);
            } else if (!h().getInstrumenter().equals(e22.f19552l)) {
                h().getLogger().h(S1.DEBUG, "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s", e22.f19552l, h().getInstrumenter());
            } else if (!h().isTracingEnabled()) {
                h().getLogger().h(S1.INFO, "Tracing is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
            } else {
                C1190c cVar = e22.f19553m;
                if (cVar == null || (d9 = cVar.f18850d) == null) {
                    Double d11 = ((C1190c) this.f19384e.z().f16484d).f18850d;
                    if (d11 == null) {
                        d10 = 0.0d;
                    } else {
                        d10 = d11.doubleValue();
                    }
                    d9 = Double.valueOf(d10);
                }
                a a3 = h().getInternalTracesSampler().a(new C1219j1(e22, d9));
                e22.a(a3);
                g0Var = h().getSpanFactory().a(e22, this, f22, this.f19383d);
                if (((Boolean) a3.f671c).booleanValue()) {
                    if (((Boolean) a3.f674f).booleanValue()) {
                        C1211h0 transactionProfiler = h().getTransactionProfiler();
                        if (!transactionProfiler.isRunning()) {
                            transactionProfiler.start();
                            transactionProfiler.s(g0Var);
                        } else if (f22.f18052f) {
                            transactionProfiler.s(g0Var);
                        }
                    }
                    if (h().isContinuousProfilingEnabled() && h().getProfileLifecycle() == (c1Var = C1192c1.TRACE)) {
                        h().getContinuousProfiler().j(c1Var, h().getInternalTracesSampler());
                    }
                }
            }
        }
        if (C1234o1.ON == ((C1234o1) f22.f906b)) {
            g0Var.t();
        }
        return g0Var;
    }

    public final void H(C1237p1 p1Var) {
        I(p1Var);
    }

    public final void I(C1237p1 p1Var) {
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            p1Var.c(this.f19384e.T((C1249r1) null));
        } catch (Throwable th) {
            h().getLogger().q(S1.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    public final /* synthetic */ boolean J() {
        return false;
    }

    public final t K(String str) {
        return L(str, S1.INFO);
    }

    public final t L(String str, S1 s12) {
        V v9 = this.f19384e;
        t tVar = t.f19249b;
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'captureMessage' call is a no-op.", new Object[0]);
        } else {
            try {
                tVar = v9.F().d(str, s12, v9);
            } catch (Throwable th) {
                h().getLogger().q(S1.ERROR, "Error while capturing message: ".concat(str), th);
            }
        }
        v9.q(tVar);
        return tVar;
    }

    public final t M(A a3, C2 c22, F f9, C1196d1 d1Var) {
        a aVar;
        boolean z9;
        t tVar = t.f19249b;
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return tVar;
        } else if (a3.f19086r != null) {
            Boolean bool = Boolean.TRUE;
            x2 h5 = a3.f17964b.h();
            if (h5 == null) {
                aVar = null;
            } else {
                aVar = h5.f19545d;
            }
            if (aVar == null) {
                z9 = false;
            } else {
                z9 = ((Boolean) aVar.f671c).booleanValue();
            }
            if (!bool.equals(Boolean.valueOf(z9))) {
                h().getLogger().h(S1.DEBUG, "Transaction %s was dropped due to sampling decision.", a3.f17963a);
                int a7 = h().getBackpressureMonitor().a();
                ArrayList arrayList = a3.f19087s;
                if (a7 > 0) {
                    f clientReportRecorder = h().getClientReportRecorder();
                    d dVar = d.BACKPRESSURE;
                    clientReportRecorder.d(dVar, C1226m.Transaction);
                    h().getClientReportRecorder().g(dVar, C1226m.Span, (long) (arrayList.size() + 1));
                    return tVar;
                }
                f clientReportRecorder2 = h().getClientReportRecorder();
                d dVar2 = d.SAMPLE_RATE;
                clientReportRecorder2.d(dVar2, C1226m.Transaction);
                h().getClientReportRecorder().g(dVar2, C1226m.Span, (long) (arrayList.size() + 1));
                return tVar;
            }
            V v9 = this.f19384e;
            try {
                return v9.F().c(a3, c22, v9, f9, d1Var);
            } catch (Throwable th) {
                ILogger logger = h().getLogger();
                S1 s12 = S1.ERROR;
                logger.q(s12, "Error while capturing transaction with id: " + a3.f17963a, th);
                return tVar;
            }
        } else {
            h().getLogger().h(S1.WARNING, "Transaction: %s is not finished and this 'captureTransaction' call is a no-op.", a3.f17963a);
            return tVar;
        }
    }

    public final t N(o2 o2Var, F f9) {
        V v9 = this.f19384e;
        t tVar = t.f19249b;
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'captureReplay' call is a no-op.", new Object[0]);
            return tVar;
        }
        try {
            return v9.F().b(o2Var, v9, f9);
        } catch (Throwable th) {
            h().getLogger().q(S1.ERROR, "Error while capturing replay", th);
            return tVar;
        }
    }

    public final X O(String str) {
        return new C1252s1(this.f19380a.r(), this.f19381b.r(), this.f19382c);
    }

    public final t P(M1 m12, F f9) {
        V v9 = this.f19384e;
        t tVar = t.f19249b;
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'captureEvent' call is a no-op.", new Object[0]);
            return tVar;
        }
        try {
            v9.J(m12);
            tVar = v9.F().e(m12, v9, f9);
            v9.q(tVar);
            return tVar;
        } catch (Throwable th) {
            ILogger logger = h().getLogger();
            S1 s12 = S1.ERROR;
            logger.q(s12, "Error while capturing event with id: " + m12.f17963a, th);
            return tVar;
        }
    }

    public final void a(E e9) {
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'setUser' call is a no-op.", new Object[0]);
        } else {
            this.f19384e.a(e9);
        }
    }

    public final C1207g0 b() {
        if (isEnabled()) {
            return this.f19384e.b();
        }
        h().getLogger().h(S1.WARNING, "Instance is disabled and this 'getTransaction' call is a no-op.", new Object[0]);
        return null;
    }

    public final void c(C1198e eVar, F f9) {
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'addBreadcrumb' call is a no-op.", new Object[0]);
        } else {
            this.f19384e.c(eVar, f9);
        }
    }

    public final void d() {
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'endSession' call is a no-op.", new Object[0]);
            return;
        }
        V v9 = this.f19384e;
        v2 d9 = v9.d();
        if (d9 != null) {
            v9.F().a(d9, A1.e(new C(23)));
        }
    }

    public final void e() {
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'startSession' call is a no-op.", new Object[0]);
            return;
        }
        V v9 = this.f19384e;
        C1219j1 e9 = v9.e();
        if (e9 != null) {
            v2 v2Var = (v2) e9.f19015b;
            if (v2Var != null) {
                v9.F().a(v2Var, A1.e(new C(23)));
            }
            v9.F().a((v2) e9.f19016c, A1.e(new io.sentry.hints.i(0)));
            return;
        }
        h().getLogger().h(S1.WARNING, "Session could not be started.", new Object[0]);
    }

    public final void f(boolean z9) {
        C1227m0 next;
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'close' call is a no-op.", new Object[0]);
            return;
        }
        try {
            Iterator<C1227m0> it = h().getIntegrations().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next instanceof Closeable) {
                    ((Closeable) next).close();
                }
            }
            boolean isEnabled = isEnabled();
            V v9 = this.f19384e;
            if (!isEnabled) {
                h().getLogger().h(S1.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            } else {
                try {
                    v9.T((C1249r1) null).clear();
                } catch (Throwable th) {
                    h().getLogger().q(S1.ERROR, "Error in the 'configureScope' callback.", th);
                }
            }
            C1249r1 r1Var = C1249r1.ISOLATION;
            if (!isEnabled()) {
                h().getLogger().h(S1.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            } else {
                try {
                    v9.T(r1Var).clear();
                } catch (Throwable th2) {
                    h().getLogger().q(S1.ERROR, "Error in the 'configureScope' callback.", th2);
                }
            }
            h().getBackpressureMonitor().close();
            h().getTransactionProfiler().close();
            h().getContinuousProfiler().f(true);
            h().getCompositePerformanceCollector().close();
            C1157a0 executorService = h().getExecutorService();
            if (z9) {
                executorService.submit(new B5.d((Object) this, (Object) executorService, 21));
            } else {
                executorService.i(h().getShutdownTimeoutMillis());
            }
            C1249r1 r1Var2 = C1249r1.CURRENT;
            if (!isEnabled()) {
                h().getLogger().h(S1.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            } else {
                try {
                    v9.T(r1Var2).F().f(z9);
                } catch (Throwable th3) {
                    h().getLogger().q(S1.ERROR, "Error in the 'configureScope' callback.", th3);
                }
            }
            if (!isEnabled()) {
                h().getLogger().h(S1.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            } else {
                try {
                    v9.T(r1Var).F().f(z9);
                } catch (Throwable th4) {
                    h().getLogger().q(S1.ERROR, "Error in the 'configureScope' callback.", th4);
                }
            }
            C1249r1 r1Var3 = C1249r1.GLOBAL;
            if (!isEnabled()) {
                h().getLogger().h(S1.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
                return;
            }
            try {
                v9.T(r1Var3).F().f(z9);
            } catch (Throwable th5) {
                h().getLogger().q(S1.ERROR, "Error in the 'configureScope' callback.", th5);
            }
        } catch (Throwable th6) {
            h().getLogger().q(S1.ERROR, "Error while closing the Scopes.", th6);
        }
    }

    public final m2 h() {
        return ((C1231n1) this.f19384e.f16482b).f19043k;
    }

    public final boolean isEnabled() {
        return this.f19384e.F().isEnabled();
    }

    public final void k(long j) {
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Instance is disabled and this 'flush' call is a no-op.", new Object[0]);
            return;
        }
        try {
            this.f19384e.F().k(j);
        } catch (Throwable th) {
            h().getLogger().q(S1.ERROR, "Error in the 'client.flush'.", th);
        }
    }

    /* renamed from: r */
    public final P clone() {
        if (!isEnabled()) {
            h().getLogger().h(S1.WARNING, "Disabled Scopes cloned.", new Object[0]);
        }
        return new J((C1252s1) O("scopes clone"));
    }
}
