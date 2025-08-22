package I0;

import H7.r;
import N0.b;
import V7.a;

/* renamed from: I0.g  reason: case insensitive filesystem */
public final /* synthetic */ class C0050g implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2300a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0057n f2301b;

    public /* synthetic */ C0050g(C0057n nVar, int i6) {
        this.f2300a = i6;
        this.f2301b = nVar;
    }

    public final Object invoke() {
        boolean z9;
        switch (this.f2300a) {
            case 0:
                b bVar = this.f2301b.f2351f;
                if (bVar != null) {
                    bVar.c();
                }
                return r.f2055a;
            case 1:
                b bVar2 = this.f2301b.f2351f;
                if (bVar2 != null) {
                    bVar2.a();
                }
                return r.f2055a;
            default:
                C0057n nVar = this.f2301b;
                if (!nVar.f2346a.n() || nVar.f2346a.r()) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
        }
    }
}
