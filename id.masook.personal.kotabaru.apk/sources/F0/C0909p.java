package f0;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import com.bumptech.glide.c;

/* renamed from: f0.p  reason: case insensitive filesystem */
public final class C0909p extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f16071e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ X f16072f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0909p(X x, d dVar) {
        super(2, dVar);
        this.f16072f = x;
    }

    public final d d(d dVar, Object obj) {
        C0909p pVar = new C0909p(this.f16072f, dVar);
        pVar.f16071e = obj;
        return pVar;
    }

    public final Object g(Object obj) {
        boolean z9;
        c.p(obj);
        X x = (X) this.f16071e;
        if (!(x instanceof C0896c) || x.f16023a > this.f16072f.f16023a) {
            z9 = false;
        } else {
            z9 = true;
        }
        return Boolean.valueOf(z9);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0909p) d((d) obj2, (X) obj)).g(r.f2055a);
    }
}
