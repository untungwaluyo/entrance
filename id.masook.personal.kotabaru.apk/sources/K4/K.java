package k4;

import A1.c;

public final class K extends v0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f19951a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19952b;

    /* renamed from: c  reason: collision with root package name */
    public final String f19953c;

    /* renamed from: d  reason: collision with root package name */
    public final String f19954d;

    /* renamed from: e  reason: collision with root package name */
    public final String f19955e;

    /* renamed from: f  reason: collision with root package name */
    public final String f19956f;

    public K(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f19951a = str;
        this.f19952b = str2;
        this.f19953c = str3;
        this.f19954d = str4;
        this.f19955e = str5;
        this.f19956f = str6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        if (this.f19951a.equals(((K) v0Var).f19951a)) {
            K k2 = (K) v0Var;
            if (this.f19952b.equals(k2.f19952b)) {
                String str = k2.f19953c;
                String str2 = this.f19953c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = k2.f19954d;
                    String str4 = this.f19954d;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        String str5 = k2.f19955e;
                        String str6 = this.f19955e;
                        if (str6 != null ? str6.equals(str5) : str5 == null) {
                            String str7 = k2.f19956f;
                            String str8 = this.f19956f;
                            if (str8 == null) {
                                if (str7 == null) {
                                    return true;
                                }
                            } else if (str8.equals(str7)) {
                                return true;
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
        int i9;
        int i10;
        int hashCode = (((this.f19951a.hashCode() ^ 1000003) * 1000003) ^ this.f19952b.hashCode()) * 1000003;
        int i11 = 0;
        String str = this.f19953c;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i12 = (hashCode ^ i6) * -721379959;
        String str2 = this.f19954d;
        if (str2 == null) {
            i9 = 0;
        } else {
            i9 = str2.hashCode();
        }
        int i13 = (i12 ^ i9) * 1000003;
        String str3 = this.f19955e;
        if (str3 == null) {
            i10 = 0;
        } else {
            i10 = str3.hashCode();
        }
        int i14 = (i13 ^ i10) * 1000003;
        String str4 = this.f19956f;
        if (str4 != null) {
            i11 = str4.hashCode();
        }
        return i14 ^ i11;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{identifier=");
        sb.append(this.f19951a);
        sb.append(", version=");
        sb.append(this.f19952b);
        sb.append(", displayVersion=");
        sb.append(this.f19953c);
        sb.append(", organization=null, installationUuid=");
        sb.append(this.f19954d);
        sb.append(", developmentPlatform=");
        sb.append(this.f19955e);
        sb.append(", developmentPlatformVersion=");
        return c.n(sb, this.f19956f, "}");
    }
}
