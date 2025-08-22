package m1;

import c1.G;
import f1.e;
import f1.f;
import java.util.Objects;
import l1.j;

public final class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final s f20539a;

    /* renamed from: b  reason: collision with root package name */
    public final j f20540b;

    public r(s sVar, j jVar) {
        this.f20539a = sVar;
        this.f20540b = jVar;
    }

    public final void run() {
        synchronized (this.f20539a.f20544d) {
            try {
                if (((r) this.f20539a.f20542b.remove(this.f20540b)) != null) {
                    q qVar = (q) this.f20539a.f20543c.remove(this.f20540b);
                    if (qVar != null) {
                        j jVar = this.f20540b;
                        f fVar = (f) qVar;
                        G b9 = G.b();
                        Objects.toString(jVar);
                        b9.getClass();
                        fVar.f16130h.execute(new e(fVar, 0));
                    }
                } else {
                    G b10 = G.b();
                    Objects.toString(this.f20540b);
                    b10.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
