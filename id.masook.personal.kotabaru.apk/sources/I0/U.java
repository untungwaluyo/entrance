package I0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

public final class U extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2238e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C f2239f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public U(C c9, d dVar) {
        super(2, dVar);
        this.f2239f = c9;
    }

    public final d d(d dVar, Object obj) {
        return new U(this.f2239f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f2238e;
        if (i6 == 0) {
            c.p(obj);
            this.f2238e = 1;
            if (C.l(this.f2239f, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((U) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
