package c1;

public final class H {

    /* renamed from: a  reason: collision with root package name */
    public final long f8972a;

    /* renamed from: b  reason: collision with root package name */
    public final long f8973b;

    public H(long j, long j5) {
        this.f8972a = j;
        this.f8973b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (H.class.equals(obj.getClass())) {
                H h5 = (H) obj;
                if (h5.f8972a == this.f8972a && h5.f8973b == this.f8973b) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f8972a;
        long j5 = this.f8973b;
        return (((int) (j ^ (j >>> 32))) * 31) + ((int) (j5 ^ (j5 >>> 32)));
    }

    public final String toString() {
        return "PeriodicityInfo{repeatIntervalMillis=" + this.f8972a + ", flexIntervalMillis=" + this.f8973b + '}';
    }
}
