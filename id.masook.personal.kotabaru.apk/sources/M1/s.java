package m1;

import K4.c;
import c1.G;
import java.util.HashMap;
import java.util.Objects;
import l1.j;

public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final c f20541a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f20542b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f20543c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final Object f20544d = new Object();

    static {
        G.c("WorkTimer");
    }

    public s(c cVar) {
        this.f20541a = cVar;
    }

    public final void a(j jVar) {
        synchronized (this.f20544d) {
            try {
                if (((r) this.f20542b.remove(jVar)) != null) {
                    G b9 = G.b();
                    Objects.toString(jVar);
                    b9.getClass();
                    this.f20543c.remove(jVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
