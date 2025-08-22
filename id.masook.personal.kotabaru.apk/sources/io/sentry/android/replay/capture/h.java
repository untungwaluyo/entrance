package io.sentry.android.replay.capture;

import C0.a;
import E2.e;
import I7.n;
import V7.l;
import android.view.MotionEvent;
import b8.C0420h;
import e7.c;
import io.sentry.C1255t1;
import io.sentry.S1;
import io.sentry.android.core.C1183y;
import io.sentry.android.replay.i;
import io.sentry.android.replay.j;
import io.sentry.android.replay.m;
import io.sentry.android.replay.v;
import io.sentry.m2;
import io.sentry.n2;
import io.sentry.protocol.t;
import io.sentry.rrweb.b;
import io.sentry.transport.d;
import io.sentry.util.g;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;
import k4.u0;
import kotlin.jvm.internal.k;

public final class h extends d {

    /* renamed from: r  reason: collision with root package name */
    public final m2 f18706r;

    /* renamed from: s  reason: collision with root package name */
    public final C1255t1 f18707s;

    /* renamed from: t  reason: collision with root package name */
    public final d f18708t;

    /* renamed from: u  reason: collision with root package name */
    public final g f18709u;

    /* renamed from: v  reason: collision with root package name */
    public final ArrayList f18710v = new ArrayList();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(m2 m2Var, C1255t1 t1Var, d dVar, g gVar, ScheduledExecutorService scheduledExecutorService) {
        super(m2Var, t1Var, dVar, scheduledExecutorService);
        k.f(m2Var, "options");
        k.f(dVar, "dateProvider");
        k.f(gVar, "random");
        this.f18706r = m2Var;
        this.f18707s = t1Var;
        this.f18708t = dVar;
        this.f18709u = gVar;
    }

    public final void a(MotionEvent motionEvent) {
        super.a(motionEvent);
        this.f18708t.getClass();
        long currentTimeMillis = System.currentTimeMillis() - this.f18706r.getSessionReplay().f19313g;
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f18693p;
        k.f(concurrentLinkedDeque, "events");
        Iterator it = concurrentLinkedDeque.iterator();
        k.e(it, "events.iterator()");
        while (it.hasNext()) {
            if (((b) it.next()).f19331b < currentTimeMillis) {
                it.remove();
            }
        }
    }

    public final void b() {
        o("pause", new g(this, 1));
    }

    public final void c(v vVar) {
        o("configuration_changed", new g(this, 0));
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
                O3.b.s(d.h(dVar), m2Var, "CaptureStrategy.runInBackground", new e((Object) cVar, 29));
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
        boolean z10;
        m2 m2Var = this.f18706r;
        Double d9 = m2Var.getSessionReplay().f19308b;
        g gVar = this.f18709u;
        k.f(gVar, "<this>");
        if (d9 == null || d9.doubleValue() < gVar.c()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            m2Var.getLogger().h(S1.INFO, "Replay wasn't sampled by onErrorSampleRate, not capturing for event", new Object[0]);
            return;
        }
        C1255t1 t1Var = this.f18707s;
        if (t1Var != null) {
            t1Var.I(new a(this, 23));
        }
        if (z9) {
            this.f18685g.set(true);
            m2Var.getLogger().h(S1.DEBUG, "Not capturing replay for crashed event, will be captured on next launch", new Object[0]);
            return;
        }
        o("capture_replay", new C0.b((Object) this, (Object) bVar, 6));
    }

    public final n e() {
        boolean z9 = this.f18685g.get();
        m2 m2Var = this.f18706r;
        if (z9) {
            m2Var.getLogger().h(S1.DEBUG, "Not converting to session mode, because the process is about to terminate", new Object[0]);
            return this;
        }
        q qVar = new q(m2Var, this.f18707s, this.f18708t, this.f18682d);
        qVar.f(k(), j(), n2.BUFFER);
        return qVar;
    }

    public final void g(m mVar) {
        this.f18708t.getClass();
        O3.b.s(this.f18682d, this.f18706r, "BufferCaptureStrategy.add_frame", new C1183y(this, mVar, System.currentTimeMillis()));
    }

    public final void o(String str, l lVar) {
        Date g5;
        ArrayList arrayList;
        v l5 = l();
        m2 m2Var = this.f18706r;
        if (l5 == null) {
            m2Var.getLogger().h(S1.DEBUG, "Recorder config is not set, not creating segment for task: ".concat(str), new Object[0]);
            return;
        }
        long j = m2Var.getSessionReplay().f19313g;
        this.f18708t.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        i iVar = this.f18686h;
        if (iVar == null || (arrayList = iVar.f18751h) == null || !(!arrayList.isEmpty())) {
            g5 = u0.g(currentTimeMillis - j);
        } else {
            i iVar2 = this.f18686h;
            k.c(iVar2);
            g5 = u0.g(((j) n.Y(iVar2.f18751h)).f18754b);
        }
        Date date = g5;
        k.e(date, "if (cache?.frames?.isNot…orReplayDuration)\n      }");
        t j5 = j();
        O3.b.s(this.f18682d, m2Var, "BufferCaptureStrategy.".concat(str), new e(this, currentTimeMillis - date.getTime(), date, j5, l5, lVar));
    }

    public final void stop() {
        File file;
        i iVar = this.f18686h;
        if (iVar != null) {
            file = iVar.b();
        } else {
            file = null;
        }
        O3.b.s(this.f18682d, this.f18706r, "BufferCaptureStrategy.stop", new f(file, this, 0));
        super.stop();
    }
}
