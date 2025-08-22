package H7;

import java.io.Serializable;
import kotlin.jvm.internal.k;

public final class h implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f2049a;

    public h(Throwable th) {
        k.f(th, "exception");
        this.f2049a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (k.a(this.f2049a, ((h) obj).f2049a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2049a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f2049a + ')';
    }
}
