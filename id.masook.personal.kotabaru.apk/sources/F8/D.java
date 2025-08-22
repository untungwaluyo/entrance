package f8;

import L7.d;
import N7.c;
import java.util.concurrent.CancellationException;
import k8.C1375b;
import k8.g;
import kotlin.jvm.internal.k;
import m8.i;

public abstract class D extends i {

    /* renamed from: c  reason: collision with root package name */
    public int f16197c;

    public D(int i6) {
        super(false, 0);
        this.f16197c = i6;
    }

    public abstract d c();

    public Throwable d(Object obj) {
        C0960p pVar;
        if (obj instanceof C0960p) {
            pVar = (C0960p) obj;
        } else {
            pVar = null;
        }
        if (pVar != null) {
            return pVar.f16264a;
        }
        return null;
    }

    public final void g(Throwable th) {
        C0966w.n(c().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    public final void run() {
        L7.i context;
        Object n5;
        q0 q0Var;
        try {
            d c9 = c();
            k.d(c9, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            g gVar = (g) c9;
            c cVar = gVar.f20280e;
            Object obj = gVar.f20282g;
            context = cVar.getContext();
            n5 = C1375b.n(context, obj);
            X x = null;
            if (n5 != C1375b.f20269d) {
                q0Var = C0966w.y(cVar, context, n5);
            } else {
                q0Var = null;
            }
            L7.i context2 = cVar.getContext();
            Object i6 = i();
            Throwable d9 = d(i6);
            if (d9 == null && C0966w.p(this.f16197c)) {
                x = (X) context2.u(C0962s.f16272b);
            }
            if (x != null && !x.b()) {
                CancellationException t2 = x.t();
                b(t2);
                cVar.h(com.bumptech.glide.c.f(t2));
            } else if (d9 != null) {
                cVar.h(com.bumptech.glide.c.f(d9));
            } else {
                cVar.h(f(i6));
            }
            if (q0Var != null) {
                if (!q0Var.i0()) {
                    return;
                }
            }
            C1375b.g(context, n5);
        } catch (B e9) {
            C0966w.n(c().getContext(), e9.f16195a);
        } catch (Throwable th) {
            g(th);
        }
    }

    public void b(CancellationException cancellationException) {
    }

    public Object f(Object obj) {
        return obj;
    }
}
