package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
import r.C1662b;
import r.C1663c;
import r.C1666f;

public final class E extends F {

    /* renamed from: l  reason: collision with root package name */
    public C1666f f7570l = new C1666f();

    public final void f() {
        Iterator it = this.f7570l.iterator();
        while (true) {
            C1662b bVar = (C1662b) it;
            if (bVar.hasNext()) {
                D d9 = (D) ((Map.Entry) bVar.next()).getValue();
                d9.f7567a.e(d9);
            } else {
                return;
            }
        }
    }

    public final void g() {
        Iterator it = this.f7570l.iterator();
        while (true) {
            C1662b bVar = (C1662b) it;
            if (bVar.hasNext()) {
                D d9 = (D) ((Map.Entry) bVar.next()).getValue();
                d9.f7567a.i(d9);
            } else {
                return;
            }
        }
    }

    public final void l(C c9, G g5) {
        Object obj;
        D d9 = new D(c9, g5);
        C1666f fVar = this.f7570l;
        C1663c a3 = fVar.a(c9);
        if (a3 != null) {
            obj = a3.f22645b;
        } else {
            C1663c cVar = new C1663c(c9, d9);
            fVar.f22654d++;
            C1663c cVar2 = fVar.f22652b;
            if (cVar2 == null) {
                fVar.f22651a = cVar;
                fVar.f22652b = cVar;
            } else {
                cVar2.f22646c = cVar;
                cVar.f22647d = cVar2;
                fVar.f22652b = cVar;
            }
            obj = null;
        }
        D d10 = (D) obj;
        if (d10 != null && d10.f7568b != g5) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        } else if (d10 == null && this.f7560c > 0) {
            c9.e(d9);
        }
    }
}
