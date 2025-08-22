package b3;

import I2.D;

public final class J1 {

    /* renamed from: a  reason: collision with root package name */
    public final K1 f8219a;

    /* renamed from: b  reason: collision with root package name */
    public int f8220b = 1;

    /* renamed from: c  reason: collision with root package name */
    public long f8221c = a();

    public J1(K1 k12) {
        this.f8219a = k12;
    }

    public final long a() {
        K1 k12 = this.f8219a;
        D.g(k12);
        long longValue = ((Long) H.f8198v.a((Object) null)).longValue();
        long longValue2 = ((Long) H.f8199w.a((Object) null)).longValue();
        for (int i6 = 1; i6 < this.f8220b; i6++) {
            longValue += longValue;
            if (longValue >= longValue2) {
                break;
            }
        }
        k12.e().getClass();
        return Math.min(longValue, longValue2) + System.currentTimeMillis();
    }
}
