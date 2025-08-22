package k4;

import java.util.List;

public final class D extends q0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f19910a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19911b;

    /* renamed from: c  reason: collision with root package name */
    public final int f19912c;

    /* renamed from: d  reason: collision with root package name */
    public final int f19913d;

    /* renamed from: e  reason: collision with root package name */
    public final long f19914e;

    /* renamed from: f  reason: collision with root package name */
    public final long f19915f;

    /* renamed from: g  reason: collision with root package name */
    public final long f19916g;

    /* renamed from: h  reason: collision with root package name */
    public final String f19917h;

    /* renamed from: i  reason: collision with root package name */
    public final List f19918i;

    public D(int i6, String str, int i9, int i10, long j, long j5, long j9, String str2, List list) {
        this.f19910a = i6;
        this.f19911b = str;
        this.f19912c = i9;
        this.f19913d = i10;
        this.f19914e = j;
        this.f19915f = j5;
        this.f19916g = j9;
        this.f19917h = str2;
        this.f19918i = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        if (this.f19910a == ((D) q0Var).f19910a) {
            D d9 = (D) q0Var;
            if (this.f19911b.equals(d9.f19911b) && this.f19912c == d9.f19912c && this.f19913d == d9.f19913d && this.f19914e == d9.f19914e && this.f19915f == d9.f19915f && this.f19916g == d9.f19916g) {
                String str = d9.f19917h;
                String str2 = this.f19917h;
                if (str2 != null ? str2.equals(str) : str == null) {
                    List list = d9.f19918i;
                    List list2 = this.f19918i;
                    if (list2 == null) {
                        if (list == null) {
                            return true;
                        }
                    } else if (list2.equals(list)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j = this.f19914e;
        long j5 = this.f19915f;
        long j9 = this.f19916g;
        int hashCode = (((((((((((((this.f19910a ^ 1000003) * 1000003) ^ this.f19911b.hashCode()) * 1000003) ^ this.f19912c) * 1000003) ^ this.f19913d) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        int i9 = 0;
        String str = this.f19917h;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i10 = (hashCode ^ i6) * 1000003;
        List list = this.f19918i;
        if (list != null) {
            i9 = list.hashCode();
        }
        return i10 ^ i9;
    }

    public final String toString() {
        return "ApplicationExitInfo{pid=" + this.f19910a + ", processName=" + this.f19911b + ", reasonCode=" + this.f19912c + ", importance=" + this.f19913d + ", pss=" + this.f19914e + ", rss=" + this.f19915f + ", timestamp=" + this.f19916g + ", traceFile=" + this.f19917h + ", buildIdMappingForArch=" + this.f19918i + "}";
    }
}
