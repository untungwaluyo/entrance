package f8;

import N7.c;
import c1.K;

/* renamed from: f8.n  reason: case insensitive filesystem */
public final class C0958n extends e0 implements C0957m {
    public final Object e0(c cVar) {
        Object obj;
        do {
            obj = e0.f16239a.get(this);
            if (!(obj instanceof U)) {
                if (!(obj instanceof C0960p)) {
                    return C0966w.x(obj);
                }
                throw ((C0960p) obj).f16264a;
            }
        } while (a0(obj) < 0);
        b0 b0Var = new b0(K.p(cVar), this);
        b0Var.u();
        b0Var.x(new C0949e(C0966w.o(this, true, new C0954j(b0Var, 3)), 2));
        return b0Var.t();
    }
}
