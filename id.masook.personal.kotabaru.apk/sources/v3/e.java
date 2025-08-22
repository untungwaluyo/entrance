package V3;

import H2.C0030c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import z4.c;

public final class e implements C0030c {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReference f5972a = new AtomicReference();

    public final void a(boolean z9) {
        synchronized (g.f5975k) {
            try {
                Iterator it = new ArrayList(g.f5976l.values()).iterator();
                while (it.hasNext()) {
                    g gVar = (g) it.next();
                    if (gVar.f5981e.get()) {
                        Iterator it2 = gVar.f5985i.iterator();
                        while (it2.hasNext()) {
                            g gVar2 = ((d) it2.next()).f5971a;
                            if (!z9) {
                                ((c) gVar2.f5984h.get()).c();
                            } else {
                                gVar2.getClass();
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }
}
