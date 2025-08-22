package androidx.lifecycle;

public final class A extends B implements C0320t {

    /* renamed from: e  reason: collision with root package name */
    public final C0322v f7551e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C f7552f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A(C c9, C0322v vVar, G g5) {
        super(c9, g5);
        this.f7552f = c9;
        this.f7551e = vVar;
    }

    public final void a(C0322v vVar, C0315n nVar) {
        C0322v vVar2 = this.f7551e;
        C0316o oVar = vVar2.h().f7642d;
        if (oVar == C0316o.f7626a) {
            this.f7552f.i(this.f7553a);
            return;
        }
        C0316o oVar2 = null;
        while (oVar2 != oVar) {
            b(e());
            oVar2 = oVar;
            oVar = vVar2.h().f7642d;
        }
    }

    public final void c() {
        this.f7551e.h().f(this);
    }

    public final boolean d(C0322v vVar) {
        if (this.f7551e == vVar) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (this.f7551e.h().f7642d.compareTo(C0316o.f7629d) >= 0) {
            return true;
        }
        return false;
    }
}
