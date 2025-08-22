package j0;

import H7.r;
import I7.w;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;

public final class h extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f19586e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f19587f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ j f19588g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(p pVar, d dVar) {
        super(2, dVar);
        this.f19588g = (j) pVar;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [N7.j, V7.p] */
    public final d d(d dVar, Object obj) {
        h hVar = new h(this.f19588g, dVar);
        hVar.f19587f = obj;
        return hVar;
    }

    /* JADX WARNING: type inference failed for: r5v5, types: [N7.j, V7.p] */
    public final Object g(Object obj) {
        Object obj2 = a.f4149a;
        int i6 = this.f19586e;
        if (i6 == 0) {
            c.p(obj);
            b bVar = new b(w.N(((b) this.f19587f).a()), false);
            this.f19587f = bVar;
            this.f19586e = 1;
            if (this.f19588g.invoke(bVar, this) == obj2) {
                return obj2;
            }
            return bVar;
        } else if (i6 == 1) {
            b bVar2 = (b) this.f19587f;
            c.p(obj);
            return bVar2;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((h) d((d) obj2, (b) obj)).g(r.f2055a);
    }
}
