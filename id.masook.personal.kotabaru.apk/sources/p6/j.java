package P6;

import H7.r;
import L7.d;
import M7.a;
import V7.p;
import a6.C0268e;
import a6.C0270g;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

public final class j extends N7.j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f4615e;

    /* renamed from: f  reason: collision with root package name */
    public int f4616f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ l f4617g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(l lVar, d dVar) {
        super(2, dVar);
        this.f4617g = lVar;
    }

    public final d d(d dVar, Object obj) {
        return new j(this.f4617g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f4616f;
        if (i6 == 0) {
            c.p(obj);
            l lVar = this.f4617g;
            F f10 = lVar.f4630i;
            this.f4615e = f10;
            this.f4616f = 1;
            C0270g gVar = lVar.f4623b;
            gVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new C0268e(gVar, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f4615e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((j) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
