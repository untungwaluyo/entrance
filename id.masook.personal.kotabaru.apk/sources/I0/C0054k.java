package I0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

/* renamed from: I0.k  reason: case insensitive filesystem */
public final class C0054k extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2322e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0057n f2323f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0054k(C0057n nVar, d dVar) {
        super(2, dVar);
        this.f2323f = nVar;
    }

    public final d d(d dVar, Object obj) {
        return new C0054k(this.f2323f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f2322e;
        if (i6 == 0) {
            c.p(obj);
            q0 q0Var = this.f2323f.f2348c;
            this.f2322e = 1;
            if (q0Var.f(this) == aVar) {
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
        return ((C0054k) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
