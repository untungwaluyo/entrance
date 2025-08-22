package o2;

public final class n extends y {

    /* renamed from: a  reason: collision with root package name */
    public final l f21233a;

    public n(l lVar) {
        this.f21233a = lVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        x xVar = x.f21257a;
        ((n) yVar).getClass();
        if (!xVar.equals(xVar) || !this.f21233a.equals(((n) yVar).f21233a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((x.f21257a.hashCode() ^ 1000003) * 1000003) ^ this.f21233a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + x.f21257a + ", androidClientInfo=" + this.f21233a + "}";
    }
}
