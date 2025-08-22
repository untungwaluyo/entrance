package I0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

public final class S extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2235e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C f2236f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public S(C c9, d dVar) {
        super(2, dVar);
        this.f2236f = c9;
    }

    public final d d(d dVar, Object obj) {
        return new S(this.f2236f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f2235e;
        if (i6 == 0) {
            c.p(obj);
            this.f2235e = 1;
            if (C.l(this.f2236f, this) == aVar) {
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
        return ((S) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
