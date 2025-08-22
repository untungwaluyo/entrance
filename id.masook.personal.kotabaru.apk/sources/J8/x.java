package j8;

import L7.d;
import L7.i;

public final class x implements d, N7.d {

    /* renamed from: a  reason: collision with root package name */
    public final d f19788a;

    /* renamed from: b  reason: collision with root package name */
    public final i f19789b;

    public x(d dVar, i iVar) {
        this.f19788a = dVar;
        this.f19789b = iVar;
    }

    public final N7.d e() {
        d dVar = this.f19788a;
        if (dVar instanceof N7.d) {
            return (N7.d) dVar;
        }
        return null;
    }

    public final i getContext() {
        return this.f19789b;
    }

    public final void h(Object obj) {
        this.f19788a.h(obj);
    }
}
