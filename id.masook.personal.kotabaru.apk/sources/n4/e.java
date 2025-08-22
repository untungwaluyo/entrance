package N4;

import kotlin.jvm.internal.k;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final String f4287a;

    public e(String str) {
        this.f4287a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e) && k.a(this.f4287a, ((e) obj).f4287a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4287a.hashCode();
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.f4287a + ')';
    }
}
