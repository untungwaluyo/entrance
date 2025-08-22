package T6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import e6.C0874a;
import e6.C0875b;
import f8.C0964u;
import f8.C0966w;
import m8.e;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f5505e;

    /* renamed from: f  reason: collision with root package name */
    public int f5506f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ d f5507g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(d dVar, d dVar2) {
        super(2, dVar2);
        this.f5507g = dVar;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f5507g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f5506f;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            d dVar = this.f5507g;
            F f10 = dVar.f5509c;
            this.f5505e = f10;
            this.f5506f = 1;
            C0875b bVar = dVar.f5508b;
            bVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new C0874a(bVar, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f5505e;
            com.bumptech.glide.c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
