package k4;

import A1.c;

public final class T extends x0 {

    /* renamed from: a  reason: collision with root package name */
    public final long f20001a;

    /* renamed from: b  reason: collision with root package name */
    public final long f20002b;

    /* renamed from: c  reason: collision with root package name */
    public final String f20003c;

    /* renamed from: d  reason: collision with root package name */
    public final String f20004d;

    public T(long j, long j5, String str, String str2) {
        this.f20001a = j;
        this.f20002b = j5;
        this.f20003c = str;
        this.f20004d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        if (this.f20001a == ((T) x0Var).f20001a) {
            T t2 = (T) x0Var;
            if (this.f20002b == t2.f20002b && this.f20003c.equals(t2.f20003c)) {
                String str = t2.f20004d;
                String str2 = this.f20004d;
                if (str2 == null) {
                    if (str == null) {
                        return true;
                    }
                } else if (str2.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j = this.f20001a;
        long j5 = this.f20002b;
        int hashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j5 >>> 32) ^ j5))) * 1000003) ^ this.f20003c.hashCode()) * 1000003;
        String str = this.f20004d;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        return i6 ^ hashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BinaryImage{baseAddress=");
        sb.append(this.f20001a);
        sb.append(", size=");
        sb.append(this.f20002b);
        sb.append(", name=");
        sb.append(this.f20003c);
        sb.append(", uuid=");
        return c.n(sb, this.f20004d, "}");
    }
}
