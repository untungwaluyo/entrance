package K0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

public final class f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f3290e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ j f3291f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ x f3292g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(p pVar, x xVar, d dVar) {
        super(2, dVar);
        this.f3291f = (j) pVar;
        this.f3292g = xVar;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [N7.j, V7.p] */
    public final d d(d dVar, Object obj) {
        return new f(this.f3291f, this.f3292g, dVar);
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [N7.j, V7.p] */
    public final Object g(Object obj) {
        Object obj2 = a.f4149a;
        int i6 = this.f3290e;
        if (i6 == 0) {
            c.p(obj);
            this.f3290e = 1;
            obj = this.f3291f.invoke(this.f3292g, this);
            if (obj == obj2) {
                return obj2;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((f) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
