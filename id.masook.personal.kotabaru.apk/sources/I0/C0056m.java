package I0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

/* renamed from: I0.m  reason: case insensitive filesystem */
public final class C0056m extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2337e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0057n f2338f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0056m(C0057n nVar, d dVar) {
        super(2, dVar);
        this.f2338f = nVar;
    }

    public final d d(d dVar, Object obj) {
        return new C0056m(this.f2338f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f2337e;
        if (i6 == 0) {
            c.p(obj);
            this.f2337e = 1;
            if (this.f2338f.e(this) == aVar) {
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
        return ((C0056m) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
