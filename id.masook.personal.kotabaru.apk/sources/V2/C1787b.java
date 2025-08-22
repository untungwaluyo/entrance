package v2;

import java.util.Set;

/* renamed from: v2.b  reason: case insensitive filesystem */
public final class C1787b {

    /* renamed from: a  reason: collision with root package name */
    public final long f23628a;

    /* renamed from: b  reason: collision with root package name */
    public final long f23629b;

    /* renamed from: c  reason: collision with root package name */
    public final Set f23630c;

    public C1787b(long j, long j5, Set set) {
        this.f23628a = j;
        this.f23629b = j5;
        this.f23630c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1787b)) {
            return false;
        }
        C1787b bVar = (C1787b) obj;
        if (this.f23628a == bVar.f23628a && this.f23629b == bVar.f23629b && this.f23630c.equals(bVar.f23630c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f23628a;
        long j5 = this.f23629b;
        return this.f23630c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j5 >>> 32) ^ j5))) * 1000003);
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f23628a + ", maxAllowedDelay=" + this.f23629b + ", flags=" + this.f23630c + "}";
    }
}
