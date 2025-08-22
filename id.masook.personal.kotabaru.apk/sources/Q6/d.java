package Q6;

import H7.r;
import L5.i;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f4873e;

    /* renamed from: f  reason: collision with root package name */
    public int f4874f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ e f4875g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ i f4876h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(e eVar, i iVar, L7.d dVar) {
        super(2, dVar);
        this.f4875g = eVar;
        this.f4876h = iVar;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f4875g, this.f4876h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f4874f;
        if (i6 == 0) {
            c.p(obj);
            e eVar = this.f4875g;
            F f10 = eVar.f4878c;
            this.f4873e = f10;
            this.f4874f = 1;
            obj = eVar.f4877b.b(this.f4876h, this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f4873e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
