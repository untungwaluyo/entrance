package E4;

import z.e;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f1003a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1004b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1005c;

    /* renamed from: d  reason: collision with root package name */
    public final c f1006d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1007e;

    public a(String str, String str2, String str3, c cVar, int i6) {
        this.f1003a = str;
        this.f1004b = str2;
        this.f1005c = str3;
        this.f1006d = cVar;
        this.f1007e = i6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f1003a;
        if (str != null ? str.equals(aVar.f1003a) : aVar.f1003a == null) {
            String str2 = this.f1004b;
            if (str2 != null ? str2.equals(aVar.f1004b) : aVar.f1004b == null) {
                String str3 = this.f1005c;
                if (str3 != null ? str3.equals(aVar.f1005c) : aVar.f1005c == null) {
                    c cVar = this.f1006d;
                    if (cVar != null ? cVar.equals(aVar.f1006d) : aVar.f1006d == null) {
                        int i6 = this.f1007e;
                        if (i6 == 0) {
                            if (aVar.f1007e == 0) {
                                return true;
                            }
                        } else if (e.a(i6, aVar.f1007e)) {
                            return true;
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
        int i11;
        int i12 = 0;
        String str = this.f1003a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i13 = (i6 ^ 1000003) * 1000003;
        String str2 = this.f1004b;
        if (str2 == null) {
            i9 = 0;
        } else {
            i9 = str2.hashCode();
        }
        int i14 = (i13 ^ i9) * 1000003;
        String str3 = this.f1005c;
        if (str3 == null) {
            i10 = 0;
        } else {
            i10 = str3.hashCode();
        }
        int i15 = (i14 ^ i10) * 1000003;
        c cVar = this.f1006d;
        if (cVar == null) {
            i11 = 0;
        } else {
            i11 = cVar.hashCode();
        }
        int i16 = (i15 ^ i11) * 1000003;
        int i17 = this.f1007e;
        if (i17 != 0) {
            i12 = e.d(i17);
        }
        return i12 ^ i16;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("InstallationResponse{uri=");
        sb.append(this.f1003a);
        sb.append(", fid=");
        sb.append(this.f1004b);
        sb.append(", refreshToken=");
        sb.append(this.f1005c);
        sb.append(", authToken=");
        sb.append(this.f1006d);
        sb.append(", responseCode=");
        int i6 = this.f1007e;
        if (i6 == 1) {
            str = "OK";
        } else if (i6 != 2) {
            str = "null";
        } else {
            str = "BAD_CONFIG";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
