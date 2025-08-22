package P6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;

public final class h extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f4608e;

    /* renamed from: f  reason: collision with root package name */
    public int f4609f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ l f4610g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f4611h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(l lVar, int i6, d dVar) {
        super(2, dVar);
        this.f4610g = lVar;
        this.f4611h = i6;
    }

    public final d d(d dVar, Object obj) {
        return new h(this.f4610g, this.f4611h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f4609f;
        if (i6 == 0) {
            c.p(obj);
            l lVar = this.f4610g;
            F f10 = lVar.f4625d;
            this.f4608e = f10;
            this.f4609f = 1;
            obj = lVar.f4623b.a(this.f4611h, this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f4608e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.k(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((h) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
