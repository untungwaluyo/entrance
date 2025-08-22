package I0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import java.util.Set;

public final class k0 extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2324e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ q0 f2325f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0050g f2326g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k0(q0 q0Var, C0050g gVar, d dVar) {
        super(2, dVar);
        this.f2325f = q0Var;
        this.f2326g = gVar;
    }

    public final d d(d dVar, Object obj) {
        return new k0(this.f2325f, this.f2326g, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f2324e;
        C0050g gVar = this.f2326g;
        if (i6 == 0) {
            c.p(obj);
            q0 q0Var = this.f2325f;
            this.f2324e = 1;
            obj = q0.b(q0Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Throwable th) {
                gVar.invoke();
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Set set = (Set) obj;
        gVar.invoke();
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((k0) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
