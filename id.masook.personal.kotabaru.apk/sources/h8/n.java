package h8;

import kotlin.jvm.internal.k;

public final class n extends o {

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f17204a;

    public n(Throwable th) {
        this.f17204a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            if (k.a(this.f17204a, ((n) obj).f17204a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f17204a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "Closed(" + this.f17204a + ')';
    }
}
