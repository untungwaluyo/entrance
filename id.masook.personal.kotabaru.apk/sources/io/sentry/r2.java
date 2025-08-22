package io.sentry;

import java.util.TimerTask;

public final class r2 extends TimerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19319a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t2 f19320b;

    public /* synthetic */ r2(t2 t2Var, int i6) {
        this.f19319a = i6;
        this.f19320b = t2Var;
    }

    public final void run() {
        boolean z9;
        switch (this.f19319a) {
            case 0:
                t2 t2Var = this.f19320b;
                A2 m4 = t2Var.m();
                if (m4 == null) {
                    m4 = A2.OK;
                }
                t2Var.p(m4, (E1) null);
                t2Var.f19407l.set(false);
                return;
            default:
                t2 t2Var2 = this.f19320b;
                A2 m9 = t2Var2.m();
                if (m9 == null) {
                    m9 = A2.DEADLINE_EXCEEDED;
                }
                if (t2Var2.f19413r.f18054h != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                t2Var2.h(m9, z9, (F) null);
                t2Var2.f19408m.set(false);
                return;
        }
    }
}
