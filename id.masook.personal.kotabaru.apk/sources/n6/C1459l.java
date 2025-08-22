package n6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import W5.g;
import W5.l;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

/* renamed from: n6.l  reason: case insensitive filesystem */
public final class C1459l extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20900e;

    /* renamed from: f  reason: collision with root package name */
    public int f20901f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1465r f20902g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1459l(C1465r rVar, d dVar) {
        super(2, dVar);
        this.f20902g = rVar;
    }

    public final d d(d dVar, Object obj) {
        return new C1459l(this.f20902g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20901f;
        if (i6 == 0) {
            c.p(obj);
            C1465r rVar = this.f20902g;
            F f10 = rVar.f20937r;
            this.f20900e = f10;
            this.f20901f = 1;
            l lVar = rVar.f20922b;
            lVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new g(lVar, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20900e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1459l) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
