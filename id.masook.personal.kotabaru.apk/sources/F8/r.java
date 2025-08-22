package f8;

import L7.a;
import L7.e;
import L7.f;
import L7.g;
import L7.i;
import L7.j;
import k8.C1375b;
import k8.h;
import kotlin.jvm.internal.k;

public abstract class r extends a implements f {

    /* renamed from: b  reason: collision with root package name */
    public static final C0961q f16269b = new C0961q(e.f3821a, new S6.e(15));

    public r() {
        super(e.f3821a);
    }

    public boolean n0(i iVar) {
        return !(this instanceof p0);
    }

    public r p0(int i6) {
        C1375b.a(i6);
        return new h(this, i6);
    }

    public final i r(L7.h hVar) {
        k.f(hVar, "key");
        boolean z9 = hVar instanceof C0961q;
        j jVar = j.f3822a;
        if (z9) {
            C0961q qVar = (C0961q) hVar;
            L7.h hVar2 = this.f3817a;
            if ((hVar2 == qVar || qVar.f16267b == hVar2) && ((g) qVar.f16266a.invoke(this)) != null) {
                return jVar;
            }
        } else if (e.f3821a == hVar) {
            return jVar;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + C0966w.l(this);
    }

    public final g u(L7.h hVar) {
        k.f(hVar, "key");
        if (hVar instanceof C0961q) {
            C0961q qVar = (C0961q) hVar;
            L7.h hVar2 = this.f3817a;
            if (hVar2 != qVar && qVar.f16267b != hVar2) {
                return null;
            }
            g gVar = (g) qVar.f16266a.invoke(this);
            if (gVar instanceof g) {
                return gVar;
            }
            return null;
        } else if (e.f3821a == hVar) {
            return this;
        } else {
            return null;
        }
    }

    public abstract void x(i iVar, Runnable runnable);

    public void y(i iVar, Runnable runnable) {
        C1375b.i(this, iVar, runnable);
    }
}
