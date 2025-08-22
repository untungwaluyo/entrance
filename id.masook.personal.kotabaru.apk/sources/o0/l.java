package O0;

import K0.r;
import L7.d;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import kotlin.jvm.internal.k;

public final class l extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f4427e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ V7.l f4428f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(d dVar, V7.l lVar) {
        super(2, dVar);
        this.f4428f = lVar;
    }

    public final d d(d dVar, Object obj) {
        l lVar = new l(dVar, this.f4428f);
        lVar.f4427e = obj;
        return lVar;
    }

    public final Object g(Object obj) {
        c.p(obj);
        r rVar = (r) this.f4427e;
        k.d(rVar, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
        return this.f4428f.invoke(rVar.c());
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((l) d((d) obj2, (r) obj)).g(H7.r.f2055a);
    }
}
