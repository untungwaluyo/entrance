package f8;

import A1.a;
import H7.r;
import L7.d;
import L7.i;
import V7.p;
import c1.K;
import com.bumptech.glide.c;
import k8.C1375b;
import kotlin.jvm.internal.w;

/* renamed from: f8.a  reason: case insensitive filesystem */
public abstract class C0945a extends e0 implements d, C0964u {

    /* renamed from: c  reason: collision with root package name */
    public final i f16223c;

    public C0945a(i iVar, boolean z9) {
        super(z9);
        N((X) iVar.u(C0962s.f16272b));
        this.f16223c = iVar.o(this);
    }

    public final String B() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public final void M(a aVar) {
        C0966w.n(this.f16223c, aVar);
    }

    public final void W(Object obj) {
        if (obj instanceof C0960p) {
            C0960p pVar = (C0960p) obj;
            Throwable th = pVar.f16264a;
            boolean z9 = true;
            if (C0960p.f16263b.get(pVar) != 1) {
                z9 = false;
            }
            e0(th, z9);
            return;
        }
        f0(obj);
    }

    public final void g0(C0965v vVar, C0945a aVar, p pVar) {
        i iVar;
        Object n5;
        int ordinal = vVar.ordinal();
        r rVar = r.f2055a;
        if (ordinal == 0) {
            try {
                C1375b.h(K.p(((N7.a) pVar).d(this, aVar)), rVar);
            } catch (Throwable th) {
                th = th;
                if (th instanceof B) {
                    th = ((B) th).f16195a;
                }
                h(c.f(th));
                throw th;
            }
        } else if (ordinal == 1) {
        } else {
            if (ordinal == 2) {
                K.p(((N7.a) pVar).d(this, aVar)).h(rVar);
            } else if (ordinal == 3) {
                try {
                    iVar = this.f16223c;
                    n5 = C1375b.n(iVar, (Object) null);
                    w.b(2, pVar);
                    Object invoke = pVar.invoke(aVar, this);
                    C1375b.g(iVar, n5);
                    if (invoke != M7.a.f4149a) {
                        h(invoke);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof B) {
                        th = ((B) th).f16195a;
                    }
                    h(c.f(th));
                }
            } else {
                throw new RuntimeException();
            }
        }
    }

    public final i getContext() {
        return this.f16223c;
    }

    public final void h(Object obj) {
        Throwable a3 = H7.i.a(obj);
        if (a3 != null) {
            obj = new C0960p(a3, false);
        }
        Object S9 = S(obj);
        if (S9 != C0966w.f16285e) {
            x(S9);
        }
    }

    public final i n() {
        return this.f16223c;
    }

    public void f0(Object obj) {
    }

    public void e0(Throwable th, boolean z9) {
    }
}
