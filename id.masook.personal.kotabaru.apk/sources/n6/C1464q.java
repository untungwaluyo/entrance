package n6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import W5.l;
import com.bumptech.glide.c;
import f8.C0964u;

/* renamed from: n6.q  reason: case insensitive filesystem */
public final class C1464q extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f20920e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C1465r f20921f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1464q(C1465r rVar, d dVar) {
        super(2, dVar);
        this.f20921f = rVar;
    }

    public final d d(d dVar, Object obj) {
        return new C1464q(this.f20921f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f20920e;
        if (i6 == 0) {
            c.p(obj);
            l lVar = this.f20921f.f20922b;
            this.f20920e = 1;
            if (lVar.c(this) == aVar) {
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
        return ((C1464q) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
