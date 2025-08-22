package f8;

import L7.d;

public final class b0 extends C0952h {

    /* renamed from: i  reason: collision with root package name */
    public final C0958n f16226i;

    public b0(d dVar, C0958n nVar) {
        super(1, dVar);
        this.f16226i = nVar;
    }

    public final String A() {
        return "AwaitContinuation";
    }

    public final Throwable r(e0 e0Var) {
        Throwable d9;
        C0958n nVar = this.f16226i;
        nVar.getClass();
        Object obj = e0.f16239a.get(nVar);
        if ((obj instanceof d0) && (d9 = ((d0) obj).d()) != null) {
            return d9;
        }
        if (obj instanceof C0960p) {
            return ((C0960p) obj).f16264a;
        }
        return e0Var.t();
    }
}
