package f0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

/* renamed from: f0.G  reason: case insensitive filesystem */
public final class C0889G extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f15964e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ j f15965f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0896c f15966g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0889G(p pVar, C0896c cVar, d dVar) {
        super(2, dVar);
        this.f15965f = (j) pVar;
        this.f15966g = cVar;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [N7.j, V7.p] */
    public final d d(d dVar, Object obj) {
        return new C0889G(this.f15965f, this.f15966g, dVar);
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [N7.j, V7.p] */
    public final Object g(Object obj) {
        Object obj2 = a.f4149a;
        int i6 = this.f15964e;
        if (i6 == 0) {
            c.p(obj);
            Object obj3 = this.f15966g.f16028b;
            this.f15964e = 1;
            obj = this.f15965f.invoke(obj3, this);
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
        return ((C0889G) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
