package M4;

import C4.e;
import G7.a;
import L7.i;
import P4.b;
import P4.c;
import Q4.j;
import V3.g;

public final class V implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3991a;

    /* renamed from: b  reason: collision with root package name */
    public final c f3992b;

    /* renamed from: c  reason: collision with root package name */
    public final c f3993c;

    /* renamed from: d  reason: collision with root package name */
    public final a f3994d;

    /* renamed from: e  reason: collision with root package name */
    public final a f3995e;

    /* renamed from: f  reason: collision with root package name */
    public final a f3996f;

    public /* synthetic */ V(c cVar, c cVar2, a aVar, a aVar2, a aVar3, int i6) {
        this.f3991a = i6;
        this.f3992b = cVar;
        this.f3993c = cVar2;
        this.f3994d = aVar;
        this.f3995e = aVar2;
        this.f3996f = aVar3;
    }

    public final Object get() {
        P4.a aVar;
        switch (this.f3991a) {
            case 0:
                return new U((g) this.f3992b.f4574a, (e) this.f3993c.f4574a, (j) this.f3994d.get(), (C0130l) this.f3995e.get(), (i) ((c) this.f3996f).f4574a);
            default:
                i iVar = (i) this.f3992b.f4574a;
                e eVar = (e) this.f3993c.f4574a;
                C0120b bVar = (C0120b) this.f3994d.get();
                Q4.g gVar = (Q4.g) this.f3995e.get();
                a aVar2 = this.f3996f;
                if (aVar2 instanceof O4.a) {
                    aVar = (O4.a) aVar2;
                } else {
                    aVar = new P4.a(aVar2);
                }
                return new Q4.e(iVar, eVar, bVar, gVar, aVar);
        }
    }
}
