package M4;

import A1.c;
import kotlin.jvm.internal.k;

public final class Y {

    /* renamed from: a  reason: collision with root package name */
    public final String f4005a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4006b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4007c;

    /* renamed from: d  reason: collision with root package name */
    public final long f4008d;

    /* renamed from: e  reason: collision with root package name */
    public final C0129k f4009e;

    /* renamed from: f  reason: collision with root package name */
    public final String f4010f;

    /* renamed from: g  reason: collision with root package name */
    public final String f4011g;

    public Y(String str, String str2, int i6, long j, C0129k kVar, String str3, String str4) {
        k.f(str, "sessionId");
        k.f(str2, "firstSessionId");
        k.f(str4, "firebaseAuthenticationToken");
        this.f4005a = str;
        this.f4006b = str2;
        this.f4007c = i6;
        this.f4008d = j;
        this.f4009e = kVar;
        this.f4010f = str3;
        this.f4011g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y8 = (Y) obj;
        if (k.a(this.f4005a, y8.f4005a) && k.a(this.f4006b, y8.f4006b) && this.f4007c == y8.f4007c && this.f4008d == y8.f4008d && k.a(this.f4009e, y8.f4009e) && k.a(this.f4010f, y8.f4010f) && k.a(this.f4011g, y8.f4011g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f4006b;
        long j = this.f4008d;
        int hashCode = this.f4009e.hashCode();
        return this.f4011g.hashCode() + c.d(this.f4010f, (hashCode + ((((c.d(str, this.f4005a.hashCode() * 31, 31) + this.f4007c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.f4005a + ", firstSessionId=" + this.f4006b + ", sessionIndex=" + this.f4007c + ", eventTimestampUs=" + this.f4008d + ", dataCollectionStatus=" + this.f4009e + ", firebaseInstallationId=" + this.f4010f + ", firebaseAuthenticationToken=" + this.f4011g + ')';
    }
}
