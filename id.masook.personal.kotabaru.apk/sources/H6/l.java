package H6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import Z5.e;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import q8.C1660z;

public final class l extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f2027e;

    /* renamed from: f  reason: collision with root package name */
    public int f2028f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ m f2029g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C1660z f2030h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(m mVar, C1660z zVar, d dVar) {
        super(2, dVar);
        this.f2029g = mVar;
        this.f2030h = zVar;
    }

    public final d d(d dVar, Object obj) {
        return new l(this.f2029g, this.f2030h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f2028f;
        if (i6 == 0) {
            c.p(obj);
            m mVar = this.f2029g;
            F f10 = mVar.f2032c;
            this.f2027e = f10;
            this.f2028f = 1;
            e eVar = mVar.f2031b;
            eVar.getClass();
            m8.e eVar2 = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new Z5.d(eVar, this.f2030h, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f2027e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((l) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
