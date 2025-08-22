package I8;

import I7.m;
import kotlin.jvm.internal.k;

public final class C {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f2853a;

    /* renamed from: b  reason: collision with root package name */
    public int f2854b;

    /* renamed from: c  reason: collision with root package name */
    public int f2855c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2856d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2857e;

    /* renamed from: f  reason: collision with root package name */
    public C f2858f;

    /* renamed from: g  reason: collision with root package name */
    public C f2859g;

    public C() {
        this.f2853a = new byte[8192];
        this.f2857e = true;
        this.f2856d = false;
    }

    public final C a() {
        C c9 = this.f2858f;
        if (c9 == this) {
            c9 = null;
        }
        C c10 = this.f2859g;
        k.c(c10);
        c10.f2858f = this.f2858f;
        C c11 = this.f2858f;
        k.c(c11);
        c11.f2859g = this.f2859g;
        this.f2858f = null;
        this.f2859g = null;
        return c9;
    }

    public final void b(C c9) {
        k.f(c9, "segment");
        c9.f2859g = this;
        c9.f2858f = this.f2858f;
        C c10 = this.f2858f;
        k.c(c10);
        c10.f2859g = c9;
        this.f2858f = c9;
    }

    public final C c() {
        this.f2856d = true;
        return new C(this.f2853a, this.f2854b, this.f2855c, true);
    }

    public final void d(C c9, int i6) {
        k.f(c9, "sink");
        if (c9.f2857e) {
            int i9 = c9.f2855c;
            int i10 = i9 + i6;
            byte[] bArr = c9.f2853a;
            if (i10 > 8192) {
                if (!c9.f2856d) {
                    int i11 = c9.f2854b;
                    if (i10 - i11 <= 8192) {
                        m.a0(bArr, 0, bArr, i11, i9);
                        c9.f2855c -= c9.f2854b;
                        c9.f2854b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            int i12 = c9.f2855c;
            int i13 = this.f2854b;
            m.a0(this.f2853a, i12, bArr, i13, i13 + i6);
            c9.f2855c += i6;
            this.f2854b += i6;
            return;
        }
        throw new IllegalStateException("only owner can write");
    }

    public C(byte[] bArr, int i6, int i9, boolean z9) {
        k.f(bArr, "data");
        this.f2853a = bArr;
        this.f2854b = i6;
        this.f2855c = i9;
        this.f2856d = z9;
        this.f2857e = false;
    }
}
