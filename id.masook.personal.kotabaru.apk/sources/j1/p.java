package J1;

import Z1.g;
import java.util.concurrent.Executor;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final g f3050a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f3051b;

    public p(g gVar, Executor executor) {
        this.f3050a = gVar;
        this.f3051b = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f3050a.equals(((p) obj).f3050a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3050a.hashCode();
    }
}
