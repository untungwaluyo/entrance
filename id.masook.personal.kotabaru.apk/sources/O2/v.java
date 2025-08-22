package o2;

public final class v extends I {

    /* renamed from: a  reason: collision with root package name */
    public final H f21255a;

    /* renamed from: b  reason: collision with root package name */
    public final G f21256b;

    public v(H h5, G g5) {
        this.f21255a = h5;
        this.f21256b = g5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i6 = (I) obj;
        H h5 = this.f21255a;
        if (h5 != null ? h5.equals(((v) i6).f21255a) : ((v) i6).f21255a == null) {
            G g5 = this.f21256b;
            if (g5 == null) {
                if (((v) i6).f21256b == null) {
                    return true;
                }
            } else if (g5.equals(((v) i6).f21256b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        H h5 = this.f21255a;
        if (h5 == null) {
            i6 = 0;
        } else {
            i6 = h5.hashCode();
        }
        int i10 = (i6 ^ 1000003) * 1000003;
        G g5 = this.f21256b;
        if (g5 != null) {
            i9 = g5.hashCode();
        }
        return i9 ^ i10;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f21255a + ", mobileSubtype=" + this.f21256b + "}";
    }
}
