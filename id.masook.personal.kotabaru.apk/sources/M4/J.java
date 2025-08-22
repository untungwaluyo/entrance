package M4;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import j0.b;
import j0.f;
import kotlin.jvm.internal.k;

public final class J extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f3952e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f3953f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public J(String str, d dVar) {
        super(2, dVar);
        this.f3953f = str;
    }

    public final d d(d dVar, Object obj) {
        J j = new J(this.f3953f, dVar);
        j.f3952e = obj;
        return j;
    }

    public final Object g(Object obj) {
        c.p(obj);
        b bVar = (b) this.f3952e;
        bVar.getClass();
        f fVar = C0137t.f4111c;
        k.f(fVar, "key");
        bVar.d(fVar, this.f3953f);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        r rVar = r.f2055a;
        ((J) d(dVar, (b) obj)).g(rVar);
        return rVar;
    }
}
