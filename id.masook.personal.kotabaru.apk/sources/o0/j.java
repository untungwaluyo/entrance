package O0;

import H7.r;
import I0.L;
import L7.d;
import M7.a;
import V7.l;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

public final class j extends N7.j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4416e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ L f4417f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f4418g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ boolean f4419h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ l f4420i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(L l5, d dVar, l lVar, boolean z9, boolean z10) {
        super(2, dVar);
        this.f4417f = l5;
        this.f4418g = z9;
        this.f4419h = z10;
        this.f4420i = lVar;
    }

    public final d d(d dVar, Object obj) {
        return new j(this.f4417f, dVar, this.f4420i, this.f4418g, this.f4419h);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f4416e;
        if (i6 == 0) {
            c.p(obj);
            boolean z9 = this.f4419h;
            boolean z10 = this.f4418g;
            L l5 = this.f4417f;
            m mVar = new m(l5, (d) null, this.f4420i, z9, z10);
            this.f4416e = 1;
            obj = l5.u(z10, mVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((j) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
