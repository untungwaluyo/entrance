package v6;

import H7.r;
import L7.d;
import M7.a;
import U5.f;
import U5.k;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

public final class j extends N7.j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f23719e;

    /* renamed from: f  reason: collision with root package name */
    public int f23720f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o f23721g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f23722h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(o oVar, String str, d dVar) {
        super(2, dVar);
        this.f23721g = oVar;
        this.f23722h = str;
    }

    public final d d(d dVar, Object obj) {
        return new j(this.f23721g, this.f23722h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f23720f;
        if (i6 == 0) {
            c.p(obj);
            o oVar = this.f23721g;
            F f10 = oVar.f23759I;
            this.f23719e = f10;
            this.f23720f = 1;
            k kVar = oVar.f23762b;
            kVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new f(kVar, this.f23722h, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f23719e;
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
