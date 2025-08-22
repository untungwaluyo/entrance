package o1;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import U3.b;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import h1.n;
import java.util.concurrent.atomic.AtomicInteger;
import l1.q;

/* renamed from: o1.d  reason: case insensitive filesystem */
public final class C1483d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f21139e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ n f21140f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ q f21141g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f21142h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ b f21143i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1483d(n nVar, q qVar, AtomicInteger atomicInteger, b bVar, d dVar) {
        super(2, dVar);
        this.f21140f = nVar;
        this.f21141g = qVar;
        this.f21142h = atomicInteger;
        this.f21143i = bVar;
    }

    public final d d(d dVar, Object obj) {
        return new C1483d(this.f21140f, this.f21141g, this.f21142h, this.f21143i, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f21139e;
        if (i6 == 0) {
            c.p(obj);
            this.f21139e = 1;
            obj = k.a(this.f21140f, this.f21141g, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.f21142h.set(((Number) obj).intValue());
        this.f21143i.cancel(true);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1483d) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
