package O0;

import K0.r;
import K5.z;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4393e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f4394f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ z f4395g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(L7.d dVar, z zVar) {
        super(2, dVar);
        this.f4395g = zVar;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        d dVar2 = new d(dVar, this.f4395g);
        dVar2.f4394f = obj;
        return dVar2;
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f4393e;
        if (i6 == 0) {
            c.p(obj);
            r rVar = (r) this.f4394f;
            this.f4393e = 1;
            obj = this.f4395g.invoke(this);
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
        return ((d) d((L7.d) obj2, (r) obj)).g(H7.r.f2055a);
    }
}
