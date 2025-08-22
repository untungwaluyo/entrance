package K0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0958n;
import f8.C0964u;

public final class A extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f3270e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0958n f3271f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A(d dVar, C0958n nVar) {
        super(2, dVar);
        this.f3271f = nVar;
    }

    public final d d(d dVar, Object obj) {
        return new A(dVar, this.f3271f);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f3270e;
        if (i6 == 0) {
            c.p(obj);
            this.f3270e = 1;
            obj = this.f3271f.e0(this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((A) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
