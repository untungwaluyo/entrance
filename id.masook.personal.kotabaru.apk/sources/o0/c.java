package O0;

import H7.r;
import I0.L;
import L7.d;
import M7.a;
import N7.j;
import V7.l;
import V7.p;
import f8.C0964u;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4388e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ L f4389f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f4390g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ boolean f4391h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ l f4392i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(L l5, d dVar, l lVar, boolean z9, boolean z10) {
        super(2, dVar);
        this.f4389f = l5;
        this.f4390g = z9;
        this.f4391h = z10;
        this.f4392i = lVar;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f4389f, dVar, this.f4392i, this.f4390g, this.f4391h);
    }

    public final Object g(Object obj) {
        boolean z9;
        a aVar = a.f4149a;
        int i6 = this.f4388e;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            L l5 = this.f4389f;
            if ((!l5.n() || !l5.o()) && this.f4390g) {
                z9 = true;
            } else {
                z9 = false;
            }
            l lVar = this.f4392i;
            boolean z10 = this.f4391h;
            L l7 = this.f4389f;
            b bVar = new b(l7, (d) null, lVar, z9, z10);
            this.f4388e = 1;
            obj = l7.u(z10, bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            com.bumptech.glide.c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
