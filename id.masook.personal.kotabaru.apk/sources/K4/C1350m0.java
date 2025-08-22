package k4;

import V2.n;

/* renamed from: k4.m0  reason: case insensitive filesystem */
public final class C1350m0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f20158a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20159b;

    /* renamed from: c  reason: collision with root package name */
    public final String f20160c;

    /* renamed from: d  reason: collision with root package name */
    public final String f20161d;

    /* renamed from: e  reason: collision with root package name */
    public final int f20162e;

    /* renamed from: f  reason: collision with root package name */
    public final n f20163f;

    public C1350m0(String str, String str2, String str3, String str4, int i6, n nVar) {
        if (str != null) {
            this.f20158a = str;
            if (str2 != null) {
                this.f20159b = str2;
                if (str3 != null) {
                    this.f20160c = str3;
                    if (str4 != null) {
                        this.f20161d = str4;
                        this.f20162e = i6;
                        this.f20163f = nVar;
                        return;
                    }
                    throw new NullPointerException("Null installUuid");
                }
                throw new NullPointerException("Null versionName");
            }
            throw new NullPointerException("Null versionCode");
        }
        throw new NullPointerException("Null appIdentifier");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1350m0)) {
            return false;
        }
        C1350m0 m0Var = (C1350m0) obj;
        if (!this.f20158a.equals(m0Var.f20158a) || !this.f20159b.equals(m0Var.f20159b) || !this.f20160c.equals(m0Var.f20160c) || !this.f20161d.equals(m0Var.f20161d) || this.f20162e != m0Var.f20162e || !this.f20163f.equals(m0Var.f20163f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((((((((this.f20158a.hashCode() ^ 1000003) * 1000003) ^ this.f20159b.hashCode()) * 1000003) ^ this.f20160c.hashCode()) * 1000003) ^ this.f20161d.hashCode()) * 1000003) ^ this.f20162e) * 1000003) ^ this.f20163f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f20158a + ", versionCode=" + this.f20159b + ", versionName=" + this.f20160c + ", installUuid=" + this.f20161d + ", deliveryMechanism=" + this.f20162e + ", developmentPlatformProvider=" + this.f20163f + "}";
    }
}
