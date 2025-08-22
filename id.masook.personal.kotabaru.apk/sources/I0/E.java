package I0;

import L0.a;
import S0.b;
import T0.c;

public final class E extends b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ G f2163b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public E(G g5, int i6) {
        super(i6);
        this.f2163b = g5;
    }

    public final void h(c cVar) {
        this.f2163b.d(new a(cVar));
    }

    public final void i(c cVar, int i6, int i9) {
        k(cVar, i6, i9);
    }

    public final void j(c cVar) {
        a aVar = new a(cVar);
        G g5 = this.f2163b;
        g5.f(aVar);
        g5.f2172g = cVar;
    }

    public final void k(c cVar, int i6, int i9) {
        this.f2163b.e(new a(cVar), i6, i9);
    }
}
