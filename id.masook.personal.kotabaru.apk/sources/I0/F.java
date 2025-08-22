package I0;

import G6.c;
import S0.a;
import c1.G;
import d1.p;
import kotlin.jvm.internal.k;

public final class F {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2164a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2165b;

    public F(c cVar) {
        this.f2165b = cVar;
    }

    public final void a(a aVar) {
        switch (this.f2164a) {
            case 0:
                k.f(aVar, "db");
                ((c) this.f2165b).invoke(aVar);
                return;
            default:
                k.f(aVar, "db");
                aVar.I();
                try {
                    StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                    ((G) this.f2165b).getClass();
                    sb.append(System.currentTimeMillis() - p.f15628a);
                    sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                    aVar.K(sb.toString());
                    aVar.b0();
                    return;
                } finally {
                    aVar.H();
                }
        }
    }

    public F(G g5) {
        k.f(g5, "clock");
        this.f2165b = g5;
    }
}
