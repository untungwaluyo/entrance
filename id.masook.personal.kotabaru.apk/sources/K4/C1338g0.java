package k4;

import A1.c;

/* renamed from: k4.g0  reason: case insensitive filesystem */
public final class C1338g0 extends H0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f20101a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20102b;

    public C1338g0(String str, String str2) {
        this.f20101a = str;
        this.f20102b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof H0)) {
            return false;
        }
        H0 h02 = (H0) obj;
        if (!this.f20101a.equals(((C1338g0) h02).f20101a) || !this.f20102b.equals(((C1338g0) h02).f20102b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f20101a.hashCode() ^ 1000003) * 1000003) ^ this.f20102b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutVariant{rolloutId=");
        sb.append(this.f20101a);
        sb.append(", variantId=");
        return c.n(sb, this.f20102b, "}");
    }
}
