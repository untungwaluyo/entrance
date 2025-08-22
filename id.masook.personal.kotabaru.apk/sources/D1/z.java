package d1;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

public final class z extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f15649e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ E f15650f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z(E e9, d dVar) {
        super(2, dVar);
        this.f15650f = e9;
    }

    public final d d(d dVar, Object obj) {
        return new z(this.f15650f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f15649e;
        if (i6 == 0) {
            c.p(obj);
            this.f15649e = 1;
            obj = E.a(this.f15650f, this);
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
        return ((z) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
