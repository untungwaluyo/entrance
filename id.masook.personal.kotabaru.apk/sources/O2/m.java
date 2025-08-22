package o2;

import java.util.ArrayList;

public final class m extends w {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f21232a;

    public m(ArrayList arrayList) {
        this.f21232a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        return this.f21232a.equals(((m) ((w) obj)).f21232a);
    }

    public final int hashCode() {
        return this.f21232a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f21232a + "}";
    }
}
