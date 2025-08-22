package o2;

import java.util.Arrays;

public final class s extends E {

    /* renamed from: a  reason: collision with root package name */
    public final long f21239a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f21240b;

    /* renamed from: c  reason: collision with root package name */
    public final o f21241c;

    /* renamed from: d  reason: collision with root package name */
    public final long f21242d;

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f21243e;

    /* renamed from: f  reason: collision with root package name */
    public final String f21244f;

    /* renamed from: g  reason: collision with root package name */
    public final long f21245g;

    /* renamed from: h  reason: collision with root package name */
    public final v f21246h;

    /* renamed from: i  reason: collision with root package name */
    public final p f21247i;

    public s(long j, Integer num, o oVar, long j5, byte[] bArr, String str, long j9, v vVar, p pVar) {
        this.f21239a = j;
        this.f21240b = num;
        this.f21241c = oVar;
        this.f21242d = j5;
        this.f21243e = bArr;
        this.f21244f = str;
        this.f21245g = j9;
        this.f21246h = vVar;
        this.f21247i = pVar;
    }

    public final boolean equals(Object obj) {
        Integer num;
        o oVar;
        byte[] bArr;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e9 = (E) obj;
        s sVar = (s) e9;
        if (this.f21239a == sVar.f21239a && ((num = this.f21240b) != null ? num.equals(sVar.f21240b) : sVar.f21240b == null) && ((oVar = this.f21241c) != null ? oVar.equals(sVar.f21241c) : sVar.f21241c == null)) {
            if (this.f21242d == sVar.f21242d) {
                if (e9 instanceof s) {
                    bArr = ((s) e9).f21243e;
                } else {
                    bArr = sVar.f21243e;
                }
                if (Arrays.equals(this.f21243e, bArr)) {
                    String str = sVar.f21244f;
                    String str2 = this.f21244f;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        if (this.f21245g == sVar.f21245g) {
                            v vVar = sVar.f21246h;
                            v vVar2 = this.f21246h;
                            if (vVar2 != null ? vVar2.equals(vVar) : vVar == null) {
                                p pVar = sVar.f21247i;
                                p pVar2 = this.f21247i;
                                if (pVar2 == null) {
                                    if (pVar == null) {
                                        return true;
                                    }
                                } else if (pVar2.equals(pVar)) {
                                    return true;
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
        long j = this.f21239a;
        int i12 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        int i13 = 0;
        Integer num = this.f21240b;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        int i14 = (i12 ^ i6) * 1000003;
        o oVar = this.f21241c;
        if (oVar == null) {
            i9 = 0;
        } else {
            i9 = oVar.hashCode();
        }
        long j5 = this.f21242d;
        int hashCode = (((((i14 ^ i9) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f21243e)) * 1000003;
        String str = this.f21244f;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        long j9 = this.f21245g;
        int i15 = (((hashCode ^ i10) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        v vVar = this.f21246h;
        if (vVar == null) {
            i11 = 0;
        } else {
            i11 = vVar.hashCode();
        }
        int i16 = (i15 ^ i11) * 1000003;
        p pVar = this.f21247i;
        if (pVar != null) {
            i13 = pVar.hashCode();
        }
        return i16 ^ i13;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f21239a + ", eventCode=" + this.f21240b + ", complianceData=" + this.f21241c + ", eventUptimeMs=" + this.f21242d + ", sourceExtension=" + Arrays.toString(this.f21243e) + ", sourceExtensionJsonProto3=" + this.f21244f + ", timezoneOffsetSeconds=" + this.f21245g + ", networkConnectionInfo=" + this.f21246h + ", experimentIds=" + this.f21247i + "}";
    }
}
