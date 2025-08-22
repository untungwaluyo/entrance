package K0;

import H7.r;
import L7.d;
import L7.e;
import L7.f;
import L7.g;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0958n;
import f8.C0964u;
import f8.C0965v;
import f8.C0966w;
import f8.C0969z;
import f8.S;
import kotlin.jvm.internal.k;

public final class B extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f3272e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ j f3273f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public B(p pVar, d dVar) {
        super(2, dVar);
        this.f3273f = (j) pVar;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [N7.j, V7.p] */
    public final d d(d dVar, Object obj) {
        B b9 = new B(this.f3273f, dVar);
        b9.f3272e = obj;
        return b9;
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [N7.j, V7.p] */
    public final Object g(Object obj) {
        c.p(obj);
        g u9 = ((C0964u) this.f3272e).n().u(e.f3821a);
        k.c(u9);
        f fVar = (f) u9;
        C0958n a3 = C0966w.a();
        S s3 = S.f16216a;
        C0965v vVar = C0965v.f16279d;
        z zVar = new z(a3, this.f3273f, (d) null);
        C0969z zVar2 = new C0969z(C0966w.r(s3, fVar), true, 1);
        zVar2.g0(vVar, zVar2, zVar);
        while (!a3.P()) {
            try {
                return C0966w.u(fVar, new A((d) null, a3));
            } catch (InterruptedException unused) {
            }
        }
        return a3.G();
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((B) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
