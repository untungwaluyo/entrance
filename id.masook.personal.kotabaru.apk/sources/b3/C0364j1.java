package b3;

import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: b3.j1  reason: case insensitive filesystem */
public final class C0364j1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8615a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ K f8616b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0373m1 f8617c;

    public C0364j1(C0373m1 m1Var, K k2, int i6) {
        this.f8615a = i6;
        switch (i6) {
            case 1:
                this.f8616b = k2;
                Objects.requireNonNull(m1Var);
                this.f8617c = m1Var;
                return;
            default:
                this.f8616b = k2;
                this.f8617c = m1Var;
                return;
        }
    }

    private final void a() {
        C0373m1 m1Var = this.f8617c;
        synchronized (m1Var) {
            try {
                m1Var.f8652a = false;
                C0376n1 n1Var = m1Var.f8654c;
                if (!n1Var.D()) {
                    Y y8 = ((C0389s0) n1Var.f2148b).f8737f;
                    C0389s0.l(y8);
                    y8.f8428o.a("Connected to service");
                    K k2 = this.f8616b;
                    n1Var.m();
                    n1Var.f8662e = k2;
                    n1Var.z();
                    n1Var.B();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void run() {
        switch (this.f8615a) {
            case 0:
                a();
                return;
            default:
                C0373m1 m1Var = this.f8617c;
                synchronized (m1Var) {
                    try {
                        m1Var.f8652a = false;
                        C0376n1 n1Var = m1Var.f8654c;
                        if (!n1Var.D()) {
                            Y y8 = ((C0389s0) n1Var.f2148b).f8737f;
                            C0389s0.l(y8);
                            y8.f8427n.a("Connected to remote service");
                            K k2 = this.f8616b;
                            n1Var.m();
                            n1Var.f8662e = k2;
                            n1Var.z();
                            n1Var.B();
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                            break;
                        }
                    }
                }
                C0376n1 n1Var2 = this.f8617c.f8654c;
                ScheduledExecutorService scheduledExecutorService = n1Var2.f8665h;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    n1Var2.f8665h = null;
                    return;
                }
                return;
        }
    }
}
