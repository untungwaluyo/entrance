package N6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import f8.C0964u;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f4292e;

    /* renamed from: f  reason: collision with root package name */
    public int f4293f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ h f4294g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(h hVar, d dVar) {
        super(2, dVar);
        this.f4294g = hVar;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f4294g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f4293f;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            h hVar = this.f4294g;
            F f10 = hVar.f4317d;
            this.f4292e = f10;
            this.f4293f = 1;
            obj = hVar.f4315b.a(this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f4292e;
            com.bumptech.glide.c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
