package u8;

import A1.c;
import A8.h;
import I7.t;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import q8.C1648n;
import r8.C1683e;
import s8.e;
import t8.C1744b;
import t8.C1745c;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    public final f f23579a;

    /* renamed from: b  reason: collision with root package name */
    public final long f23580b;

    /* renamed from: c  reason: collision with root package name */
    public volatile Map f23581c = t.f2837a;

    /* renamed from: d  reason: collision with root package name */
    public final C1744b f23582d;

    /* renamed from: e  reason: collision with root package name */
    public final e f23583e;

    /* renamed from: f  reason: collision with root package name */
    public final ConcurrentLinkedQueue f23584f;

    static {
        AtomicReferenceFieldUpdater.newUpdater(q.class, Map.class, "c");
    }

    public q(C1745c cVar, TimeUnit timeUnit, f fVar, C1648n nVar) {
        this.f23579a = fVar;
        this.f23580b = timeUnit.toNanos(5);
        this.f23582d = cVar.d();
        this.f23583e = new e(this, c.n(new StringBuilder(), C1683e.f22888b, " ConnectionPool connection closer"), 2);
        this.f23584f = new ConcurrentLinkedQueue();
    }

    public final int a(p pVar, long j) {
        TimeZone timeZone = C1683e.f22887a;
        ArrayList arrayList = pVar.f23577s;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i6);
            if (reference.get() != null) {
                i6++;
            } else {
                h hVar = h.f160a;
                h.f160a.k(((m) reference).f23545a, "A connection to " + pVar.f23563d.f22500a.f22518h + " was leaked. Did you forget to close a response body?");
                arrayList.remove(i6);
                if (arrayList.isEmpty()) {
                    pVar.f23578t = j - this.f23580b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
