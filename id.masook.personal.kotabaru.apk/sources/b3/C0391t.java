package b3;

import I2.D;

/* renamed from: b3.t  reason: case insensitive filesystem */
public final class C0391t {

    /* renamed from: a  reason: collision with root package name */
    public final String f8759a;

    /* renamed from: b  reason: collision with root package name */
    public final String f8760b;

    /* renamed from: c  reason: collision with root package name */
    public final long f8761c;

    /* renamed from: d  reason: collision with root package name */
    public final long f8762d;

    /* renamed from: e  reason: collision with root package name */
    public final long f8763e;

    /* renamed from: f  reason: collision with root package name */
    public final long f8764f;

    /* renamed from: g  reason: collision with root package name */
    public final long f8765g;

    /* renamed from: h  reason: collision with root package name */
    public final Long f8766h;

    /* renamed from: i  reason: collision with root package name */
    public final Long f8767i;
    public final Long j;

    /* renamed from: k  reason: collision with root package name */
    public final Boolean f8768k;

    public C0391t(String str, String str2, long j5, long j9, long j10, long j11, long j12, Long l5, Long l7, Long l8, Boolean bool) {
        boolean z9;
        boolean z10;
        boolean z11;
        long j13 = j5;
        long j14 = j9;
        long j15 = j10;
        long j16 = j12;
        D.d(str);
        D.d(str2);
        boolean z12 = false;
        if (j13 >= 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        D.b(z9);
        if (j14 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        D.b(z10);
        if (j15 >= 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        D.b(z11);
        D.b(j16 >= 0 ? true : z12);
        this.f8759a = str;
        this.f8760b = str2;
        this.f8761c = j13;
        this.f8762d = j14;
        this.f8763e = j15;
        this.f8764f = j11;
        this.f8765g = j16;
        this.f8766h = l5;
        this.f8767i = l7;
        this.j = l8;
        this.f8768k = bool;
    }

    public final C0391t a(long j5) {
        long j9 = this.f8762d;
        long j10 = this.f8763e;
        return new C0391t(this.f8759a, this.f8760b, this.f8761c, j9, j10, j5, this.f8765g, this.f8766h, this.f8767i, this.j, this.f8768k);
    }

    public final C0391t b(Long l5, Long l7, Boolean bool) {
        return new C0391t(this.f8759a, this.f8760b, this.f8761c, this.f8762d, this.f8763e, this.f8764f, this.f8765g, this.f8766h, l5, l7, bool);
    }
}
