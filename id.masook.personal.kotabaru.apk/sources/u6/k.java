package U6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;

public final class k extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f5757e;

    /* renamed from: f  reason: collision with root package name */
    public int f5758f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o f5759g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(o oVar, d dVar) {
        super(2, dVar);
        this.f5759g = oVar;
    }

    public final d d(d dVar, Object obj) {
        return new k(this.f5759g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f5758f;
        if (i6 == 0) {
            c.p(obj);
            o oVar = this.f5759g;
            F f10 = oVar.f5775d;
            this.f5757e = f10;
            this.f5758f = 1;
            obj = oVar.f5773b.a(this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f5757e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((k) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
