package L0;

import K0.C0116b;
import N7.c;
import S0.e;
import V7.p;
import y1.C1867d;

public final class b implements C0116b {

    /* renamed from: a  reason: collision with root package name */
    public final C1867d f3669a;

    public b(C1867d dVar) {
        this.f3669a = dVar;
    }

    public final void close() {
        ((e) this.f3669a.f24375b).close();
    }

    public final Object z(boolean z9, p pVar, c cVar) {
        e eVar = (e) this.f3669a.f24375b;
        eVar.getDatabaseName();
        return pVar.invoke(new d(new a(eVar.i0())), cVar);
    }
}
