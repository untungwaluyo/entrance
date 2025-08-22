package Q4;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import j0.b;
import j0.f;
import kotlin.jvm.internal.k;

public final class m extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f4808e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f4809f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ f f4810g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ n f4811h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(Object obj, f fVar, n nVar, d dVar) {
        super(2, dVar);
        this.f4809f = obj;
        this.f4810g = fVar;
        this.f4811h = nVar;
    }

    public final d d(d dVar, Object obj) {
        m mVar = new m(this.f4809f, this.f4810g, this.f4811h, dVar);
        mVar.f4808e = obj;
        return mVar;
    }

    public final Object g(Object obj) {
        c.p(obj);
        b bVar = (b) this.f4808e;
        Object obj2 = this.f4809f;
        f fVar = this.f4810g;
        if (obj2 != null) {
            bVar.getClass();
            k.f(fVar, "key");
            bVar.d(fVar, obj2);
        } else {
            bVar.getClass();
            k.f(fVar, "key");
            bVar.b();
            bVar.f19578a.remove(fVar);
        }
        n.a(this.f4811h, bVar);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        r rVar = r.f2055a;
        ((m) d(dVar, (b) obj)).g(rVar);
        return rVar;
    }
}
