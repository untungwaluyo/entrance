package f0;

import H7.r;
import I4.w;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0958n;
import f8.C0964u;
import f8.C0965v;
import f8.C0966w;
import h8.i;
import h8.n;
import h8.o;
import java.util.concurrent.atomic.AtomicInteger;
import y1.C1867d;

/* renamed from: f0.H  reason: case insensitive filesystem */
public final class C0890H extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f15967e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f15968f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ M f15969g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ j f15970h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0890H(M m4, p pVar, d dVar) {
        super(2, dVar);
        this.f15969g = m4;
        this.f15970h = (j) pVar;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [N7.j, V7.p] */
    public final d d(d dVar, Object obj) {
        C0890H h5 = new C0890H(this.f15969g, this.f15970h, dVar);
        h5.f15968f = obj;
        return h5;
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [N7.j, V7.p] */
    public final Object g(Object obj) {
        n nVar;
        Object obj2 = a.f4149a;
        int i6 = this.f15967e;
        if (i6 == 0) {
            c.p(obj);
            C0958n a3 = C0966w.a();
            M m4 = this.f15969g;
            O o5 = new O(this.f15970h, a3, m4.f15992h.q(), ((C0964u) this.f15968f).n());
            w wVar = m4.f15995l;
            Object k2 = ((i) wVar.f2685d).k(o5);
            Throwable th = null;
            if (k2 instanceof n) {
                if (k2 instanceof n) {
                    nVar = (n) k2;
                } else {
                    nVar = null;
                }
                if (nVar != null) {
                    th = nVar.f17204a;
                }
                if (th == null) {
                    th = new IllegalStateException("Channel was closed normally");
                }
                throw th;
            } else if (!(k2 instanceof o)) {
                if (((AtomicInteger) ((C1867d) wVar.f2686e).f24375b).getAndIncrement() == 0) {
                    C0966w.q((C0964u) wVar.f2683b, (L7.i) null, (C0965v) null, new S(wVar, (d) null), 3);
                }
                this.f15967e = 1;
                obj = a3.e0(this);
                if (obj == obj2) {
                    return obj2;
                }
            } else {
                throw new IllegalStateException("Check failed.");
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0890H) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
