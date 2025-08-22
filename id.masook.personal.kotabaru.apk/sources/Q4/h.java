package Q4;

import kotlin.jvm.internal.k;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final Boolean f4791a;

    /* renamed from: b  reason: collision with root package name */
    public final Double f4792b;

    /* renamed from: c  reason: collision with root package name */
    public final Integer f4793c;

    /* renamed from: d  reason: collision with root package name */
    public final Integer f4794d;

    /* renamed from: e  reason: collision with root package name */
    public final Long f4795e;

    public h(Boolean bool, Double d9, Integer num, Integer num2, Long l5) {
        this.f4791a = bool;
        this.f4792b = d9;
        this.f4793c = num;
        this.f4794d = num2;
        this.f4795e = l5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (k.a(this.f4791a, hVar.f4791a) && k.a(this.f4792b, hVar.f4792b) && k.a(this.f4793c, hVar.f4793c) && k.a(this.f4794d, hVar.f4794d) && k.a(this.f4795e, hVar.f4795e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12 = 0;
        Boolean bool = this.f4791a;
        if (bool == null) {
            i6 = 0;
        } else {
            i6 = bool.hashCode();
        }
        int i13 = i6 * 31;
        Double d9 = this.f4792b;
        if (d9 == null) {
            i9 = 0;
        } else {
            i9 = d9.hashCode();
        }
        int i14 = (i13 + i9) * 31;
        Integer num = this.f4793c;
        if (num == null) {
            i10 = 0;
        } else {
            i10 = num.hashCode();
        }
        int i15 = (i14 + i10) * 31;
        Integer num2 = this.f4794d;
        if (num2 == null) {
            i11 = 0;
        } else {
            i11 = num2.hashCode();
        }
        int i16 = (i15 + i11) * 31;
        Long l5 = this.f4795e;
        if (l5 != null) {
            i12 = l5.hashCode();
        }
        return i16 + i12;
    }

    public final String toString() {
        return "SessionConfigs(sessionEnabled=" + this.f4791a + ", sessionSamplingRate=" + this.f4792b + ", sessionRestartTimeout=" + this.f4793c + ", cacheDuration=" + this.f4794d + ", cacheUpdatedTime=" + this.f4795e + ')';
    }
}
