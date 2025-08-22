package D0;

import E0.f;
import H7.r;
import L7.d;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

public final class a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f595e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ d f596f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(d dVar, d dVar2) {
        super(2, dVar2);
        this.f596f = dVar;
    }

    public final d d(d dVar, Object obj) {
        return new a(this.f596f, dVar);
    }

    public final Object g(Object obj) {
        M7.a aVar = M7.a.f4149a;
        int i6 = this.f595e;
        if (i6 == 0) {
            c.p(obj);
            f fVar = this.f596f.f604a;
            this.f595e = 1;
            obj = fVar.c(this);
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
        return ((a) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
