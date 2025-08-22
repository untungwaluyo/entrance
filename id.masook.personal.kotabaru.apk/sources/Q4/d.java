package Q4;

import H7.r;
import N7.j;
import V7.p;
import com.bumptech.glide.c;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f4778e;

    /* JADX WARNING: type inference failed for: r0v0, types: [N7.j, L7.d, Q4.d] */
    public final L7.d d(L7.d dVar, Object obj) {
        ? jVar = new j(2, dVar);
        jVar.f4778e = obj;
        return jVar;
    }

    public final Object g(Object obj) {
        c.p(obj);
        String str = (String) this.f4778e;
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        L7.d dVar = (L7.d) obj2;
        r rVar = r.f2055a;
        ((d) d(dVar, (String) obj)).g(rVar);
        return rVar;
    }
}
