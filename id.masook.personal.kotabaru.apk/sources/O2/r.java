package o2;

public final class r extends D {

    /* renamed from: a  reason: collision with root package name */
    public final q f21238a;

    public r(q qVar) {
        this.f21238a = qVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof D) {
            return this.f21238a.equals(((r) ((D) obj)).f21238a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21238a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f21238a + "}";
    }
}
