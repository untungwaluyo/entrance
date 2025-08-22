package p2;

import g6.C0981a;
import java.util.Arrays;
import java.util.HashMap;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final String f22156a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f22157b;

    /* renamed from: c  reason: collision with root package name */
    public final k f22158c;

    /* renamed from: d  reason: collision with root package name */
    public final long f22159d;

    /* renamed from: e  reason: collision with root package name */
    public final long f22160e;

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f22161f;

    /* renamed from: g  reason: collision with root package name */
    public final Integer f22162g;

    /* renamed from: h  reason: collision with root package name */
    public final String f22163h;

    /* renamed from: i  reason: collision with root package name */
    public final byte[] f22164i;
    public final byte[] j;

    public h(String str, Integer num, k kVar, long j5, long j9, HashMap hashMap, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f22156a = str;
        this.f22157b = num;
        this.f22158c = kVar;
        this.f22159d = j5;
        this.f22160e = j9;
        this.f22161f = hashMap;
        this.f22162g = num2;
        this.f22163h = str2;
        this.f22164i = bArr;
        this.j = bArr2;
    }

    public final String a(String str) {
        String str2 = (String) this.f22161f.get(str);
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f22161f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, g6.a] */
    public final C0981a c() {
        ? obj = new Object();
        String str = this.f22156a;
        if (str != null) {
            obj.f16517e = str;
            obj.f16518f = this.f22157b;
            obj.j = this.f22162g;
            obj.f16513a = this.f22163h;
            obj.f16515c = this.f22164i;
            obj.f16516d = this.j;
            k kVar = this.f22158c;
            if (kVar != null) {
                obj.f16514b = kVar;
                obj.f16519g = Long.valueOf(this.f22159d);
                obj.f16520h = Long.valueOf(this.f22160e);
                obj.f16521i = new HashMap(this.f22161f);
                return obj;
            }
            throw new NullPointerException("Null encodedPayload");
        }
        throw new NullPointerException("Null transportName");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f22156a.equals(hVar.f22156a)) {
            Integer num = hVar.f22157b;
            Integer num2 = this.f22157b;
            if (num2 != null ? num2.equals(num) : num == null) {
                if (this.f22158c.equals(hVar.f22158c) && this.f22159d == hVar.f22159d && this.f22160e == hVar.f22160e && this.f22161f.equals(hVar.f22161f)) {
                    Integer num3 = hVar.f22162g;
                    Integer num4 = this.f22162g;
                    if (num4 != null ? num4.equals(num3) : num3 == null) {
                        String str = hVar.f22163h;
                        String str2 = this.f22163h;
                        if (str2 != null ? str2.equals(str) : str == null) {
                            if (!Arrays.equals(this.f22164i, hVar.f22164i) || !Arrays.equals(this.j, hVar.j)) {
                                return false;
                            }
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
        int hashCode = (this.f22156a.hashCode() ^ 1000003) * 1000003;
        int i10 = 0;
        Integer num = this.f22157b;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        long j5 = this.f22159d;
        long j9 = this.f22160e;
        int hashCode2 = (((((((((hashCode ^ i6) * 1000003) ^ this.f22158c.hashCode()) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ this.f22161f.hashCode()) * 1000003;
        Integer num2 = this.f22162g;
        if (num2 == null) {
            i9 = 0;
        } else {
            i9 = num2.hashCode();
        }
        int i11 = (hashCode2 ^ i9) * 1000003;
        String str = this.f22163h;
        if (str != null) {
            i10 = str.hashCode();
        }
        return ((((i11 ^ i10) * 1000003) ^ Arrays.hashCode(this.f22164i)) * 1000003) ^ Arrays.hashCode(this.j);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f22156a + ", code=" + this.f22157b + ", encodedPayload=" + this.f22158c + ", eventMillis=" + this.f22159d + ", uptimeMillis=" + this.f22160e + ", autoMetadata=" + this.f22161f + ", productId=" + this.f22162g + ", pseudonymousId=" + this.f22163h + ", experimentIdsClear=" + Arrays.toString(this.f22164i) + ", experimentIdsEncrypted=" + Arrays.toString(this.j) + "}";
    }
}
