package j8;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import h8.w;

/* renamed from: j8.f  reason: case insensitive filesystem */
public final class C1308f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f19743e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f19744f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1309g f19745g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1308f(C1309g gVar, d dVar) {
        super(2, dVar);
        this.f19745g = gVar;
    }

    public final d d(d dVar, Object obj) {
        C1308f fVar = new C1308f(this.f19745g, dVar);
        fVar.f19744f = obj;
        return fVar;
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f19743e;
        if (i6 == 0) {
            c.p(obj);
            this.f19743e = 1;
            if (this.f19745g.c((w) this.f19744f, this) == aVar) {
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
        return ((C1308f) d((d) obj2, (w) obj)).g(r.f2055a);
    }
}
