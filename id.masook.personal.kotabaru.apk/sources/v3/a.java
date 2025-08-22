package V3;

import android.support.v4.media.session.h;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final long f5961a;

    /* renamed from: b  reason: collision with root package name */
    public final long f5962b;

    /* renamed from: c  reason: collision with root package name */
    public final long f5963c;

    public a(long j, long j5, long j9) {
        this.f5961a = j;
        this.f5962b = j5;
        this.f5963c = j9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f5961a == aVar.f5961a && this.f5962b == aVar.f5962b && this.f5963c == aVar.f5963c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f5961a;
        long j5 = this.f5962b;
        long j9 = this.f5963c;
        return ((int) ((j9 >>> 32) ^ j9)) ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StartupTime{epochMillis=");
        sb.append(this.f5961a);
        sb.append(", elapsedRealtime=");
        sb.append(this.f5962b);
        sb.append(", uptimeMillis=");
        return h.p(sb, this.f5963c, "}");
    }
}
