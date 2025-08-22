package k4;

public final class P extends K0 {

    /* renamed from: a  reason: collision with root package name */
    public final long f19983a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19984b;

    /* renamed from: c  reason: collision with root package name */
    public final Q f19985c;

    /* renamed from: d  reason: collision with root package name */
    public final C1330c0 f19986d;

    /* renamed from: e  reason: collision with root package name */
    public final C1332d0 f19987e;

    /* renamed from: f  reason: collision with root package name */
    public final C1340h0 f19988f;

    public P(long j, String str, Q q5, C1330c0 c0Var, C1332d0 d0Var, C1340h0 h0Var) {
        this.f19983a = j;
        this.f19984b = str;
        this.f19985c = q5;
        this.f19986d = c0Var;
        this.f19987e = d0Var;
        this.f19988f = h0Var;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, k4.O] */
    public final O a() {
        ? obj = new Object();
        obj.f19975a = this.f19983a;
        obj.f19976b = this.f19984b;
        obj.f19977c = this.f19985c;
        obj.f19978d = this.f19986d;
        obj.f19979e = this.f19987e;
        obj.f19980f = this.f19988f;
        obj.f19981g = 1;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof K0)) {
            return false;
        }
        P p5 = (P) ((K0) obj);
        if (this.f19983a == p5.f19983a) {
            if (this.f19984b.equals(p5.f19984b) && this.f19985c.equals(p5.f19985c) && this.f19986d.equals(p5.f19986d)) {
                C1332d0 d0Var = p5.f19987e;
                C1332d0 d0Var2 = this.f19987e;
                if (d0Var2 != null ? d0Var2.equals(d0Var) : d0Var == null) {
                    C1340h0 h0Var = p5.f19988f;
                    C1340h0 h0Var2 = this.f19988f;
                    if (h0Var2 == null) {
                        if (h0Var == null) {
                            return true;
                        }
                    } else if (h0Var2.equals(h0Var)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j = this.f19983a;
        int hashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f19984b.hashCode()) * 1000003) ^ this.f19985c.hashCode()) * 1000003) ^ this.f19986d.hashCode()) * 1000003;
        int i9 = 0;
        C1332d0 d0Var = this.f19987e;
        if (d0Var == null) {
            i6 = 0;
        } else {
            i6 = d0Var.hashCode();
        }
        int i10 = (hashCode ^ i6) * 1000003;
        C1340h0 h0Var = this.f19988f;
        if (h0Var != null) {
            i9 = h0Var.hashCode();
        }
        return i10 ^ i9;
    }

    public final String toString() {
        return "Event{timestamp=" + this.f19983a + ", type=" + this.f19984b + ", app=" + this.f19985c + ", device=" + this.f19986d + ", log=" + this.f19987e + ", rollouts=" + this.f19988f + "}";
    }
}
