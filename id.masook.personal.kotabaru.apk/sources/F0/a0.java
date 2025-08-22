package f0;

import L7.g;
import L7.h;
import L7.i;
import Q2.e;
import V7.p;
import kotlin.jvm.internal.k;

public final class a0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final a0 f16026a;

    /* renamed from: b  reason: collision with root package name */
    public final M f16027b;

    public a0(a0 a0Var, M m4) {
        k.f(m4, "instance");
        this.f16026a = a0Var;
        this.f16027b = m4;
    }

    public final void e(M m4) {
        if (this.f16027b != m4) {
            a0 a0Var = this.f16026a;
            if (a0Var != null) {
                a0Var.e(m4);
                return;
            }
            return;
        }
        throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    public final h getKey() {
        return Z.f16025a;
    }

    public final i o(i iVar) {
        return e.w(this, iVar);
    }

    public final i r(h hVar) {
        return e.s(this, hVar);
    }

    public final g u(h hVar) {
        return e.f(this, hVar);
    }

    public final Object w(Object obj, p pVar) {
        return pVar.invoke(obj, this);
    }
}
