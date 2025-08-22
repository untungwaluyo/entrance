package I8;

import kotlin.jvm.internal.k;

public abstract class q implements G {

    /* renamed from: a  reason: collision with root package name */
    public final G f2906a;

    public q(G g5) {
        k.f(g5, "delegate");
        this.f2906a = g5;
    }

    public final I G() {
        return this.f2906a.G();
    }

    public void close() {
        this.f2906a.close();
    }

    public long h(C0109i iVar, long j) {
        k.f(iVar, "sink");
        return this.f2906a.h(iVar, j);
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f2906a + ')';
    }
}
