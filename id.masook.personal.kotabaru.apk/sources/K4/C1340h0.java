package k4;

import java.util.List;

/* renamed from: k4.h0  reason: case insensitive filesystem */
public final class C1340h0 extends J0 {

    /* renamed from: a  reason: collision with root package name */
    public final List f20104a;

    public C1340h0(List list) {
        this.f20104a = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof J0)) {
            return false;
        }
        return this.f20104a.equals(((C1340h0) ((J0) obj)).f20104a);
    }

    public final int hashCode() {
        return this.f20104a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f20104a + "}";
    }
}
