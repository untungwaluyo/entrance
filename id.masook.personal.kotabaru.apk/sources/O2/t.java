package o2;

import java.util.ArrayList;

public final class t extends F {

    /* renamed from: a  reason: collision with root package name */
    public final long f21248a;

    /* renamed from: b  reason: collision with root package name */
    public final long f21249b;

    /* renamed from: c  reason: collision with root package name */
    public final n f21250c;

    /* renamed from: d  reason: collision with root package name */
    public final Integer f21251d;

    /* renamed from: e  reason: collision with root package name */
    public final String f21252e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f21253f;

    public t(long j, long j5, n nVar, Integer num, String str, ArrayList arrayList) {
        J j9 = J.f21172a;
        this.f21248a = j;
        this.f21249b = j5;
        this.f21250c = nVar;
        this.f21251d = num;
        this.f21252e = str;
        this.f21253f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        t tVar = (t) ((F) obj);
        if (this.f21248a == tVar.f21248a) {
            if (this.f21249b == tVar.f21249b) {
                if (this.f21250c.equals(tVar.f21250c)) {
                    Integer num = tVar.f21251d;
                    Integer num2 = this.f21251d;
                    if (num2 != null ? num2.equals(num) : num == null) {
                        String str = tVar.f21252e;
                        String str2 = this.f21252e;
                        if (str2 != null ? str2.equals(str) : str == null) {
                            if (this.f21253f.equals(tVar.f21253f)) {
                                J j = J.f21172a;
                                if (j.equals(j)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j = this.f21248a;
        long j5 = this.f21249b;
        int hashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j5 >>> 32) ^ j5))) * 1000003) ^ this.f21250c.hashCode()) * 1000003;
        int i9 = 0;
        Integer num = this.f21251d;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        int i10 = (hashCode ^ i6) * 1000003;
        String str = this.f21252e;
        if (str != null) {
            i9 = str.hashCode();
        }
        return J.f21172a.hashCode() ^ ((((i10 ^ i9) * 1000003) ^ this.f21253f.hashCode()) * 1000003);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f21248a + ", requestUptimeMs=" + this.f21249b + ", clientInfo=" + this.f21250c + ", logSource=" + this.f21251d + ", logSourceName=" + this.f21252e + ", logEvents=" + this.f21253f + ", qosTier=" + J.f21172a + "}";
    }
}
