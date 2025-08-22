package k4;

/* renamed from: k4.l0  reason: case insensitive filesystem */
public final class C1348l0 {

    /* renamed from: a  reason: collision with root package name */
    public final C1350m0 f20149a;

    /* renamed from: b  reason: collision with root package name */
    public final C1354o0 f20150b;

    /* renamed from: c  reason: collision with root package name */
    public final C1352n0 f20151c;

    public C1348l0(C1350m0 m0Var, C1354o0 o0Var, C1352n0 n0Var) {
        this.f20149a = m0Var;
        this.f20150b = o0Var;
        this.f20151c = n0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1348l0)) {
            return false;
        }
        C1348l0 l0Var = (C1348l0) obj;
        if (!this.f20149a.equals(l0Var.f20149a) || !this.f20150b.equals(l0Var.f20150b) || !this.f20151c.equals(l0Var.f20151c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.f20149a.hashCode() ^ 1000003) * 1000003) ^ this.f20150b.hashCode()) * 1000003) ^ this.f20151c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f20149a + ", osData=" + this.f20150b + ", deviceData=" + this.f20151c + "}";
    }
}
