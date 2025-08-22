package H0;

import L8.h;
import io.sentry.internal.debugmeta.c;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public abstract class H extends O {

    /* renamed from: d  reason: collision with root package name */
    public final C0008f f1568d;

    public H(C0005c cVar) {
        G g5 = new G(this);
        h hVar = new h((Object) this, 4);
        synchronized (C0005c.f1625a) {
            try {
                if (C0005c.f1626b == null) {
                    C0005c.f1626b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        C0008f fVar = new C0008f(hVar, new c((Object) C0005c.f1626b, (Object) cVar, 11));
        this.f1568d = fVar;
        fVar.f1654d.add(g5);
    }

    public final int a() {
        return this.f1568d.f1656f.size();
    }

    public final Object j(int i6) {
        return this.f1568d.f1656f.get(i6);
    }

    public void k(List list) {
        C0008f fVar = this.f1568d;
        int i6 = fVar.f1657g + 1;
        fVar.f1657g = i6;
        List list2 = fVar.f1655e;
        if (list != list2) {
            h hVar = fVar.f1651a;
            if (list == null) {
                int size = list2.size();
                fVar.f1655e = null;
                fVar.f1656f = Collections.emptyList();
                hVar.A(0, size);
                fVar.a();
            } else if (list2 == null) {
                fVar.f1655e = list;
                fVar.f1656f = Collections.unmodifiableList(list);
                hVar.z(0, list.size());
                fVar.a();
            } else {
                ((ExecutorService) fVar.f1652b.f18995b).execute(new C0006d(fVar, list2, list, i6));
            }
        }
    }
}
