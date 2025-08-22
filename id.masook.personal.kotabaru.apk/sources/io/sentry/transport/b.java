package io.sentry.transport;

import K5.e;
import a.C0252a;
import com.google.android.gms.internal.measurement.A1;
import io.sentry.C1219j1;
import io.sentry.F;
import io.sentry.G1;
import io.sentry.S1;
import io.sentry.cache.c;
import io.sentry.clientreport.d;
import io.sentry.hints.g;
import io.sentry.hints.j;
import io.sentry.m2;
import java.io.IOException;
import k4.u0;

public final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final C1219j1 f19416a;

    /* renamed from: b  reason: collision with root package name */
    public final F f19417b;

    /* renamed from: c  reason: collision with root package name */
    public final c f19418c;

    /* renamed from: d  reason: collision with root package name */
    public final q f19419d = new q(-1);

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ c f19420e;

    public b(c cVar, C1219j1 j1Var, F f9, c cVar2) {
        this.f19420e = cVar;
        u0.y(j1Var, "Envelope is required.");
        this.f19416a = j1Var;
        this.f19417b = f9;
        u0.y(cVar2, "EnvelopeCache is required.");
        this.f19418c = cVar2;
    }

    public static /* synthetic */ void a(b bVar, C0252a aVar, j jVar) {
        bVar.f19420e.f19423c.getLogger().h(S1.DEBUG, "Marking envelope submission result: %s", Boolean.valueOf(aVar.u()));
        jVar.b(aVar.u());
    }

    public final C0252a b() {
        C1219j1 j1Var = this.f19416a;
        ((G1) j1Var.f19015b).f18065d = null;
        c cVar = this.f19418c;
        F f9 = this.f19417b;
        cVar.d(j1Var, f9);
        Object m4 = A1.m(f9);
        boolean isInstance = io.sentry.hints.c.class.isInstance(A1.m(f9));
        c cVar2 = this.f19420e;
        if (isInstance && m4 != null) {
            io.sentry.hints.c cVar3 = (io.sentry.hints.c) m4;
            if (cVar3.f(((G1) j1Var.f19015b).f18062a)) {
                cVar3.f18967a.countDown();
                cVar2.f19423c.getLogger().h(S1.DEBUG, "Disk flush envelope fired", new Object[0]);
            } else {
                cVar2.f19423c.getLogger().h(S1.DEBUG, "Not firing envelope flush as there's an ongoing transaction", new Object[0]);
            }
        }
        boolean a3 = cVar2.f19425e.a();
        m2 m2Var = cVar2.f19423c;
        Class<g> cls = g.class;
        if (a3) {
            C1219j1 j = m2Var.getClientReportRecorder().j(j1Var);
            try {
                ((G1) j.f19015b).f18065d = u0.g(Double.valueOf(((double) m2Var.getDateProvider().a().d()) / 1000000.0d).longValue());
                C0252a d9 = cVar2.f19426f.d(j);
                if (d9.u()) {
                    cVar.e(j1Var);
                    return d9;
                }
                String str = "The transport failed to send the envelope with response code " + d9.t();
                m2Var.getLogger().h(S1.ERROR, str, new Object[0]);
                if (d9.t() >= 400 && d9.t() != 429) {
                    Object m9 = A1.m(f9);
                    if (!cls.isInstance(A1.m(f9)) || m9 == null) {
                        m2Var.getClientReportRecorder().k(d.NETWORK_ERROR, j);
                    }
                }
                throw new IllegalStateException(str);
            } catch (IOException e9) {
                Object m10 = A1.m(f9);
                if (!cls.isInstance(A1.m(f9)) || m10 == null) {
                    e.u(cls, m10, m2Var.getLogger());
                    m2Var.getClientReportRecorder().k(d.NETWORK_ERROR, j);
                } else {
                    ((g) m10).e(true);
                }
                throw new IllegalStateException("Sending the event failed.", e9);
            }
        } else {
            Object m11 = A1.m(f9);
            if (!cls.isInstance(A1.m(f9)) || m11 == null) {
                e.u(cls, m11, m2Var.getLogger());
                m2Var.getClientReportRecorder().k(d.NETWORK_ERROR, j1Var);
            } else {
                ((g) m11).e(true);
            }
            return this.f19419d;
        }
    }

    public final void run() {
        Class<j> cls = j.class;
        this.f19420e.f19427g = this;
        C0252a aVar = this.f19419d;
        try {
            aVar = b();
            this.f19420e.f19423c.getLogger().h(S1.DEBUG, "Envelope flushed", new Object[0]);
            F f9 = this.f19417b;
            Object m4 = A1.m(f9);
            if (cls.isInstance(A1.m(f9)) && m4 != null) {
                a(this, aVar, (j) m4);
            }
            this.f19420e.f19427g = null;
        } catch (Throwable th) {
            F f10 = this.f19417b;
            Object m9 = A1.m(f10);
            if (cls.isInstance(A1.m(f10)) && m9 != null) {
                a(this, aVar, (j) m9);
            }
            this.f19420e.f19427g = null;
            throw th;
        }
    }
}
