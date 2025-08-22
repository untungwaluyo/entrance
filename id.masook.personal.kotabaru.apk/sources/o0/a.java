package O0;

import K0.r;
import L7.d;
import N7.j;
import V7.l;
import V7.p;
import com.bumptech.glide.c;
import kotlin.jvm.internal.k;

public final class a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f4380e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ l f4381f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(d dVar, l lVar) {
        super(2, dVar);
        this.f4381f = lVar;
    }

    public final d d(d dVar, Object obj) {
        a aVar = new a(dVar, this.f4381f);
        aVar.f4380e = obj;
        return aVar;
    }

    public final Object g(Object obj) {
        c.p(obj);
        r rVar = (r) this.f4380e;
        k.d(rVar, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
        return this.f4381f.invoke(rVar.c());
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((a) d((d) obj2, (r) obj)).g(H7.r.f2055a);
    }
}
