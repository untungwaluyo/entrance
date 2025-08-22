package n6;

import A6.i;
import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;

/* renamed from: n6.e  reason: case insensitive filesystem */
public final class C1452e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f20858e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C1454g f20859f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1452e(C1454g gVar, d dVar) {
        super(2, dVar);
        this.f20859f = gVar;
    }

    public final d d(d dVar, Object obj) {
        return new C1452e(this.f20859f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f20858e;
        r rVar = r.f2055a;
        if (i6 == 0) {
            c.p(obj);
            this.f20858e = 1;
            if (C0966w.g(3000, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else if (i6 == 2) {
            c.p(obj);
            return rVar;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.f20858e = 2;
        C1454g gVar = this.f20859f;
        gVar.getClass();
        try {
            gVar.d0().f20934o.d(gVar.s(), new i(new C1448a(gVar, 3), 24));
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        if (rVar == aVar) {
            return aVar;
        }
        return rVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1452e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
