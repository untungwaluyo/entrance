package h1;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import c1.G;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import h8.v;
import h8.w;

/* renamed from: h1.e  reason: case insensitive filesystem */
public final class C1030e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f16875e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C1032g f16876f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ w f16877g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1030e(C1032g gVar, w wVar, d dVar) {
        super(2, dVar);
        this.f16876f = gVar;
        this.f16877g = wVar;
    }

    public final d d(d dVar, Object obj) {
        return new C1030e(this.f16876f, this.f16877g, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f16875e;
        C1032g gVar = this.f16876f;
        if (i6 == 0) {
            c.p(obj);
            gVar.getClass();
            this.f16875e = 1;
            if (C0966w.g(1000, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        G b9 = G.b();
        int i9 = p.f16901a;
        gVar.getClass();
        b9.getClass();
        ((v) this.f16877g).k(new C1027b(7));
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1030e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
