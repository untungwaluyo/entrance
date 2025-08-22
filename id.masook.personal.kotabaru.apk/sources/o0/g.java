package O0;

import K0.r;
import K5.z;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;

public final class g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4405e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f4406f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ z f4407g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(d dVar, z zVar) {
        super(2, dVar);
        this.f4407g = zVar;
    }

    public final d d(d dVar, Object obj) {
        g gVar = new g(dVar, this.f4407g);
        gVar.f4406f = obj;
        return gVar;
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f4405e;
        if (i6 == 0) {
            c.p(obj);
            r rVar = (r) this.f4406f;
            this.f4405e = 1;
            obj = this.f4407g.invoke(this);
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
        return ((g) d((d) obj2, (r) obj)).g(H7.r.f2055a);
    }
}
