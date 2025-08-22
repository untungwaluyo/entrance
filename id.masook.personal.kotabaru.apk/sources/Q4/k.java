package Q4;

import H7.r;
import I7.w;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import i8.C1124C;
import i8.C1136g;
import j0.b;

public final class k extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public n f4802e;

    /* renamed from: f  reason: collision with root package name */
    public int f4803f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ n f4804g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(n nVar, d dVar) {
        super(2, dVar);
        this.f4804g = nVar;
    }

    public final d d(d dVar, Object obj) {
        return new k(this.f4804g, dVar);
    }

    public final Object g(Object obj) {
        n nVar;
        a aVar = a.f4149a;
        int i6 = this.f4803f;
        if (i6 == 0) {
            c.p(obj);
            n nVar2 = this.f4804g;
            C1136g b9 = nVar2.f4817a.b();
            this.f4802e = nVar2;
            this.f4803f = 1;
            Object g5 = C1124C.g(b9, this);
            if (g5 == aVar) {
                return aVar;
            }
            nVar = nVar2;
            obj = g5;
        } else if (i6 == 1) {
            nVar = this.f4802e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n.a(nVar, new b(w.N(((b) obj).a()), true));
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((k) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
