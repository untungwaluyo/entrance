package j8;

import H7.r;
import L7.d;
import M7.a;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import i8.C1136g;

public final class j extends N7.j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f19754e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C1136g f19755f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ w f19756g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(C1136g gVar, w wVar, d dVar) {
        super(2, dVar);
        this.f19755f = gVar;
        this.f19756g = wVar;
    }

    public final d d(d dVar, Object obj) {
        return new j(this.f19755f, this.f19756g, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f19754e;
        if (i6 == 0) {
            c.p(obj);
            this.f19754e = 1;
            if (this.f19755f.b(this.f19756g, this) == aVar) {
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
        return ((j) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
