package I0;

import H7.r;
import L7.d;
import L7.e;
import L7.f;
import L7.g;
import L7.i;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0952h;
import f8.C0964u;
import f8.C0966w;
import id.masook.masookpersonal.data.local.db.MasookDB_Impl;
import k8.w;
import kotlin.jvm.internal.k;

public final class M extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2210e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f2211f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ MasookDB_Impl f2212g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C0952h f2213h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ O f2214i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public M(MasookDB_Impl masookDB_Impl, C0952h hVar, O o5, d dVar) {
        super(2, dVar);
        this.f2212g = masookDB_Impl;
        this.f2213h = hVar;
        this.f2214i = o5;
    }

    public final d d(d dVar, Object obj) {
        M m4 = new M(this.f2212g, this.f2213h, this.f2214i, dVar);
        m4.f2211f = obj;
        return m4;
    }

    public final Object g(Object obj) {
        d dVar;
        a aVar = a.f4149a;
        int i6 = this.f2210e;
        if (i6 == 0) {
            c.p(obj);
            g u9 = ((C0964u) this.f2211f).n().u(e.f3821a);
            k.c(u9);
            f fVar = (f) u9;
            X x = new X(fVar);
            i o5 = Q2.e.w((L7.a) fVar, x).o(new w(Integer.valueOf(System.identityHashCode(x)), this.f2212g.j));
            C0952h hVar = this.f2213h;
            this.f2211f = hVar;
            this.f2210e = 1;
            obj = C0966w.z(o5, this.f2214i, this);
            if (obj == aVar) {
                return aVar;
            }
            dVar = hVar;
        } else if (i6 == 1) {
            dVar = (d) this.f2211f;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((M) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
