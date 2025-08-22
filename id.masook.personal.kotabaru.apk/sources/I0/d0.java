package I0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

public final class d0 extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2287e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ q0 f2288f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d0(q0 q0Var, d dVar) {
        super(2, dVar);
        this.f2288f = q0Var;
    }

    public final d d(d dVar, Object obj) {
        return new d0(this.f2288f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f2287e;
        if (i6 == 0) {
            c.p(obj);
            this.f2287e = 1;
            if (this.f2288f.f(this) == aVar) {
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
        return ((d0) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
