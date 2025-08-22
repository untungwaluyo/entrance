package M4;

import G7.a;
import L7.i;
import P4.b;
import P4.c;
import Q4.g;
import f0.C0901h;

public final class M implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3961a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final a f3962b;

    /* renamed from: c  reason: collision with root package name */
    public final c f3963c;

    public M(a aVar, c cVar) {
        this.f3962b = aVar;
        this.f3963c = cVar;
    }

    public final Object get() {
        switch (this.f3961a) {
            case 0:
                return new L((i) this.f3963c.f4574a, (C0901h) this.f3962b.get());
            default:
                return new g((C0120b) this.f3962b.get(), (i) this.f3963c.f4574a);
        }
    }

    public M(c cVar, a aVar) {
        this.f3963c = cVar;
        this.f3962b = aVar;
    }
}
