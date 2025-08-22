package b3;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public final class K0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8222a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f8223b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ R0 f8224c;

    public K0(R0 r02, long j, int i6) {
        this.f8222a = i6;
        switch (i6) {
            case 1:
                this.f8223b = j;
                Objects.requireNonNull(r02);
                this.f8224c = r02;
                return;
            default:
                this.f8223b = j;
                Objects.requireNonNull(r02);
                this.f8224c = r02;
                return;
        }
    }

    public final void run() {
        switch (this.f8222a) {
            case 0:
                C0389s0 s0Var = (C0389s0) this.f8224c.f2148b;
                C0357h0 h0Var = s0Var.f8736e;
                C0389s0.j(h0Var);
                C0354g0 g0Var = h0Var.f8591l;
                long j = this.f8223b;
                g0Var.b(j);
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.f8427n.b(Long.valueOf(j), "Session timeout duration set");
                return;
            default:
                R0 r02 = this.f8224c;
                r02.m();
                r02.n();
                C0389s0 s0Var2 = (C0389s0) r02.f2148b;
                Y y9 = s0Var2.f8737f;
                C0389s0.l(y9);
                y9.f8427n.a("Resetting analytics data (FE)");
                v1 v1Var = s0Var2.f8739h;
                C0389s0.k(v1Var);
                v1Var.m();
                u1 u1Var = v1Var.f8792g;
                ((t1) u1Var.f8780c).c();
                ((C0389s0) ((v1) u1Var.f8781d).f2148b).f8741k.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                u1Var.f8778a = elapsedRealtime;
                u1Var.f8779b = elapsedRealtime;
                s0Var2.q().r();
                boolean z9 = !s0Var2.b();
                C0357h0 h0Var2 = s0Var2.f8736e;
                C0389s0.j(h0Var2);
                h0Var2.f8587g.b(this.f8223b);
                C0389s0 s0Var3 = (C0389s0) h0Var2.f2148b;
                C0357h0 h0Var3 = s0Var3.f8736e;
                C0389s0.j(h0Var3);
                if (!TextUtils.isEmpty(h0Var3.f8602w.r())) {
                    h0Var2.f8602w.s((String) null);
                }
                h0Var2.f8596q.b(0);
                h0Var2.f8597r.b(0);
                if (!s0Var3.f8735d.z()) {
                    h0Var2.v(z9);
                }
                h0Var2.x.s((String) null);
                h0Var2.f8603y.b(0);
                h0Var2.f8604z.C((Bundle) null);
                C0376n1 o5 = s0Var2.o();
                o5.m();
                o5.n();
                R1 C2 = o5.C(false);
                o5.y();
                ((C0389s0) o5.f2148b).n().q();
                o5.A(new C0358h1(o5, C2, 0));
                C0389s0.k(v1Var);
                v1Var.f8791f.H();
                r02.f8343t = z9;
                s0Var2.o().q(new AtomicReference());
                return;
        }
    }
}
