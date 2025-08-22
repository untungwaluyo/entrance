package I0;

import K0.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;

public final class i0 extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2315e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f2316f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ q0 f2317g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i0(q0 q0Var, d dVar) {
        super(2, dVar);
        this.f2317g = q0Var;
    }

    public final d d(d dVar, Object obj) {
        i0 i0Var = new i0(this.f2317g, dVar);
        i0Var.f2316f = obj;
        return i0Var;
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f2315e;
        if (i6 == 0) {
            c.p(obj);
            this.f2315e = 1;
            obj = q0.a(this.f2317g, (r) this.f2316f, this);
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
        return ((i0) d((d) obj2, (r) obj)).g(H7.r.f2055a);
    }
}
