package L7;

import Q2.e;
import V7.p;

public abstract class a implements g {

    /* renamed from: a  reason: collision with root package name */
    public final h f3817a;

    public a(h hVar) {
        this.f3817a = hVar;
    }

    public final h getKey() {
        return this.f3817a;
    }

    public final i o(i iVar) {
        return e.w(this, iVar);
    }

    public i r(h hVar) {
        return e.s(this, hVar);
    }

    public g u(h hVar) {
        return e.f(this, hVar);
    }

    public final Object w(Object obj, p pVar) {
        return pVar.invoke(obj, this);
    }
}
