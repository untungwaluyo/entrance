package io.sentry.android.replay.capture;

import b8.C0420h;
import io.sentry.S1;
import io.sentry.android.replay.i;
import io.sentry.android.replay.m;
import io.sentry.android.replay.v;
import io.sentry.m2;
import io.sentry.protocol.t;
import java.util.Date;
import kotlin.jvm.internal.k;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f18714a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m f18715b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f18716c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ v f18717d;

    public /* synthetic */ o(q qVar, m mVar, long j, v vVar) {
        this.f18714a = qVar;
        this.f18715b = mVar;
        this.f18716c = j;
        this.f18717d = vVar;
    }

    public final void run() {
        q qVar = this.f18714a;
        k.f(qVar, "this$0");
        m mVar = this.f18715b;
        i iVar = qVar.f18686h;
        if (iVar != null) {
            mVar.invoke(iVar, Long.valueOf(this.f18716c));
        }
        C0420h hVar = d.f18678q[1];
        b bVar = qVar.j;
        bVar.getClass();
        k.f(hVar, "property");
        Date date = (Date) bVar.f18673a.get();
        m2 m2Var = qVar.f18720r;
        if (date == null) {
            m2Var.getLogger().h(S1.DEBUG, "Segment timestamp is not set, not recording frame", new Object[0]);
        } else if (qVar.f18685g.get()) {
            m2Var.getLogger().h(S1.DEBUG, "Not capturing segment, because the app is terminating, will be captured on next launch", new Object[0]);
        } else {
            v vVar = this.f18717d;
            if (vVar == null) {
                m2Var.getLogger().h(S1.DEBUG, "Recorder config is not set, not recording frame", new Object[0]);
                return;
            }
            qVar.f18722t.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - date.getTime() >= m2Var.getSessionReplay().f19314h) {
                long j = m2Var.getSessionReplay().f19314h;
                t j5 = qVar.j();
                int k2 = qVar.k();
                int i6 = vVar.f18793e;
                int i9 = vVar.f18794f;
                m i10 = d.i(qVar, j, date, j5, k2, vVar.f18790b, vVar.f18789a, i6, i9);
                if (i10 instanceof k) {
                    k kVar = (k) i10;
                    k.a(kVar, qVar.f18721s);
                    qVar.m(qVar.k() + 1);
                    qVar.n(kVar.f18711a.f19061u);
                }
            }
            if (currentTimeMillis - qVar.f18688k.get() >= m2Var.getSessionReplay().f19315i) {
                m2Var.getReplayController().stop();
                m2Var.getLogger().h(S1.INFO, "Session replay deadline exceeded (1h), stopping recording", new Object[0]);
            }
        }
    }
}
