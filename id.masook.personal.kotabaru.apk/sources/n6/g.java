package N6;

import H7.r;
import L5.a;
import L7.d;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;

public final class g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f4311e;

    /* renamed from: f  reason: collision with root package name */
    public int f4312f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ h f4313g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ a f4314h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(h hVar, a aVar, d dVar) {
        super(2, dVar);
        this.f4313g = hVar;
        this.f4314h = aVar;
    }

    public final d d(d dVar, Object obj) {
        return new g(this.f4313g, this.f4314h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        M7.a aVar = M7.a.f4149a;
        int i6 = this.f4312f;
        if (i6 == 0) {
            c.p(obj);
            h hVar = this.f4313g;
            F f10 = hVar.f4318e;
            this.f4311e = f10;
            this.f4312f = 1;
            obj = hVar.f4315b.c(this.f4314h, this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f4311e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((g) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
