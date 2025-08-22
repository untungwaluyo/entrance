package f0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

/* renamed from: f0.F  reason: case insensitive filesystem */
public final class C0888F extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f15962e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ M f15963f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0888F(M m4, d dVar) {
        super(2, dVar);
        this.f15963f = m4;
    }

    public final d d(d dVar, Object obj) {
        return new C0888F(this.f15963f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f15962e;
        M m4 = this.f15963f;
        if (i6 == 0) {
            c.p(obj);
            if (m4.f15992h.q() instanceof N) {
                return m4.f15992h.q();
            }
            this.f15962e = 1;
            if (m4.i(this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Throwable th) {
                return new P(th, -1);
            }
        } else if (i6 == 2) {
            c.p(obj);
            return (X) obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.f15962e = 2;
        obj = M.f(m4, false, this);
        if (obj == aVar) {
            return aVar;
        }
        return (X) obj;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0888F) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
