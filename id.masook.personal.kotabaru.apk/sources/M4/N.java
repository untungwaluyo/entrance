package M4;

import A1.c;
import kotlin.jvm.internal.k;

public final class N {

    /* renamed from: a  reason: collision with root package name */
    public final String f3964a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3965b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3966c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3967d;

    public N(String str, String str2, int i6, long j) {
        k.f(str, "sessionId");
        k.f(str2, "firstSessionId");
        this.f3964a = str;
        this.f3965b = str2;
        this.f3966c = i6;
        this.f3967d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n5 = (N) obj;
        if (k.a(this.f3964a, n5.f3964a) && k.a(this.f3965b, n5.f3965b) && this.f3966c == n5.f3966c && this.f3967d == n5.f3967d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f3965b;
        long j = this.f3967d;
        return ((c.d(str, this.f3964a.hashCode() * 31, 31) + this.f3966c) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.f3964a + ", firstSessionId=" + this.f3965b + ", sessionIndex=" + this.f3966c + ", sessionStartTimestampUs=" + this.f3967d + ')';
    }
}
