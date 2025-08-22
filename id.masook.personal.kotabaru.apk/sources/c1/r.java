package c1;

import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import java.util.concurrent.CancellationException;
import y.C1857i;
import y.C1860l;

public final class r extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f9047e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f9048f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ j f9049g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C1857i f9050h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r(p pVar, C1857i iVar, d dVar) {
        super(2, dVar);
        this.f9049g = (j) pVar;
        this.f9050h = iVar;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [N7.j, V7.p] */
    public final d d(d dVar, Object obj) {
        r rVar = new r(this.f9049g, this.f9050h, dVar);
        rVar.f9048f = obj;
        return rVar;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [N7.j, V7.p] */
    public final Object g(Object obj) {
        Object obj2 = a.f4149a;
        int i6 = this.f9047e;
        C1857i iVar = this.f9050h;
        if (i6 == 0) {
            c.p(obj);
            C0964u uVar = (C0964u) this.f9048f;
            ? r12 = this.f9049g;
            this.f9047e = 1;
            obj = r12.invoke(uVar, this);
            if (obj == obj2) {
                return obj2;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (CancellationException unused) {
                iVar.f24360d = true;
                C1860l lVar = iVar.f24358b;
                if (lVar != null && lVar.f24363b.cancel(true)) {
                    iVar.f24357a = null;
                    iVar.f24358b = null;
                    iVar.f24359c = null;
                }
            } catch (Throwable th) {
                iVar.b(th);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        iVar.a(obj);
        return H7.r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((r) d((d) obj2, (C0964u) obj)).g(H7.r.f2055a);
    }
}
