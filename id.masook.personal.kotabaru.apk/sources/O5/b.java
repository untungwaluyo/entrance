package O5;

import C.c;
import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import f8.C0964u;

public final class b extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4507e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ c f4508f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(c cVar, d dVar) {
        super(2, dVar);
        this.f4508f = cVar;
    }

    public final d d(d dVar, Object obj) {
        return new b(this.f4508f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f4507e;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            this.f4507e = 1;
            obj = c.i(this.f4508f, this);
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
        return ((b) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
