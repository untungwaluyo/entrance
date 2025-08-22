package o2;

public final class o extends C1485A {

    /* renamed from: a  reason: collision with root package name */
    public final r f21234a;

    public o(r rVar) {
        z zVar = z.f21259a;
        this.f21234a = rVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1485A)) {
            return false;
        }
        C1485A a3 = (C1485A) obj;
        if (this.f21234a.equals(((o) a3).f21234a)) {
            z zVar = z.f21259a;
            ((o) a3).getClass();
            if (zVar.equals(zVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f21234a.hashCode() ^ 1000003) * 1000003) ^ z.f21259a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f21234a + ", productIdOrigin=" + z.f21259a + "}";
    }
}
