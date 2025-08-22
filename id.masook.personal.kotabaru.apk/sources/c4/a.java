package C4;

import android.support.v4.media.session.h;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f560a;

    /* renamed from: b  reason: collision with root package name */
    public final long f561b;

    /* renamed from: c  reason: collision with root package name */
    public final long f562c;

    public a(long j, long j5, String str) {
        this.f560a = str;
        this.f561b = j;
        this.f562c = j5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f560a.equals(aVar.f560a) && this.f561b == aVar.f561b && this.f562c == aVar.f562c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f561b;
        long j5 = this.f562c;
        return ((((this.f560a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationTokenResult{token=");
        sb.append(this.f560a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f561b);
        sb.append(", tokenCreationTimestamp=");
        return h.p(sb, this.f562c, "}");
    }
}
