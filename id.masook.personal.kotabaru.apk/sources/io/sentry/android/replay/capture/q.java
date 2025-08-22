package io.sentry.android.replay.capture;

import C0.a;
import E2.e;
import O3.b;
import V7.l;
import b8.C0420h;
import e7.c;
import io.sentry.C1255t1;
import io.sentry.S1;
import io.sentry.android.replay.i;
import io.sentry.android.replay.m;
import io.sentry.android.replay.v;
import io.sentry.m2;
import io.sentry.n2;
import io.sentry.protocol.t;
import io.sentry.transport.d;
import java.io.File;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.k;

public final class q extends d {

    /* renamed from: r  reason: collision with root package name */
    public final m2 f18720r;

    /* renamed from: s  reason: collision with root package name */
    public final C1255t1 f18721s;

    /* renamed from: t  reason: collision with root package name */
    public final d f18722t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q(m2 m2Var, C1255t1 t1Var, d dVar, ScheduledExecutorService scheduledExecutorService) {
        super(m2Var, t1Var, dVar, scheduledExecutorService);
        k.f(m2Var, "options");
        k.f(dVar, "dateProvider");
        this.f18720r = m2Var;
        this.f18721s = t1Var;
        this.f18722t = dVar;
    }

    public final void b() {
        o("pause", new p(this, 1));
    }

    public final void c(v vVar) {
        o("onConfigurationChanged", new p(this, 0));
        C0420h hVar = d.f18678q[0];
        b bVar = this.f18687i;
        bVar.getClass();
        k.f(hVar, "property");
        Object andSet = bVar.f18673a.getAndSet(vVar);
        if (!k.a(andSet, vVar)) {
            c cVar = new c(andSet, vVar, bVar.f18675c, 6);
            d dVar = bVar.f18674b;
            boolean c9 = dVar.f18679a.getThreadChecker().c();
            m2 m2Var = dVar.f18679a;
            if (c9) {
                b.s(d.h(dVar), m2Var, "CaptureStrategy.runInBackground", new e((Object) cVar, 29));
                return;
            }
            try {
                cVar.invoke();
            } catch (Throwable th) {
                m2Var.getLogger().q(S1.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }
    }

    public final void d(boolean z9, B7.b bVar) {
        m2 m2Var = this.f18720r;
        if (m2Var.getSessionReplay().f19317l) {
            m2Var.getLogger().h(S1.DEBUG, "Replay is already running in 'session' mode, not capturing for event", new Object[0]);
        }
        this.f18685g.set(z9);
    }

    public final n e() {
        return this;
    }

    public final void f(int i6, t tVar, n2 n2Var) {
        k.f(tVar, "replayId");
        super.f(i6, tVar, n2Var);
        C1255t1 t1Var = this.f18721s;
        if (t1Var != null) {
            t1Var.I(new a(this, 24));
        }
    }

    public final void g(m mVar) {
        v l5 = l();
        this.f18722t.getClass();
        b.s(this.f18682d, this.f18720r, "SessionCaptureStrategy.add_frame", new o(this, mVar, System.currentTimeMillis(), l5));
    }

    public final void o(String str, l lVar) {
        v l5 = l();
        m2 m2Var = this.f18720r;
        if (l5 == null) {
            m2Var.getLogger().h(S1.DEBUG, "Recorder config is not set, not creating segment for task: ".concat(str), new Object[0]);
            return;
        }
        this.f18722t.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C0420h hVar = d.f18678q[1];
        b bVar = this.j;
        bVar.getClass();
        k.f(hVar, "property");
        Date date = (Date) bVar.f18673a.get();
        if (date != null) {
            t j = j();
            b.s(this.f18682d, m2Var, "SessionCaptureStrategy.".concat(str), new e(this, currentTimeMillis - date.getTime(), date, j, l5, lVar));
        }
    }

    public final void stop() {
        File file;
        i iVar = this.f18686h;
        if (iVar != null) {
            file = iVar.b();
        } else {
            file = null;
        }
        o("stop", new C0.b((Object) this, (Object) file, 8));
        C1255t1 t1Var = this.f18721s;
        if (t1Var != null) {
            t1Var.I(new X0.l(21));
        }
        super.stop();
    }
}
