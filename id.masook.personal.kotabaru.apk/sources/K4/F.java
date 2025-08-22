package k4;

import A1.c;

public final class F extends r0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f19922a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19923b;

    public F(String str, String str2) {
        this.f19922a = str;
        this.f19923b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        if (!this.f19922a.equals(((F) r0Var).f19922a) || !this.f19923b.equals(((F) r0Var).f19923b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f19922a.hashCode() ^ 1000003) * 1000003) ^ this.f19923b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomAttribute{key=");
        sb.append(this.f19922a);
        sb.append(", value=");
        return c.n(sb, this.f19923b, "}");
    }
}
