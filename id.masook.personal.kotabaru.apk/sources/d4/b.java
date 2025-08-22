package D4;

import A1.c;
import z.e;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f631a;

    /* renamed from: b  reason: collision with root package name */
    public final int f632b;

    /* renamed from: c  reason: collision with root package name */
    public final String f633c;

    /* renamed from: d  reason: collision with root package name */
    public final String f634d;

    /* renamed from: e  reason: collision with root package name */
    public final long f635e;

    /* renamed from: f  reason: collision with root package name */
    public final long f636f;

    /* renamed from: g  reason: collision with root package name */
    public final String f637g;

    public b(String str, int i6, String str2, String str3, long j, long j5, String str4) {
        this.f631a = str;
        this.f632b = i6;
        this.f633c = str2;
        this.f634d = str3;
        this.f635e = j;
        this.f636f = j5;
        this.f637g = str4;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, D4.a] */
    public final a a() {
        ? obj = new Object();
        obj.f624a = this.f631a;
        obj.f625b = this.f632b;
        obj.f626c = this.f633c;
        obj.f627d = this.f634d;
        obj.f628e = Long.valueOf(this.f635e);
        obj.f629f = Long.valueOf(this.f636f);
        obj.f630g = this.f637g;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.f631a;
        if (str != null ? str.equals(bVar.f631a) : bVar.f631a == null) {
            if (e.a(this.f632b, bVar.f632b)) {
                String str2 = bVar.f633c;
                String str3 = this.f633c;
                if (str3 != null ? str3.equals(str2) : str2 == null) {
                    String str4 = bVar.f634d;
                    String str5 = this.f634d;
                    if (str5 != null ? str5.equals(str4) : str4 == null) {
                        if (this.f635e == bVar.f635e && this.f636f == bVar.f636f) {
                            String str6 = bVar.f637g;
                            String str7 = this.f637g;
                            if (str7 == null) {
                                if (str6 == null) {
                                    return true;
                                }
                            } else if (str7.equals(str6)) {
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
        int i11 = 0;
        String str = this.f631a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int d9 = (((i6 ^ 1000003) * 1000003) ^ e.d(this.f632b)) * 1000003;
        String str2 = this.f633c;
        if (str2 == null) {
            i9 = 0;
        } else {
            i9 = str2.hashCode();
        }
        int i12 = (d9 ^ i9) * 1000003;
        String str3 = this.f634d;
        if (str3 == null) {
            i10 = 0;
        } else {
            i10 = str3.hashCode();
        }
        long j = this.f635e;
        long j5 = this.f636f;
        int i13 = (((((i12 ^ i10) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        String str4 = this.f637g;
        if (str4 != null) {
            i11 = str4.hashCode();
        }
        return i11 ^ i13;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb.append(this.f631a);
        sb.append(", registrationStatus=");
        int i6 = this.f632b;
        if (i6 == 1) {
            str = "ATTEMPT_MIGRATION";
        } else if (i6 == 2) {
            str = "NOT_GENERATED";
        } else if (i6 == 3) {
            str = "UNREGISTERED";
        } else if (i6 == 4) {
            str = "REGISTERED";
        } else if (i6 != 5) {
            str = "null";
        } else {
            str = "REGISTER_ERROR";
        }
        sb.append(str);
        sb.append(", authToken=");
        sb.append(this.f633c);
        sb.append(", refreshToken=");
        sb.append(this.f634d);
        sb.append(", expiresInSecs=");
        sb.append(this.f635e);
        sb.append(", tokenCreationEpochInSecs=");
        sb.append(this.f636f);
        sb.append(", fisError=");
        return c.n(sb, this.f637g, "}");
    }
}
