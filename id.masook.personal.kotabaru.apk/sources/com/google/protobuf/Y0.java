package com.google.protobuf;

public final class Y0 {

    /* renamed from: a  reason: collision with root package name */
    public final G0 f14460a;

    /* renamed from: b  reason: collision with root package name */
    public final String f14461b;

    /* renamed from: c  reason: collision with root package name */
    public final Object[] f14462c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14463d;

    public Y0(G0 g0, String str, Object[] objArr) {
        this.f14460a = g0;
        this.f14461b = str;
        this.f14462c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f14463d = charAt;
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
                this.f14463d = c9 | (charAt2 << i6);
                return;
            }
        }
    }

    public final G0 a() {
        return this.f14460a;
    }

    public final Object[] b() {
        return this.f14462c;
    }

    public final String c() {
        return this.f14461b;
    }

    public final int d() {
        int i6 = this.f14463d;
        if ((i6 & 1) != 0) {
            return 1;
        }
        if ((i6 & 4) == 4) {
            return 3;
        }
        return 2;
    }
}
