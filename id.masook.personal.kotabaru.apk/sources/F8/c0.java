package f8;

import k8.i;

public final class c0 extends a0 {

    /* renamed from: e  reason: collision with root package name */
    public final e0 f16229e;

    /* renamed from: f  reason: collision with root package name */
    public final d0 f16230f;

    /* renamed from: g  reason: collision with root package name */
    public final C0956l f16231g;

    /* renamed from: h  reason: collision with root package name */
    public final Object f16232h;

    public c0(e0 e0Var, d0 d0Var, C0956l lVar, Object obj) {
        this.f16229e = e0Var;
        this.f16230f = d0Var;
        this.f16231g = lVar;
        this.f16232h = obj;
    }

    public final boolean j() {
        return false;
    }

    public final void k(Throwable th) {
        C0956l lVar = this.f16231g;
        e0 e0Var = this.f16229e;
        e0Var.getClass();
        C0956l U9 = e0.U(lVar);
        d0 d0Var = this.f16230f;
        Object obj = this.f16232h;
        if (U9 == null || !e0Var.d0(d0Var, U9, obj)) {
            d0Var.f16236a.d(new i(2), 2);
            C0956l U10 = e0.U(lVar);
            if (U10 == null || !e0Var.d0(d0Var, U10, obj)) {
                e0Var.v(e0Var.F(d0Var, obj));
            }
        }
    }
}
