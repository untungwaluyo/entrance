package k4;

import A1.c;

public final class N extends w0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f19966a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19967b;

    /* renamed from: c  reason: collision with root package name */
    public final int f19968c;

    /* renamed from: d  reason: collision with root package name */
    public final long f19969d;

    /* renamed from: e  reason: collision with root package name */
    public final long f19970e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f19971f;

    /* renamed from: g  reason: collision with root package name */
    public final int f19972g;

    /* renamed from: h  reason: collision with root package name */
    public final String f19973h;

    /* renamed from: i  reason: collision with root package name */
    public final String f19974i;

    public N(int i6, String str, int i9, long j, long j5, boolean z9, int i10, String str2, String str3) {
        this.f19966a = i6;
        this.f19967b = str;
        this.f19968c = i9;
        this.f19969d = j;
        this.f19970e = j5;
        this.f19971f = z9;
        this.f19972g = i10;
        this.f19973h = str2;
        this.f19974i = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        if (this.f19966a == ((N) w0Var).f19966a) {
            N n5 = (N) w0Var;
            if (this.f19967b.equals(n5.f19967b) && this.f19968c == n5.f19968c && this.f19969d == n5.f19969d && this.f19970e == n5.f19970e && this.f19971f == n5.f19971f && this.f19972g == n5.f19972g && this.f19973h.equals(n5.f19973h) && this.f19974i.equals(n5.f19974i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j = this.f19969d;
        long j5 = this.f19970e;
        int hashCode = (((((((((this.f19966a ^ 1000003) * 1000003) ^ this.f19967b.hashCode()) * 1000003) ^ this.f19968c) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        if (this.f19971f) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return ((((((hashCode ^ i6) * 1000003) ^ this.f19972g) * 1000003) ^ this.f19973h.hashCode()) * 1000003) ^ this.f19974i.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Device{arch=");
        sb.append(this.f19966a);
        sb.append(", model=");
        sb.append(this.f19967b);
        sb.append(", cores=");
        sb.append(this.f19968c);
        sb.append(", ram=");
        sb.append(this.f19969d);
        sb.append(", diskSpace=");
        sb.append(this.f19970e);
        sb.append(", simulator=");
        sb.append(this.f19971f);
        sb.append(", state=");
        sb.append(this.f19972g);
        sb.append(", manufacturer=");
        sb.append(this.f19973h);
        sb.append(", modelClass=");
        return c.n(sb, this.f19974i, "}");
    }
}
