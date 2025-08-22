package o2;

import A1.c;

public final class l extends C1487a {

    /* renamed from: a  reason: collision with root package name */
    public final Integer f21221a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21222b;

    /* renamed from: c  reason: collision with root package name */
    public final String f21223c;

    /* renamed from: d  reason: collision with root package name */
    public final String f21224d;

    /* renamed from: e  reason: collision with root package name */
    public final String f21225e;

    /* renamed from: f  reason: collision with root package name */
    public final String f21226f;

    /* renamed from: g  reason: collision with root package name */
    public final String f21227g;

    /* renamed from: h  reason: collision with root package name */
    public final String f21228h;

    /* renamed from: i  reason: collision with root package name */
    public final String f21229i;
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public final String f21230k;

    /* renamed from: l  reason: collision with root package name */
    public final String f21231l;

    public l(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f21221a = num;
        this.f21222b = str;
        this.f21223c = str2;
        this.f21224d = str3;
        this.f21225e = str4;
        this.f21226f = str5;
        this.f21227g = str6;
        this.f21228h = str7;
        this.f21229i = str8;
        this.j = str9;
        this.f21230k = str10;
        this.f21231l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1487a)) {
            return false;
        }
        C1487a aVar = (C1487a) obj;
        Integer num = this.f21221a;
        if (num != null ? num.equals(((l) aVar).f21221a) : ((l) aVar).f21221a == null) {
            String str = this.f21222b;
            if (str != null ? str.equals(((l) aVar).f21222b) : ((l) aVar).f21222b == null) {
                String str2 = this.f21223c;
                if (str2 != null ? str2.equals(((l) aVar).f21223c) : ((l) aVar).f21223c == null) {
                    String str3 = this.f21224d;
                    if (str3 != null ? str3.equals(((l) aVar).f21224d) : ((l) aVar).f21224d == null) {
                        String str4 = this.f21225e;
                        if (str4 != null ? str4.equals(((l) aVar).f21225e) : ((l) aVar).f21225e == null) {
                            String str5 = this.f21226f;
                            if (str5 != null ? str5.equals(((l) aVar).f21226f) : ((l) aVar).f21226f == null) {
                                String str6 = this.f21227g;
                                if (str6 != null ? str6.equals(((l) aVar).f21227g) : ((l) aVar).f21227g == null) {
                                    String str7 = this.f21228h;
                                    if (str7 != null ? str7.equals(((l) aVar).f21228h) : ((l) aVar).f21228h == null) {
                                        String str8 = this.f21229i;
                                        if (str8 != null ? str8.equals(((l) aVar).f21229i) : ((l) aVar).f21229i == null) {
                                            String str9 = this.j;
                                            if (str9 != null ? str9.equals(((l) aVar).j) : ((l) aVar).j == null) {
                                                String str10 = this.f21230k;
                                                if (str10 != null ? str10.equals(((l) aVar).f21230k) : ((l) aVar).f21230k == null) {
                                                    String str11 = this.f21231l;
                                                    if (str11 == null) {
                                                        if (((l) aVar).f21231l == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(((l) aVar).f21231l)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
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
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 0;
        Integer num = this.f21221a;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        int i20 = (i6 ^ 1000003) * 1000003;
        String str = this.f21222b;
        if (str == null) {
            i9 = 0;
        } else {
            i9 = str.hashCode();
        }
        int i21 = (i20 ^ i9) * 1000003;
        String str2 = this.f21223c;
        if (str2 == null) {
            i10 = 0;
        } else {
            i10 = str2.hashCode();
        }
        int i22 = (i21 ^ i10) * 1000003;
        String str3 = this.f21224d;
        if (str3 == null) {
            i11 = 0;
        } else {
            i11 = str3.hashCode();
        }
        int i23 = (i22 ^ i11) * 1000003;
        String str4 = this.f21225e;
        if (str4 == null) {
            i12 = 0;
        } else {
            i12 = str4.hashCode();
        }
        int i24 = (i23 ^ i12) * 1000003;
        String str5 = this.f21226f;
        if (str5 == null) {
            i13 = 0;
        } else {
            i13 = str5.hashCode();
        }
        int i25 = (i24 ^ i13) * 1000003;
        String str6 = this.f21227g;
        if (str6 == null) {
            i14 = 0;
        } else {
            i14 = str6.hashCode();
        }
        int i26 = (i25 ^ i14) * 1000003;
        String str7 = this.f21228h;
        if (str7 == null) {
            i15 = 0;
        } else {
            i15 = str7.hashCode();
        }
        int i27 = (i26 ^ i15) * 1000003;
        String str8 = this.f21229i;
        if (str8 == null) {
            i16 = 0;
        } else {
            i16 = str8.hashCode();
        }
        int i28 = (i27 ^ i16) * 1000003;
        String str9 = this.j;
        if (str9 == null) {
            i17 = 0;
        } else {
            i17 = str9.hashCode();
        }
        int i29 = (i28 ^ i17) * 1000003;
        String str10 = this.f21230k;
        if (str10 == null) {
            i18 = 0;
        } else {
            i18 = str10.hashCode();
        }
        int i30 = (i29 ^ i18) * 1000003;
        String str11 = this.f21231l;
        if (str11 != null) {
            i19 = str11.hashCode();
        }
        return i19 ^ i30;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb.append(this.f21221a);
        sb.append(", model=");
        sb.append(this.f21222b);
        sb.append(", hardware=");
        sb.append(this.f21223c);
        sb.append(", device=");
        sb.append(this.f21224d);
        sb.append(", product=");
        sb.append(this.f21225e);
        sb.append(", osBuild=");
        sb.append(this.f21226f);
        sb.append(", manufacturer=");
        sb.append(this.f21227g);
        sb.append(", fingerprint=");
        sb.append(this.f21228h);
        sb.append(", locale=");
        sb.append(this.f21229i);
        sb.append(", country=");
        sb.append(this.j);
        sb.append(", mccMnc=");
        sb.append(this.f21230k);
        sb.append(", applicationBuild=");
        return c.n(sb, this.f21231l, "}");
    }
}
