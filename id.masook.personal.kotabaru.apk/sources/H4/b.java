package h4;

import A1.c;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f16934a;

    /* renamed from: b  reason: collision with root package name */
    public final String f16935b;

    /* renamed from: c  reason: collision with root package name */
    public final String f16936c;

    public b(String str, String str2, String str3) {
        if (str != null) {
            this.f16934a = str;
            this.f16935b = str2;
            this.f16936c = str3;
            return;
        }
        throw new NullPointerException("Null crashlyticsInstallId");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f16934a.equals(bVar.f16934a)) {
            String str = bVar.f16935b;
            String str2 = this.f16935b;
            if (str2 != null ? str2.equals(str) : str == null) {
                String str3 = bVar.f16936c;
                String str4 = this.f16936c;
                if (str4 == null) {
                    if (str3 == null) {
                        return true;
                    }
                } else if (str4.equals(str3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (this.f16934a.hashCode() ^ 1000003) * 1000003;
        int i9 = 0;
        String str = this.f16935b;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i10 = (hashCode ^ i6) * 1000003;
        String str2 = this.f16936c;
        if (str2 != null) {
            i9 = str2.hashCode();
        }
        return i10 ^ i9;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb.append(this.f16934a);
        sb.append(", firebaseInstallationId=");
        sb.append(this.f16935b);
        sb.append(", firebaseAuthenticationToken=");
        return c.n(sb, this.f16936c, "}");
    }
}
