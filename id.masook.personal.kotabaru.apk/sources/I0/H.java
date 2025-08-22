package I0;

import H7.r;
import S0.a;
import V7.l;
import kotlin.jvm.internal.k;

public final /* synthetic */ class H implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2173a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ L f2174b;

    public /* synthetic */ H(L l5, int i6) {
        this.f2173a = i6;
        this.f2174b = l5;
    }

    public final Object invoke(Object obj) {
        switch (this.f2173a) {
            case 0:
                k.f((a) obj, "it");
                L l5 = this.f2174b;
                l5.k().i0().H();
                if (!l5.o()) {
                    C0057n j = l5.j();
                    j.f2348c.e(j.f2352g, j.f2353h);
                }
                return r.f2055a;
            default:
                C0044a aVar = (C0044a) obj;
                k.f(aVar, "config");
                return this.f2174b.f(aVar);
        }
    }
}
