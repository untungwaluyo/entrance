package E4;

import z.e;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final String f1012a;

    /* renamed from: b  reason: collision with root package name */
    public final long f1013b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1014c;

    public c(int i6, long j, String str) {
        this.f1012a = str;
        this.f1013b = j;
        this.f1014c = i6;
    }

    public static b a() {
        b bVar = new b((byte) 0, 0);
        bVar.f1011d = 0L;
        return bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        String str = this.f1012a;
        if (str != null ? str.equals(cVar.f1012a) : cVar.f1012a == null) {
            if (this.f1013b == cVar.f1013b) {
                int i6 = cVar.f1014c;
                int i9 = this.f1014c;
                if (i9 == 0) {
                    if (i6 == 0) {
                        return true;
                    }
                } else if (e.a(i9, i6)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        String str = this.f1012a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        long j = this.f1013b;
        int i10 = (((i6 ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        int i11 = this.f1014c;
        if (i11 != 0) {
            i9 = e.d(i11);
        }
        return i9 ^ i10;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TokenResult{token=");
        sb.append(this.f1012a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f1013b);
        sb.append(", responseCode=");
        int i6 = this.f1014c;
        if (i6 == 1) {
            str = "OK";
        } else if (i6 == 2) {
            str = "BAD_CONFIG";
        } else if (i6 != 3) {
            str = "null";
        } else {
            str = "AUTH_ERROR";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
