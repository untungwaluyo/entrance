package k4;

import android.support.v4.media.session.h;

public final class V extends z0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f20010a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20011b;

    /* renamed from: c  reason: collision with root package name */
    public final long f20012c;

    public V(long j, String str, String str2) {
        this.f20010a = str;
        this.f20011b = str2;
        this.f20012c = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        if (this.f20010a.equals(((V) z0Var).f20010a)) {
            V v9 = (V) z0Var;
            if (!this.f20011b.equals(v9.f20011b) || this.f20012c != v9.f20012c) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f20012c;
        return ((((this.f20010a.hashCode() ^ 1000003) * 1000003) ^ this.f20011b.hashCode()) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Signal{name=");
        sb.append(this.f20010a);
        sb.append(", code=");
        sb.append(this.f20011b);
        sb.append(", address=");
        return h.p(sb, this.f20012c, "}");
    }
}
