package com.google.android.gms.internal.measurement;

public final class H2 {

    /* renamed from: a  reason: collision with root package name */
    public final S1 f13249a;

    /* renamed from: b  reason: collision with root package name */
    public final String f13250b;

    /* renamed from: c  reason: collision with root package name */
    public final Object[] f13251c;

    /* renamed from: d  reason: collision with root package name */
    public final int f13252d;

    public H2(S1 s12, String str, Object[] objArr) {
        this.f13249a = s12;
        this.f13250b = str;
        this.f13251c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f13252d = charAt;
            return;
        }
        char c9 = charAt & 8191;
        int i6 = 13;
        int i9 = 1;
        while (true) {
            int i10 = i9 + 1;
            char charAt2 = str.charAt(i9);
            if (charAt2 >= 55296) {
                c9 |= (charAt2 & 8191) << i6;
                i6 += 13;
                i9 = i10;
            } else {
                this.f13252d = c9 | (charAt2 << i6);
                return;
            }
        }
    }

    public final S1 a() {
        return this.f13249a;
    }

    public final int b() {
        int i6 = this.f13252d;
        if ((i6 & 1) != 0) {
            return 1;
        }
        return (i6 & 4) == 4 ? 3 : 2;
    }

    public final String c() {
        return this.f13250b;
    }

    public final Object[] d() {
        return this.f13251c;
    }
}
