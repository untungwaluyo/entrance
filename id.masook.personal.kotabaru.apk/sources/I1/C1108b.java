package i1;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import c1.G;
import com.bumptech.glide.c;
import h8.w;
import j1.C1280f;
import j1.C1281g;
import java.util.Objects;

/* renamed from: i1.b  reason: case insensitive filesystem */
public final class C1108b extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f17415e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f17416f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1109c f17417g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1108b(C1109c cVar, d dVar) {
        super(2, dVar);
        this.f17417g = cVar;
    }

    public final d d(d dVar, Object obj) {
        C1108b bVar = new C1108b(this.f17417g, dVar);
        bVar.f17416f = obj;
        return bVar;
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f17415e;
        if (i6 == 0) {
            c.p(obj);
            w wVar = (w) this.f17416f;
            C1109c cVar = this.f17417g;
            C1107a aVar2 = new C1107a(cVar, wVar);
            C1280f fVar = cVar.f17418a;
            fVar.getClass();
            synchronized (fVar.f19597c) {
                try {
                    if (fVar.f19598d.add(aVar2)) {
                        if (fVar.f19598d.size() == 1) {
                            fVar.f19599e = fVar.a();
                            G b9 = G.b();
                            int i9 = C1281g.f19600a;
                            Objects.toString(fVar.f19599e);
                            b9.getClass();
                            fVar.c();
                        }
                        aVar2.a(fVar.f19599e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            B7.a aVar3 = new B7.a(this.f17417g, aVar2, 3);
            this.f17415e = 1;
            if (h8.c.b(wVar, aVar3, this) == aVar) {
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
        return ((C1108b) d((d) obj2, (w) obj)).g(r.f2055a);
    }
}
