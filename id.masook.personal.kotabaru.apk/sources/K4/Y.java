package k4;

import A1.c;

public final class Y extends A0 {

    /* renamed from: a  reason: collision with root package name */
    public final long f20022a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20023b;

    /* renamed from: c  reason: collision with root package name */
    public final String f20024c;

    /* renamed from: d  reason: collision with root package name */
    public final long f20025d;

    /* renamed from: e  reason: collision with root package name */
    public final int f20026e;

    public Y(long j, String str, String str2, long j5, int i6) {
        this.f20022a = j;
        this.f20023b = str;
        this.f20024c = str2;
        this.f20025d = j5;
        this.f20026e = i6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof A0)) {
            return false;
        }
        A0 a02 = (A0) obj;
        if (this.f20022a == ((Y) a02).f20022a) {
            Y y8 = (Y) a02;
            if (this.f20023b.equals(y8.f20023b)) {
                String str = y8.f20024c;
                String str2 = this.f20024c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.f20025d == y8.f20025d && this.f20026e == y8.f20026e) {
                        return true;
                    }
                    return false;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j = this.f20022a;
        int hashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f20023b.hashCode()) * 1000003;
        String str = this.f20024c;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        long j5 = this.f20025d;
        return this.f20026e ^ ((((hashCode ^ i6) * 1000003) ^ ((int) ((j5 >>> 32) ^ j5))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Frame{pc=");
        sb.append(this.f20022a);
        sb.append(", symbol=");
        sb.append(this.f20023b);
        sb.append(", file=");
        sb.append(this.f20024c);
        sb.append(", offset=");
        sb.append(this.f20025d);
        sb.append(", importance=");
        return c.l(sb, this.f20026e, "}");
    }
}
