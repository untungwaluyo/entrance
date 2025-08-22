package f0;

import H7.r;
import L7.d;
import M4.F;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0958n;
import f8.C0964u;
import i8.C1124C;
import i8.C1136g;

/* renamed from: f0.y  reason: case insensitive filesystem */
public final class C0917y extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f16102e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ M f16103f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0917y(M m4, d dVar) {
        super(2, dVar);
        this.f16103f = m4;
    }

    public final d d(d dVar, Object obj) {
        return new C0917y(this.f16103f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f16102e;
        r rVar = r.f2055a;
        M m4 = this.f16103f;
        if (i6 == 0) {
            c.p(obj);
            this.f16102e = 1;
            Object e0 = ((C0958n) m4.f15993i.f2684c).e0(this);
            if (e0 != aVar) {
                e0 = rVar;
            }
            if (e0 == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else if (i6 == 2) {
            c.p(obj);
            return rVar;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C1136g d9 = C1124C.d(m4.h().f16022c);
        F f9 = new F(m4, 1);
        this.f16102e = 2;
        if (d9.b(f9, this) == aVar) {
            return aVar;
        }
        return rVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0917y) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
