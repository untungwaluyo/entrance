package h1;

import H7.r;
import I0.C0059p;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import i8.C1136g;
import l1.q;

public final class o extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f16897e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ n f16898f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ q f16899g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C1034i f16900h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o(n nVar, q qVar, C1034i iVar, d dVar) {
        super(2, dVar);
        this.f16898f = nVar;
        this.f16899g = qVar;
        this.f16900h = iVar;
    }

    public final d d(d dVar, Object obj) {
        return new o(this.f16898f, this.f16899g, this.f16900h, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f16897e;
        if (i6 == 0) {
            c.p(obj);
            q qVar = this.f16899g;
            C1136g c9 = this.f16898f.c(qVar);
            C0059p pVar = new C0059p(this.f16900h, qVar, 2);
            this.f16897e = 1;
            if (c9.b(pVar, this) == aVar) {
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
        return ((o) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
