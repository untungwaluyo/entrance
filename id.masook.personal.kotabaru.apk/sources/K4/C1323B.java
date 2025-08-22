package k4;

/* renamed from: k4.B  reason: case insensitive filesystem */
public final class C1323B extends O0 {

    /* renamed from: b  reason: collision with root package name */
    public final String f19890b;

    /* renamed from: c  reason: collision with root package name */
    public final String f19891c;

    /* renamed from: d  reason: collision with root package name */
    public final int f19892d;

    /* renamed from: e  reason: collision with root package name */
    public final String f19893e;

    /* renamed from: f  reason: collision with root package name */
    public final String f19894f;

    /* renamed from: g  reason: collision with root package name */
    public final String f19895g;

    /* renamed from: h  reason: collision with root package name */
    public final String f19896h;

    /* renamed from: i  reason: collision with root package name */
    public final String f19897i;
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public final J f19898k;

    /* renamed from: l  reason: collision with root package name */
    public final G f19899l;

    /* renamed from: m  reason: collision with root package name */
    public final D f19900m;

    public C1323B(String str, String str2, int i6, String str3, String str4, String str5, String str6, String str7, String str8, J j5, G g5, D d9) {
        this.f19890b = str;
        this.f19891c = str2;
        this.f19892d = i6;
        this.f19893e = str3;
        this.f19894f = str4;
        this.f19895g = str5;
        this.f19896h = str6;
        this.f19897i = str7;
        this.j = str8;
        this.f19898k = j5;
        this.f19899l = g5;
        this.f19900m = d9;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, k4.A] */
    public final C1322A a() {
        ? obj = new Object();
        obj.f19878a = this.f19890b;
        obj.f19879b = this.f19891c;
        obj.f19880c = this.f19892d;
        obj.f19881d = this.f19893e;
        obj.f19882e = this.f19894f;
        obj.f19883f = this.f19895g;
        obj.f19884g = this.f19896h;
        obj.f19885h = this.f19897i;
        obj.f19886i = this.j;
        obj.j = this.f19898k;
        obj.f19887k = this.f19899l;
        obj.f19888l = this.f19900m;
        obj.f19889m = 1;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O0)) {
            return false;
        }
        C1323B b9 = (C1323B) ((O0) obj);
        if (this.f19890b.equals(b9.f19890b)) {
            if (this.f19891c.equals(b9.f19891c) && this.f19892d == b9.f19892d && this.f19893e.equals(b9.f19893e)) {
                String str = b9.f19894f;
                String str2 = this.f19894f;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = b9.f19895g;
                    String str4 = this.f19895g;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        String str5 = b9.f19896h;
                        String str6 = this.f19896h;
                        if (str6 != null ? str6.equals(str5) : str5 == null) {
                            if (this.f19897i.equals(b9.f19897i) && this.j.equals(b9.j)) {
                                J j5 = b9.f19898k;
                                J j9 = this.f19898k;
                                if (j9 != null ? j9.equals(j5) : j5 == null) {
                                    G g5 = b9.f19899l;
                                    G g9 = this.f19899l;
                                    if (g9 != null ? g9.equals(g5) : g5 == null) {
                                        D d9 = b9.f19900m;
                                        D d10 = this.f19900m;
                                        if (d10 == null) {
                                            if (d9 == null) {
                                                return true;
                                            }
                                        } else if (d10.equals(d9)) {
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
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        int hashCode = (((((((this.f19890b.hashCode() ^ 1000003) * 1000003) ^ this.f19891c.hashCode()) * 1000003) ^ this.f19892d) * 1000003) ^ this.f19893e.hashCode()) * 1000003;
        int i13 = 0;
        String str = this.f19894f;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i14 = (hashCode ^ i6) * 1000003;
        String str2 = this.f19895g;
        if (str2 == null) {
            i9 = 0;
        } else {
            i9 = str2.hashCode();
        }
        int i15 = (i14 ^ i9) * 1000003;
        String str3 = this.f19896h;
        if (str3 == null) {
            i10 = 0;
        } else {
            i10 = str3.hashCode();
        }
        int hashCode2 = (((((i15 ^ i10) * 1000003) ^ this.f19897i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        J j5 = this.f19898k;
        if (j5 == null) {
            i11 = 0;
        } else {
            i11 = j5.hashCode();
        }
        int i16 = (hashCode2 ^ i11) * 1000003;
        G g5 = this.f19899l;
        if (g5 == null) {
            i12 = 0;
        } else {
            i12 = g5.hashCode();
        }
        int i17 = (i16 ^ i12) * 1000003;
        D d9 = this.f19900m;
        if (d9 != null) {
            i13 = d9.hashCode();
        }
        return i17 ^ i13;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f19890b + ", gmpAppId=" + this.f19891c + ", platform=" + this.f19892d + ", installationUuid=" + this.f19893e + ", firebaseInstallationId=" + this.f19894f + ", firebaseAuthenticationToken=" + this.f19895g + ", appQualitySessionId=" + this.f19896h + ", buildVersion=" + this.f19897i + ", displayVersion=" + this.j + ", session=" + this.f19898k + ", ndkPayload=" + this.f19899l + ", appExitInfo=" + this.f19900m + "}";
    }
}
